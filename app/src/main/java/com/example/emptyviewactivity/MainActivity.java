package com.example.emptyviewactivity;

import android.os.Bundle;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.emptyviewactivity.HappyFragment;
import com.example.emptyviewactivity.NeutralFragment;
import com.example.emptyviewactivity.SadFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private EditText nameEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameEditText = findViewById(R.id.name_edit_text);
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);

        // הגדרת מאזין ללחיצות בתפריט
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;
            int id = item.getItemId();
            int colorId = 0;

            // בדיקה איזה כפתור נלחץ
            if (id == R.id.nav_happy) {
                selectedFragment = new HappyFragment();
                colorId = R.color.happy_color;
            } else if (id == R.id.nav_neutral) {
                selectedFragment = new NeutralFragment();
                colorId = R.color.neutral_color;
            } else if (id == R.id.nav_sad) {
                selectedFragment = new SadFragment();
                colorId = R.color.sad_color;
            }

            if (colorId != 0) {
                bottomNav.setBackgroundColor(ContextCompat.getColor(this, colorId));
            }

            // החלפת הפרגמנט בפועל
            if (selectedFragment != null) {
                Bundle bundle = new Bundle();
                bundle.putString("name", nameEditText.getText().toString());
                selectedFragment.setArguments(bundle);

                getSupportFragmentManager().beginTransaction()
                        .setCustomAnimations(R.anim.fade_in, R.anim.fade_out)
                        .replace(R.id.fragment_container, selectedFragment)
                        .commit();
            }
            return true;
        });

        // הצגת פרגמנט ברירת מחדל בכניסה לאפליקציה
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new HappyFragment())
                    .commit();
            bottomNav.setBackgroundColor(ContextCompat.getColor(this, R.color.happy_color));
        }
    }
}
