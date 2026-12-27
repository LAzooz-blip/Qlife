
package com.example.myapplication;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class dbHelper extends SQLiteOpenHelper {

    public dbHelper(Context context) {
        super(context, "equipment.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE loans (loan_id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "user_id VARCHAR(100), Firstname VARCHAR(60), Surname TEXT, Type TEXT, "
                + "Telephone_number TEXT, Email TEXT, equipment_id TEXT, "
                + "date_borrowed TEXT, length_of_loan_in_months INTEGER, "
                + "status TEXT, due_date TEXT, date_returned TEXT)");


        db.execSQL("INSERT INTO loans (user_id, Firstname, Surname, Type, "
                + "Telephone_number, Email, equipment_id, date_borrowed, "
                + "length_of_loan_in_months, status, date_returned) VALUES "
                + "('U01','Sara','Ahmed','Staff','0501112233','sara.ahmed@cmail.sa',"
                + "'phone01','2026-03-01',4,'returned','2026-04-14'),"
                + "('U02','Noura','Saleh','Trainee','0502223344','noura.saleh@cmail.sa',"
                + "'tablet01','2026-03-12',4,'returned','2026-04-10'),"
                + "('U03','Huda','Khalid','Trainee','0503334455','huda.khalid@cmail.sa',"
                + "'tablet02','2026-03-13',2,'returned','2026-03-20'),"
                + "('U04','Maha','Omar','Trainee','0504445566','maha.omar@cmail.sa',"
                + "'projector01','2026-03-19',1,'out',NULL),"
                + "('U02','Noura','Saleh','Trainee','0502223344','noura.saleh@cmail.sa',"
                + "'tablet02','2026-03-22',1,'out',NULL),"
                + "('U05','Ali','Hassan','Staff','0505556677','ali.hassan@cmail.sa',"
                + "'camera01','2026-04-05',1,'out',NULL)");

        // Calculated field: due date = date borrowed + months
        db.execSQL("UPDATE loans SET due_date = "
                + "date(date_borrowed, '+' || length_of_loan_in_months || ' months')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
    }

    public String getStatus(String id) {
        return run("SELECT status FROM loans WHERE equipment_id = ? "
                + "ORDER BY loan_id DESC LIMIT 1", id);
    }

    public void signOut(String name, String id, String today, String due) {
        getWritableDatabase().execSQL("INSERT INTO loans (Firstname, Surname, "
                        + "equipment_id, date_borrowed, length_of_loan_in_months, status, due_date) "
                        + "VALUES (?, '', ?, ?, 2, 'out', ?)",
                new Object[]{name, id, today, due});
    }

    public String query1(String id, String date) {
        return run("SELECT Firstname, Surname FROM loans WHERE equipment_id = ? "
                + "AND date_borrowed <= ? "
                + "AND (date_returned IS NULL OR date_returned >= ?)", id, date, date);
    }

    public String query2(String date) {
        return run("SELECT equipment_id FROM loans WHERE date_borrowed <= ? "
                + "AND (date_returned IS NULL OR date_returned > ?) "
                + "ORDER BY equipment_id", date, date);
    }

    public String query3(String month) {
        return run("SELECT equipment_id, Firstname, Surname, due_date FROM loans "
                + "WHERE substr(due_date, 1, 7) = ? AND date_returned IS NULL", month);
    }

    private String run(String sql, String... values) {
    Cursor c = getReadableDatabase().rawQuery(sql, values);
    String text = "";

    while (c.moveToNext()) {
    for (int i = 0; i < c.getColumnCount(); i++) {
    text += c.getString(i) + " ";
     }
    text += "\n";
      }

    c.close();
    return text.isEmpty() ? "No results" : text.trim();

     }


    public String search(String keyword) {
        return run(
                "SELECT equipment_id, Firstname, Surname, Type, " +
                        "status, date_borrowed, due_date " +
                        "FROM loans " +
                        "WHERE equipment_id LIKE ? " +
                        "OR Firstname LIKE ? " +
                        "OR Surname LIKE ? " +
                        "OR Type LIKE ?",
                "%" + keyword + "%",
                "%" + keyword + "%",
                "%" + keyword + "%",
                "%" + keyword + "%"
        );
    }
}
