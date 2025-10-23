package com.example.gridview;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class MenuAdapter extends BaseAdapter {
    private Context context;
    private final String[] menuNames;
    private final int[] menuIcons;

    public MenuAdapter(Context context, String[] menuNames, int[] menuIcons) {
        this.context = context;
        this.menuNames = menuNames;
        this.menuIcons = menuIcons;
    }

    @Override
    public int getCount() {
        return menuNames.length;
    }

    @Override
    public Object getItem(int position) {
        return menuNames[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View gridItem;
        if (convertView == null) {
            gridItem = LayoutInflater.from(context).inflate(R.layout.item_menu, parent, false);
        } else {
            gridItem = convertView;
        }

        TextView textLabel = gridItem.findViewById(R.id.textLabel);
        ImageView imageIcon = gridItem.findViewById(R.id.imageIcon);

        textLabel.setText(menuNames[position]);
        imageIcon.setImageResource(menuIcons[position]);

        return gridItem;
    }
}