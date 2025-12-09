package com.viewbindingandroid;

import android.graphics.Color;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.viewbindingandroid.databinding.FragmentMyBinding;

import java.util.ArrayList;
import java.util.List;


public class MyFragment extends Fragment {

    private FragmentMyBinding mFragmentBinding;
    private View mView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        mFragmentBinding = FragmentMyBinding.inflate(inflater, container, false);
        mFragmentBinding.tvName.setText("TinCoder Android Java");

        mView = mFragmentBinding.getRoot();

        mFragmentBinding.toolbar.layoutToolbar.setBackgroundColor(Color.YELLOW);

        RecyclerView rcvUser = mFragmentBinding.rcvUser;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mView.getContext());
        rcvUser.setLayoutManager(linearLayoutManager);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(mView.getContext(), DividerItemDecoration.VERTICAL);
        rcvUser.addItemDecoration(dividerItemDecoration);
        UserAdapter userAdapter = new UserAdapter(getListUser());
        rcvUser.setAdapter(userAdapter);
        // Inflate the layout for this fragment

        return mView;
    }

    private List<User> getListUser() {
        List<User> list = new ArrayList<>();
        list.add(new User("User 1"));
        list.add(new User("User 2"));
        list.add(new User("User 3"));
        list.add(new User("User 4"));
        list.add(new User("User 5"));
        return list;
    }
}