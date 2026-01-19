package com.example.moduleaccessdemo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ModuleItemAdapter extends RecyclerView.Adapter<ModuleItemAdapter.ModuleVH> {

    public interface OnModuleClickListener {
        void onModuleClick(Module module);
    }

    private final List<Module> modules = new ArrayList<>();
    private final OnModuleClickListener listener;

    public ModuleItemAdapter(OnModuleClickListener listener) {
        this.listener = listener;
    }

    public void setModules(List<Module> list) {
        modules.clear();
        if (list != null) modules.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ModuleVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.custom_items_module, parent, false);
        return new ModuleVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ModuleVH holder, int position) {
        Module module = modules.get(position);
        holder.tvTitle.setText(module.getTitle());
        holder.tvStatus.setText("Tap to check access");

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onModuleClick(module);
        });
    }

    @Override
    public int getItemCount() {
        return modules.size();
    }

    static class ModuleVH extends RecyclerView.ViewHolder {
        TextView tvTitle, tvStatus;

        public ModuleVH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvModuleTitle);
            tvStatus = itemView.findViewById(R.id.tvModuleStatus);
        }
    }
}
