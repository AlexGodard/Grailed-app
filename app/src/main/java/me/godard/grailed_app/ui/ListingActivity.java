package me.godard.grailed_app.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout.*;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.LinearLayout;

import com.squareup.okhttp.Call;
import com.squareup.okhttp.Callback;
import com.squareup.okhttp.OkHttpClient;
import com.squareup.okhttp.Request;
import com.squareup.okhttp.Response;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;
import org.unbescape.html.HtmlEscape;

import java.io.IOException;
import java.text.ParseException;

import butterknife.ButterKnife;
import butterknife.InjectView;
import me.godard.grailed_app.AlertDialogFragment;
import me.godard.grailed_app.adapters.PhotosAdapter;
import me.godard.grailed_app.models.Comment;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.R;
import me.godard.grailed_app.models.PreCachingLinearLayoutManager;
import me.godard.grailed_app.models.User;


public class ListingActivity extends Activity {

    public static final String TAG = ListingActivity.class.getSimpleName();

    private RecyclerView.LayoutManager layoutManager;
    //public static View.OnClickListener photoOnClickListener;
    private static RecyclerView recyclerView;
    private static PhotosAdapter photosAdapter;

    private Listing listing = new Listing();

    @InjectView(R.id.txtElapsedTime) TextView txtElapsedTime;
    @InjectView(R.id.txtCategory) TextView txtCategory;
    @InjectView(R.id.txtAddedToFittingRoomCount) TextView txtAddedToFittingRoomCount;
    @InjectView(R.id.txtBoughtAndSold) TextView txtBoughtAndSold;

