package com.lusia.zlotemysli;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MysliAdapter  extends RecyclerView.Adapter<MysliAdapter.MysliViewHolder>{
    private ArrayList<Mysli> listaMysli;
    private LayoutInflater inflater;
    public MysliAdapter(Context context, ArrayList<Mysli> listaMysli){
        this.listaMysli = listaMysli;
        this.inflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public MysliViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = inflater.inflate(R.layout.mysli_layout,parent,false);
        return new MysliViewHolder(itemView, this);
    }

    @Override
    public void onBindViewHolder(@NonNull MysliViewHolder holder, int position) {
        holder.textViewMysl.setText(listaMysli.get(position).toString());
    }

    @Override
    public int getItemCount() {
        return listaMysli.size();
    }
    public void dodajMysl(Mysli mysl){
        listaMysli.add(mysl);
        notifyDataSetChanged();
    }

    public class MysliViewHolder extends RecyclerView.ViewHolder{
        TextView textViewMysl;
        ImageView imageView;
        MysliAdapter mysliAdapter;

        public MysliViewHolder(@NonNull View itemView, MysliAdapter adapter) {
            super(itemView);
            mysliAdapter = adapter;
            textViewMysl = itemView.findViewById(R.id.textViewMysl);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}
