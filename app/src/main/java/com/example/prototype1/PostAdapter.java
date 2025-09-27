package com.example.prototype1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PostAdapter extends RecyclerView.Adapter<PostAdapter.PostViewHolder> {

    private List<Post> postList;

    public PostAdapter(List<Post> postList) {
        this.postList = postList;
    }

    @NonNull
    @Override
    public PostViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_post, parent, false);
        return new PostViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PostViewHolder holder, int position) {
        Post post = postList.get(position);

        // Trim username before displaying
        String rawUsername = post.getUsername();
        String displayName = rawUsername.split("\\.")[0];
        holder.username.setText(displayName);

//        holder.username.setText(post.getUsername());
        holder.content.setText(post.getContent());

        // convert timestamp to "time ago"
        CharSequence timeAgo = android.text.format.DateUtils.getRelativeTimeSpanString(
                post.getTimestamp(),
                System.currentTimeMillis(),
                android.text.format.DateUtils.MINUTE_IN_MILLIS
        );
        holder.timestamp.setText(timeAgo);
    }

    @Override
    public int getItemCount() {
        return postList.size();
    }

    static class PostViewHolder extends RecyclerView.ViewHolder {
        TextView username, content, timestamp;
        public PostViewHolder(@NonNull View itemView) {
            super(itemView);
            username = itemView.findViewById(R.id.tvUsername);
            content = itemView.findViewById(R.id.tvContent);
            timestamp = itemView.findViewById(R.id.tvTimestamp);
        }
    }
}
