package com.example.milistview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import java.util.ArrayList;


public abstract class Conectar extends BaseAdapter {
    private final ArrayList<?> entradas;
    private final int R_layout_IdView;
    private final Context context;

    public Conectar(Context context, int R_layout_IdView, ArrayList<?> entradas) {
        this.context = context;
        this.entradas = entradas;
        this.R_layout_IdView = R_layout_IdView;
    }

    @Override public int getCount() { return entradas.size(); }
    @Override public Object getItem(int position) { return entradas.get(position); }
    @Override public long getItemId(int position) { return position; }

    public abstract void onEntrada(Object entrada, View view);

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = (convertView == null)
                ? LayoutInflater.from(context).inflate(R_layout_IdView, parent, false)
                : convertView;
        onEntrada(getItem(position), v);
        return v;
    }
}