package com.example.simplelistview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.simplelistview.Model.Person;

import java.text.SimpleDateFormat;
import java.util.ArrayList;

public class item_person extends BaseAdapter {

    private Context context;
    private ArrayList<Person> personList;
    private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public item_person(Context context, ArrayList<Person> personList) {
        this.context = context;
        this.personList = personList;
    }

    @Override
    public int getCount() {
        return personList.size();
    }

    @Override
    public Object getItem(int position) {
        return personList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_person_layout, parent, false);
        }

        Person person = personList.get(position);

        ImageView imgAvatar = convertView.findViewById(R.id.imgAvatar);
        TextView tvId = convertView.findViewById(R.id.tvId);
        TextView tvName = convertView.findViewById(R.id.tvName);
        TextView tvEmail = convertView.findViewById(R.id.tvEmail);
        TextView tvInfo = convertView.findViewById(R.id.tvInfo);

        // Hiển thị avatar theo giới tính - THAY ĐỔI TÊN FILE ẢNH Ở ĐÂY
        if ("Nữ".equals(person.getGender())) {
            imgAvatar.setImageResource(R.drawable.female);  // Thay "female" bằng tên file ảnh nữ của bạn
        } else {
            imgAvatar.setImageResource(R.drawable.male);    // Thay "male" bằng tên file ảnh nam của bạn
        }

        tvId.setText("ID: " + person.getId());
        tvName.setText(person.getName());
        tvEmail.setText(person.getEmail());

        String birthday = person.getBirthday() != null ? sdf.format(person.getBirthday()) : "N/A";
        tvInfo.setText(person.getTinhthanh() + " | " + birthday + " | " + person.getGender());

        return convertView;
    }
}