package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class MessagesActivity extends AppCompatActivity {

    DrawerLayout drawer;
    ListView list;
    TabLayout tabs;
    DbHelper db;
    MessageAdapter adapter;
    List<Message> data = new ArrayList<>();
    boolean starredOnly = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (!AuthHelper.isLoggedIn(this)) {
            goToLoginClearTask();
            finish();
            return;
        }

        setContentView(R.layout.activity_messages);
        db = new DbHelper(this);

        // ----- Toolbar + Navigation Drawer -----
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        drawer = findViewById(R.id.drawer);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.open, R.string.close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView nav = findViewById(R.id.nav);
        View header = nav.getHeaderView(0);
        ((TextView) header.findViewById(R.id.navName)).setText(AuthHelper.getName(this));
        ((TextView) header.findViewById(R.id.navEmail)).setText(AuthHelper.getEmail(this));
        nav.setCheckedItem(R.id.nav_messages);
        nav.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                startActivity(new Intent(this, DashboardActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawer.closeDrawers();
            return true;
        });

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

        // ----- Tabs: All / Starred -----
        tabs = findViewById(R.id.tabs);
        tabs.addTab(tabs.newTab().setText(R.string.tab_all));
        tabs.addTab(tabs.newTab().setText(R.string.tab_starred));
        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override public void onTabSelected(TabLayout.Tab tab) {
                starredOnly = tab.getPosition() == 1;
                load();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // ----- ListView + custom adapter -----
        list = findViewById(R.id.list);
        list.setEmptyView(findViewById(R.id.tvEmpty));
        adapter = new MessageAdapter(this, data, this::showPopup);
        list.setAdapter(adapter);
        registerForContextMenu(list);
        list.setOnItemClickListener((parent, view, pos, id) -> {
            Message m = data.get(pos);
            Toast.makeText(this, m.sender + ": " + m.body, Toast.LENGTH_SHORT).show();
        });

        load();
    }

    // Reads from SQLite and refreshes the adapter
    void load() {
        data.clear();
        data.addAll(db.getMessages(starredOnly));
        adapter.notifyDataSetChanged();
    }

    void goToLoginClearTask() {
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }

    void logout() {
        AuthHelper.logout(this);
        goToLoginClearTask();
    }

    // ---------- Options menu (top bar) ----------
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_options, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add) { showAddDialog(); return true; }
        if (id == R.id.action_refresh) { load(); return true; }
        if (id == R.id.action_logout) { logout(); return true; }
        return super.onOptionsItemSelected(item);
    }

    // ---------- Context menu (long-press on an item) ----------
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo info) {
        super.onCreateContextMenu(menu, v, info);
        getMenuInflater().inflate(R.menu.menu_context, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Message m = data.get(info.position);
        if (item.getItemId() == R.id.ctx_delete) {
            db.delete(m.id);
            load();
            return true;
        }
        if (item.getItemId() == R.id.ctx_star) {
            db.setStarred(m.id, !m.starred);
            load();
            return true;
        }
        return super.onContextItemSelected(item);
    }

    // ---------- Popup menu (tap the three dots on a row) ----------
    void showPopup(View anchor, Message m) {
        PopupMenu pm = new PopupMenu(this, anchor);
        pm.getMenuInflater().inflate(R.menu.menu_popup, pm.getMenu());
        pm.setOnMenuItemClickListener(item -> {
            if (item.getItemId() == R.id.pop_star) {
                db.setStarred(m.id, !m.starred);
                load();
                return true;
            }
            if (item.getItemId() == R.id.pop_details) {
                Toast.makeText(this, m.sender + ": " + m.body, Toast.LENGTH_LONG).show();
                return true;
            }
            return false;
        });
        pm.show();
    }

    void showAddDialog() {
        EditText et = new EditText(this);
        et.setHint(R.string.message_hint);
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.add_message)
                .setView(et)
                .setPositiveButton(R.string.save, (d, w) -> {
                    String text = et.getText().toString().trim();
                    if (!text.isEmpty()) {
                        db.add(AuthHelper.getName(this), text);
                        load();
                    }
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}
