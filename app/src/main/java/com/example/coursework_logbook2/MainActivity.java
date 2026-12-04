package com.example.coursework_logbook2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private final List<Event> events = new ArrayList<>();
    private final List<String> eventDisplayItems = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private EditText etEventName;
    private EditText etEventDate;
    private EditText etEventLocation;
    private EditText etEventOrganiser;
    private Spinner spEventType;
    private Button btnAddEvent;
    private TextView tvError;
    private ListView lvEvents;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etEventName = findViewById(R.id.inputEventName);
        etEventDate = findViewById(R.id.inputEventDate);
        etEventLocation = findViewById(R.id.inputEventLocation);
        etEventOrganiser = findViewById(R.id.inputEventOrganiser);
        spEventType = findViewById(R.id.spinnerEventType);
        btnAddEvent = findViewById(R.id.btnAddEvent);
        tvError = findViewById(R.id.tvError);
        lvEvents = findViewById(R.id.lvEvents);

        // Populate the spinner (dropdown list) with event types
        Event.EventType[] types = Event.EventType.values();
        String[] labels = new String[types.length];
        for (int i = 0; i < types.length; i++) {
            labels[i] = types[i].getLabel();
        }

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                labels
        );
        spEventType.setAdapter(spinnerAdapter);
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                eventDisplayItems
        );
        lvEvents.setAdapter(adapter);
        btnAddEvent.setOnClickListener(v -> addEvent());
    }
    private void addEvent(){
        Event.EventType type = Event.EventType.values()[spEventType.getSelectedItemPosition()];
        try {
            Event newEvent = Event.validateAndCreate(
                    etEventName.getText().toString(),
                    etEventDate.getText().toString(),
                    etEventLocation.getText().toString(),
                    etEventOrganiser.getText().toString(),
                    type
            );

            events.add(0, newEvent);
            refreshList();

            etEventName.setText("");
            etEventDate.setText("");
            etEventLocation.setText("");
            etEventOrganiser.setText("");
            spEventType.setSelection(0);
            tvError.setText("");
        } catch (IllegalArgumentException e){
            tvError.setText(e.getMessage());
        }
    }
    private void refreshList(){
        eventDisplayItems.clear();
        for (Event event : events){
            eventDisplayItems.add(event.toDisplayString());
        }
        adapter.notifyDataSetChanged();
    }
}