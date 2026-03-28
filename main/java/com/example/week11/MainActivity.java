package com.example.week11;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private TeamRepository teamRepo = new TeamRepository();
    private PlayerRepository playerRepo = new PlayerRepository();
    private MatchRepository matchRepo = new MatchRepository();
    private RecyclerView recyclerView;
    private SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initData();
        setupUI();
    }

    private void initData() {
        DataProvider.createSampleTeams().forEach(teamRepo::add);
        DataProvider.createSamplePlayers().forEach(playerRepo::add);
        DataProvider.createSampleMatches().forEach(matchRepo::add);
    }

    private void setupUI() {
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SimpleAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);

        TabLayout tabLayout = findViewById(R.id.tabLayout);
        tabLayout.addTab(tabLayout.newTab().setText("Teams"));
        tabLayout.addTab(tabLayout.newTab().setText("Players"));
        tabLayout.addTab(tabLayout.newTab().setText("Matches"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                updateList(tab.getPosition(), "");
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        EditText searchBar = findViewById(R.id.searchBar);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateList(tabLayout.getSelectedTabPosition(), s.toString());
            }
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}
        });

        updateList(0, "");
    }

    private void updateList(int tabIndex, String query) {
        List<String> displayList = new ArrayList<>();
        if (tabIndex == 0) {
            teamRepo.filter(t -> t.getName().toLowerCase().contains(query.toLowerCase()))
                    .forEach(t -> displayList.add(t.getName() + " (" + t.getLeague() + ")"));
        } else if (tabIndex == 1) {
            playerRepo.filter(p -> p.getName().toLowerCase().contains(query.toLowerCase()))
                    .forEach(p -> displayList.add(p.getName() + " - " + p.getTeam()));
        } else {
            matchRepo.filter(m -> m.getName().toLowerCase().contains(query.toLowerCase()))
                    .forEach(m -> displayList.add(m.getName()));
        }
        adapter.updateData(displayList);
    }
}