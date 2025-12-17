package com.example.mynotes;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class NoteAdapter extends BaseAdapter {
    private Context context;
    private List<Note> notes;

    public NoteAdapter(Context context, List<Note> notes) {
        this.context = context;
        this.notes = notes;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_note, parent, false);
        }

        Note note = notes.get(position);

        TextView textViewNom = convertView.findViewById(R.id.textViewNom);
        TextView textViewDate = convertView.findViewById(R.id.textViewDate);
        TextView textViewPriorite = convertView.findViewById(R.id.textViewPriorite);
        View viewPriorityColor = convertView.findViewById(R.id.viewPriorityColor);

        textViewNom.setText(note.getNom());
        textViewDate.setText(note.getDate());
        textViewPriorite.setText(note.getPriorite());

        // Définir la couleur selon la priorité
        switch (note.getPriorite().toLowerCase()) {
            case "haute":
                viewPriorityColor.setBackgroundColor(Color.RED);
                break;
            case "moyenne":
                viewPriorityColor.setBackgroundColor(Color.parseColor("#FFA500")); // Orange
                break;
            case "basse":
                viewPriorityColor.setBackgroundColor(Color.GREEN);
                break;
            default:
                viewPriorityColor.setBackgroundColor(Color.GRAY);
        }

        return convertView;
    }
}