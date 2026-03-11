package com.student;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class MainActivity extends AppCompatActivity {
    EditText edtId, edtName, edtPhone, edtBirth, edtClass;
    Button btnSave;
    ListView lv;
    ArrayList<Student> list = new ArrayList<>();
    StudentAdapter adapter;
    ImageView imgAvatar;
    String currentImageUri = "";
    int index = -1;


    ActivityResultLauncher<String> mGetContent = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    currentImageUri = uri.toString();
                    imgAvatar.setImageURI(uri);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        imgAvatar = findViewById(R.id.imgAvatarInput);
        edtId = findViewById(R.id.edtId);
        edtName = findViewById(R.id.edtName);
        edtPhone = findViewById(R.id.edtPhone);
        edtBirth = findViewById(R.id.edtBirthday);
        edtClass = findViewById(R.id.edtClass);
        btnSave = findViewById(R.id.btnAdd);
        lv = findViewById(R.id.lvStudents);

        adapter = new StudentAdapter(this, list);
        lv.setAdapter(adapter);



        imgAvatar.setOnClickListener(v -> mGetContent.launch("image/*"));

        edtBirth.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();
            new DatePickerDialog(this, (view, y, m, d) -> {
                edtBirth.setText(d + "/" + (m + 1) + "/" + y);
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSave.setOnClickListener(v -> {
            String id = edtId.getText().toString().trim();
            String name = edtName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String birth = edtBirth.getText().toString().trim();
            String classId = edtClass.getText().toString().trim();

            if (id.isEmpty() || name.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập Mã SV và Tên", Toast.LENGTH_SHORT).show();
                return;
            }

            if (index == -1) {

                list.add(new Student(id, name, phone, birth, classId, currentImageUri));
                Toast.makeText(this, "Đã thêm thành công", Toast.LENGTH_SHORT).show();
            } else {

                Student s = list.get(index);
                s.setId(id);
                s.setName(name);
                s.setPhone(phone);
                s.setBirthday(birth);
                s.setClassId(classId);
                s.setImageUri(currentImageUri);

                index = -1;
                btnSave.setText("Thêm học sinh");
                edtId.setEnabled(true);
                Toast.makeText(this, "Đã cập nhật thành công", Toast.LENGTH_SHORT).show();
            }
            adapter.notifyDataSetChanged();
            clearInput();
        });
    }

    public void loadStudentToInput(int i) {
        index = i;
        Student s = list.get(i);
        edtId.setText(s.getId());
        edtName.setText(s.getName());
        edtPhone.setText(s.getPhone());
        edtBirth.setText(s.getBirthday());
        edtClass.setText(s.getClassId());

        if(s.getImageUri() != null && !s.getImageUri().isEmpty()){
            imgAvatar.setImageURI(android.net.Uri.parse(s.getImageUri()));
            currentImageUri = s.getImageUri();
        } else {
            imgAvatar.setImageResource(R.mipmap.ic_launcher_round);
            currentImageUri = "";
        }

        edtId.setEnabled(false);
        btnSave.setText("Cập nhật");
    }

    private void clearInput() {
        edtId.setText("");
        edtName.setText("");
        edtPhone.setText("");
        edtBirth.setText("");
        edtClass.setText("");
        imgAvatar.setImageResource(R.mipmap.ic_launcher_round);
        currentImageUri = "";
    }
}