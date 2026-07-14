
package com.example.healthbridge;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.sql.Date;

public class patientdetailsact extends AppCompatActivity {
    EditText patientidet, fullnameet, ageet, genderet, dateofbirthet,
            phonenumberet, addresset, bloodgroupet, emergencycontactet, allergieset, currentmedicineset,
            chronicdiseaseset, previoustreatments;
    int mDay, mMonth, mYear;
    Button updatebtn, newbtn, deletebtn, showbtn;
    boolean isnew;
    boolean isdisplayed;
    Date selecteddateofbirth;
    patientobj curpatient;
    SQLiteDatabase db;
    private final String[] genderOptions = {"Male", "Female", "Others"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        patientidet = findViewById(R.id.patientidet);
        fullnameet = findViewById(R.id.fullnameet);
        ageet = findViewById(R.id.ageet);
        genderet = findViewById(R.id.genderet);
        dateofbirthet = findViewById(R.id.dateofbirthet);
        phonenumberet = findViewById(R.id.phonenumberet);
        addresset = findViewById(R.id.addresset);
        bloodgroupet = findViewById(R.id.bloodgroupet);
        emergencycontactet = findViewById(R.id.emergencycontactet);
        allergieset = findViewById(R.id.allergieset);
        currentmedicineset = findViewById(R.id.currentmedicineset);
        chronicdiseaseset = findViewById(R.id.chronicdisease);
        previoustreatments = findViewById(R.id.previoustreatments);

        updatebtn = findViewById(R.id.updatebtn);
        newbtn = findViewById(R.id.newbtn);
        deletebtn = findViewById(R.id.deletebtn);
        showbtn = findViewById(R.id.showbtn);


        db = openOrCreateDatabase("localpatientdb", Context.MODE_PRIVATE, null);
        setlistners();
        disableallwidges();
        createsqlittable();

    }


