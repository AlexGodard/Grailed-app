package me.godard.grailed_app.models;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/**
 * Created by alexgodard on 10/11/15.
 */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {
    private int space;

    public SpacesItemDecoration(int space) {
        this.space = space;
    }

    @Override
    public void getItemOffsets(Rect outRect, View view,
                               RecyclerView parent, RecyclerView.State state) {
        //outRect.left = space;
        //outRect.right = space;
        //outRect.bottom = space;

        // Add top margin only for the first item to avoid double space between items
        /*if(parent.getChildLayoutPosition(view) == 0)
            outRect.top = space;*/

        // If in first column, right space
        if(parent.getChildLayoutPosition(view)%2==0){
            outRect.right = space;
        }
        outRect.bottom = space + 40;
    }
}
