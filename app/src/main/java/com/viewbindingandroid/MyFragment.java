package com.viewbindingandroid;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.viewbindingandroid.databinding.FragmentMyBinding;


public class MyFragment extends Fragment {

    private FragmentMyBinding mFragmentBinding;
    private View mView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mFragmentBinding = FragmentMyBinding.inflate(inflater, container, false);
        mFragmentBinding.tvName.setText("TinCoder Android Java");
        // Inflate the layout for this fragment
        mView = mFragmentBinding.getRoot();
        return mView;
    }
}