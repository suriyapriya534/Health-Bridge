package com.example.healthbridge;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class dashboardact extends AppCompatActivity {
    Button partydetailbtn;
    Button syncbtn,downloadbtnid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboardact);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        partydetailbtn = findViewById(R.id.patientdetailsbtn);
        syncbtn = findViewById(R.id.syncdetailsbtn);
        downloadbtnid = findViewById(R.id.downloadbtnid);

        partydetailbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(dashboardact.this, patientdetailsact.class);
                startActivity(i);
            }
        });


        syncbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                syncPatientData();
            }
        });   downloadbtnid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                downloadPatientData();
            }
        });
    }


    private void syncPatientData() {

        new Thread(new
                           Runnable() {
            @Override
            public void run() {

                Connection conn = null;

                try {


                    SQLiteDatabase db = openOrCreateDatabase("localpatientdb", Context.MODE_PRIVATE, null);
                    conn = MySqlConnection.getConnection();

                    if (conn == null) {
                        runOnUiThread(() ->
                                Toast.makeText(dashboardact.this,
                                        "MySQL Connection Failed",
                                        Toast.LENGTH_SHORT).show());
                        return;
                    }

                    Cursor c = db.rawQuery("SELECT * FROM PatientDetails", null);

                    String sql =
                            "INSERT INTO PatientDetails " +
                                    "(patientid,fullname,age,gender,dateofbirth,phonenumber,address,bloodgroup," +
                                    "emergencycontact,allergies,currentmedicines,chronicdiseases,previoustreatments) " +
                                    "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?) " +
                                    "ON DUPLICATE KEY UPDATE " +
                                    "fullname=VALUES(fullname)," +
                                    "age=VALUES(age)," +
                                    "gender=VALUES(gender)," +
                                    "dateofbirth=VALUES(dateofbirth)," +
                                    "phonenumber=VALUES(phonenumber)," +
                                    "address=VALUES(address)," +
                                    "bloodgroup=VALUES(bloodgroup)," +
                                    "emergencycontact=VALUES(emergencycontact)," +
                                    "allergies=VALUES(allergies)," +
                                    "currentmedicines=VALUES(currentmedicines)," +
                                    "chronicdiseases=VALUES(chronicdiseases)," +
                                    "previoustreatments=VALUES(previoustreatments)";

                    PreparedStatement ps = conn.prepareStatement(sql);

                    while (c.moveToNext()) {

                        ps.setInt(1, c.getInt(c.getColumnIndexOrThrow("patientid")));
                        ps.setString(2, c.getString(c.getColumnIndexOrThrow("fullname")));
                        ps.setInt(3, c.getInt(c.getColumnIndexOrThrow("age")));
                        ps.setString(4, c.getString(c.getColumnIndexOrThrow("gender")));
                        ps.setString(5, c.getString(c.getColumnIndexOrThrow("dateofbirth")));
                        ps.setString(6, c.getString(c.getColumnIndexOrThrow("phonenumber")));
                        ps.setString(7, c.getString(c.getColumnIndexOrThrow("address")));
                        ps.setString(8, c.getString(c.getColumnIndexOrThrow("bloodgroup")));
                        ps.setString(9, c.getString(c.getColumnIndexOrThrow("emergencycontact")));
                        ps.setString(10, c.getString(c.getColumnIndexOrThrow("allergies")));
                        ps.setString(11, c.getString(c.getColumnIndexOrThrow("currentmedicines")));
                        ps.setString(12, c.getString(c.getColumnIndexOrThrow("chronicdiseases")));
                        ps.setString(13, c.getString(c.getColumnIndexOrThrow("previoustreatments")));

                        ps.executeUpdate();
                    }

                    c.close();
                    ps.close();
                    conn.close();

                    runOnUiThread(() ->
                            Toast.makeText(dashboardact.this,
                                    "Sync Completed",
                                    Toast.LENGTH_LONG).show());

                } catch (Exception e) {

                    e.printStackTrace();

                    runOnUiThread(() ->
                            Toast.makeText(dashboardact.this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG).show());
                }

            }
        }).start();
    }

    private void downloadPatientData() {

        new Thread(() -> {

            Connection conn = null;
            PreparedStatement ps = null;
            ResultSet rs = null;

            try {


                SQLiteDatabase db = openOrCreateDatabase("localpatientdb", Context.MODE_PRIVATE, null);
                db.delete("PatientDetails", "patientid>1", null);

                conn = MySqlConnection.getConnection();

                if (conn == null) {

                    runOnUiThread(() ->
                            Toast.makeText(dashboardact.this,
                                    "MySQL Connection Failed",
                                    Toast.LENGTH_SHORT).show());

                    return;
                }

                ps = conn.prepareStatement("SELECT * FROM PatientDetails");
                rs = ps.executeQuery();

                db.beginTransaction();

                while (rs.next()) {

                    ContentValues cv = new ContentValues();

                    cv.put("patientid", rs.getInt("patientid"));
                    cv.put("fullname", rs.getString("fullname"));
                    cv.put("age", rs.getInt("age"));
                    cv.put("gender", rs.getString("gender"));
                    cv.put("dateofbirth", rs.getString("dateofbirth"));
                    cv.put("phonenumber", rs.getString("phonenumber"));
                    cv.put("address", rs.getString("address"));
                    cv.put("bloodgroup", rs.getString("bloodgroup"));
                    cv.put("emergencycontact", rs.getString("emergencycontact"));
                    cv.put("allergies", rs.getString("allergies"));
                     cv.put("currentmedicines", rs.getString("currentmedicines"));
                    cv.put("chronicdiseases", rs.getString("chronicdiseases"));
                    cv.put("previoustreatments", rs.getString("previoustreatments"));

                    db.insertWithOnConflict(
                            "PatientDetails",
                            null,
                            cv,
                            SQLiteDatabase.CONFLICT_REPLACE);
                }

                db.setTransactionSuccessful();
                db.endTransaction();

                rs.close();
                ps.close();
                conn.close();

                runOnUiThread(() ->
                        Toast.makeText(dashboardact.this,
                                "Download Completed",
                                Toast.LENGTH_LONG).show());

            } catch (Exception e) {

                e.printStackTrace();

                runOnUiThread(() ->
                        Toast.makeText(dashboardact.this,
                                e.getMessage(),
                                Toast.LENGTH_LONG).show());
            }

        }).start();
    }

}