    private void setlistners() {
        dateofbirthet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mDay = Integer.parseInt((String) DateFormat.format("dd", curpatient.getDateofbirth()));
                mMonth = Integer.parseInt((String) DateFormat.format("MM", curpatient.getDateofbirth())) - 1;
                mYear = Integer.parseInt((String) DateFormat.format("yyyy", curpatient.getDateofbirth()));


                DatePickerDialog datePickerDialog = new DatePickerDialog(patientdetailsact.this,
                        (view, year, monthOfYear, dayOfMonth) -> {
                            mYear = year;
                            mMonth = monthOfYear + 1;
                            mDay = dayOfMonth;
                            selecteddateofbirth = Date.valueOf(year + "-" + (monthOfYear + 1) + "-" + mDay);//converting string into sql date
                            curpatient.setDateofbirth(selecteddateofbirth);
                            dateofbirthet.setText(DateFormat.format("dd-MM-yyyy", curpatient.getDateofbirth()));


                        }, mYear, mMonth, mDay);
                datePickerDialog.show();
            }
        });
        deletebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db.delete("PatientDetails", "patientid=" + patientidet.getText().toString().trim(), null);
                Toast.makeText(patientdetailsact.this, "Data Deleted", Toast.LENGTH_SHORT).show();
                clearwidgets();
                disableallwidges();
            }
        });

        showbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                getdatafromtable(Integer.parseInt(patientidet.getText().toString().trim()));
                if (isdisplayed) {
                    isnew = false;
                    Toast.makeText(patientdetailsact.this, "Data Found", Toast.LENGTH_SHORT).show();
                    enablewidgets();

                } else {
                    clearwidgets();
                    Toast.makeText(patientdetailsact.this, "Data Not Found", Toast.LENGTH_SHORT).show();
                }

            }
        });
        updatebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (fullnameet.getText().toString().length() <= 3) {

                    Toast.makeText(patientdetailsact.this, "length of the name is too short", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (ageet.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter age", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (genderet.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter gender", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (dateofbirthet.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter date of birth", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (phonenumberet.getText().toString().length() != 10) {
                    Toast.makeText(patientdetailsact.this, "enter phone number", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (addresset.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter address", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (bloodgroupet.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter blood group", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (emergencycontactet.getText().toString().length() != 10) {
                    Toast.makeText(patientdetailsact.this, "enter emergency contact", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (allergieset.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter allergies", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (currentmedicineset.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter current medicines", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (chronicdiseaseset.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter chronic diseases", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (previoustreatments.getText().toString().length() <= 0) {
                    Toast.makeText(patientdetailsact.this, "enter previous treatments", Toast.LENGTH_SHORT).show();
                    return;
                }




                assignvaluesfromwidgetstoobject();
                if (isnew) {
                    insertdata();
                } else {
                    updatedata();
                }
                Toast.makeText(patientdetailsact.this, "Data Inserted", Toast.LENGTH_SHORT).show();
                clearwidgets();
                disableallwidges();
            }
        });

        newbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isnew = true;
                long millis = System.currentTimeMillis();
                clearwidgets();
                enablewidgets();
                selecteddateofbirth = new java.sql.Date(millis);
                curpatient = new patientobj();
                curpatient.setDateofbirth(selecteddateofbirth);

               Cursor c = db.rawQuery("Select  IFNull(max(patientid) ,0 )+1 as patientid From patientdetails", null);
                while (c.moveToNext())
                {
                    patientidet.setText(String.valueOf(c.getInt(c.getColumnIndexOrThrow("patientid"))));
                }
                deletebtn.setEnabled(false);
                patientidet.setEnabled(true);
            }
        });

        genderet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showGenderDialog();
            }
        });


    }

    private void showGenderDialog() {
        // Find currently selected index (if any) to pre-highlight it
        int checkedItem = -1;
        String current = genderet.getText().toString().trim();
        for (int i = 0; i < genderOptions.length; i++) {
            if (genderOptions[i].equals(current)) {
                checkedItem = i;
                break;
            }
        }

        new AlertDialog.Builder(patientdetailsact.this)
                .setTitle("Select Gender")
                .setSingleChoiceItems(genderOptions, checkedItem,
                        (dialog, which) -> {
                            genderet.setText(genderOptions[which]);
                            dialog.dismiss();
                        })
                .setNegativeButton("Cancel", null)
                .show();
    }

    public void disableallwidges() {
        dateofbirthet.setEnabled(false);
        fullnameet.setEnabled(false);
        ageet.setEnabled(false);
        genderet.setEnabled(false);
        phonenumberet.setEnabled(false);
        addresset.setEnabled(false);
        bloodgroupet.setEnabled(false);
        emergencycontactet.setEnabled(false);
        allergieset.setEnabled(false);
        currentmedicineset.setEnabled(false);
        chronicdiseaseset.setEnabled(false);
        previoustreatments.setEnabled(false);
        updatebtn.setEnabled(false);
        deletebtn.setEnabled(false);
    }

    public void enablewidgets() {
        dateofbirthet.setEnabled(true);
        fullnameet.setEnabled(true);
        ageet.setEnabled(true);
        genderet.setEnabled(true);
        phonenumberet.setEnabled(true);
        addresset.setEnabled(true);
        bloodgroupet.setEnabled(true);
        emergencycontactet.setEnabled(true);
        allergieset.setEnabled(true);
        currentmedicineset.setEnabled(true);
        chronicdiseaseset.setEnabled(true);
        previoustreatments.setEnabled(true);
        updatebtn.setEnabled(true);
        deletebtn.setEnabled(true);

    }

    public void clearwidgets() {
        dateofbirthet.setText("");
        fullnameet.setText("");
        ageet.setText("");
        genderet.setText("");
        phonenumberet.setText("");
        addresset.setText("");
        bloodgroupet.setText("");
        emergencycontactet.setText("");
        allergieset.setText("");
        currentmedicineset.setText("");
        chronicdiseaseset.setText("");
        previoustreatments.setText("");
        patientidet.setText("");

    }


    public void createsqlittable() {
        db.execSQL("Create table IF NOT EXISTS PatientDetails(patientid int primary key,fullname String,age int," +
                "gender String,dateofbirth date,phonenumber int,address String,bloodgroup String," +
                "emergencycontact int,allergies String,currentmedicines String,chronicdiseases String," +
                "previoustreatments String )");
    }

    public void getdatafromtable(int patientid) {
        clearwidgets();
        isdisplayed = false;
        Cursor c = db.rawQuery("Select * from PatientDetails where patientid=" + patientid, null);
        while (c.moveToNext()) {
            isdisplayed = true;
            curpatient = new patientobj();
            curpatient.setPatientid(c.getInt(c.getColumnIndexOrThrow("patientid")));
            ;
            curpatient.setFullname(c.getString(c.getColumnIndexOrThrow("fullname")));
            curpatient.setAge(c.getInt(c.getColumnIndexOrThrow("age")));
            curpatient.setGender(c.getString(c.getColumnIndexOrThrow("gender")));
            curpatient.setDateofbirth(Date.valueOf(c.getString(c.getColumnIndexOrThrow("dateofbirth"))));
            curpatient.setPhonenumber(c.getString(c.getColumnIndexOrThrow("phonenumber")));
            curpatient.setAddress(c.getString(c.getColumnIndexOrThrow("address")));
            curpatient.setBloodgroup(c.getString(c.getColumnIndexOrThrow("bloodgroup")));
            curpatient.setEmergencycontact(c.getString(c.getColumnIndexOrThrow("emergencycontact")));
            curpatient.setAllergies(c.getString(c.getColumnIndexOrThrow("allergies")));
            curpatient.setCurrentmedicines(c.getString(c.getColumnIndexOrThrow("currentmedicines")));
            curpatient.setChronicdisease(c.getString(c.getColumnIndexOrThrow("chronicdiseases")));
            curpatient.setPrevioustreatments(c.getString(c.getColumnIndexOrThrow("previoustreatments")));
            displaydatafromobjecttoWidgets();
            isdisplayed = true;
        }

    }

    public void insertdata() {
        ContentValues values = new ContentValues();
        values.put("patientid", curpatient.getPatientid());
        values.put("fullname", curpatient.getFullname());
        values.put("age", curpatient.getAge());
        values.put("gender", curpatient.getGender());
        values.put("dateofbirth", String.valueOf(curpatient.getDateofbirth()));
        values.put("phonenumber", curpatient.getPhonenumber());
        values.put("address", curpatient.getAddress());
        values.put("bloodgroup", curpatient.getBloodgroup());
        values.put("emergencycontact", curpatient.getEmergencycontact());
        values.put("allergies", curpatient.getAllergies());
        values.put("currentmedicines", curpatient.getCurrentmedicines());
        values.put("chronicdiseases", curpatient.getChronicdisease());
        values.put("previoustreatments", curpatient.getPrevioustreatments());
        db.insertOrThrow("PatientDetails", null, values);
    }

    public void updatedata() {
        ContentValues values = new ContentValues();
        values.put("patientid", curpatient.getPatientid());
        values.put("fullname", curpatient.getFullname());
        values.put("age", curpatient.getAge());
        values.put("gender", curpatient.getGender());
        values.put("dateofbirth", String.valueOf(curpatient.getDateofbirth()));
        values.put("phonenumber", curpatient.getPhonenumber());
        values.put("address", curpatient.getAddress());
        values.put("bloodgroup", curpatient.getBloodgroup());
        values.put("emergencycontact", curpatient.getEmergencycontact());
        values.put("allergies", curpatient.getAllergies());
        values.put("currentmedicines", curpatient.getCurrentmedicines());
        values.put("chronicdiseases", curpatient.getChronicdisease());
        values.put("previoustreatments", curpatient.getPrevioustreatments());
        db.update("PatientDetails", values, "patientid=" + curpatient.getPatientid(), null);
    }

    public void assignvaluesfromwidgetstoobject() {
        curpatient.setPatientid(Integer.parseInt(patientidet.getText().toString()));
        curpatient.setFullname(fullnameet.getText().toString());
        curpatient.setAge(Integer.parseInt(ageet.getText().toString()));
        curpatient.setGender(genderet.getText().toString());

        curpatient.setPhonenumber(phonenumberet.getText().toString());
        curpatient.setAddress(addresset.getText().toString());
        curpatient.setBloodgroup(bloodgroupet.getText().toString());
        curpatient.setEmergencycontact(emergencycontactet.getText().toString());
        curpatient.setAllergies(allergieset.getText().toString());
        curpatient.setCurrentmedicines(currentmedicineset.getText().toString());
        curpatient.setChronicdisease(chronicdiseaseset.getText().toString());
        curpatient.setPrevioustreatments(previoustreatments.getText().toString());
    }

    public void displaydatafromobjecttoWidgets() {
        patientidet.setText(String.valueOf(curpatient.getPatientid()));
        fullnameet.setText(curpatient.getFullname());
        ageet.setText(String.valueOf(curpatient.getAge()));
        genderet.setText(curpatient.getGender());
        dateofbirthet.setText(String.valueOf(curpatient.getDateofbirth()));
        phonenumberet.setText(String.valueOf(curpatient.getPhonenumber()));
        addresset.setText(curpatient.getAddress());
        bloodgroupet.setText(curpatient.getBloodgroup());
        emergencycontactet.setText(String.valueOf(curpatient.getEmergencycontact()));
        allergieset.setText(curpatient.getAllergies());
        currentmedicineset.setText(curpatient.getCurrentmedicines());
        chronicdiseaseset.setText(curpatient.getChronicdisease());
        previoustreatments.setText(curpatient.getPrevioustreatments());

    }

}