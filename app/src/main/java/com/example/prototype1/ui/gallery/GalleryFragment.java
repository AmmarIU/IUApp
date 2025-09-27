package com.example.prototype1.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.prototype1.databinding.FragmentGalleryBinding;

public class GalleryFragment extends Fragment {
    private FragmentGalleryBinding binding;

    // DAAAATA STRUCTURE - QUEUEUEUEUEUEUEUe
    class Queue {
        int size = 5;
        int front,rear;
        int items[] = new int[size];

        Queue(){
            front = -1;
            rear = -1;
        }
        boolean isfull() {
            if (rear == size - 1) {
                return true;
            }
            return false;
        }
        void enQueue(int element) {
            if(isfull()){
                System.out.println("Queue is full");
            }
            else{
                if(front == -1){
                    front = 0;
                }
                rear++;
                items[rear] = element;
                System.out.println("Inserted " + element);
            }
        }

    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        GalleryViewModel galleryViewModel =
                new ViewModelProvider(this).get(GalleryViewModel.class);

        Queue q = new Queue();


        // binding
        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        // BUTT 1
        binding.joinBtn1.setOnClickListener(v -> {
            binding.joinBtn1.setEnabled(false);
            binding.joinBtn1.setBackgroundColor(getResources().getColor(android.R.color.darker_gray)); // gray background
            binding.joinBtn1.setTextColor(getResources().getColor(android.R.color.white)); // white text
            q.enQueue(1);

        });

        //butt 2
        binding.joinBtn2.setOnClickListener(v -> {
            binding.joinBtn2.setEnabled(false);
            binding.joinBtn2.setBackgroundColor(getResources().getColor(android.R.color.darker_gray)); // make it gray
            binding.joinBtn2.setTextColor(getResources().getColor(android.R.color.white)); // make it white
            q.enQueue(1);
        });
        //butt 3
        binding.joinBtn3.setOnClickListener(v -> {
            binding.joinBtn3.setEnabled(false);
            binding.joinBtn3.setBackgroundColor(getResources().getColor(android.R.color.darker_gray)); // gray background
            binding.joinBtn3.setTextColor(getResources().getColor(android.R.color.white)); // white text
            q.enQueue(1);
        });
        //butt 4
        binding.joinBtn4.setOnClickListener(v -> {
            binding.joinBtn4.setEnabled(false);
            binding.joinBtn4.setBackgroundColor(getResources().getColor(android.R.color.darker_gray)); // gray background
            binding.joinBtn4.setTextColor(getResources().getColor(android.R.color.white)); // white text
            q.enQueue(1);
        });

        galleryViewModel.getText().observe(getViewLifecycleOwner(), text -> {
        });

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
