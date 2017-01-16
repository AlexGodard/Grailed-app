package me.godard.grailed_app.ui;

import android.annotation.TargetApi;
import android.app.TabActivity;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.design.widget.TabLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.widget.LinearLayoutCompat;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;


import me.godard.grailed_app.models.RequestUrlBuilder;
import me.godard.grailed_app.ui.MultiSpinner.KeyPairBoolData;
import me.godard.grailed_app.ui.MultiSpinner.MultiSpinner;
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
        final View view = inflater.inflate(R.layout.fragment_filters, container, false);
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.linearlayout);
        Button btnClearDesigner = (Button) view.findViewById(R.id.clearDesigner);
        Button btnClearCategory = (Button) view.findViewById(R.id.clearCategory);
        Button btnClearLocation = (Button) view.findViewById(R.id.clearLocation);
        Button btnClearSizeAccessories = (Button) view.findViewById(R.id.clearSizeAccessories);
        Button btnClearSizeBottoms = (Button) view.findViewById(R.id.clearSizeBottoms);
        Button btnClearSizeFootwear = (Button) view.findViewById(R.id.clearSizeFootwear);
        Button btnClearSizeSuiting = (Button) view.findViewById(R.id.clearSizeSuiting);
        Button btnClearSizeTops = (Button) view.findViewById(R.id.clearSizeTops);
        Button btnApplyFilters = (Button) view.findViewById(R.id.applyFilters);

        btnClearDesigner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.searchMultiSpinnerDesigners));
            }
        });
        btnClearCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerCategories));
                makeAllCategoriesVisible(linearLayout);
            }
        });
        btnClearLocation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerLocations));
            }
        });
        btnClearSizeAccessories.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerSizeAccessories));
            }
        });
        btnClearSizeBottoms.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerSizeBottoms));
            }
        });
        btnClearSizeFootwear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerSizeFootwear));
            }
        });
        btnClearSizeSuiting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerSizeSuiting));
            }
        });
        btnClearSizeTops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                clear( view.findViewById(R.id.multiSpinnerSizeTops));
            }
        });
        btnApplyFilters.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final MultiSpinnerSearch m = ((MultiSpinnerSearch) view.findViewById(R.id.searchMultiSpinnerDesigners));
                ArrayList<Object> spinnersArray = new ArrayList<Object>();
                spinnersArray.add((view.findViewById(R.id.searchMultiSpinnerDesigners)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerCategories)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerLocations)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerSizeTops)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerSizeBottoms)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerSizeFootwear)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerSizeAccessories)));
                spinnersArray.add((view.findViewById(R.id.multiSpinnerSizeSuiting)));
                RequestUrlBuilder requestUrlBuilder = new RequestUrlBuilder();
                String requestUrl = requestUrlBuilder.generateUrl(spinnersArray);
                MainActivity.browseRequestURL = requestUrl;


                BrowseFragment frg = new BrowseFragment();

                FragmentTransaction tr = getActivity().getSupportFragmentManager().beginTransaction();
                tr.replace(R.id.fragment_browse, frg);
                tr.commit();

                TabLayout tabhost = (TabLayout) getActivity().findViewById(R.id.tab_layout);
                tabhost.getTabAt(0).select();
            }
        });


        setupDesignersCombobox(view);
        setupCategoriesCombobox(view);
        addSpinner(0, linearLayout);
        addSpinner(1, linearLayout);
        addSpinner(2, linearLayout);
        addSpinner(3, linearLayout);
        addSpinner(4, linearLayout);
        addSpinner(5, linearLayout);
        addSpinner(6, linearLayout);
        setupLocationsCombobox(view);
        return view;

    }

    private void setupCategoriesCombobox(View view) {
        final LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.linearlayout);
        final List<String> list = Arrays.asList(getResources().getStringArray(R.array.categories_array));


        MultiSpinner spinner = (MultiSpinner) view.findViewById(R.id.multiSpinnerCategories);
        spinner.setTag("Spinner");

        spinner.setItems(list, "All", "Select Categories", -1, new MultiSpinner.MultiSpinnerListener() {

            @Override
            public void onItemsSelected(boolean[] selected) {
                // If nothing is checked
                if (areAllFalse(selected))
                    makeAllCategoriesVisible(linearLayout);
                else
                    for(int i=0; i<selected.length; i++) {
                        if(selected[i]) {
                            addSpinner(i, linearLayout);

                            Log.i("TAG", i + " : " + list.get(i));
                        } else {
                            removeSpinner(i, linearLayout);
                        }
                    }
            }
        });
    }

    private void setupLocationsCombobox(View view) {
        final List<String> list = Arrays.asList(getResources().getStringArray(R.array.locations_array));

        MultiSpinner spinner = (MultiSpinner) view.findViewById(R.id.multiSpinnerLocations);
        spinner.setTag("Spinner");

        spinner.setItems(list, "All", "Select Locations", -1, new MultiSpinner.MultiSpinnerListener() {

            @Override
            public void onItemsSelected(boolean[] selected) {

                // your operation with code...
                for(int i=0; i<selected.length; i++) {
                    if(selected[i]) {
                        Log.i("TAG", i + " : " + list.get(i));
                    }
                }
            }
        });
    }

    private void removeSpinner(int i, LinearLayout linearLayout) {
        String type = "";

        switch(i){
            case 0:
            case 2: type = "sizeTops";
                break;
            case 1:
            case 3:type = "sizeBottoms";
                break;
            case 4: type = "sizeFootwear";
                break;
            case 5: type = "sizeAccessories";
                break;
            case 6: type = "sizeSuiting";
                break;
        }
        int id = getResources().getIdentifier(type, "id", getContext().getPackageName());
        if ((i == 2 && linearLayout.findViewById(R.id.sizeTops).getVisibility() == View.VISIBLE) ||
             (i == 3 && linearLayout.findViewById(R.id.sizeBottoms).getVisibility() == View.VISIBLE))
            return;
        else
            linearLayout.findViewById(id).setVisibility(View.GONE);
        //linearLayout.removeView(linearLayout.findViewById(id));
    }

    private void setupDesignersCombobox(View view){
        final List<String> list = Arrays.asList(getResources().getStringArray(R.array.sports_array));

        final MultiSpinnerSearch searchSpinner = (MultiSpinnerSearch) view.findViewById(R.id.searchMultiSpinnerDesigners);
        searchSpinner.setTag("SpinnerSearch");

        final List<KeyPairBoolData> listArray = new ArrayList<KeyPairBoolData>();

        for(int i=0; i<list.size(); i++) {
            KeyPairBoolData h = new KeyPairBoolData();
            h.setId(Integer.parseInt(list.get(i).substring(0, list.get(i).indexOf('@'))));
            h.setName(list.get(i).substring(list.get(i).indexOf('@') + 1));
            h.setSelected(false);
            listArray.add(h);
        }

        /***
         * -1 is no by default selection
         * 0 to length will select corresponding values
         */
        searchSpinner.setItems(listArray, "All", "Select Designers", -1, new MultiSpinnerSearch.MultiSpinnerSearchListener() {

            @Override
            public void onItemsSelected(List<KeyPairBoolData> items) {

                for(int i=0; i<items.size(); i++) {
                    if(items.get(i).isSelected()) {
                        Log.i("TAG", i + " : " + items.get(i).getName() + " : " + items.get(i).isSelected());
                    }
                }
            }


        });
    }

    @TargetApi(Build.VERSION_CODES.JELLY_BEAN_MR1)
    private void addSpinner(int i, LinearLayout linearLayout) {
        List<String> list = new ArrayList<>();

        String type = "";
        MultiSpinner spinner = null;

        switch(i){
            case 0:
            case 2: list = Arrays.asList(getResources().getStringArray(R.array.sizes_tops_array));
                type = "sizeTops";
                spinner = (MultiSpinner) linearLayout.findViewById(R.id.multiSpinnerSizeTops);
                break;
            case 1:
            case 3: list = Arrays.asList(getResources().getStringArray(R.array.sizes_bottoms_array));
                type = "sizeBottoms";
                spinner = (MultiSpinner) linearLayout.findViewById(R.id.multiSpinnerSizeBottoms);
                break;
            case 4: list = Arrays.asList(getResources().getStringArray(R.array.sizes_footwear_array));
                type = "sizeFootwear";
                spinner = (MultiSpinner) linearLayout.findViewById(R.id.multiSpinnerSizeFootwear);
                break;
            case 5: list = Arrays.asList(getResources().getStringArray(R.array.sizes_accessories_array));
                type = "sizeAccessories";
                spinner = (MultiSpinner) linearLayout.findViewById(R.id.multiSpinnerSizeAccessories);
                break;
            case 6: list = Arrays.asList(getResources().getStringArray(R.array.sizes_suiting_array));
                type = "sizeSuiting";
                spinner = (MultiSpinner) linearLayout.findViewById(R.id.multiSpinnerSizeSuiting);
                break;
        }
        int resID = getResources().getIdentifier(type, "id", getContext().getPackageName());
        RelativeLayout row = (RelativeLayout) linearLayout.findViewById(resID);

        // Layout
        final List<String> mylist = list;
        MultiSpinner mySpinner = spinner;

        if (spinner != null) {
            spinner.setItems(mylist, "All", "Select Sizes", -1, new MultiSpinner.MultiSpinnerListener() {

                @Override
                public void onItemsSelected(boolean[] selected) {

                    // your operation with code...
                    for(int i=0; i<selected.length; i++) {
                        if(selected[i]) {
                            Log.i("TAG", i + " : " + mylist.get(i));
                        }
                    }
                }
            });
        }
        if (row.getVisibility() == View.VISIBLE)
            return;
        else
            row.setVisibility(View.VISIBLE);
    }

    private void clear(Object spinner) {
        if (spinner instanceof MultiSpinner)
            ((MultiSpinner) spinner).unselectAll();
        else {
            ((MultiSpinnerSearch) spinner).unselectAll();
        }


    }

    private void makeAllCategoriesVisible(LinearLayout ll){
        ll.findViewById(R.id.sizeTops).setVisibility(View.VISIBLE);
        ll.findViewById(R.id.sizeBottoms).setVisibility(View.VISIBLE);
        ll.findViewById(R.id.sizeFootwear).setVisibility(View.VISIBLE);
        ll.findViewById(R.id.sizeAccessories).setVisibility(View.VISIBLE);
        ll.findViewById(R.id.sizeSuiting).setVisibility(View.VISIBLE);
    }

    public static boolean areAllFalse(boolean[] array)
    {
        for(boolean b : array) if(b) return false;
        return true;
    }
}
