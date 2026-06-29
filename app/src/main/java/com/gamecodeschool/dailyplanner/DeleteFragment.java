package com.gamecodeschool.dailyplanner;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.app.DatePickerDialog;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

import androidx.fragment.app.Fragment;

public class DeleteFragment extends Fragment {

    private void showDatePicker(EditText editText){

        Calendar calendar =
                Calendar.getInstance();

        DatePickerDialog dialog =
                new DatePickerDialog(
                        requireContext(),
                        (view,year,month,day)->{

                            editText.setText(
                                    String.format(
                                            Locale.getDefault(),
                                            "%02d/%02d/%04d",
                                            day,
                                            month+1,
                                            year));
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
                R.layout.content_delete,
                container, false);


        final EditText editTextTextPersonName4 = v.findViewById(R.id.editTextTextPersonName4);
        editTextTextPersonName4.setFocusable(false);

        editTextTextPersonName4.setOnClickListener(view ->
                                showDatePicker(
                                        editTextTextPersonName4));

        Button button2 = v.findViewById(R.id.button2);

        button2.setOnClickListener(view -> {

            String date =
                    editTextTextPersonName4
                            .getText()
                            .toString();

            if(date.isEmpty()){
                Toast.makeText(
                        getContext(),
                        "Select a date",
                        Toast.LENGTH_SHORT)
                        .show();
                return;
            }

            DataManager dm =
                    new DataManager(requireContext());

            dm.delete(date);

            Toast.makeText(
                    getContext(),
                    "Task deleted",
                    Toast.LENGTH_SHORT)
                    .show();
        });


        return v;
    }
}

