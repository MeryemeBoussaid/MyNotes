package com.example.mynotes;


import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView textViewNomDetail, textViewDescriptionDetail, textViewDateDetail, textViewPrioriteDetail;
    private ImageView imageViewPhoto;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        // Initialiser les vues
        textViewNomDetail = findViewById(R.id.textViewNomDetail);
        textViewDescriptionDetail = findViewById(R.id.textViewDescriptionDetail);
        textViewDateDetail = findViewById(R.id.textViewDateDetail);
        textViewPrioriteDetail = findViewById(R.id.textViewPrioriteDetail);
        imageViewPhoto = findViewById(R.id.imageViewPhoto);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer la note passée en extra
        Note note = (Note) getIntent().getSerializableExtra("note");

        if (note != null) {
            textViewNomDetail.setText(note.getNom());
            textViewDescriptionDetail.setText(note.getDescription());
            textViewDateDetail.setText(note.getDate());
            textViewPrioriteDetail.setText(note.getPriorite());

            // Afficher la photo si elle existe
            if (note.getPhotoPath() != null && !note.getPhotoPath().isEmpty()) {
                imageViewPhoto.setVisibility(View.VISIBLE);
                imageViewPhoto.setImageURI(Uri.parse(note.getPhotoPath()));
            }
        }

        // Bouton retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}