package com.example.prototype1;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.example.prototype1.databinding.ActivityMainBinding;
import com.example.prototype1.ui.home.HomeFragment;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private AppBarConfiguration mAppBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // --- Navigation Drawer Header ---
        NavigationView navigationView = findViewById(R.id.nav_view);
        View headerView = navigationView.getHeaderView(0);

        TextView navHeaderEmail = headerView.findViewById(R.id.navHeaderEmail);
        TextView navHeaderName = headerView.findViewById(R.id.navHeaderName);

        String email = getIntent().getStringExtra("email");
        String displayName = email;

        if (email != null && email.contains("@")) {
            String userPart = email.split("@")[0];
            displayName = userPart.contains(".") ? userPart.split("\\.")[0] : userPart;
        }

        navHeaderEmail.setText(email);
        navHeaderName.setText(displayName);

        setSupportActionBar(binding.appBarMain.toolbar);

        DrawerLayout drawer = binding.drawerLayout;

        // --- AppBar Top-Level Destinations ---
        mAppBarConfiguration = new AppBarConfiguration.Builder(
                R.id.nav_home, R.id.nav_gallery, R.id.nav_slideshow)
                .setOpenableLayout(drawer)
                .build();

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);

        // --- FAB Behavior ---
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
            if (destination.getId() == R.id.nav_home || destination.getId() == R.id.nav_gallery) {
                binding.appBarMain.fab.show();

                binding.appBarMain.fab.setOnClickListener(view -> {
                    Fragment currentFragment = getSupportFragmentManager()
                            .findFragmentById(R.id.nav_host_fragment_content_main)
                            .getChildFragmentManager()
                            .getFragments().get(0);

                    if (currentFragment instanceof HomeFragment) {
                        ((HomeFragment) currentFragment).showCreatePostDialog(email);
                    } else {
                        Toast.makeText(this, "Cannot create post here", Toast.LENGTH_SHORT).show();
                    }
                });

            } else {
                binding.appBarMain.fab.hide();
            }
        });

        // --- Setup ActionBar with NavController ---
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);

        final String userDisplayName = displayName;

        // --- Drawer Menu Item Clicks ---
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                navController.navigate(R.id.nav_home);
            } else if (id == R.id.nav_gallery) {
                navController.navigate(R.id.nav_gallery);
            } else if (id == R.id.nav_slideshow) {
                Bundle bundle = new Bundle();
                bundle.putString("displayName", userDisplayName);
                navController.navigate(R.id.nav_slideshow, bundle);
            } else {
                NavigationUI.onNavDestinationSelected(item, navController);
            }
            drawer.close();
            return true;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }
}
