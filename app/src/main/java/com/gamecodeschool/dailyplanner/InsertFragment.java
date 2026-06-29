package com.gamecodeschool.dailyplanner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.app.DatePickerDialog;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

import androidx.fragment.app.Fragment;

public class InsertFragment extends Fragment {

    private void showDatePicker(EditText editText) {

        Calendar calendar =
                Calendar.getInstance();

        DatePickerDialog dialog =
                new DatePickerDialog(
                        requireContext(),
                        (view, year, month, day) -> {

                            String date =
                                    String.format(
                                            Locale.getDefault(),
                                            "%02d/%02d/%04d",
                                            day,
                                            month + 1,
                                            year);

                            editText.setText(date);
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH));

        dialog.show();
    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View v = inflater.inflate(
                R.layout.content_insert,
                container, false);


        Button button = v.findViewById(R.id.button);

        final EditText editTextTextPersonName = v.findViewById(R.id.editTextTextPersonName);
        editTextTextPersonName
                .setFocusable(false);

        editTextTextPersonName
                .setOnClickListener(
                        v1 ->
                                showDatePicker(
                                        editTextTextPersonName));

        final EditText editTextTextPersonName2 = v.findViewById(R.id.editTextTextPersonName2);

        final EditText editTextTextPersonName3 = v.findViewById(R.id.editTextTextPersonName3);

        final EditText editTextTextPersonName5 = v.findViewById(R.id.editTextTextPersonName5);

        RadioButton radioButton = v.findViewById(R.id.radioButton);

        RadioButton radioButton2 = v.findViewById(R.id.radioButton2);


        button.setOnClickListener(v1 -> {

            String todo;

            if (radioButton.isChecked()) {
                todo =
                        radioButton
                                .getText()
                                .toString();
            } else {
                todo =
                        radioButton2
                                .getText()
                                .toString();
            }

            if (editTextTextPersonName
                    .getText()
                    .toString()
                    .isEmpty()) {

                Toast.makeText(
                        getContext(),
                        "Select a date",
                        Toast.LENGTH_SHORT)
                        .show();

                return;
            }

            DataManager dm =
                    new DataManager(
                            requireContext());

            dm.insert(
                    editTextTextPersonName
                            .getText()
                            .toString(),

                    editTextTextPersonName2
                            .getText()
                            .toString(),

                    editTextTextPersonName3
                            .getText()
                            .toString(),

                    todo,

                    editTextTextPersonName5
                            .getText()
                            .toString());

            Toast.makeText(
                    getContext(),
                    "Task saved",
                    Toast.LENGTH_SHORT)
                    .show();
        });

        return v;
    }
}