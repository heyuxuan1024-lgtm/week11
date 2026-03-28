package com.example.week11;

import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private List<Team> items;
    private int position = 0;

    public TeamIterator(List<Team> items) {
        this.items = items;
    }

    @Override
    public boolean hasNext() {
        return position < items.size();
    }

    @Override
    public Team next() {
        return items.get(position++);
    }
}