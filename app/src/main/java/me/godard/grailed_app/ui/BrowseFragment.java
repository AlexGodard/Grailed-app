package me.godard.grailed_app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import com.bartoszlipinski.recyclerviewheader2.RecyclerViewHeader;
import com.squareup.okhttp.Call;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

import me.godard.grailed_app.AlertDialogFragment;
import me.godard.grailed_app.adapters.ListingsAdapter;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.R;
import me.godard.grailed_app.models.PreCachingLayoutManager;
import me.godard.grailed_app.models.SpacesItemDecoration;

public class BrowseFragment extends Fragment {

    public static final String TAG = BrowseFragment.class.getSimpleName();

    private ArrayList<Listing> listings = new ArrayList<Listing>();
    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    private RecyclerView.LayoutManager layoutManager;
    public static View.OnClickListener listingOnClickListener;
    private static RecyclerView recyclerView;
    private static ListingsAdapter listingsAdapter;
    public static int currentPage = 1;
    boolean loading = true;
    int firstVisibleItem, visibleItemCount, totalItemCount;
    private int previousTotal = 0;
    private int visibleThreshold = 5;
    private boolean initialLaunch = true;
    private SwipeRefreshLayout swipeContainer;


    public BrowseFragment(){
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //setContentView(R.layout.fragment_browse);
        df.setTimeZone(TimeZone.getTimeZone("UTC"));
        View view = inflater.inflate(R.layout.fragment_browse, container, false);

        listingOnClickListener = new ListingOnClickListener();
        RecyclerViewHeader header = (RecyclerViewHeader) view.findViewById(R.id.header);

        recyclerView = (RecyclerView) view.findViewById(R.id.rvListings);
        recyclerView.setHasFixedSize(true);

        int gridColumns = 2;

        final PreCachingLayoutManager layoutM = new PreCachingLayoutManager(getActivity(), gridColumns, 600);

        final GridLayoutManager layoutManager = new GridLayoutManager(getActivity(), 2);
        recyclerView.setLayoutManager(layoutM);

        int spacingInPixels = getResources().getDimensionPixelSize(R.dimen.spacing);
        int spacingTop = getResources().getDimensionPixelSize(R.dimen.spacing_top);
        recyclerView.addItemDecoration(new SpacesItemDecoration(gridColumns, spacingInPixels, spacingTop));

        Spinner spinner = (Spinner) view.findViewById(R.id.spinner_sort);
        // Create an ArrayAdapter using the string array and a default spinner layout
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(getContext(),
                R.array.sort_array, android.R.layout.simple_spinner_item);
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Apply the adapter to the spinner
        spinner.setAdapter(adapter);
        spinner.setSelection(getSortPosition());

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                if (!initialLaunch) {
                    MainActivity.sortListings(i);

                    BrowseFragment frg = new BrowseFragment();

                    FragmentTransaction tr = getActivity().getSupportFragmentManager().beginTransaction();
                    tr.replace(R.id.fragment_browse, frg);
                    tr.commit();
                }
                initialLaunch = false;
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }
        });

        makeRequest();

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {

                visibleItemCount = layoutM.getChildCount();
                totalItemCount = layoutM.getItemCount();
                firstVisibleItem = layoutM.findFirstVisibleItemPosition();


                if (loading) {
                    if (totalItemCount > previousTotal) {
                        loading = false;
                        previousTotal = totalItemCount;
                    }
                }
                if (!loading && (totalItemCount - visibleItemCount)
                        <= (firstVisibleItem + visibleThreshold)) {

                    // Do something, end has been reached
                    MainActivity.browseRequestURL = MainActivity.browseRequestURL.replace("page/" + currentPage, "page/" + (currentPage+1));
                    currentPage++;
                    makeRequest();

                    loading = true;
                }
            }
        });
        header.attachTo(recyclerView);

        swipeContainer = (SwipeRefreshLayout) view.findViewById(R.id.swipeContainer);
        // Setup refresh listener which triggers new data loading
        swipeContainer.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                // Your code to refresh the list here.
                // Make sure you call swipeContainer.setRefreshing(false)
                // once the network request has completed successfully.
                listings.clear();
                makeRequest();
            }
        });
        // Configure the refreshing colors
        swipeContainer.setColorSchemeResources(android.R.color.background_dark);



        //return super.onCreateView(inflater, container, savedInstanceState);
        return view;
    }


    private void makeRequest(){
        OkHttpClient client = new OkHttpClient();
        Request request = new Request.Builder()
                .url(MainActivity.browseRequestURL)
                .build();

        Call call = client.newCall(request);
        call.enqueue(new Callback() {
            @Override
            public void onFailure(Request request, IOException e) {
                Log.v(TAG, "Failed");
            }

            @Override
            public void onResponse(Response response) throws IOException {
                try {
                    //Log.v(TAG, response.body().string());
                    String jsonData = response.body().string();
                    if (response.isSuccessful()) {
                        getListings(jsonData);



                        getActivity().runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                if (currentPage == 1) {
                                    listingsAdapter = new ListingsAdapter(/*getBaseContext()*/getActivity(), listings);
                                    recyclerView.setAdapter(listingsAdapter);
                                } else
                                    listingsAdapter.notifyItemRangeChanged(0, listingsAdapter.getItemCount());
                                // Now we call setRefreshing(false) to signal refresh has finished
                                swipeContainer.setRefreshing(false);
                            }
                        });


                    } else {
                        alertUserAboutError();
                    }
                } catch (IOException | ParseException | JSONException e) {
                    e.printStackTrace();
                    //Log.e(TAG, "Exception caught: ", e.printStackTrace());
                }
            }
        });
    }

    private ArrayList<Listing> getListings(String jsonData) throws JSONException, ParseException {
        //JSONObject data = new JSONObject(jsonData);
        JSONObject data = new JSONObject(jsonData);
        JSONArray jsonListings = data.getJSONArray("data");
        JSONObject jsonListing;


        for (int i = 0; i < jsonListings.length(); i++) {
            try {
                jsonListing = jsonListings.getJSONObject(i);
                Listing listing = new Listing();

                listing.setTitle(jsonListing.getString("title"));
                listing.setDescription(jsonListing.getString("description"));
                listing.setId(jsonListing.getInt("id"));
                listing.setCategory(jsonListing.getString("category"));
                listing.setCoverPhoto(jsonListing.getJSONArray("photos").getJSONObject(0).getString("url"));


                listing.setCreatedAt(df.parse(jsonListing.getString("created_at")));
                listing.setDesigner(new Listing.Designer(
                        jsonListing.getJSONObject("designer").getInt("id"),
                        jsonListing.getJSONObject("designer").getString("name")
                ));
                listing.setPrettyPath(jsonListing.getString("pretty_path"));
                listing.setPrice(jsonListing.getInt("price"));
                // Build array of price drops
                for (int j = 0; j < jsonListing.getJSONArray("price_drops").length(); j++) {
                    listing.getPriceDrops().add(jsonListing.getJSONArray("price_drops").getInt(j));
                }


                listing.setElapsedTime(getTimeAgo(jsonListing.getString("created_at")));
                //listing.setBumpedTime(getTimeAgo(jsonListing.getString("price_updated_at")));
                listing.setSize(jsonListing.getString("size"));
                listings.add(listing);
            } catch (JSONException e){
                e.printStackTrace();
            }
        }

        return listings;
    }

    private String getTimeAgo(String created_at) throws ParseException {
        long diff = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTime().getTime() - df.parse(created_at).getTime();

        long seconds = TimeUnit.MILLISECONDS.toSeconds(diff);
        long minutes = TimeUnit.MILLISECONDS.toMinutes(diff);
        long hours = TimeUnit.MILLISECONDS.toHours(diff);
        long days = TimeUnit.MILLISECONDS.toDays(diff);



        if (seconds < 60) {
            return seconds + " seconds ago";
        } else if (seconds < 60 * 2) {
            return minutes + " minute ago";
        } else if (seconds < 60 * 60) {
            return minutes + " minutes ago";
        } else if (seconds < 60 * 60 * 2) {
            return hours + " hour ago";
        } else if (seconds < 60 * 60 * 24) {
            return hours + " hours ago";
        } else if (seconds < 60 * 60 * 24 * 2){
            return days + " day ago";
        } else if (seconds < 60 * 60 * 24 * 30){
            return days + " days ago";
        } else if (seconds < 60 * 60 * 24 * 365) {
            return (days/30) + " month ago";
        } else if (seconds < 60 * 60 * 24 * 60) {
            return (days/30) + " months ago";
        } else if ((days/365) == 1) {
            return (days/365) + " year ago";
        } else {
            return (days/365) + " years ago";
        }
    }

    public int getSortPosition() {
        switch (MainActivity.browseRequestURL.substring(37, 49)){
            case "sorting=defa": return 0;
            case "sorting=date": return 1;
            case "sorting=lowp": return 2;
            case "sorting=high": return 3;
            case "sorting=most": return 4;
            default: return 0;
        }
    }

    public class ListingOnClickListener implements View.OnClickListener {

        @Override
        public void onClick(View v) {
            String selectedListingUrl = getSelectedListingUrl(v);
            // Category needs to be passed in intent as we can't get it from the listing's page.
            String selectedListingCategory = getSelectedListingCategory(v);
            showSelectedListing(selectedListingUrl, selectedListingCategory);
        }
    }

    private String getSelectedListingUrl(View view){
        int selectedItemPosition = recyclerView.getChildAdapterPosition(view);
        return "http://app.godard.me/listings/" + listings.get(selectedItemPosition).getId();
    }

    private String getSelectedListingCategory(View view){
        int selectedItemPosition = recyclerView.getChildAdapterPosition(view);
        return listings.get(selectedItemPosition).getCategory();
    }

    private void showSelectedListing(String listingUrl, String extraCategory) {
        Intent intent = new Intent(/*this*/getActivity(), ListingActivity.class);
        intent.putExtra("listingUrl", listingUrl);
        intent.putExtra("category", extraCategory);
        startActivity(intent);
    }

    private void alertUserAboutError() {
        AlertDialogFragment dialog = new AlertDialogFragment();
        dialog.show(getActivity().getFragmentManager(), "error_dialog");
    }
}
