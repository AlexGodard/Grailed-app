package me.godard.grailed_app.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import com.squareup.okhttp.Call;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import me.godard.grailed_app.AlertDialogFragment;
import me.godard.grailed_app.adapters.ListingsAdapter;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.R;
import me.godard.grailed_app.models.SpacesItemDecoration;

public class BrowseActivity extends Activity {

    public static final String TAG = BrowseActivity.class.getSimpleName();

    private ArrayList<Listing> listings = new ArrayList<Listing>();
    SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
    private RecyclerView.LayoutManager layoutManager;
    public static View.OnClickListener listingOnClickListener;
    private static RecyclerView recyclerView;
    private static ListingsAdapter listingsAdapter;
    private int currentPage;
    boolean loading = true;
    int pastVisiblesItems, visibleItemCount, totalItemCount;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse);

        listingOnClickListener = new ListingOnClickListener();

        recyclerView = (RecyclerView) findViewById(R.id.rvListings);
        recyclerView.setHasFixedSize(true);

        final GridLayoutManager layoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(layoutManager);

        int spacingInPixels = getResources().getDimensionPixelSize(R.dimen.spacing);
        recyclerView.addItemDecoration(new SpacesItemDecoration(spacingInPixels));


        int currentPage = 1;

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {

                visibleItemCount = layoutManager.getChildCount();
                totalItemCount = layoutManager.getItemCount();
                pastVisiblesItems = layoutManager.findFirstVisibleItemPosition();

                if (loading) {
                    if ( (visibleItemCount + pastVisiblesItems) >= totalItemCount - 6) {
                        loading = false;

                        // We're near the end of page, fetch next 60 items
                        Log.v("...", "Last Item Wow !" + visibleItemCount + " " + totalItemCount + " " + pastVisiblesItems + " ");
                    }
                }
            }
        });


        String last60listingsUrl = "http://app.godard.me/listings/page/1";

        if (isNetworkAvailable()) {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(last60listingsUrl)
                    .build();

            Call call = client.newCall(request);
            call.enqueue(new Callback() {
                @Override
                public void onFailure(Request request, IOException e) {

                }

                @Override
                public void onResponse(Response response) throws IOException {
                    try {
                        String jsonData = response.body().string();
                        Log.v(TAG, "We're in BrowseActivity");
                        if (response.isSuccessful()) {
                            listings = getListings(jsonData);


                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    listingsAdapter = new ListingsAdapter(getBaseContext(), listings);
                                    recyclerView.setAdapter(listingsAdapter);
                                }
                            });
                        } else {
                            alertUserAboutError();
                        }
                    } catch (IOException e) {
                        Log.e(TAG, "Exception caught: ", e);
                    } catch (JSONException e) {
                        Log.e(TAG, "Exception caught: ", e);
                    } catch (ParseException e) {
                        Log.e(TAG, "Exception caught: ", e);
                    }
                }
            });
        }
        else {
            Toast.makeText(this, getString(R.string.network_unavailable_message), Toast.LENGTH_LONG).show();
        }
    }

    private void fetchItems(){

    }

    private ArrayList<Listing> getListings(String jsonData) throws JSONException, ParseException {
        JSONArray jsonListings = new JSONArray(jsonData);
        JSONObject jsonListing;


        for (int i = 0; i < jsonListings.length(); i++) {
            jsonListing = jsonListings.getJSONObject(i);
            Listing listing = new Listing();

            listing.setTitle(jsonListing.getString("title"));
            listing.setDescription(jsonListing.getString("description"));
            listing.setId(jsonListing.getInt("id"));
            listing.setCategory(jsonListing.getString("category"));
            listing.setCoverPhoto(jsonListing.getJSONObject("cover_photo").getString("url"));
            listing.setCreatedAt(df.parse(jsonListing.getString("created_at")));
            listing.setDesigner(new Listing.Designer(
                    jsonListing.getJSONObject("designer").getInt("id"),
                    jsonListing.getJSONObject("designer").getString("name")
            ));
            listing.setPrettyPath(jsonListing.getString("pretty_path"));
            listing.setPrice(jsonListing.getInt("price"));
            // Build array of price drops
            for (int j = 0; j < jsonListing.getJSONArray("price_drops").length(); j++ ){
                listing.getPriceDrops().add(jsonListing.getJSONArray("price_drops").getInt(j));
            }

            listing.setPriceUpdatedAt(df.parse(jsonListing.getString("price_updated_at")));
            listing.setSize(jsonListing.getString("size"));
            listings.add(listing);
        }

        return listings;
    }

    private boolean isNetworkAvailable() {
        ConnectivityManager manager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        NetworkInfo networkInfo = manager.getActiveNetworkInfo();
        boolean isAvailable = false;
        if (networkInfo != null && networkInfo.isConnected()) {
            isAvailable = true;
        }

        return isAvailable;
    }

    private void alertUserAboutError() {
        AlertDialogFragment dialog = new AlertDialogFragment();
        dialog.show(getFragmentManager(), "error_dialog");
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
        String url = "http://app.godard.me/listings/" + listings.get(selectedItemPosition).getId();
        return url;
    }

    private String getSelectedListingCategory(View view){
        int selectedItemPosition = recyclerView.getChildAdapterPosition(view);
        String category = listings.get(selectedItemPosition).getCategory();
        return category;
    }

    private void showSelectedListing(String listingUrl, String extraCategory) {
        Intent intent = new Intent(this, ListingActivity.class);
        intent.putExtra("listingUrl", listingUrl);
        intent.putExtra("category", extraCategory);
        startActivity(intent);
    }
}
