package com.example.prototype1.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.prototype1.Post;
import com.example.prototype1.PostAdapter;
import com.example.prototype1.R;
import com.example.prototype1.databinding.FragmentHomeBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private RecyclerView recyclerView;
    private PostAdapter adapter;
    private List<Post> postList = new ArrayList<>();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        
        // Heading
        binding.Announcements.setText("Announcements");

        binding.announcementMessage.setText("Mid-term exams start next week!");
        binding.comms.setText("Commnents:");

        // RecyclerView setup
        recyclerView = root.findViewById(R.id.recyclerAnnouncements);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new PostAdapter(postList);
        recyclerView.setAdapter(adapter);

        // Load posts from Firebase
        loadPostsFromFirebase();

        return root;
    }

    // Then modify your loadPostsFromFirebase method:
    private void loadPostsFromFirebase() {
        DatabaseReference db = FirebaseDatabase.getInstance("https://iufirebase-878a6-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference("posts");


        db.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                postList.clear();
                for (DataSnapshot postSnap : snapshot.getChildren()) {

                    Post post = postSnap.getValue(Post.class);
                    if (post != null) {
                        postList.add(post);
                    }
                }

                Collections.reverse(postList);
                adapter.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getContext(), "Failed to load posts", Toast.LENGTH_SHORT).show();
            }
        });
    }
    // Called from MainActivity FAB click
    public void showCreatePostDialog(String username) {
        androidx.appcompat.app.AlertDialog.Builder builder =
                new androidx.appcompat.app.AlertDialog.Builder(getContext());
        builder.setTitle("Create a Post");

        final android.widget.EditText input = new android.widget.EditText(getContext());
        input.setHint("Write your post here...");
        builder.setView(input);

        builder.setPositiveButton("Post", (dialog, which) -> {
            String content = input.getText().toString().trim();
            if (!content.isEmpty()) {
                savePostToFirebase(username, content);
            } else {
                Toast.makeText(getContext(), "Post cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void savePostToFirebase(String username, String content) {
        DatabaseReference db = FirebaseDatabase.getInstance("https://iufirebase-878a6-default-rtdb.asia-southeast1.firebasedatabase.app/").getReference("posts");
        String postId = db.push().getKey();

        Post newPost = new Post(username, content, System.currentTimeMillis());
        if (postId != null) {
            db.child(postId).setValue(newPost).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Toast.makeText(getContext(), "Post created!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getContext(), "Failed to create post", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}