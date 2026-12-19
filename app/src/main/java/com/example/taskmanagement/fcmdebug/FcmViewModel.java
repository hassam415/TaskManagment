package com.example.taskmanagement.fcmdebug;

public class FcmViewModel {
    FcmRepository fmcRepository;

    public FcmViewModel(FcmRepository fmcRepository) {
        this.fmcRepository = fmcRepository;
    }
    public void getList(FcmRepository.CallBack callBack){
        fmcRepository.getFmcList(callBack);
    }
}
