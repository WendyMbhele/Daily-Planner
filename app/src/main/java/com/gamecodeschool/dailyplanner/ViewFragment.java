package com.gamecodeschool.dailyplanner;

import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class ViewFragment extends Fragment {

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View v = inflater.inflate(
                R.layout.content_view,
                container, false);

        DataManager dm = new DataManager (getActivity());

        TextView textView3 = v.findViewById(R.id.textView3);

        Cursor c = dm.selectAll();

        String list= "";

        while (c.moveToNext()) {
            list+=(c.getString(1) + " - " + c.getString(2)
                    + " - " + c.getString(3) + " - " + c.getString(4)
                    + " - "+ c.getString(5) + "\n");
        }

            textView3.setText(list);

        return v;
    }
}
