package com.example.taskmanagement.dashboard;

import static android.content.ContentValues.TAG;

import android.os.Bundle;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.MyApplication;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.fcmdebug.FcmEntity;
import com.example.taskmanagement.fcmdebug.FcmRepository;
import com.example.taskmanagement.fcmdebug.FcmViewModel;
import com.example.taskmanagement.report.PriorityDistribution;
import com.example.taskmanagement.R;
import com.example.taskmanagement.report.ReviewAdapter;
import com.example.taskmanagement.Status;
import com.example.taskmanagement.StatusDistribution;
import com.example.taskmanagement.StatusViewModel;
import com.example.taskmanagement.team.TeamWorkLoad;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.databinding.FragmentDashboardBinding;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;


public class DashboardFragment extends Fragment  {
    FragmentDashboardBinding  fragmentDashboardBinding;
ActionBarDrawerToggle toggle;
NavigationView navigation;
DashboardAdapter dashboardAdapter;
List<Status>statusList=new ArrayList<>();
DashboardViewModel dashboardViewModel;
DeadlineListAdapter deadlineListAdapter;
WorkLoadAdapter workLoadAdapter;
List<TeamWorkLoad>teamWorkLoadList=new ArrayList<>();
List<UpcomingDeadLine>upcomingDeadLines=new ArrayList<>();
ReviewAdapter reviewAdapter;
List<Review>reviewList=new ArrayList<>();
StatusViewModel statusViewModel;
CustomMaterialDialogues materialDialogues;
    public DashboardFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        fragmentDashboardBinding=FragmentDashboardBinding.inflate(inflater,container,false);


        ImageView filterBtn=requireActivity().findViewById(R.id.filterBtn);
        materialDialogues=new CustomMaterialDialogues(getContext());
        FcmViewModel fmcViewModel=new FcmViewModel(new FcmRepository(MyApplication.getInstance().getDatabase().fmcDAO()));
        filterBtn.setVisibility(View.GONE);
//fragmentDashboardBinding.dashboardrecyler.setHasFixedSize(true);
//fragmentDashboardBinding.dashboardrecyler.setLayoutManager(new GridLayoutManager(getContext(),2));
//dashboardAdapter=new DashboardAdapter(getContext(),statusList);
//fragmentDashboardBinding.dashboardrecyler.setAdapter(dashboardAdapter);
//statusViewModel=new StatusViewModel(new StatusRepository());
//filterBtn.setVisibility(View.GONE);
       dashboardViewModel=new DashboardViewModel(new DashboardRepository(getContext()));
       fragmentDashboardBinding.deadlineList.setHasFixedSize(true);
       fragmentDashboardBinding.deadlineList.setLayoutManager(new LinearLayoutManager(getContext()));
        deadlineListAdapter=new DeadlineListAdapter(getContext(),upcomingDeadLines);
        fragmentDashboardBinding.deadlineList.setAdapter(deadlineListAdapter);
        fragmentDashboardBinding.teamrecyler.setHasFixedSize(true);
fragmentDashboardBinding.teamrecyler.setLayoutManager(new LinearLayoutManager(getContext()));
workLoadAdapter=new WorkLoadAdapter(getContext(),teamWorkLoadList);
fragmentDashboardBinding.teamrecyler.setAdapter(workLoadAdapter);
fragmentDashboardBinding.reviewrecycler.setHasFixedSize(true);
fragmentDashboardBinding.reviewrecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        reviewAdapter=new ReviewAdapter(getContext(),reviewList);
fragmentDashboardBinding.reviewrecycler.setAdapter(reviewAdapter);
fmcViewModel.getList(new FcmRepository.CallBack() {
    @Override
    public void Onresult(List<FcmEntity> list) {
        Log.d(TAG, "Onresult: "+list.size());
        for (FcmEntity fmcEntity:list){
            Log.d(TAG, "title "+fmcEntity.getTitle());
            Log.d(TAG, "body "+fmcEntity.getBody());
        }
    }
});
    //   dashboardViewModel.getTotalTask(new ResponseCallback<Integer>() {
      //     @Override
        //   public void onSuccess(Integer data, String message) {
            //   fragmentDashboardBinding.taskcount.setText(String.valueOf(data));
         //  }

