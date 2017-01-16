package me.godard.grailed_app.adapters;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import me.godard.grailed_app.R;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.ui.BrowseFragment;
import me.godard.grailed_app.ui.MainActivity;

/**
 * Created by alexgodard on 8/23/15.
 */
public class ListingsAdapter extends RecyclerView.Adapter<ListingsAdapter.ListingViewHolder>{

    ArrayList<Listing> listings = null;
    private LayoutInflater inflater;
    public static final String TAG = ListingsAdapter.class.getSimpleName();
    private Context context;

    public ListingsAdapter(Context context, ArrayList<Listing> listings) {
        inflater = LayoutInflater.from(context);
        this.listings = listings;
        this.context = context;
    }

    @Override
    public ListingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i){
        View view = inflater.inflate(R.layout.grid_cell_layout, viewGroup, false);
        ListingViewHolder holder = new ListingViewHolder(view);
        for (Listing listing : listings) {

            Picasso.with(context)
                    .load(Uri.parse("https://process.filepicker.io/AJdAgnqCST4iPtnUxiGtTz/rotate=deg:exif/rotate=deg:0/resize=width:400,fit:crop/output=format:jpg,compress:true,quality:95/" + listing.getCoverPhoto()))
                    .fetch();
            Log.i("lol", "lol6546543654653");


        }
        return holder;
    }


    class ListingViewHolder extends RecyclerView.ViewHolder {
        ImageView coverPhoto;
        TextView designer;
        TextView title;
        TextView originalPrice;
        TextView currentPrice;
        TextView size;
        TextView elapsedTime;
        TextView lastBumped;

        public ListingViewHolder(View itemView){
            super(itemView);
            coverPhoto = (ImageView) itemView.findViewById(R.id.imgCoverPhoto);
            designer = (TextView) itemView.findViewById(R.id.txtDesigner);
            title = (TextView) itemView.findViewById(R.id.txtTitle);
            originalPrice = (TextView) itemView.findViewById(R.id.txtSlashedPrice);
            currentPrice = (TextView) itemView.findViewById(R.id.txtPrice);
            size = (TextView) itemView.findViewById(R.id.txtSize);
            elapsedTime = (TextView) itemView.findViewById(R.id.txtElapsedTime);
            //lastBumped = (TextView) itemView.findViewById(R.id.txtLastBumped);
            itemView.setOnClickListener(BrowseFragment.listingOnClickListener);
        }
    }

    @Override
    public void onBindViewHolder(ListingViewHolder listingViewHolder, int i) {
        Listing listing = listings.get(i);
        listingViewHolder.title.setText(listing.getTitle());
        listingViewHolder.designer.setText(listing.getDesigner().getName().toUpperCase());
        listingViewHolder.currentPrice.setText("$" + String.valueOf(listing.getPrice()) + " | ");

        String prices = "" + listing.getTitle();
        for (int j = 0; j < listing.getPriceDrops().size(); j++) {
            prices += + j + "- " + listing.getPriceDrops().get(j) + " ";
        }

        if (listing.getPriceDrops().size() > 1) {
            listingViewHolder.originalPrice.setText("$" + listing.getPriceDrops().get(0).toString());
            listingViewHolder.originalPrice.setPaintFlags(listingViewHolder.originalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            listingViewHolder.originalPrice.setText("");
        }
        listingViewHolder.size.setText(listing.getSize().toUpperCase());
        listingViewHolder.elapsedTime.setText("Posted " + listing.getElapsedTime());
        //listingViewHolder.lastBumped.setText("Bumped " + listing.getBumpedTime());
        // Website is using API, add API url before link
        Uri uri = Uri.parse("https://process.filepicker.io/AJdAgnqCST4iPtnUxiGtTz/rotate=deg:exif/rotate=deg:0/resize=width:400,fit:crop/output=format:jpg,compress:true,quality:40/" + listing.getCoverPhoto());
        Context context = listingViewHolder.coverPhoto.getContext();
        Picasso.with(context).load(uri).fit().centerCrop().into(listingViewHolder.coverPhoto);
    }

    @Override
    public int getItemCount() {
        return listings.size();
    }
}
