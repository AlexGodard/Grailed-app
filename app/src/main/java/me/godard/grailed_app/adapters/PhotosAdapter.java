package me.godard.grailed_app.adapters;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import me.godard.grailed_app.R;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.ui.ListingActivity;
import me.godard.grailed_app.ui.MainActivity;

/**
 * Created by alexgodard on 8/23/15.
 */
public class PhotosAdapter extends RecyclerView.Adapter<PhotosAdapter.PhotoViewHolder>{

    ArrayList<String> photos = null;
    private LayoutInflater inflater;
    private int heightInPx;

    public PhotosAdapter(Context context, ArrayList<String> photos, int heightInPx) {
        inflater = LayoutInflater.from(context);
        this.photos = photos;
        this.heightInPx = heightInPx;
        for (String photo:
             photos) {
            Log.v("lol", photo.toString());
        }

    }

    @Override
    public PhotoViewHolder onCreateViewHolder(ViewGroup viewGroup, int i){
        View view = inflater.inflate(R.layout.photo_layout, viewGroup, false);
        PhotoViewHolder holder = new PhotoViewHolder(view);
        return holder;
    }


    class PhotoViewHolder extends RecyclerView.ViewHolder {
        ImageView photo;

        public PhotoViewHolder(View itemView){
            super(itemView);
            photo = (ImageView) itemView.findViewById(R.id.imgThumbnail);
            //PhotoViewAttacher mAttacher = new PhotoViewAttacher(photo);
            //itemView.setOnClickListener(ListingActivity.photoOnClickListener);

        }
    }

    @Override
    public void onBindViewHolder(final PhotoViewHolder photoViewHolder, int i) {
        String photoUrl = photos.get(i);
        Log.v("BINDVIEWHOLDER", "  " + i);
        final Uri uri = Uri.parse(photoUrl);
        final Context context = photoViewHolder.photo.getContext();
        Picasso.with(context).load(uri).resize(0, heightInPx).into(photoViewHolder.photo);

        /*photoViewHolder.photo.getViewTreeObserver()
                .addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                    // Wait until layout to call Picasso
                    @TargetApi(Build.VERSION_CODES.JELLY_BEAN)
                    @Override
                    public void onGlobalLayout() {
                        // Ensure we call this only once
                        photoViewHolder.photo.getViewTreeObserver()
                                .removeOnGlobalLayoutListener(this);


                        Picasso.with(context)
                                .load(uri)
                                .resize(0, photoViewHolder.photo.getHeight())
                                .into(photoViewHolder.photo);
                    }
                });*/
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }
}
