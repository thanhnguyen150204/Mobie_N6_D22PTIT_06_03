package com.student;

import android.view.*;
import android.widget.*;
import java.util.List;

public class StudentAdapter extends BaseAdapter {
    private MainActivity context;
    private List<Student> list;

    public StudentAdapter(MainActivity context, List<Student> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list.size(); }
    @Override
    public Object getItem(int i) { return list.get(i); }
    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) view = LayoutInflater.from(context).inflate(R.layout.item_student, null);

        Student s = list.get(i);
        ((TextView)view.findViewById(R.id.txtIdName)).setText(s.getId() + " - " + s.getName());
        ((TextView)view.findViewById(R.id.txtSubInfo)).setText(s.getPhone() + " | " + s.getBirthday());

        view.findViewById(R.id.btnDelete).setOnClickListener(v -> {
            list.remove(i);
            notifyDataSetChanged();
        });

        view.findViewById(R.id.btnEdit).setOnClickListener(v -> context.loadStudentToInput(i));


        ImageView img = view.findViewById(R.id.imgAvatar);
        if (s.getImageUri() != null && !s.getImageUri().isEmpty()) {
            img.setImageURI(android.net.Uri.parse(s.getImageUri()));
        } else {
            img.setImageResource(R.mipmap.ic_launcher_round);
        }
        return view;
    }
}