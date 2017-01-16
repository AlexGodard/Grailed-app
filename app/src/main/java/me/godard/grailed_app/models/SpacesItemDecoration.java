package me.godard.grailed_app.models;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/**
 * Created by alexgodard on 10/11/15.
 */
public class SpacesItemDecoration extends RecyclerView.ItemDecoration {
    private int space;
    private int gridColumns;
    private int spacingTop;

    public SpacesItemDecoration(int gridColumns, int space, int spacingTop) {
        this.space = space;
        this.gridColumns = gridColumns;
        this.spacingTop = spacingTop;
    }

    @Override
    public void getItemOffsets(Rect outRect, View view,
                               RecyclerView parent, RecyclerView.State state) {
        outRect.right = space;

        // Add top margin only for the first item to avoid double space between items
        if(parent.getChildLayoutPosition(view) == 0 || parent.getChildLayoutPosition(view) == 1 ||
                (parent.getChildLayoutPosition(view) == 2 && gridColumns == 3))
            outRect.top = spacingTop;

        // If in first column, right space
        if(parent.getChildLayoutPosition(view)%gridColumns==0){
            outRect.left = space;
        }
        outRect.bottom = space;
    }
}
