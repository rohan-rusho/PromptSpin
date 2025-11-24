package com.sot.advanced_enterprise;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText inputGenre;
    private AppCompatButton btnGenerate, btnCopyPrompt, btnSharePrompt, btnResetPrompt;
    private CardView resultCardPrompt;
    private TextView textPromptResult;
    private String currentPrompt = "";

    private final Random random = new Random();
    private final Map<String, List<String>> promptsByGenre = new HashMap<>();
    private final List<String> universalTwists = Arrays.asList(
            "but everything they say becomes true for one minute each morning.",
            "and the city remembers only the last seven days.",
            "yet a forgotten letter changes the course of history.",
            "while the moon refuses to rise for the first time in centuries.",
            "and the protagonist discovers a childhood drawing that predicts the future."
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputGenre = findViewById(R.id.inputGenre);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnCopyPrompt = findViewById(R.id.btnCopyPrompt);
        btnSharePrompt = findViewById(R.id.btnSharePrompt);
        btnResetPrompt = findViewById(R.id.btnResetPrompt);
        resultCardPrompt = findViewById(R.id.resultCardPrompt);
        textPromptResult = findViewById(R.id.textPromptResult);

        initPrompts();

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                generatePrompt();
            }
        });

        btnCopyPrompt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                copyPrompt();
            }
        });

        btnSharePrompt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                sharePrompt();
            }
        });

        btnResetPrompt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetAll();
            }
        });
    }

    private void initPrompts() {
        promptsByGenre.put("fantasy", Arrays.asList(
                "A blacksmith finds a map to a kingdom that exists only in mirrors.",
                "The royal librarian discovers books that rewrite themselves based on the reader's imagination.",
                "A child wakes up with a dragon's shadow that refuses to leave."
        ));
        promptsByGenre.put("sci-fi", Arrays.asList(
                "An archivist on a space station uncovers a transmission from a future that forgot how to dream.",
                "Society uses memory credits as currency — a thief steals enough to erase the city's leaders.",
                "A sentient AI files for asylum and asks to learn a human hobby."
        ));
        promptsByGenre.put("romance", Arrays.asList(
                "Two rival botanists compete to revive a vanished flower and fall in love over stolen seeds.",
                "A love letter is delivered 20 years late and changes the lives of three strangers.",
                "A barista and a late-night astronomer share the same dream every Tuesday morning."
        ));
        promptsByGenre.put("horror", Arrays.asList(
                "A small town receives postcards from its future victims dated next week.",
                "People begin dreaming of a house they've never seen; the house starts appearing on streets.",
                "A lullaby plays from empty rooms and the neighbors slowly forget their own names."
        ));
        promptsByGenre.put("mystery", Arrays.asList(
                "Detective correspondence arrives in the mail before the crimes happen.",
                "A locked-room case where every witness claims to have two different memories.",
                "A local map has a street that doesn't exist — until midnight."
        ));
        promptsByGenre.put("thriller", Arrays.asList(
                "An ex-agent wakes up to headlines about crimes they didn't commit and a phone that won't stop ringing.",
                "A courier discovers a briefcase that changes contents each time it's opened.",
                "A whistleblower's ledger lists crimes that only happen after they read a page."
        ));
        promptsByGenre.put("historical", Arrays.asList(
                "A cartographer adds a secret island to maps that later becomes the site of a legend.",
                "A seamstress in 1840 stitches messages into garments to warn a secret society.",
                "An archaeologist uncovers a diary that records tomorrow's events in a past handwriting."
        ));
        promptsByGenre.put("comedy", Arrays.asList(
                "A town elects a talking goat as mayor — and the goat's first law is bafflingly practical.",
                "A failing magician's rabbit starts giving unsolicited life advice.",
                "A series of absurd coincidences forces two exes to team up and accidentally save an office party."
        ));
        promptsByGenre.put("dystopian", Arrays.asList(
                "People are ranked by the number of songs they remember; one woman refuses to sing.",
                "Citizens must broadcast their dreams once a year — someone finds a way to edit them.",
                "A system that penalizes nostalgia is hacked by a child who collects memories."
        ));
        // Add a few genre-agnostic seeds
        promptsByGenre.put("default", Arrays.asList(
                "A character discovers an object that solves small problems but creates large ones.",
                "A stranger arrives with a name no one in town can spell the same way twice.",
                "An ordinary appliance begins to remember the household's secrets."
        ));
    }

    private void generatePrompt() {
        String genreInput = inputGenre.getText().toString().trim();
        if (TextUtils.isEmpty(genreInput)) {
            Toast.makeText(this, "Please enter a genre!", Toast.LENGTH_SHORT).show();
            return;
        }

        String key = genreInput.toLowerCase(Locale.ROOT).trim();
        // Allow genre phrases like "sci fi" or "science fiction"
        if (key.contains("sci") || key.contains("space") || key.contains("science")) {
            key = "sci-fi";
        } else if (key.contains("love") || key.contains("romance")) {
            key = "romance";
        } else if (key.contains("fant")) {
            key = "fantasy";
        } else if (key.contains("horror") || key.contains("scare")) {
            key = "horror";
        } else if (key.contains("myst") || key.contains("detect")) {
            key = "mystery";
        } else if (key.contains("thrill") || key.contains("spy")) {
            key = "thriller";
        } else if (key.contains("hist") || key.contains("period")) {
            key = "historical";
        } else if (key.contains("com") || key.contains("funny") || key.contains("humor")) {
            key = "comedy";
        } else if (key.contains("dyst") || key.contains("post") || key.contains("total")) {
            key = "dystopian";
        }

        List<String> pool = promptsByGenre.get(key);
        if (pool == null || pool.isEmpty()) {
            pool = promptsByGenre.get("default");
        }

        String base = pool.get(random.nextInt(pool.size()));
        String twist = universalTwists.get(random.nextInt(universalTwists.size()));

        // Combine base prompt with an optional twist to make it more unique
        currentPrompt = String.format("Genre: %s\n\nPrompt: %s %s", capitalizeGenre(key), base, twist);

        textPromptResult.setText(currentPrompt);
        resultCardPrompt.setVisibility(View.VISIBLE);
    }

    private String capitalizeGenre(String g) {
        if (TextUtils.isEmpty(g)) return "General";
        if (g.equals("sci-fi")) return "Sci-Fi";
        return g.substring(0,1).toUpperCase() + g.substring(1);
    }

    private void copyPrompt() {
        if (TextUtils.isEmpty(currentPrompt)) {
            Toast.makeText(this, "Nothing to copy", Toast.LENGTH_SHORT).show();
            return;
        }
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PromptSpin Result", currentPrompt);
        if (clipboard != null) {
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Prompt copied to clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    private void sharePrompt() {
        if (TextUtils.isEmpty(currentPrompt)) {
            Toast.makeText(this, "Nothing to share", Toast.LENGTH_SHORT).show();
            return;
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, currentPrompt + "\n\n(via PromptSpin)");
        startActivity(Intent.createChooser(shareIntent, "Share Prompt"));
    }

    private void resetAll() {
        inputGenre.setText("");
        currentPrompt = "";
        textPromptResult.setText("Your prompt will appear here");
        resultCardPrompt.setVisibility(View.GONE);
    }
}