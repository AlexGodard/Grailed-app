package me.godard.grailed_app.ui;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import me.godard.grailed_app.ui.MultiSpinner.KeyPairBoolData;
import me.godard.grailed_app.ui.MultiSpinner.MultiSpinnerSearch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import me.godard.grailed_app.R;

/**
 * Created by alexgodard on 1/10/16.
 */
public class FiltersFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_filters, container, false);

        /**
         * Getting array of String to Bind in Spinner
         */
        final List<String> list = Arrays.asList(getResources().getStringArray(R.array.sports_array));

        /**
         * Search MultiSelection Spinner (With Search/Filter Functionality)
         *
         *  Using MultiSpinnerSearch class
         */
        MultiSpinnerSearch searchSpinner = (MultiSpinnerSearch) view.findViewById(R.id.searchMultiSpinner);
        final List<KeyPairBoolData> listArray = new ArrayList<KeyPairBoolData>();

        for(int i=0; i<list.size(); i++) {
            KeyPairBoolData h = new KeyPairBoolData();
            h.setId(i+1);
            h.setName(list.get(i));
            h.setSelected(false);
            listArray.add(h);
        }

        /***
         * -1 is no by default selection
         * 0 to length will select corresponding values
         */
        searchSpinner.setItems(listArray, "Multi Selection With Filter", -1, new MultiSpinnerSearch.MultiSpinnerSearchListener() {

            @Override
            public void onItemsSelected(List<KeyPairBoolData> items) {

                for(int i=0; i<items.size(); i++) {
                    if(items.get(i).isSelected()) {
                        Log.i("TAG", i + " : " + items.get(i).getName() + " : " + items.get(i).isSelected());
                    }
                }
            }
        });

        return view;

    }
}
