package com.example.taskmanagement.fmc_Debug;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FmcRepository {
    public FmcDAO fmcDAO;

    public FmcRepository(FmcDAO fmcDAO) {
        this.fmcDAO = fmcDAO;
    }

    ExecutorService executorService= Executors.newSingleThreadExecutor();
  public   interface CallBack{
     void    Onresult(List<Fmc_Entity> list);
    }
    public void getFmcList(CallBack callBack){
        executorService.execute(() -> {
            List<Fmc_Entity>list=fmcDAO.getList();
            callBack.Onresult(list);
        });
    }
}
