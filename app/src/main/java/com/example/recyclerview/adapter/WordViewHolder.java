package com.example.recyclerview.adapter;

import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclerview.R;

public class WordViewHolder extends RecyclerView.ViewHolder {
    public final TextView wordItemView;
    final WordListAdapter mAdapter;
    public WordViewHolder(View itemView, WordListAdapter adapter) {
        super(itemView);
        wordItemView = itemView.findViewById(R.id.word_title);
        this.mAdapter = adapter;
    }
}
