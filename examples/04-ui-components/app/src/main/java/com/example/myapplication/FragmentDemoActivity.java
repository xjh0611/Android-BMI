package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class FragmentDemoActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fragment_host);
        setTitle(R.string.component_fragment_title);
        if (savedInstanceState == null) {
            Bundle args = new Bundle();
            args.putString("message", getString(R.string.component_fragment_argument));
            getSupportFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .add(R.id.componentFragmentContainer, ExampleFragment.class, args)
                    .commit();
        }
        // FragmentManager restores the existing Fragment after rotation.
    }
}