    @InjectView(R.id.txtDescription) TextView txtDescription;
    @InjectView(R.id.txtDesigner) TextView txtDesigner;
    /*@InjectView(R.id.txtCommunicationScore) TextView txtCommunicationScore;
    @InjectView(R.id.txtFastShipperScore) TextView txtFastShipperScore;
    @InjectView(R.id.txtItemAsDescribedScore) TextView txtItemAsDescribedScore;*/
    @InjectView(R.id.txtScore) TextView txtScore;
    @InjectView(R.id.txtLocation) TextView txtLocation;
    @InjectView(R.id.txtMeasurements) TextView txtMeasurements;
    @InjectView(R.id.txtPrice) TextView txtPrice;
    @InjectView(R.id.txtShipping) TextView txtShipping;
    @InjectView(R.id.txtTitleAndSize) TextView txtTitleAndSize;
    @InjectView(R.id.lblSellerDetails) TextView lblSellerDetails;
    @InjectView(R.id.txtSlashedPrice) TextView txtSlashedPrice;
    @InjectView(R.id.layComments) LinearLayout layComments;
    @InjectView(R.id.lblComments) TextView lblComments;
    @InjectView(R.id.btnWebLink) Button btnWebLink;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listing);
        ButterKnife.inject(this);

        recyclerView = (RecyclerView) findViewById(R.id.rvPhotos);
        recyclerView.setHasFixedSize(true);


        //layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        layoutManager = new PreCachingLinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        if (isNetworkAvailable()) {
            OkHttpClient client = new OkHttpClient();
            Request request = new Request.Builder()
                    .url(getIntent().getStringExtra("listingUrl"))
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
                        Log.v(TAG, jsonData);
                        if (response.isSuccessful()) {
                            listing = getListing(jsonData);

                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    updateDisplay();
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

    private void updateDisplay() {
        Log.e(TAG, "Hello");
        txtElapsedTime.setText(listing.getElapsedTime().substring(0, 1).toUpperCase() + listing.getElapsedTime().substring(1));
        txtCategory.setText(capitalize(getIntent().getStringExtra("category")));
        //txtCategory.setText(listing.getCategory().substring(0, 1).toUpperCase() + listing.getCategory().substring(1));
        Log.e(TAG, txtCategory.getText().toString());
        txtAddedToFittingRoomCount.setText(listing.getAddedToFittingRoomCount() + "");
        txtBoughtAndSold.setText("Bought & Sold " + listing.getSeller().getBoughtAndSoldCount() + " items");
        if (listing.getSeller().getScore() == 0.0) {
           txtScore.setText("No feedback yet");
        } else {
            /*txtCommunicationScore.setText("Communication " + listing.getSeller().getCommunicationScore() + " / 5");
            txtFastShipperScore.setText("Fast Shipper " + listing.getSeller().getFastShipperScore() + " / 5");
            txtItemAsDescribedScore.setText("Item As Described " + listing.getSeller().getItemAsDescribedScore() + " / 5");*/
            txtScore.setText("Feedback " + listing.getSeller().getScore() + " / 5");
        }

        txtDescription.setText(listing.getDescription().replaceAll("<br>", "\n"));
        txtDesigner.setText(listing.getDesigner().getName());
        txtLocation.setText(listing.getSeller().getLocation());
        txtMeasurements.setText(listing.getSeller().getHeightAndWeigth());
        if (!listing.isSold() && listing.getPriceDrops().size() > 1) {
            txtSlashedPrice.setText("$" + listing.getPriceDrops().get(0));
            txtSlashedPrice.setPaintFlags(txtSlashedPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }

        Log.v(TAG, "" + listing.isSold());
        if (listing.isSold()){
            txtPrice.setText("$" + listing.getPrice() + " (sale price)");
        } else {
            txtPrice.setText("$" + listing.getPrice());
        }
        if (listing.getShippingTo().equals("")) {
            txtShipping.setText("Shipping included");
        } else {
            txtShipping.setText("+$" + listing.getShippingPrice() + " shipping to " + listing.getShippingTo());
        }

        // If size is an empty string, mark item as "One Size"
        txtTitleAndSize.setText(listing.getTitle() + " | " + (listing.getSize().equals("") ? "ONE SIZE" : listing.getSize()));
        lblSellerDetails.setText(listing.getSeller().getUsername() + "'s Details");

        if (listing.getComments().size() == 0){
            lblComments.setVisibility(View.INVISIBLE);
        }

        for (int i = 0; i < listing.getComments().size(); i++){
            LinearLayout ll = new LinearLayout(this);
            ll.setOrientation(LinearLayout.VERTICAL);
            ll.setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));


            TextView lblInfo = new TextView(this);
            lblInfo.setLayoutParams(new LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));
            lblInfo.setText(listing.getComments().get(i).getAuthor().getUsername() + " - " + listing.getComments().get(i).getElapsedTime());
            ll.addView(lblInfo);


            TextView lblMessage = new TextView(this);

            lblMessage.setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
            lblMessage.setText(listing.getComments().get(i).getMessage());
            lblMessage.setTextColor(Color.BLACK);
            lblMessage.setPadding(8, 8, 8, 40);
            ll.addView(lblMessage);
            layComments.addView(ll);


        }
        Resources r = getResources();
        float px = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, 400, r.getDisplayMetrics());
        photosAdapter = new PhotosAdapter(getBaseContext(), listing.getPhotos(), (int) px);
        recyclerView.setAdapter(photosAdapter);

        // Attach web view button listener
        btnWebLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(getBaseContext(), WebViewActivity.class);
                intent.putExtra("ID", listing.getId());
                startActivity(intent);
            }
        });

    }



    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_listing, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    private Listing getListing(String jsonData) throws JSONException, ParseException {
        JSONObject jsonListing = new JSONObject(jsonData);

        Listing listing = new Listing();

        listing.setId(jsonListing.getInt("id"));
        listing.setTitle(jsonListing.getString("title"));

        // Should be done on server side.
        listing.setDescription(HtmlEscape.unescapeHtml(jsonListing.getString("description").replace("<p>", "").replace("</p>", "")));
        listing.setDesigner(new Listing.Designer(jsonListing.getString("designer")));
        // Category ow passed in intent
        //listing.setCategory(jsonListing.getString("category"));
        listing.setSize(jsonListing.getString("size"));
        try {
            listing.setPrice(jsonListing.getInt("salePrice"));
            listing.setIsSold(true);
        } catch (JSONException e){
            // Last element
            listing.setPrice(jsonListing.getJSONArray("priceDrops").getInt(jsonListing.getJSONArray("priceDrops").length() - 1));

            // Build array of price drops
            for (int i = 0; i < jsonListing.getJSONArray("priceDrops").length(); i++ ){
                listing.getPriceDrops().add(jsonListing.getJSONArray("priceDrops").getInt(i));
            }
            listing.setIsSold(false);
        }
        listing.setShippingTo(jsonListing.getString("shippingTo"));
        try {
            listing.setShippingPrice(jsonListing.getInt("shippingPrice"));
        } catch (Exception e){}
        try {
            listing.setAddedToFittingRoomCount(jsonListing.getInt("addedToFittingRoomCount"));
        } catch (Exception e){
            listing.setAddedToFittingRoomCount(0);
        }
        listing.setCanAskQuestion(jsonListing.getBoolean("canAskQuestion"));
        listing.setCanMakeOffer(jsonListing.getBoolean("canMakeOffer"));
        listing.setCanBuyNow(jsonListing.getBoolean("canBuyNow"));
        listing.setElapsedTime(jsonListing.getString("elapsedTime"));

        // Build array of photos
        for (int i = 0; i < jsonListing.getJSONArray("photos").length(); i++ ){
            listing.getPhotos().add(jsonListing.getJSONArray("photos").getString(i));
        }

        // Build array of comments
        for (int i = 0; i < jsonListing.getJSONArray("comments").length(); i++) {
            JSONObject comment = jsonListing.getJSONArray("comments").getJSONObject(i);
            listing.getComments().add(new Comment(
                    comment.getInt("authorId"), comment.getString("author"),
                                        comment.getString("elapsedTime"), comment.getString("message")
                                      ));
        }
        // Seller info
        User user = new User();
        JSONObject jsonSeller = jsonListing.getJSONObject("seller");
        user.setId(jsonSeller.getInt("id"));
        user.setHeightAndWeigth(jsonSeller.getString("heightAndWeight"));
        user.setUsername(jsonSeller.getString("username"));
        try {
            user.setScore(jsonSeller.getDouble("score"));
            user.setCommunicationScore(jsonSeller.getDouble("communicationScore"));
            user.setFastShipperScore(jsonSeller.getDouble("fastShipperScore"));
            user.setItemAsDescribedScore(jsonSeller.getDouble("itemAsDescribedScore"));

        } catch (Exception e) {

        }
        user.setLocation(jsonSeller.getString("location"));
        try {
            user.setBoughtAndSoldCount(jsonSeller.getInt("boughtAndSoldCount"));
        } catch(Exception e) {
            user.setBoughtAndSoldCount(0);
        }
        listing.setSeller(user);



        return listing;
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

    private String capitalize(final String line) {
        return Character.toUpperCase(line.charAt(0)) + line.substring(1);
    }
}
