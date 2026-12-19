package com.kayleecrocker.ontrack.utils;

import android.view.View;

import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.kayleecrocker.ontrack.entities.Task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DragDropUtils {

    public static ItemTouchHelper getItemTouchHelper() {

        ItemTouchHelper.Callback callback =
                new ItemTouchHelper.SimpleCallback(
                        ItemTouchHelper.UP | ItemTouchHelper.DOWN,
                        0
                ) {
                    @Override
                    public boolean onMove(
                            RecyclerView recyclerView,
                            RecyclerView.ViewHolder viewHolder,
                            RecyclerView.ViewHolder target
                    ) {
                        int from = viewHolder.getBindingAdapterPosition();
                        int to = target.getBindingAdapterPosition();
                        ListAdapter<Task,?> adapter = (ListAdapter<Task,?>) recyclerView.getAdapter();

                        List<Task> currentList = new ArrayList<>(adapter.getCurrentList());
                        Collections.swap(currentList, from, to);
                        adapter.submitList(currentList);
                        return true;
                    }
                    @Override
                    public boolean isLongPressDragEnabled() {
                        return false;
                    }
                    @Override
                    public boolean isItemViewSwipeEnabled() {
                        return false;
                    }
                    @Override
                    public void onSwiped(RecyclerView.ViewHolder viewHolder, int direction) {
                    }
                    // fancy extra animation stuff
                    @Override
                    public void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int actionState) {
                        super.onSelectedChanged(viewHolder, actionState);

                        if (actionState == ItemTouchHelper.ACTION_STATE_DRAG && viewHolder != null) {

                            View itemView = viewHolder.itemView;

                            itemView.animate()
                                    .scaleX(1.05f)
                                    .scaleY(1.05f)
                                    .translationZ(20f)
                                    .setDuration(150)
                                    .start();
                        }
                    }
                    @Override
                    public void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
                        super.clearView(recyclerView, viewHolder);

                        View itemView = viewHolder.itemView;

                        itemView.animate()
                                .scaleX(1f)
                                .scaleY(1f)
                                .translationZ(0f)
                                .setDuration(150)
                                .start();
                    }
                };
        return new ItemTouchHelper(callback);
    }
}
