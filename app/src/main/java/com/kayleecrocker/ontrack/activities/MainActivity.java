package com.kayleecrocker.ontrack.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.bottomnavigation.BottomNavigationItemView;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationBarMenu;
import com.kayleecrocker.ontrack.R;
import com.kayleecrocker.ontrack.views.CustomCurvedBottomNavigationView;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private CustomCurvedBottomNavigationView bottomNavigationView;
    private FloatingActionButton navFab;
    private NavController navController;

    private final Set<Integer> destinationsWithBottomNav =
            new HashSet<>(Arrays.asList(
                    R.id.nav_progress,
                    R.id.nav_tasks,
                    R.id.nav_projects
            ));

    // =============================================================================================
    // Activity lifecycle methods
    // =============================================================================================
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.custom_curved_bottom_navigation_view);
        navFab = findViewById(R.id.fab_nav_tasks);

        NavHostFragment navHostFragment =
                (NavHostFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.nav_host);

        NavController navController =
                navHostFragment.getNavController();

        NavigationUI.setupWithNavController(
                bottomNavigationView,
                navController
        );

        navFab.setOnClickListener(v -> {

            MenuItem tasksItem =
                    bottomNavigationView.getMenu().findItem(R.id.nav_tasks);

            NavigationUI.onNavDestinationSelected(
                    tasksItem,
                    navController
            );
        });

        // Hide/show bottom navigation as needed
        navController.addOnDestinationChangedListener((controller, destination, arguments) -> {

            if (destinationsWithBottomNav.contains(destination.getId())) {
                bottomNavigationView.setVisibility(View.VISIBLE);
                navFab.setVisibility(View.VISIBLE);
            } else {
                bottomNavigationView.setVisibility(View.GONE);
                navFab.setVisibility(View.GONE);
            }
        });


        // Hide android system bottom nav bar
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);

        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());

        controller.hide(WindowInsetsCompat.Type.navigationBars());
        controller.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
    }
}