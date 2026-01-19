package com.example.moduleaccessdemo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class MainViewModel extends ViewModel {

    private final MutableLiveData<ApiResponse> responseLiveData = new MutableLiveData<>();

    private final Repository repository = new Repository();
    private final AccessManager accessManager = new AccessManager();

    public LiveData<ApiResponse> getResponse() {
        return responseLiveData;
    }

    public AccessManager getAccessManager() {
        return accessManager;
    }

    public void loadData() {
        responseLiveData.setValue(repository.getMockResponse());
    }

}
