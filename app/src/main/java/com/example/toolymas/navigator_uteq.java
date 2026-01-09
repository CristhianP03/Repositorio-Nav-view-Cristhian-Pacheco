package com.example.toolymas;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import androidx.fragment.app.Fragment;

public class navigator_uteq extends AppCompatActivity
        implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_navigator_uteq);

        drawerLayout = findViewById(R.id.drawer_layout);

        // Toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setHomeAsUpIndicator(R.drawable.menu);
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // NavigationView
        NavigationView navView = findViewById(R.id.nav_view);
        navView.setNavigationItemSelectedListener(this);

        // 🚫 NO se carga ningún fragment aquí
        // content_frame queda en blanco
    }

    // MENÚ LATERAL → FRAGMENTS
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {

        Fragment fragment = null;
        boolean fragmentTransaction = false;

        switch (menuItem.getTitle().toString()) {

            case "Cliente":
                fragment = new ClienteFragment();
                fragmentTransaction = true;
                break;

            case "Producto":
                fragment = new ProductoFragment();
                fragmentTransaction = true;
                break;

            case "Proveedor":
                fragment = new ProveedorFragment();
                fragmentTransaction = true;
                break;
        }

        if (fragmentTransaction) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.content_frame, fragment)
                    .commit();

            menuItem.setChecked(true);
            setTitle(menuItem.getTitle());
        }

        drawerLayout.closeDrawers();
        return true;
    }

    // MENÚ SUPERIOR
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == android.R.id.home) {
            drawerLayout.openDrawer(GravityCompat.START);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // FAB
    public void onClickFAB(View view) {
        Snackbar.make(view,
                "Se presionó el FAB",
                Snackbar.LENGTH_LONG).show();
    }
}