           //@Override
         //  public void onError(String message) {

         //  }
     //  });
      // dashboardViewModel.getTotalUser(new ResponseCallback<Integer>() {
        //   @Override
          // public void onSuccess(Integer data, String message) {
              // fragmentDashboardBinding.usercount.setText(String.valueOf(data));
          // }

         //  @Override
         //  public void onError(String message) {

         //  }
      // });


      //  statusViewModel.getList(new ResponseCallback<List<Status>>() {
        //    @Override
          //  public void onSuccess(List<Status> data, String message) {

            //    statusList.clear();
              //  statusList.addAll(data);
                //dashboardAdapter.notifyDataSetChanged();

               // for (Status status : data) {

               //     dashboardViewModel.getStatus(
                 //           status.getId(),
                   //         new ResponseCallback<Integer>() {
                     //           @Override
                       //         public void onSuccess(Integer count, String message) {

                         //           dashboardAdapter.setTaskCount(status.getId(), count);
                           //     }

                             //   @Override
                               // public void onError(String message) {

                             //   }
                          //  }
                 //   );
              //  }
            //}

       //     @Override
         //   public void onError(String message) {
           // }
       // });

dashboardViewModel.getTaskByApi(new ApiResponseCallback<DashboardData>() {
    @Override
    public void onSuccess(DashboardData data, String message) {
        fragmentDashboardBinding.completionRate.setText(data.getDashboardOverView().completion_rate + "%");
        fragmentDashboardBinding.taskCount.setText(data.getDashboardOverView().getTotaltask());
        fragmentDashboardBinding.pendingCount.setText(data.getDashboardOverView().getInreview());
        fragmentDashboardBinding.completcount.setText(data.getDashboardOverView().getComplete());
        fragmentDashboardBinding.dueCount.setText(data.getDashboardOverView().getOverDue());
        fragmentDashboardBinding.draftCount.setText(data.getStatusDistribution().getDraft().count);
        fragmentDashboardBinding.assignedCount.setText(data.getStatusDistribution().getAssigned().count);
        fragmentDashboardBinding.inProgressCount.setText(data.getStatusDistribution().getInProgress().count);
        fragmentDashboardBinding.onHoldCount.setText(data.getStatusDistribution().getOnHold().count);
        fragmentDashboardBinding.inReviewCount.setText(data.getStatusDistribution().getInReview().count);
        fragmentDashboardBinding.velocityCount.setText(data.getDashboardOverView().getCompletion_rate()+"% velocity");
        fragmentDashboardBinding.changesRequestedCount.setText(data.getStatusDistribution().getChangesRequested().count);
        fragmentDashboardBinding.completedStatusCount.setText(data.getStatusDistribution().getCompleted().count);
        fragmentDashboardBinding.cancelledCount.setText(data.getStatusDistribution().getCancelled().count);
        fragmentDashboardBinding.lowTaskCount.setText(data.getPriorityDistribution().getLow().count + "tasks");
        fragmentDashboardBinding.normaltaskcount.setText(data.getPriorityDistribution().getNormal().count + "tasks");
        fragmentDashboardBinding.highcount.setText(data.getPriorityDistribution().getHigh().count + "tasks");
        fragmentDashboardBinding.urgentcount.setText(data.getPriorityDistribution().getUrgent().count + "tasks");
        fragmentDashboardBinding.pendingreview.setText(data.getDashboardOverView().getInreview()+"pending");
     //   fragmentDashboardBinding.circularProgress.setProgress(Integer.parseInt(data.getDashboardOverView().getCompletion_rate()));
       // fragmentDashboardBinding.circularProgress.setCenterText(data.getDashboardOverView().getTotaltask());
        StatusDistribution status=data.getStatusDistribution();
        setStatusProgress( Integer.parseInt(status.getDraft().count),
                Integer.parseInt(status.getAssigned().count),
                Integer.parseInt(status.getInProgress().count),
                Integer.parseInt(status.getOnHold().count),
                Integer.parseInt(status.getInReview().count),
                Integer.parseInt(status.getChangesRequested().count),
                Integer.parseInt(status.getCompleted().count),
                Integer.parseInt(status.getCancelled().count));
        int totaltask= Integer.parseInt(data.getDashboardOverView().getTotaltask());
        PriorityDistribution priority = data.priorityDistribution;

        setPriorityProgress(priority, totaltask);
        List<UpcomingDeadLine>deadLines=data.getUpcomingDeadLine();
        upcomingDeadLines.addAll(deadLines);
        deadlineListAdapter.notifyDataSetChanged();
        List<TeamWorkLoad> teamWorkLoad=data.getTeamWorkLoad();
        teamWorkLoadList.addAll(teamWorkLoad);
        workLoadAdapter.notifyDataSetChanged();
        if (data.getReviews()==null){
            fragmentDashboardBinding.reviewCard.setVisibility(View.GONE);
            return;
        }

        List<Review>reviews=data.getReviews();
        if (reviews.isEmpty()){
            fragmentDashboardBinding.reviewCard.setVisibility(View.GONE);
        }else {
            fragmentDashboardBinding.reviewCard.setVisibility(View.VISIBLE);
            reviewList.addAll(reviews);
            reviewAdapter.notifyDataSetChanged();
        }
    }

    @Override
    public void onError(String message) {

    }
});


