package com.example;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.ui.home.HomeFragment;
import com.example.ui.mine.MineFragment;
import com.example.ui.order.BookingFragment;
import com.example.ui.recommend.RecommendFragment;
import com.example.utils.TokenManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    private final HomeFragment homeFragment = new HomeFragment();
    private final RecommendFragment recommendFragment = new RecommendFragment();
    private final BookingFragment bookingFragment = new BookingFragment();
    private final MineFragment mineFragment = new MineFragment();

    private Fragment activeFragment;
    private final FragmentManager fm = getSupportFragmentManager();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        TokenManager.init(this);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // 初始化 Fragment 容器
        fm.beginTransaction()
            .add(R.id.fragmentContainer, mineFragment, "4").hide(mineFragment)
            .add(R.id.fragmentContainer, bookingFragment, "3").hide(bookingFragment)
            .add(R.id.fragmentContainer, recommendFragment, "2").hide(recommendFragment)
            .add(R.id.fragmentContainer, homeFragment, "1")
            .commit();
        activeFragment = homeFragment;

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment target;
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                target = homeFragment;
            } else if (itemId == R.id.nav_recommend) {
                target = recommendFragment;
            } else if (itemId == R.id.nav_booking) {
                target = bookingFragment;
            } else if (itemId == R.id.nav_mine) {
                target = mineFragment;
            } else {
                return false;
            }

            if (target != activeFragment) {
                fm.beginTransaction().hide(activeFragment).show(target).commit();
                activeFragment = target;
            }
            return true;
        });
    }
}
