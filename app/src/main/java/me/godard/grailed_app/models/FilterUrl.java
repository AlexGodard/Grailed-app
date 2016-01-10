package me.godard.grailed_app.models;

import java.util.ArrayList;

/**
 * Created by alexgodard on 10/12/15.
 */
public class FilterUrl {
    private String url;

    public class Category{
        String name;
        ArrayList<String> sizes;
    }

    public FilterUrl(int page, String sorting, ArrayList<Category> categories, ArrayList<String> designers, ArrayList<String> locations) {
        url = "http://app.godard.me/listings/page/" + page + "?sorting=" + sorting;
        for (String designer: designers){
            url += "&designers=" + designer;
        }

        for (Category category: categories) {
            url += "&categories=" + category.name;
            for (String size: category.sizes)
                url+= "-" + size;
        }

        for(String location: locations){
            url += "&location=" + location;
        }
    }

    public String getUrl(){
        return url;
    }
}
