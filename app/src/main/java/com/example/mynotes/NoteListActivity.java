package com.example.mynotes;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class NoteListActivity extends AppCompatActivity {
    private ListView listViewNotes;
    private FloatingActionButton btnAddNote;
    private ArrayList<Note> notesList;
    private NoteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note_list);

        listViewNotes = findViewById(R.id.listViewNotes);
        btnAddNote = findViewById(R.id.btnAddNote);

        // Initialiser la liste des notes
        notesList = new ArrayList<>();

        // Ajouter quelques notes d'exemple
        notesList.add(new Note("Réunion projet", "Discuter des livrables", "15/12/2024", "Haute"));
        notesList.add(new Note("Courses", "Acheter du pain et du lait", "16/12/2024", "Basse"));

        // Créer et attacher l'adaptateur
        adapter = new NoteAdapter(this, notesList);
        listViewNotes.setAdapter(adapter);

        // Gérer le clic sur une note
        listViewNotes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Note selectedNote = notesList.get(position);
                Intent intent = new Intent(NoteListActivity.this, DetailsNoteActivity.class);
                intent.putExtra("note", selectedNote);
                startActivity(intent);
            }
        });

        // Gérer le clic sur le bouton d'ajout
        btnAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NoteListActivity.this, AddNoteActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            Note newNote = (Note) data.getSerializableExtra("newNote");
            if (newNote != null) {
                notesList.add(newNote);
                adapter.notifyDataSetChanged();
            }
        }
    }
}