package com.example.forbes.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.forbes.R;
import com.example.forbes.model.Billionaire;

import java.util.List;

public class BillionaireAdapter extends BaseAdapter {
    private Context context;
    private List<Billionaire> billionaireList;

    public BillionaireAdapter(Context context, List<Billionaire> billionaireList) {
        this.context = context;
        this.billionaireList = billionaireList;
    }

    @Override
    public int getCount() {
        return billionaireList.size();
    }

    @Override
    public Object getItem(int i) {
        return billionaireList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }

        ImageView flagImage = convertView.findViewById(R.id.flagImage);
        TextView nameText = convertView.findViewById(R.id.nameText);
        TextView wealthText = convertView.findViewById(R.id.wealthText);

        Billionaire b = billionaireList.get(i);

        flagImage.setImageResource(b.getFlagResId());
        nameText.setText(b.getName());
        wealthText.setText(b.getWealth());

        return convertView;
    }
}
