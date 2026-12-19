package com.example.taskmanagement.fcmdebug;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FcmRepository {
    public FcmDAO fmcDAO;

    public FcmRepository(FcmDAO fmcDAO) {
        this.fmcDAO = fmcDAO;
    }

    ExecutorService executorService= Executors.newSingleThreadExecutor();
  public   interface CallBack{
     void    Onresult(List<FcmEntity> list);
    }
    public void getFmcList(CallBack callBack){
        executorService.execute(() -> {
            List<FcmEntity>list=fmcDAO.getList();
            callBack.Onresult(list);
        });
    }
}
