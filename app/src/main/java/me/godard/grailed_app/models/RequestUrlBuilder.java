package me.godard.grailed_app.models;

import android.util.Log;
import android.widget.Spinner;

import java.util.ArrayList;

import me.godard.grailed_app.ui.MultiSpinner.MultiSpinner;
import me.godard.grailed_app.ui.MultiSpinner.MultiSpinnerSearch;

/**
 * Created by alexgodard on 1/12/16.
 */
public class RequestUrlBuilder {

    public RequestUrlBuilder(){

    }

    public String generateUrl(ArrayList<Object> spinnersArray){
        String url = "http://app.godard.me/listings/page/1?sorting=defa";
        ArrayList<String> listDesignerIds = ((MultiSpinnerSearch) spinnersArray.get(0)).getDesignersId();
        ArrayList<String> listCategories = ((MultiSpinner) spinnersArray.get(1)).getSelectedItems();
        ArrayList<String> listLocations = ((MultiSpinner) spinnersArray.get(2)).getSelectedItems();
        ArrayList<String> listSizeTops = ((MultiSpinner) spinnersArray.get(3)).getSelectedItems();
        ArrayList<String> listSizeBottoms = ((MultiSpinner) spinnersArray.get(4)).getSelectedItems();
        ArrayList<String> listSizeFootwear = ((MultiSpinner) spinnersArray.get(5)).getSelectedItems();
        ArrayList<String> listSizeAccessories = ((MultiSpinner) spinnersArray.get(6)).getSelectedItems();
        ArrayList<String> listSizeSuiting = ((MultiSpinner) spinnersArray.get(6)).getSelectedItems();

        // http://localhost:8080/listings/page/1?sorting=defa&designers=55&designers=377&categories=tops

        for (String id:
             listDesignerIds) {
            url += "&designers=" + id;
        }
        for (String category:
             listCategories) {
            switch (category) {
                case "Tops" :
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                         listSizeTops) {
                        url += "-" + size.toLowerCase();
                    }
                    break;
                case "Bottoms":
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                            listSizeBottoms) {
                        url += "-" + size;
                    }
                    break;
                case "Outerwear" :
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                            listSizeTops) {
                        url += "-" + size;
                    }
                    break;
                case "Raw Denim":
                    url += "&categories=" + category.toLowerCase().replace(" ", "");
                    for (String size:
                            listSizeBottoms) {
                        url += "-" + size;
                    }
                    break;
                case "Footwear":
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                            listSizeFootwear) {
                        url += "-" + size;
                    }
                    break;
                case "Accessories":
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                            listSizeAccessories) {
                        url += "-" + size.toLowerCase();
                    }
                    break;
                case "Suiting":
                    url += "&categories=" + category.toLowerCase();
                    for (String size:
                            listSizeSuiting) {
                        url += "-" + size.toLowerCase();
                    }
                    break;
            }
        }
        for (String location:
                listLocations) {
            url += "&locations=" + location;
        }
        Log.d("URLREQUEST", url);
        return url;
    }
}
