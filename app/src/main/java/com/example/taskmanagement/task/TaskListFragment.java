
package com.example.taskmanagement.task;

import static android.content.ContentValues.TAG;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import androidx.core.view.GravityCompat;
import androidx.databinding.Observable;
import androidx.databinding.ObservableList;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.Category;
import com.example.taskmanagement.CategoryRepository;
import com.example.taskmanagement.CategoryViewModel;
import com.example.taskmanagement.MyBaseFragment;
import com.example.taskmanagement.Periority;
import com.example.taskmanagement.PeriorityRepository;
import com.example.taskmanagement.PeriorityViewModel;
import com.example.taskmanagement.PriorityRepository;
import com.example.taskmanagement.R;
import com.example.taskmanagement.Status;
import com.example.taskmanagement.StatusRepository;
import com.example.taskmanagement.StatusViewModel;
import com.example.taskmanagement.TaskRepository;
import com.example.taskmanagement.TaskViewModel;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentTaskListBinding;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.project.Project;
import com.example.taskmanagement.project.ProjectRepository;
import com.example.taskmanagement.project.ProjectViewModel;
import com.example.taskmanagement.response.PaginateResponse;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.team.TeamRepository;
import com.example.taskmanagement.team.TeamViewModel;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import com.google.firebase.Timestamp;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TaskListFragment extends MyBaseFragment {
    TaskAdapter taskAdapter;
    List<Task> taskList;

    TaskViewModel taskViewModel;
    String status;
    String id;

    PriorityRepository priorityRepository;
    String startDate;
    String endDate;

    ArrayAdapter<String> statusAdapter;
    List<Status> statusList = new ArrayList<>();
    StatusViewModel statusViewModel;
    List<String> statusName = new ArrayList<>();

    List<Category> categories = new ArrayList<>();
    List<String> categoryName = new ArrayList<>();
    ArrayAdapter<String> categoryAdapter;
    CategoryViewModel categoryViewModel;

    List<Periority> periorities = new ArrayList<>();
    List<String> periorityName = new ArrayList<>();
    ArrayAdapter<String> periorityAdapter;
    PeriorityViewModel periorityViewModel;
    ApiTaskViewModel apiTaskViewModel;
    FragmentTaskListBinding binding;
    int currentPage = 1;
    boolean isLoading = false;
    boolean isLastPage = false;
    CustomMaterialDialogues materialDialogues;
    ProjectViewModel projectViewModel;
    List<Project>projects=new ArrayList<>();
    ArrayAdapter<Project>projectArrayAdapter;
    List<Team>teams=new ArrayList<>();
    ArrayAdapter<Team>teamArrayAdapter;
    TeamViewModel teamViewModel;

    String searchtext=null;
    String filterstatus=null;
    String filterprioirty=null;
    Integer projectid=null;
    Integer teamid=null;







    public TaskListFragment() {
        // Required empty public constructor
    }

    @Override
    public int getFragmentLayout() {
        return R.layout.fragment_task_list;
    }


    @Override
    public void initializeChildView(View view) {
        binding = FragmentTaskListBinding.bind(view);
        ViewModelFactory viewModelFactory = new ViewModelFactory();
        apiTaskViewModel = new ViewModelProvider(this, viewModelFactory).get(ApiTaskViewModel.class);
        Log.d(TAG, "ViewModelCreated  "+apiTaskViewModel);
        Log.d(TAG, "List Size "+apiTaskViewModel.tasks.size());
        materialDialogues = new CustomMaterialDialogues(getContext());
        priorityRepository=new PriorityRepository();
        teamViewModel=new TeamViewModel(new TeamRepository());
        projectViewModel=new ProjectViewModel(new ProjectRepository());
        statusViewModel = new StatusViewModel(new StatusRepository());
        categoryViewModel = new CategoryViewModel(new CategoryRepository());
        periorityViewModel = new PeriorityViewModel(new PeriorityRepository());
//        taskViewModel = new TaskViewModel(new TaskRepository());
        taskList = apiTaskViewModel.tasks;
        taskAdapter = new TaskAdapter(requireContext(), taskList, this);
        ImageView filterBtn = requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);
        binding.taskrecycler.setHasFixedSize(true);
        binding.taskrecycler.setLayoutManager(
                new LinearLayoutManager(requireContext()));
        binding.taskrecycler.setAdapter(taskAdapter);
apiTaskViewModel.isLoading.addOnPropertyChangedCallback(new Observable.OnPropertyChangedCallback() {
    @Override
    public void onPropertyChanged(Observable sender, int propertyId) {
        if (Boolean.TRUE.equals(apiTaskViewModel.isLoading.get())) {
            showProgressBar();
        } else {
            hideProgressBar();
        }
    }
});
        apiTaskViewModel.tasks.addOnListChangedCallback(
                new ObservableList.OnListChangedCallback<ObservableList<Task>>() {

                    @Override
                    public void onChanged(ObservableList<Task> sender) {


                        notifyList();
                    }

                    @Override
                    public void onItemRangeChanged(
                            ObservableList<Task> sender, int positionStart, int itemCount) {
                        taskAdapter.notifyItemRangeChanged(positionStart, itemCount);
                    }

                    @Override
                    public void onItemRangeInserted(
                            ObservableList<Task> sender, int positionStart, int itemCount) {
                        taskAdapter.notifyItemRangeInserted(positionStart, itemCount);
                    }

                    @Override
                    public void onItemRangeMoved(
                            ObservableList<Task> sender, int fromPosition,
                            int toPosition, int itemCount) {
                        taskAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onItemRangeRemoved(
                            ObservableList<Task> sender, int positionStart, int itemCount) {
                        taskAdapter.notifyItemRangeRemoved(positionStart, itemCount);
                    }
                });





        binding.taskrecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                if (dy > 0) {
                    LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                    if (layoutManager != null) {
                        int visibleitem = layoutManager.getChildCount();
                        int totalitem = layoutManager.getItemCount();
                        int firstvisibleitem = layoutManager.findFirstVisibleItemPosition();
                        if (!isLoading && !isLastPage &&
                                (visibleitem + firstvisibleitem >= totalitem)) {

                            TaskLoad();
                        }
                    }
                }
            }
        });

        //  filterBtn.setVisibility(View.VISIBLE);
        Bundle bundle = getArguments();

        if (bundle != null) {
            id = bundle.getString("statusId");
            status = bundle.getString("status");
        }
        if (!apiTaskViewModel.tasks.isEmpty()) {
            notifyList();

        }else{
            loadTasks();

        }





        teamArrayAdapter=new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item,teams);
        teamArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.teamspinner.setAdapter(teamArrayAdapter);
        teamViewModel.getTeamList(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                teams.clear();
                teams.add(new Team(-1,"Select Team"));
                teams.addAll(data);
                teamArrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String message) {

            }
        });

        projectArrayAdapter=new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item,projects);
        projectArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.projectSpinner.setAdapter(projectArrayAdapter);
        projectViewModel.getProjectList(new ApiResponseCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> data, String message) {
                projects.add(new Project(-1,"Select Project"));
                projects.addAll(data);
                projectArrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String message) {

            }
        });

        statusName.add("Select Status");
        statusName.add("Draft");
        statusName.add("Assigned");
        statusName.add("In Progress");
        statusName.add("In Review");
        statusName.add("Changes Requested");
        statusName.add("Completed");
        statusName.add("Closed");
        statusName.add("On Hold");
        statusName.add("Cancelled");


        statusAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_item, statusName);

        statusAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.spinner.setAdapter(statusAdapter);

       // statusViewModel.getList(new ResponseCallback<List<Status>>() {
         //   @Override
           // public void onSuccess(List<Status> data, String message) {
             //   if (!isAdded()) return;

               // statusList.clear();
               // statusList.addAll(data);

               // statusName.clear();
               // statusName.add("Status");

              //  for (Status item : data) {
                //    statusName.add(item.getName());
              //  }

                //statusAdapter.notifyDataSetChanged();
          //  }

           // @Override
           // public void onError(String message) {
            //    Log.e("StatusList", message);
           // }
      //  });
        taskAdapter.setOnDeletBtnClick(new TaskAdapter.OnDeletBtnClick() {
            @Override
            public void onClick(String taskID, int position) {

                materialDialogues.confirmationDialogue("Are you sure you want to delete this item?", yes -> {
                    apiTaskViewModel.delettask(taskID, new ApiResponseCallback<Task>() {
                        @Override
                        public void onSuccess(Task data, String message) {
                            taskList.remove(position);
                            taskAdapter.notifyItemRemoved(position);
                            Toast.makeText(getContext(), "" + message, Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String message) {
                            materialDialogues.ErrorDialogue(message);
                        }
                    });
                }, no -> {

                });

            }
        });

        categoryName.clear();
        categoryName.add("Category");

        categoryAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                categoryName);

        categoryAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

     //   binding.categoryspiner.setAdapter(categoryAdapter);

     //   categoryViewModel.getList(new ResponseCallback<List<Category>>() {
       //     @Override
         //   public void onSuccess(List<Category> data, String message) {
           //     if (!isAdded()) return;

             //   categories.clear();
             //   categories.addAll(data);

               // categoryName.clear();
               // categoryName.add("Category");

               // for (Category item : data) {
                //    categoryName.add(item.getName());
              //  }

                //categoryAdapter.notifyDataSetChanged();
          //  }

           // @Override
          //  public void onError(String message) {

            //    materialDialogues.ErrorDialogue(message);
         ////   }
       // });

        periorityName.clear();
        periorityName.add("Priority");

        periorityAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                periorityName);

        periorityAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        binding.periorityspiner.setAdapter(periorityAdapter);

        periorityName.clear();
        periorityName.add("Priority");

        periorityAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                periorityName
        );

        periorityAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.periorityspiner.setAdapter(periorityAdapter);

        priorityRepository.getPriority(new ResponseCallback<List<String>>() {
            @Override
            public void onSuccess(List<String> data, String message) {

                if (!isAdded()) return;

                periorityName.clear();
                periorityName.addAll(data);

                periorityAdapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String message) {
                if (!isAdded()) return;
                materialDialogues.ErrorDialogue(message);
            }
        });


        //  filterBtn.setOnClickListener(v -> {

        //    binding.filterDrawer.openDrawer(GravityCompat.END);

        // });


      //  binding.selectDate.setOnClickListener(new View.OnClickListener() {
        //    @Override
          //  public void onClick(View v) {
            //    MaterialDatePicker<Pair<Long, Long>> materialDatePicker = MaterialDatePicker.Builder.dateRangePicker().build();
              //  materialDatePicker.addOnPositiveButtonClickListener(new MaterialPickerOnPositiveButtonClickListener<Pair<Long, Long>>() {
                //    @Override
                  //  public void onPositiveButtonClick(Pair<Long, Long> longLongPair) {
                    //    Long firstDate = longLongPair.first;
                      //  Long lastDate = longLongPair.second;
                        //SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                      //  startDate = (sdf.format(new Date(firstDate)));
                       // endDate = (sdf.format(new Date(lastDate)));
                       // binding.selectDate.setText(startDate + "  " + endDate);
                  //  }
              //  });
            //    materialDatePicker.show(getParentFragmentManager(), "");
           // }
       // });


        binding.applybtn.setOnClickListener(v -> {

            // Search text
            searchtext = binding.taskfilter.getEditText()
                    .getText().toString().trim();

            if (searchtext.isEmpty()) {
                searchtext = null;
            }

            // Status
            filterstatus = null;

            if (binding.spinner.getSelectedItemPosition() > 0) {

                String selectedStatus =
                        binding.spinner.getSelectedItem().toString();

                filterstatus = selectedStatus.trim()
                        .toLowerCase(Locale.ROOT)
                        .replace(" ", "_");
            }

            // Priority
            filterprioirty = null;

            if (binding.periorityspiner.getSelectedItemPosition() > 0) {

                String selectedPriority =
                        binding.periorityspiner.getSelectedItem().toString();

                filterprioirty = selectedPriority.trim()
                        .toLowerCase(Locale.ROOT);
            }

            // Project ID
            projectid = null;

            if (binding.projectSpinner.getSelectedItemPosition() > 0) {

                Project selectedProject = projects.get(
                        binding.projectSpinner.getSelectedItemPosition()
                );

                projectid = selectedProject.getId();
            }

            // Team ID
            teamid = null;

            if (binding.teamspinner.getSelectedItemPosition() > 0) {

                Team selectedTeam = teams.get(
                        binding.teamspinner.getSelectedItemPosition()
                );

                teamid = selectedTeam.getId();
            }
            currentPage = 1;
            isLastPage = false;
            isLoading = false;


            taskList.clear();





            TaskLoad();
            binding.filterDrawer.closeDrawer(GravityCompat.END);
            binding.taskfilter.getEditText().setText("");

        });

         //   if (binding.categoryspiner.getSelectedItemPosition() > 0) {
           //     String selectedCategory =
             //           binding.categoryspiner.getSelectedItem().toString();

            //    for (Category item : categories) {
              //      if (selectedCategory.equals(item.getName())) {
                //        categoryId = item.getId();
                  //      break;
                  //  }
              //  }
          //  }




         //   Timestamp startTimestamp = null;
           // Timestamp endTimestamp = null;

            //if (startDate != null) {

              //  startTimestamp = new Timestamp(new Date(startDate));
          //  }
           // if (endDate != null) {
             //   endTimestamp = new Timestamp(new Date(endDate));
           // }


        //    taskViewModel.getTaskByFilter(
          //          statusId,
            //        categoryId,
              //      periorityId,
                //    startTimestamp,
                  //  endTimestamp,
                   // new ResponseCallback<List<Task>>() {
                     //   @Override
                       // public void onSuccess(List<Task> data, String message) {
                         //   if (!isAdded()) return;


                         //   taskList.clear();
                           // taskList.addAll(data);
                          //  taskAdapter.notifyDataSetChanged();

                         //   binding.filterDrawer.closeDrawer(GravityCompat.END);
                       // }

                       // @Override
                       // public void onError(String message) {
                         //   materialDialogues.ErrorDialogue(message);
                           // if (!isAdded()) return;


                           // materialDialogues.ErrorDialogue(message);

                       // }
                   // });





        taskAdapter.setOnTaskClick(position -> {
            if (position < 0 || position >= taskList.size()) return;


        });

        binding.taskbtn.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction().replace(R.id.fragmentContainer, new TaskFragment())
                    .addToBackStack(null)
                    .commit();
        });


    }

    private void notifyList() {

        taskAdapter.notifyDataSetChanged();
    }

    private void loadTasks() {
        if (id != null && !id.isEmpty()) {

            binding.taskbtn.setVisibility(View.GONE);

            taskViewModel.getTaskByStatus(
                    id,
                    new ResponseCallback<List<Task>>() {
                        @Override
                        public void onSuccess(List<Task> data, String message) {
                            if (!isAdded()) return;


                            taskList.clear();
                            taskList.addAll(data);
                            taskAdapter.notifyDataSetChanged();
                        }

                        @Override
                        public void onError(String message) {
                            materialDialogues.ErrorDialogue(message);
                            if (!isAdded()) return;


                            Log.e("getTaskByStatus", message);

                            Toast.makeText(requireContext(),
                                    message, Toast.LENGTH_SHORT).show();
                        }
                    });

        } else if (status != null && !status.isEmpty()) {

            binding.taskbtn.setVisibility(View.GONE);

            taskViewModel.getTaskByStatus(
                    status,
                    new ResponseCallback<List<Task>>() {
                        @Override
                        public void onSuccess(List<Task> data, String message) {
                            if (!isAdded()) return;


                            taskList.clear();
                            taskList.addAll(data);
                            taskAdapter.notifyDataSetChanged();

                            binding.taskrecycler.addOnScrollListener(new RecyclerView.OnScrollListener() {
                                @Override
                                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                                    super.onScrolled(recyclerView, dx, dy);
                                }
                            });
                        }

                        @Override
                        public void onError(String message) {
                            materialDialogues.ErrorDialogue(message);
                            if (!isAdded()) return;


                            Toast.makeText(requireContext(),
                                    message, Toast.LENGTH_SHORT).show();
                        }
                    });

        } else {
            currentPage = 1;
            isLoading = false;
            isLastPage = false;

            taskAdapter.notifyDataSetChanged();
            TaskLoad();
            //    binding.taskbtn.setVisibility(View.VISIBLE);
            //  apiTaskViewModel.getTask(new ResponseCallback<>() {
            //    @Override
            //  public void onSuccess(PaginateResponse<Task> data, String message) {
//
            //                  binding.Loader.setVisibility(View.GONE);
            //taskList.clear();

//                    JsonArray array = jsonReader.getAsJsonArray("data");
//                    for (JsonElement jsonElement : array) {
//                        Task task = new Gson().fromJson(jsonElement, Task.class);
//                        taskList.add(task);
//                    }
            //               taskList.addAll(data.getData());
//
            //                  taskAdapter.notifyDataSetChanged();
            //           }

            //         @Override
            //       public void onError(String message) {
//
            //              }
            //       });
            //   taskViewModel.getTask(
            //         new ResponseCallback<List<Task>>() {
            //           @Override
            //         public void onSuccess(List<Task> data, String message) {
            //           if (!isAdded()) return;
//
            //                          Loader.setVisibility(View.GONE);
            //                       taskList.clear();
            //                     taskList.addAll(data);
            //                   taskAdapter.notifyDataSetChanged();
            //             }
//
            //                      @Override
            //                   public void onError(String message) {
            //                     if (!isAdded()) return;

            //                   Loader.setVisibility(View.GONE);
            //                 Toast.makeText(requireContext(),
            //                       message, Toast.LENGTH_SHORT).show();
            //         }
            //   });
        }
    }

    private void TaskLoad() {

        if (isLoading || isLastPage) return;

        isLoading = true;
        showProgressBar();

        apiTaskViewModel.getTasks(currentPage,searchtext,filterstatus,filterprioirty,projectid,teamid, new ApiResponseCallback<List<Task>>() {

            @Override
            public void onSuccess(List<Task> data, String message) {

                if (!isAdded()) return;

                if (data == null || data.isEmpty()) {

                    isLastPage = true;

                } else {

                    currentPage++;
                }

                taskAdapter.notifyDataSetChanged();

                showListMessage(taskList);

                isLoading = false;

                hideListErrorMessage();
            }

            @Override
            public void onError(String message) {

                if (!isAdded()) return;

                ShowListErorMessage(message);

                isLoading = false;

            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.app_name));
    }



}
