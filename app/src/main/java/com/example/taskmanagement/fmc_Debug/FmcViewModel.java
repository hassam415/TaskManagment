package com.example.taskmanagement.fmc_Debug;

public class FmcViewModel {
    FmcRepository fmcRepository;

    public FmcViewModel(FmcRepository fmcRepository) {
        this.fmcRepository = fmcRepository;
    }
    public void getList(FmcRepository.CallBack callBack){
        fmcRepository.getFmcList(callBack);
    }
}
