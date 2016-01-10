package me.godard.grailed_app.adapters;

import android.content.Context;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import me.godard.grailed_app.R;
import me.godard.grailed_app.models.Listing;
import me.godard.grailed_app.ui.ListingActivity;
import me.godard.grailed_app.ui.MainActivity;
import uk.co.senab.photoview.PhotoViewAttacher;

/**
 * Created by alexgodard on 8/23/15.
 */
public class PhotosAdapter extends RecyclerView.Adapter<PhotosAdapter.PhotoViewHolder>{

    ArrayList<String> photos = null;
    private LayoutInflater inflater;

    public PhotosAdapter(Context context, ArrayList<String> photos) {
        inflater = LayoutInflater.from(context);
        this.photos = photos;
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
            PhotoViewAttacher mAttacher = new PhotoViewAttacher(photo);
            itemView.setOnClickListener(ListingActivity.photoOnClickListener);
        }
    }

    @Override
    public void onBindViewHolder(PhotoViewHolder photoViewHolder, int i) {
        String photoUrl = photos.get(i);
        Uri uri = Uri.parse(photoUrl);
        Context context = photoViewHolder.photo.getContext();
        Picasso.with(context).load(uri).into(photoViewHolder.photo);
    }

    @Override
    public int getItemCount() {
        return photos.size();
    }

    public String getItem(int position) {
        return photos.get(position);
    }
}