        return fragmentDashboardBinding.getRoot();

    }

    private void setStatusProgress(
            int draft,
            int assigned,
            int inProgress,
            int onHold,
            int inReview,
            int changesRequested,
            int completed,
            int cancelled) {

        int[] counts = {
                draft,
                assigned,
                inProgress,
                onHold,
                inReview,
                changesRequested,
                completed,
                cancelled
        };

        View[] views = {
                fragmentDashboardBinding.draftview,
                fragmentDashboardBinding.assigneview,
                fragmentDashboardBinding.inprogressView,
                fragmentDashboardBinding.onHoldView,
                fragmentDashboardBinding.InReviewView,
                fragmentDashboardBinding.requestView,
                fragmentDashboardBinding.completView,
                fragmentDashboardBinding.cancelledView
        };

        int total = 0;

        for (int count : counts) {
            total += Math.max(count, 0);
        }

        for (int i = 0; i < counts.length; i++) {

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            0,
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            Math.max(counts[i], 0)
                    );

            views[i].setLayoutParams(params);
        }
    }

    private void setPriorityProgress(PriorityDistribution priority, int totaltask) {

            int low = Integer.parseInt(priority.getLow().count);
            int normal = Integer.parseInt(priority.getNormal().count);
            int high = Integer.parseInt(priority.getHigh().count);
            int urgent = Integer.parseInt(priority.getUrgent().count);

            fragmentDashboardBinding.lowPriorityProgress.setMax(100);
            fragmentDashboardBinding.normalpriority.setMax(100);
            fragmentDashboardBinding.highprioirty.setMax(100);
            fragmentDashboardBinding.urgentprogress.setMax(100);

            fragmentDashboardBinding.lowPriorityProgress.setProgress(
                    totaltask > 0 ? low * 100 / totaltask : 0);

            fragmentDashboardBinding.normalpriority.setProgress(
                    totaltask > 0 ? normal * 100 / totaltask : 0);

            fragmentDashboardBinding.highprioirty.setProgress(
                    totaltask > 0 ? high * 100 / totaltask : 0);

            fragmentDashboardBinding.urgentprogress.setProgress(
                    totaltask > 0 ? urgent * 100 / totaltask : 0);

            fragmentDashboardBinding.lowTaskCount.setText(low + " tasks");
            fragmentDashboardBinding.normaltaskcount.setText(normal + " tasks");
            fragmentDashboardBinding.highcount.setText(high + " tasks");
            fragmentDashboardBinding.urgentcount.setText(urgent + " tasks");
        }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Dashboard));
    }
}

