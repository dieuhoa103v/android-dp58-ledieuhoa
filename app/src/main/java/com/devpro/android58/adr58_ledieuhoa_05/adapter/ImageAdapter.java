package com.devpro.android58.adr58_ledieuhoa_05.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.devpro.android58.adr58_ledieuhoa_05.R;
import com.devpro.android58.adr58_ledieuhoa_05.model.ImageItem;

import java.util.List;

public class ImageAdapter extends RecyclerView.Adapter<ImageAdapter.ViewHolder> {

    private List<ImageItem> imageList;

    int layoutResource;

    private onItemClickListener listener;

    public ImageAdapter(List<ImageItem> imageList, int layoutResource) {
        this.imageList = imageList;
        this.layoutResource = layoutResource;
    }

    public void setOnClickListener(onItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = View.inflate(parent.getContext(), layoutResource, null);
        ViewHolder holder = new ViewHolder(view);

        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ImageItem image = imageList.get(position);
        holder.image.setImageResource(image.getImgResource());

        holder.getView().setOnClickListener(v ->
        {
            if (listener != null) {
                listener.onItemClick(position, v);
            }
        });
    }

    @Override
    public int getItemCount() {
        return imageList.size();
    }

    public interface onItemClickListener{
        void onItemClick(int position, View view);
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;

        public ViewHolder(View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);

        }

        public View getView() {
            return itemView;
        }
    }
}
