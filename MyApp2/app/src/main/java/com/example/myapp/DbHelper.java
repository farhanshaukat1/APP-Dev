package com.example.myapp;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

// Data source: SQLite database (internal data)
public class DbHelper extends SQLiteOpenHelper {

    public DbHelper(Context c) {
        super(c, "myapp.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE messages(id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "sender TEXT, body TEXT, starred INTEGER DEFAULT 0)");
        String[][] seed = {
                {"Dr. Ali", "Assignment 3 is due on Friday."},
                {"Sara", "Are we meeting for the project today?"},
                {"Admin", "Your account was created successfully."},
                {"Hamza", "Please check the shared notes."},
                {"Library", "Your book is ready for pickup."}
        };
        for (String[] s : seed) {
            db.execSQL("INSERT INTO messages(sender,body,starred) VALUES(?,?,0)", s);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS messages");
        onCreate(db);
    }

    public List<Message> getMessages(boolean starredOnly) {
        List<Message> list = new ArrayList<>();
        String sql = "SELECT id,sender,body,starred FROM messages"
                + (starredOnly ? " WHERE starred=1" : "") + " ORDER BY id DESC";
        Cursor c = getReadableDatabase().rawQuery(sql, null);
        while (c.moveToNext()) {
            list.add(new Message(c.getInt(0), c.getString(1), c.getString(2), c.getInt(3) == 1));
        }
        c.close();
        return list;
    }

    public void add(String sender, String body) {
        getWritableDatabase().execSQL(
                "INSERT INTO messages(sender,body,starred) VALUES(?,?,0)",
                new Object[]{sender, body});
    }

    public void delete(int id) {
        getWritableDatabase().delete("messages", "id=?", new String[]{String.valueOf(id)});
    }

    public void setStarred(int id, boolean starred) {
        getWritableDatabase().execSQL("UPDATE messages SET starred=? WHERE id=?",
                new Object[]{starred ? 1 : 0, id});
    }
}
