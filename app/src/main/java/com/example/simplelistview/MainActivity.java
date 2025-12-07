package com.example.simplelistview;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.simplelistview.Model.Person;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    EditText edtId, edtName, edtEmail, edtBirthday;
    Spinner spinnerGender, spinnerTinhthanh;
    Button btnAdd, btnEdit, btnDelete;
    ListView lvPerson;

    ArrayList<Person> personList;
    item_person adapter;
    int selectedPosition = -1;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addViews();
        addEvents();
    }

    private void addViews() {
        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtEmail = findViewById(R.id.edtEmail);
        edtBirthday = findViewById(R.id.edtBirthday);

        spinnerTinhthanh = findViewById(R.id.spinnerTinhthanh);
        spinnerGender = findViewById(R.id.spinnerGender);

        btnAdd = findViewById(R.id.btnAdd);
        btnEdit = findViewById(R.id.btnEdit);
        btnDelete = findViewById(R.id.btnDelete);
        lvPerson = findViewById(R.id.lvPerson);

        // Spinner Gender
        ArrayAdapter<String> genderAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"Nam", "Nữ"});
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerGender.setAdapter(genderAdapter);

        // Spinner Tỉnh Thành
        ArrayAdapter<String> tinhAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1,
                new String[]{
                        "Hà Nội", "Hồ Chí Minh", "Đà Nẵng",
                        "Hải Phòng", "Cần Thơ", "Quảng Ninh",
                        "Huế", "Nha Trang", "Đồng Nai", "Bình Dương","Ninh Bình"
                });
        spinnerTinhthanh.setAdapter(tinhAdapter);

        personList = new ArrayList<>(getListPerson());
        adapter = new item_person(this, personList);
        lvPerson.setAdapter(adapter);
    }

    private void addEvents() {
        lvPerson.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            Person p = personList.get(position);

            edtId.setText(p.getId());
            edtName.setText(p.getName());
            edtEmail.setText(p.getEmail());
            edtBirthday.setText(p.getBirthday() != null ? sdf.format(p.getBirthday()) : "");

            // chọn tỉnh thành trong spinner
            setSpinnerTinhThanh(p.getTinhthanh());

            spinnerGender.setSelection("Nữ".equals(p.getGender()) ? 1 : 0);
        });

        btnAdd.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String tinhthanh = spinnerTinhthanh.getSelectedItem().toString();
            String birthdayStr = edtBirthday.getText().toString().trim();
            String gender = spinnerGender.getSelectedItem().toString();

            if (id.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "ID và Name không được để trống", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                Date birthday = birthdayStr.isEmpty() ? null : sdf.parse(birthdayStr);
                Person person = new Person(id, name, email, tinhthanh, birthday, gender);
                personList.add(person);
                adapter.notifyDataSetChanged();
                clearInputs();
            } catch (ParseException e) {
                Toast.makeText(this, "Ngày sinh không hợp lệ", Toast.LENGTH_SHORT).show();
            }
        });

        btnEdit.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                try {
                    Person p = personList.get(selectedPosition);

                    p.setId(edtId.getText().toString().trim());
                    p.setName(edtName.getText().toString().trim());
                    p.setEmail(edtEmail.getText().toString().trim());
                    p.setTinhthanh(spinnerTinhthanh.getSelectedItem().toString());
                    p.setGender(spinnerGender.getSelectedItem().toString());

                    String birthdayStr = edtBirthday.getText().toString().trim();
                    p.setBirthday(birthdayStr.isEmpty() ? null : sdf.parse(birthdayStr));

                    adapter.notifyDataSetChanged();
                    clearInputs();
                    selectedPosition = -1;

                } catch (ParseException e) {
                    Toast.makeText(this, "Ngày sinh không hợp lệ", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Chọn nhân viên để sửa", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            if (selectedPosition != -1) {
                personList.remove(selectedPosition);
                adapter.notifyDataSetChanged();
                clearInputs();
                selectedPosition = -1;
            } else {
                Toast.makeText(this, "Chọn nhân viên để xóa", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void clearInputs() {
        edtId.setText("");
        edtName.setText("");
        edtEmail.setText("");
        edtBirthday.setText("");
        spinnerGender.setSelection(0);
        spinnerTinhthanh.setSelection(0);
    }

    private void setSpinnerTinhThanh(String value) {
        for (int i = 0; i < spinnerTinhthanh.getCount(); i++) {
            if (spinnerTinhthanh.getItemAtPosition(i).toString().equals(value)) {
                spinnerTinhthanh.setSelection(i);
                return;
            }
        }
    }

    private ArrayList<Person> getListPerson() {
        ArrayList<Person> list = new ArrayList<>();
        try {
            list.add(new Person("01","Kiên","kien@gmail.com","Hà Nội",sdf.parse("02/0/2005"),"Nam"));
            list.add(new Person("02","Naruto","naruto@gmail.com","Đà Nẵng",sdf.parse("20/01/2001"),"Nam"));
            list.add(new Person("03","Sasuke","sasuke@gmail.com","HCM",sdf.parse("05/03/1999"),"Nam"));
        } catch (ParseException e){
            e.printStackTrace();
        }
        return list;
    }
}
