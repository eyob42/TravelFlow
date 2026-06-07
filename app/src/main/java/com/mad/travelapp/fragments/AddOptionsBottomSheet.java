package com.mad.travelapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mad.travelapp.databinding.LayoutAddOptionsBinding;

public class AddOptionsBottomSheet extends BottomSheetDialogFragment {
    
    public interface OnOptionClickListener {
        void onOptionClick(int type);
    }
    
    private LayoutAddOptionsBinding binding;
    private OnOptionClickListener listener;
    
    public void setOnOptionClickListener(OnOptionClickListener listener) {
        this.listener = listener;
    }
    
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = LayoutAddOptionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }
    
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        binding.btnAddHotel.setOnClickListener(v -> { if(listener!=null) listener.onOptionClick(0); dismiss(); });
        binding.btnAddTransport.setOnClickListener(v -> { if(listener!=null) listener.onOptionClick(1); dismiss(); });
        binding.btnAddExpense.setOnClickListener(v -> { if(listener!=null) listener.onOptionClick(2); dismiss(); });
        binding.btnAddItinerary.setOnClickListener(v -> { if(listener!=null) listener.onOptionClick(3); dismiss(); });
    }
}
