package com.example.prototype1.ui.Users;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.prototype1.databinding.FragmentSlideshowBinding;

import android.text.Editable;
import android.text.TextWatcher;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.prototype1.User;
import com.example.prototype1.UserAdapter;
import android.util.Log;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class SlideshowFragment extends Fragment {

    private FragmentSlideshowBinding binding;
    private List<User> userList = new ArrayList<>();
    private UserAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentSlideshowBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        RecyclerView recyclerView = binding.usersRecyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new UserAdapter(userList);
        recyclerView.setAdapter(adapter);

        DatabaseReference usersRef = FirebaseDatabase.getInstance(
                "https://iufirebase-878a6-default-rtdb.asia-southeast1.firebasedatabase.app/"
        ).getReference("users");

        usersRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                userList.clear();
                for (DataSnapshot userSnapshot : snapshot.getChildren()) {
                    String name = userSnapshot.getKey();
                    String status = userSnapshot.getValue(String.class);
                    userList.add(new User(name, status));
                }
                // Sort list alphabetically for binary search
                Collections.sort(userList, (a, b) -> a.getUsername().compareToIgnoreCase(b.getUsername()));
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Log.e("Firebase", "Error: " + error.getMessage());
            }
        });

        // Search functionalityyyyy
        binding.searchEditText.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                if (query.isEmpty()) {
                    adapter.updateList(userList); // show full list
                    return;
                }

                int index = binarySearchUser(userList, query);
                if (index >= 0) {
                    // Show matching user only
                    List<User> filtered = new ArrayList<>();
                    filtered.add(userList.get(index));
                    adapter.updateList(filtered);
                } else {
                    adapter.updateList(new ArrayList<>()); // no match
                }
            }
        });

        return root;
    }

    // BINEARY SEARCH FOR USERS
    private int binarySearchUser(List<User> list, String target) {
        int left = 0,right =list.size()- 1;
        while (left <=right) {
            int mid =(left+right) / 2;

            int compare = list.get(mid).getUsername().compareToIgnoreCase(target);

            if (compare == 0) {
                return mid;
            }

            if (compare < 0){
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}