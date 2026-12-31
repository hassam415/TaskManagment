package com.example.taskmanagement.task;

import android.app.DatePickerDialog;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.databinding.ObservableList;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.Category;
import com.example.taskmanagement.CategoryRepository;
import com.example.taskmanagement.CategoryViewModel;
import com.example.taskmanagement.CustomImagView;
import com.example.taskmanagement.Periority;
import com.example.taskmanagement.PeriorityRepository;
import com.example.taskmanagement.PeriorityViewModel;
import com.example.taskmanagement.PriorityRepository;
import com.example.taskmanagement.R;
import com.example.taskmanagement.Status;
import com.example.taskmanagement.StatusApiRepository;
import com.example.taskmanagement.StatusRepository;
import com.example.taskmanagement.StatusViewModel;
import com.example.taskmanagement.TaskRepository;
import com.example.taskmanagement.TaskViewModel;
import com.example.taskmanagement.USerViewModel;
import com.example.taskmanagement.UserRepository;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentTaskBinding;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.project.Project;
import com.example.taskmanagement.project.ProjectRepository;
import com.example.taskmanagement.project.ProjectViewModel;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class TaskFragment extends Fragment {
FragmentTaskBinding binding;


    TaskViewModel taskViewModel;

    USerViewModel uSerViewModel;
    List<User> userList = new ArrayList<>();

    String selectedDate;
    private ActivityResultLauncher<String> gallerLauncher;
    private ActivityResultLauncher<Uri> cameraLauncher;
    private Uri cameraUri;
    CustomImagView customImagView;

    AuthViewModel authViewModel;
    List<String> userListspinner = new ArrayList<>();
    List<Integer> userID = new ArrayList<>();
    ArrayAdapter<User> reiverAdpater;

    List<Team> teamList = new ArrayList<>();
    ArrayAdapter<Team> teamAdapter;
    ArrayAdapter<String> statusAdapter;
    List<Status> statusList = new ArrayList<>();
    StatusViewModel statusViewModel;
    List<String> statusName = new ArrayList<>();
    List<Category> categories = new ArrayList<>();
    List<String> categoryName = new ArrayList<>();
List<Project>projectList=new ArrayList<>();
    ArrayAdapter<String> categoryAdapter;
    CategoryViewModel categoryViewModel;
    List<Periority> periorities = new ArrayList<>();
    List<String> periorityName = new ArrayList<>();
    ArrayAdapter<String> periorityAdapter;
    PeriorityViewModel periorityViewModel;
    ApiTaskViewModel apiTaskViewModel;

    StatusApiRepository statusApiRepository;
    PriorityRepository priorityRepository;
    CategoryApiRepository categoryApiRepository;
    String Due_Date;
    String editCategory;
    String editPriority;
    String editTeam;
    int editReview ,selectedProjectId,getProjecctID;
    String id;
    private ArrayList<Integer> selectedUserAssignes = new ArrayList<>();
    ProjectViewModel projectViewModel;
    CustomMaterialDialogues materialDialogues;
    String dialogueMessage;
    Task task;
    ArrayAdapter<Project>arrayAdapter;
    public TaskFragment() {

    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding=FragmentTaskBinding.inflate(inflater,container,false);


        authViewModel = new AuthViewModel(new AuthRepository());

//customImagView=view.findViewById(R.id.customImageView);
 materialDialogues=new CustomMaterialDialogues(getContext());
        statusApiRepository = new StatusApiRepository();
        priorityRepository = new PriorityRepository();
        categoryApiRepository = new CategoryApiRepository();
        categoryViewModel = new CategoryViewModel(new CategoryRepository());
        periorityViewModel = new PeriorityViewModel(new PeriorityRepository());
        statusViewModel = new StatusViewModel(new StatusRepository());
        taskViewModel = new TaskViewModel(new TaskRepository());
        uSerViewModel = new USerViewModel(new UserRepository());
        ViewModelFactory viewModelFactory=new ViewModelFactory();

        apiTaskViewModel=new ViewModelProvider(this,viewModelFactory).get(ApiTaskViewModel.class);
        projectViewModel=new ViewModelProvider(this,viewModelFactory).get(ProjectViewModel.class);

        binding.projectSpinner.setAdapter(arrayAdapter);
        projectList=projectViewModel.projects;
        arrayAdapter = new ArrayAdapter<>(
                requireContext(),
                R.layout.dropdown,
                projectList);
        binding.projectSpinner.setAdapter(arrayAdapter);
        binding.startDate.setFocusable(false);
        binding.startDate.setClickable(true);

        binding.dueDate.setFocusable(false);
        binding.dueDate.setClickable(true); projectViewModel.projects.addOnListChangedCallback(new ObservableList.OnListChangedCallback() {
            @Override
            public void onChanged(ObservableList sender) {
                arrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeChanged(ObservableList sender, int positionStart, int itemCount) {
                arrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeInserted(ObservableList sender, int positionStart, int itemCount) {
                arrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeMoved(ObservableList sender, int fromPosition, int toPosition, int itemCount) {
                arrayAdapter.notifyDataSetChanged();
            }

            @Override
            public void onItemRangeRemoved(ObservableList sender, int positionStart, int itemCount) {
                arrayAdapter.notifyDataSetChanged();
            }
        });
task=new Task();
binding.setTask(task);
        binding.startDate.setOnClickListener(v -> openDatePicker(true));

        binding.dueDate.setOnClickListener(v -> openDatePicker(false));
        Bundle bundle = getArguments();
        if (bundle != null) {
            id = bundle.getString("taskId");
            if (id != null) {
                task.setTitle(bundle.getString("title"));
                task.setEstimated_hours(bundle.getString("hourss"));
                task.setStart_date(bundle.getString("startDate"));
                task.setDue_date(bundle.getString("dueDate"));
                task.setDescription(bundle.getString("discription"));
               // String titl1e = bundle.getString("title");
               // String discrip = bundle.getString("discription");
                editCategory = bundle.getString("category");
              //  String hourqs = bundle.getString("hourss");
               // String startDatee = bundle.getString("startDate");
               // String dueDatee = bundle.getString("dueDate");
                editReview = bundle.getInt("reviewrID", 0);
                Log.d("REVIEWER_API", "Bundle reviewer: " + editReview);
                editPriority = bundle.getString("priority");
                getProjecctID=bundle.getInt("projectId");
                editTeam = bundle.getString("team");
                selectedUserAssignes =
                        bundle.getIntegerArrayList("assignessId");
             //   binding.title.getEditText().setText(titl1e);

              //  binding.discription.getEditText().setText(discrip);
              //  binding.hours.getEditText().setText(hourqs);
              //  binding.startDate.setText(startDatee);
              //  binding.dueDate.setText(dueDatee);
            }
        }
        reiverAdpater = new ArrayAdapter<User>(getContext(), android.R.layout.simple_spinner_item, userList);
        reiverAdpater.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.revierSpiner.setAdapter(reiverAdpater);
        reiverAdpater = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                userList
        );

        reiverAdpater.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.revierSpiner.setAdapter(reiverAdpater);

        authViewModel.getUserList(new ApiResponseCallback<List<User>>() {

            @Override
            public void onSuccess(List<User> data, String message) {

                userList.clear();
                userList.add(new User("Select Reviewer", 0));
                userList.addAll(data);

                reiverAdpater.notifyDataSetChanged();

                if (editReview != 0) {

                    for (int i = 0; i < userList.size(); i++) {

                        if (userList.get(i).getId() == editReview) {

                            binding.revierSpiner.setSelection(i);
                            break;
                        }
                    }
                }
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });

       // projectViewModel.getProjectList(new ResponseCallback<List<Project>>() {
         //   @Override
           // public void onSuccess(List<Project> data, String message) {

             //   projectList.clear();
               // projectList.addAll(data);

                //for (Project project : projectList) {
                  //  Log.d("PROJECT_CHECK",
                    //        "Project Name: " + project.getName()
                      //              + " | Project ID: " + project.getId());
               // }


        projectViewModel.getProjectList(new ApiResponseCallback<List<Project>>() {
            @Override
            public void onSuccess(List<Project> data, String message) {
                projectList.clear();
                projectList.addAll(data);

                for (Project project : projectList) {
                    if (project.getId() == getProjecctID) {
                        binding.projectSpinner.setText(project.getName(), false);

                        Log.d("PROJECT_CHECK",
                                "EDIT PROJECT FOUND: "
                                        + project.getName()
                                        + " | ID: " + project.getId());
                        break;
                    }
                }
            }

            @Override
            public void onError(String message) {
            }
        });


          //  }

           // @Override
           // public void onError(String message) {
             //   materialDialogues.ErrorDialogue(message);
           // }
       // });
        //    statusName.add("Status");
        //  statusAdapter=new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,statusName);
        // statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //  spinner.setAdapter(statusAdapter);

        //   statusViewModel.getList(new ResponseCallback<List<Status>>() {
        //     @Override
        //   public void onSuccess(List<Status> data, String message) {
        //     statusList.clear();
        //   statusList.addAll(data);
        // statusName.clear();
        //   statusName.add("Status");
        // for (Status status:data){
        //   statusName.add(status.getName());

        //   }
        //   statusAdapter.notifyDataSetChanged();
        //  }

        //  @Override
        //  public void onError(String message) {

        // }
        // });
        teamList = new ArrayList<>();

        teamList.add(new Team(-1, "Select Team"));

        teamAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                teamList
        );

        teamAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        binding.team.setAdapter(teamAdapter);
        apiTaskViewModel.getTeam(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {

                teamList.clear();
                teamList.add(new Team(-1, "Select Team"));

                teamList.addAll(data);

                teamAdapter.notifyDataSetChanged();

                // Edit ke waqt previously selected team set karna
                if (editTeam != null) {

                    for (int i = 0; i < teamList.size(); i++) {

                        Team item = teamList.get(i);

                        if (item.getName().trim().equalsIgnoreCase(editTeam.trim()) ) {
                            binding.team.setSelection(i);
                            break;
                        }
                    }
                }
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
                Log.e("TEAM_API", "Error: " + message);
            }
        });
        //  statusApiRepository.getStatusList(new ResponseCallback<List<String>>() {
        //    @Override
        //  public void onSuccess(List<String> data, String message) {

        //    statusAdapter=new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,data);
        //   statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //  spinner.setAdapter(statusAdapter);
        //   }

        //   @Override
        // public void onError(String message) {

        //  }
        // });
        categoryApiRepository.getCategoryList(new ResponseCallback<List<String>>() {

            @Override
            public void onSuccess(List<String> data, String message) {

                categoryAdapter = new ArrayAdapter<>(
                        requireContext(),
                        android.R.layout.simple_spinner_item,
                        data
                );

                categoryAdapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                binding.categoryspinner.setAdapter(categoryAdapter);

                // Adapter load hone ke baad category select karo
                if (editCategory != null) {

                    boolean found = false;

                    for (int i = 0; i < data.size(); i++) {

                        String item = data.get(i);

                        if (item != null &&
                                item.trim().equalsIgnoreCase(editCategory.trim())) {

                            binding.categoryspinner.setSelection(i);
                            found = true;

                            Log.d("EDIT_TASK",
                                    "Category selected: " + item
                                            + ", position: " + i);
                            break;
                        }
                    }

                    if (!found) {
                        Log.e("EDIT_TASK",
                                "Category list mein nahi mili: " + editCategory);
                        Log.d("EDIT_TASK", "Available categories: " + data);
                    }
                }
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);

                Log.e("CATEGORY_API", "Error: " + message);
            }
        });
//        categoryName.add("Category");
        //      categoryAdapter=new ArrayAdapter<>(getContext(),android.R.layout.simple_spinner_item,categoryName);
        //    categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //  categoryspinner.setAdapter(categoryAdapter);
        //   categoryViewModel.getList(new ResponseCallback<List<Category>>() {
        //     @Override
        //   public void onSuccess(List<Category> data, String message) {
        //     categories.clear();
        //   categories.addAll(data);
        // for (Category category:data){
        //   categoryName.add(category.getName());

        //    }
        //  categoryAdapter.notifyDataSetChanged();
        //   }

        // @Override
        //  public void onError(String message) {

        //  }
        //  });

        //    periorityName.add("Periority");
        //  periorityAdapter=new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,periorityName);
        //   periorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // periorityspinner.setAdapter(periorityAdapter);
        //  periorityViewModel.getList(new ResponseCallback<List<Periority>>() {
        //    @Override
        //  public void onSuccess(List<Periority> data, String message) {
        //    periorities.clear();
        //  periorities.addAll(data);
        //for (Periority periority:data){
        //  periorityName.add(periority.getName());
        //   }
        //  periorityAdapter.notifyDataSetChanged();
        //  }

        //  @Override
        //public void onError(String message) {

        //  }
        // });
        priorityRepository.getPriority(new ResponseCallback<List<String>>() {
            @Override
            public void onSuccess(List<String> data, String message) {
                periorityAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, data);
                periorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                binding.periorityspinner.setAdapter(periorityAdapter);
                if (editPriority != null) {
                    for (int i = 0; i < data.size(); i++) {
                        String item = data.get(i);
                        if (item != null &&
                                item.trim().equalsIgnoreCase(editPriority.trim())) {

                            binding.periorityspinner.setSelection(i);
                        }
                    }
                }
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });
        cameraLauncher = registerForActivityResult(new ActivityResultContracts.TakePicture(), result -> {
            if (result && cameraUri != null) {
               // customImagView.uriList.add(cameraUri.toString());
                customImagView.imageAdpter.notifyDataSetChanged();
            }
        });
        //     customImagView.setOnCameraClick(() -> {

        //       ContentValues values = new ContentValues();

        //     values.put(
        //           MediaStore.Images.Media.DISPLAY_NAME,
        //         "task_" + System.currentTimeMillis() + ".jpg"
        //   );

        //  values.put(
        //        MediaStore.Images.Media.MIME_TYPE,
        //      "image/jpeg"
        //   );

        // cameraUri = requireContext()
        //       .getContentResolver()
        //     .insert(
        //           MediaStore.Images.Media.EXTERNAL_CONTENT_URI,
        //         values
        //  );

        //  if (cameraUri != null) {
        //    cameraLauncher.launch(cameraUri);
        //  }
        //  });
        //gallerLauncher = registerForActivityResult(
        //      new ActivityResultContracts.GetMultipleContents(),
        //    uris -> {

        //      if (uris != null) {

        //        customImagView.uriList.clear();
        //      for (Uri uri:uris){
        //        customImagView.uriList.add(uri.toString());
        //  }


        //customImagView.imageAdpter.notifyDataSetChanged();
        //  }
        //  }
        //  );
        //customImagView.setOnGallerClick(new CustomImagView.OnGallerClick() {
        //  @Override
        //public void onClick() {
        //  gallerLauncher.launch("image/*");
        //  }
        // });
        // uSerViewModel.getUser(new ResponseCallback<List<User>>() {
        //   @Override
        // public void onSuccess(List<User> data, String message) {
        //   userList.clear();
        // customUser.userList.addAll(data);

        //  }

        //  @Override
        //public void onError(String message) {

        //  }
        // });


        authViewModel.getUserList(new ApiResponseCallback<List<User>>() {
            @Override
            public void onSuccess(List<User> data, String message) {
                binding.customUser.setUsers(data);
                binding.customUser.setSelectedUserIds(selectedUserAssignes);
            }

            @Override
            public void onError(String message) {

            }
        });

if (id!=null){
    binding.savebtn.setText("Update");
}
        binding.savebtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title1=task.getTitle();
                String discpt=task.getDescription();
                String estimatTime=task.getEstimated_hours();
               // String title1 = binding.title.getEditText().getText().toString();
              //  String discpt = binding.discription.getEditText().getText().toString();
                String projectname = binding.projectSpinner.getText().toString().trim();

                selectedProjectId = 0;

                for (Project project : projectList) {

                    if (project.getName().equalsIgnoreCase(projectname)) {

                        selectedProjectId = project.getId();

                    }
                }
                        if (title1.isEmpty()) {
                    Toast.makeText(getContext(), " Please Create title ", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (discpt.isEmpty()) {
                    Toast.makeText(getContext(), " Please Create discription ", Toast.LENGTH_SHORT).show();
                    return;
                }

//                String statusPosition = spinner.getSelectedItem().toString();
                String categoryPosition = binding.categoryspinner.getSelectedItem().toString();
                String periorityPosition = binding.periorityspinner.getSelectedItem().toString();

                //     if (statusPosition <= 0) {
                //       Toast.makeText(getContext(), "Please Select Status", Toast.LENGTH_SHORT).show();
                //     return;
                //   }

                // if (categoryPosition <= 0) {
                //   Toast.makeText(getContext(), "Please Select Category", Toast.LENGTH_SHORT).show();
                // return;
                //     }

                //   if (periorityPosition <= 0) {
                //     Toast.makeText(getContext(), "Please Select Periority", Toast.LENGTH_SHORT).show();
                //    return;
                //   }

//                String statusId = statusList.get(statusPosition - 1).getId();
                //              String categoryId = categories.get(categoryPosition - 1).getId();
                //            String periorityId = periorities.get(periorityPosition - 1).getId();

                Team selectedTeam = (Team) binding.team.getSelectedItem();

                if (selectedTeam == null || selectedTeam.getId() == -1) {
                    Toast.makeText(requireContext(),
                            "Please select a team",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int selectedTeamId = selectedTeam.getId();
                User selectedReviewer =
                        (User) binding.revierSpiner.getSelectedItem();

                if (selectedReviewer == null || selectedReviewer.getId() == 0) {
                    Toast.makeText(requireContext(),
                            "Please select a reviewer",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int reviwerID = selectedReviewer.getId();
                Log.d("TEAM_API", "Selected Team ID = " + selectedTeamId);
                Log.d("TEAM_API", "Selected Team Name = " + selectedTeam.getName());


               // String estimatTime = binding.hours.getEditText().getText().toString().trim();
                Log.e("API TASK", "onClick: " + estimatTime);

             //   selectedDate = binding.startDate.getText().toString().trim();
              //  Due_Date = binding.dueDate.getText().toString().trim();
String selectedDate=task.getStart_date();
String Due_Date=task.getDue_date();
                Log.d("TASK_DATE", "Start date before API = " + selectedDate);
                Log.d("TASK_DATE", "Due date before API = " + Due_Date);
                Task taskReq = new Task();
                taskReq.setTitle(title1);
                taskReq.setEstimated_hours(estimatTime);
                taskReq.setDescription(discpt);
                taskReq.setTeamId(selectedTeamId);
                taskReq.setPeriority(periorityPosition);
                taskReq.setCategory(categoryPosition);
                taskReq.setReviewer_id(reviwerID);
                taskReq.setStart_date(selectedDate);
                taskReq.setDue_date(Due_Date);
                taskReq.setProject_id(selectedProjectId);

                Log.d("TASK_API", "Selected priority: "
                        + binding.periorityspinner.getSelectedItem());

                Log.d("TASK_API", "Priority value: "
                        + taskReq.getPeriority());

                List<Integer> selectedUser = binding.customUser.getSelectedUserIds();


                String titleValue =
                        binding.title.getEditText().getText().toString().trim();

                String priorityValue =
                        binding.periorityspinner.getSelectedItem().toString().toLowerCase();

                String descriptionValue =
                        binding.discription.getEditText().getText().toString().trim();

                String dueDateValue =
                        binding.dueDate.getText().toString().trim();
                String startDateValue = binding.startDate.getText().toString().trim();

                UpdateTask request = new UpdateTask(titleValue, descriptionValue, categoryPosition, priorityValue, selectedTeamId, estimatTime, startDateValue, dueDateValue, reviwerID, selectedUser);
                if (id!=null){
                    dialogueMessage="Are you sure you want to update  Task?";

                }else {
                    dialogueMessage="Are you sure you want to create this Task?";
                }
                materialDialogues.confirmationDialogue(dialogueMessage,yes->{
                    if (id != null) {
                        materialDialogues.LoadingDailogue();

                        apiTaskViewModel.updateTask(id, request, new ResponseCallback<Task>() {
                            @Override
                            public void onSuccess(Task data, String message) {

                                materialDialogues.DialogueDismiss();
                                requireActivity().getSupportFragmentManager().popBackStack();
//
                                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                            }

                            @Override
                            public void onError(String message) {
                                materialDialogues.DialogueDismiss();
                                materialDialogues.ErrorDialogue(message);
                            }
                        });

                    } else {

materialDialogues.LoadingDailogue();
                        apiTaskViewModel.creatTask(taskReq, selectedUser, new ResponseCallback<Task>() {
                            @Override
                            public void onSuccess(Task data, String message) {
                                materialDialogues.DialogueDismiss();

                                Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                                requireActivity().getSupportFragmentManager().popBackStack();

                            }

                            @Override
                            public void onError(String message) {
                                materialDialogues.DialogueDismiss();
                                materialDialogues.ErrorDialogue(message);
                            }
                        });
                    }
                },no->{

                });



                //  taskViewModel.saveData(title1, discpt,statusId,categoryId,periorityId,  customUser.list,customImagView.uriList,new ResponseCallback<Task>() {
                //    @Override
                //  public void onSuccess(Task data, String message) {
                //    Loader.setVisibility(View.GONE);
                //  title.getEditText().setText("");
                //    discription.getEditText().setText("");
                //  customUser.selecteduser.clear();
                //    customImagView.uriList.clear();
                //  Toast.makeText(getContext(), "Task is Created", Toast.LENGTH_SHORT).show();

                //    }

                //  @Override
                //    public void onError(String message) {
                //      Loader.setVisibility(View.GONE);
                //   }
                //  });
            }
        });
        return binding.getRoot();

    }

    private void openDatePicker(boolean isStartDate) {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                requireContext(),
                (datePicker, year, month, day) -> {
                    String date = String.format(
                            Locale.US,
                            "%04d-%02d-%02d",
                            year, month + 1, day
                    );

                    if (isStartDate) {
                        selectedDate = date;
                        binding.startDate.setText(date);
                    } else {
                        Due_Date = date;
                        binding.dueDate.setText(date);
                    }

                    Log.d("TASK_DATE", "Start date = " + selectedDate);
                    Log.d("TASK_DATE", "Due date = " + Due_Date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }
    @Override
    public void onResume() {
        super.onResume();
        if (id!=null){
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.updateTask));
        }else {
            ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.Create_New_Task));
        }

    }
}