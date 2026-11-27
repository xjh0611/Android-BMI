package com.example.myapplication;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ExampleFragment extends Fragment {
    private int clicks;
    public ExampleFragment() { }

    @Override public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        clicks = savedInstanceState == null ? 0 : savedInstanceState.getInt("clicks", 0);
    }
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
            @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_example, container, false);
    }
    @Override public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView message = view.findViewById(R.id.componentFragmentText);
        TextView count = view.findViewById(R.id.componentFragmentCount);
        Bundle args = getArguments();
        message.setText(args == null ? getString(R.string.component_fragment_argument)
                : args.getString("message", getString(R.string.component_fragment_argument)));
        count.setText(getString(R.string.component_fragment_clicks, clicks));
        view.findViewById(R.id.componentFragmentButton).setOnClickListener(v -> {
            clicks++;
            count.setText(getString(R.string.component_fragment_clicks, clicks));
        });
        // Views are local to this view lifecycle; no Activity/View is stored statically.
    }
    @Override public void onSaveInstanceState(@NonNull Bundle outState) {
        outState.putInt("clicks", clicks);
        super.onSaveInstanceState(outState);
    }
}
