package com.example.taskmanagement.task;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.icu.text.SimpleDateFormat;
import android.icu.util.TimeZone;
import android.net.ParseException;
import android.net.Uri;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.taskmanagement.AdminActivity;
import com.example.taskmanagement.Category;
import com.example.taskmanagement.CategoryRepository;
import com.example.taskmanagement.CategoryViewModel;
import com.example.taskmanagement.CustomImagView;
import com.example.taskmanagement.Periority;
import com.example.taskmanagement.PeriorityRepository;
import com.example.taskmanagement.PeriorityViewModel;
import com.example.taskmanagement.PhotoZoomActivity;
import com.example.taskmanagement.PriorityRepository;
import com.example.taskmanagement.R;
import com.example.taskmanagement.Status;
import com.example.taskmanagement.StatusApiRepository;
import com.example.taskmanagement.StatusRepository;
import com.example.taskmanagement.StatusViewModel;
import com.example.taskmanagement.TaskRepository;
import com.example.taskmanagement.TaskViewModel;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.customclasses.CustomMaterialDialogues;
import com.example.taskmanagement.databinding.FragmentTaskDisplayBinding;
import com.example.taskmanagement.factory.ViewModelFactory;
import com.example.taskmanagement.timeworkload.ActiveTime;
import com.example.taskmanagement.timeworkload.ManualTimeLogRequest;
import com.example.taskmanagement.timeworkload.ServerClock;
import com.example.taskmanagement.timeworkload.StartTimerRequest;
import com.example.taskmanagement.timeworkload.StopTimeRequest;
import com.example.taskmanagement.timeworkload.TimeAdapter;
import com.example.taskmanagement.timeworkload.TimeLogResponse;
import com.example.taskmanagement.timeworkload.TimeLogs;
import com.example.taskmanagement.timeworkload.TimelogViewModel;
import com.example.taskmanagement.user.AuthRepository;
import com.example.taskmanagement.user.AuthViewModel;
import com.example.taskmanagement.user.User;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;


public class TaskDisplayFragment extends Fragment {

    public static TaskDisplayFragment getInstance(String id){
        TaskDisplayFragment fragment = new TaskDisplayFragment();

        Bundle bundle = new Bundle();
        bundle.putString("Id", id);

        fragment.setArguments(bundle);


        return fragment;
    }
TimeAdapter timeAdapter;
    FragmentTaskDisplayBinding binding;
    TaskViewModel taskViewModel;
    CommentAdapter commentsAdapter;
    List<Comment> commentList = new ArrayList<>();
    String id;
    AuthViewModel authViewModel;
    private Handler timeHandler=new Handler(Looper.getMainLooper());
    private long startTimeMillis=0;
    private boolean isTimerRunning=false;
    CommentViewModel commentsViewModel;
    String startDate;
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
    String statusId;
    String categoryID;
    String periorityId;
    ApiTaskViewModel apiTaskViewModel;
    StatusApiRepository statusApiRepository;
    PriorityRepository priorityRepository;
    CategoryApiRepository categoryApiRepository;
    List<CheckList> checkLists = new ArrayList<>();
    CheckListAdapter checkListAdapter;
    List<Attachement> attachementList = new ArrayList<>();
    List<User> userList = new ArrayList<>();
    List<Integer> integerList = new ArrayList<>();
    List<StatusTransition> transitions = new ArrayList<>();
    CustomMaterialDialogues materialDialogues;
    File selectedFile;
    TimelogViewModel timelogViewModel;
List<TimeLogs>timeLogs=new ArrayList<>();
    ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == Activity.RESULT_OK
                                && result.getData() != null) {

                            Bundle extras = result.getData().getExtras();

                            if (extras != null) {
                                Bitmap bitmap = (Bitmap) extras.get("data");

                                try {
                                    selectedFile = new File(
                                            requireContext().getCacheDir(),
                                            "camera_" + System.currentTimeMillis() + ".jpg"
                                    );

                                    FileOutputStream outputStream =
                                            new FileOutputStream(selectedFile);

                                    bitmap.compress(
                                            Bitmap.CompressFormat.JPEG,
                                            90,
                                            outputStream
                                    );

                                    outputStream.close();

                                    uploadSelectedFile();

                                } catch (Exception e) {
                                    Toast.makeText(getContext(),
                                            e.getMessage(),
                                            Toast.LENGTH_SHORT).show();
                                }
                            }
                        }
                    }
            );

    ActivityResultLauncher<Intent> galleryLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {

                        if (result.getResultCode() == Activity.RESULT_OK
                                && result.getData() != null) {

                            Uri imageUri = result.getData().getData();

                            try {
                                selectedFile = uriToFile(imageUri);
                                uploadSelectedFile();

                            } catch (Exception e) {
                                Toast.makeText(getContext(),
                                        e.getMessage(),
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    }
            );
    private final Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            if (!isTimerRunning || binding == null) {
                return;
            }

            long elapsedMilli = Math.max(0, ServerClock.now() - startTimeMillis);

            int totalSecond = (int) (elapsedMilli / 1000);
            int hours = totalSecond / 3600;
            int minutes = (totalSecond % 3600) / 60;
            int seconds = totalSecond % 60;

            binding.timerCounter.setText(
                    String.format(Locale.getDefault(), "%02d:%02d:%02d",
                            hours, minutes, seconds)
            );

            timeHandler.postDelayed(this, 1000);
        }
    };
    public TaskDisplayFragment() {
        // Required empty public constructor
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        binding = FragmentTaskDisplayBinding.inflate(inflater, container, false);
        statusViewModel = new StatusViewModel(new StatusRepository());
        ViewModelFactory viewModelFactory=new ViewModelFactory();
        timelogViewModel=new ViewModelProvider(this,viewModelFactory).get(TimelogViewModel.class);
        categoryViewModel = new CategoryViewModel(new CategoryRepository());
        binding.checkListReycler.setHasFixedSize(true);
        binding.checkListReycler.setLayoutManager(new LinearLayoutManager(getContext()));
        checkListAdapter = new CheckListAdapter(getContext(), checkLists);
        binding.checkListReycler.setAdapter(checkListAdapter);
        authViewModel = new AuthViewModel(new AuthRepository());
        apiTaskViewModel = new ApiTaskViewModel(new ApiTaskRepository());
        statusApiRepository = new StatusApiRepository();
        binding.timeLogsRecycler.setHasFixedSize(true);
        binding.timeLogsRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        timeAdapter=new TimeAdapter(getContext(),timeLogs);
        binding.timeLogsRecycler.setAdapter(timeAdapter);
        priorityRepository = new PriorityRepository();
        categoryApiRepository = new CategoryApiRepository();
        materialDialogues = new CustomMaterialDialogues(getContext());
        periorityViewModel = new PeriorityViewModel(new PeriorityRepository());
        ImageView filterBtn = requireActivity().findViewById(R.id.filterBtn);
        filterBtn.setVisibility(View.GONE);

        binding.customImage.showLoader();
        binding.customUser.showLoader();

        commentsViewModel = new CommentViewModel(new CommentRepository());
        taskViewModel = new TaskViewModel(new TaskRepository());

        binding.commentRecycler.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.commentRecycler.setNestedScrollingEnabled(false);

        commentsAdapter = new CommentAdapter(getContext(), commentList);
        binding.commentRecycler.setAdapter(commentsAdapter);

        Bundle bundle = getArguments();
        if (bundle != null) {
            id = bundle.getString("Id");
        }
        binding.runningbtn.setVisibility(View.GONE);

timelogViewModel.getTimeLogs(id, new ApiResponseCallback<TimeLogResponse>() {
    @Override
    public void onSuccess(TimeLogResponse data, String message) {
        timeLogs.clear();
        timeLogs.addAll(data.getData());
        timeAdapter.notifyDataSetChanged();
        binding.actualhours.setText("total record efforts :"+data.getActual_hours());
        binding.worklodText.setText("WorkLogs & Time Sheet("+timeLogs.size()+")");
        Log.d("API", "onSuccess: "+data.getActual_hours());
        String actualhours = String.format(Locale.US, "%.2f", data.getActual_hours());
        binding.totalLoggedHours.setText(actualhours);
        ActiveTime activeTime=data.getActive_timer();


        if (activeTime!=null){
            startTimeMillis=convertStartedAtToMillis(activeTime.getStarted_at());
            if (startTimeMillis>0){
                isTimerRunning=true;

                binding.stopBtn.setVisibility(View.VISIBLE);
                binding.runningbtn.setVisibility(View.VISIBLE);
                binding.btnlayout.setVisibility(View.GONE);

                timeHandler.removeCallbacks(timerRunnable);
                timeHandler.post(timerRunnable);
            }else {
                isTimerRunning = false;

                timeHandler.removeCallbacks(timerRunnable);

                binding.timerCounter.setText("00:00:00");

                binding.stopBtn.setVisibility(View.GONE);
                binding.runningbtn.setVisibility(View.GONE);
                binding.btnlayout.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void onError(String message) {
        Log.d("", "onError: "+message);
    }
});

        binding.startTimerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StartTimerRequest startTimerRequest=new StartTimerRequest();
                timelogViewModel.startTime(id, startTimerRequest, new ApiResponseCallback<ActiveTime>() {
                    @Override
                    public void onSuccess(ActiveTime data, String message) {
                        startTimeMillis = convertStartedAtToMillis(data.getStarted_at());
                        Log.d("Timer", "API started_at: " + data.getStarted_at());
                        Log.d("Timer", "started_at=" + data.getStarted_at()
                                + " start=" + startTimeMillis
                                + " now=" + System.currentTimeMillis());
                        isTimerRunning = true;
                        timeHandler.removeCallbacks(timerRunnable);
                        timeHandler.post(timerRunnable);
                        startbtnUi(data.getFormatted_started_at());

                        Log.d("Timer", "Converted time: " + startTimeMillis);
                        Log.d("Timer", "Current time: " + System.currentTimeMillis());
                        Log.d("Timer", "Difference: " +
                                (System.currentTimeMillis() - startTimeMillis));


                    }

                    @Override
                    public void onError(String message) {

                    }
                });

            }
        });
        binding.stopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                StopTimeRequest stopTimeRequest=new StopTimeRequest();
                timelogViewModel.stopTime(id, stopTimeRequest, new ApiResponseCallback<TimeLogs>() {
                    @Override
                    public void onSuccess(TimeLogs data, String message) {


                        isTimerRunning=false;
                        timeHandler.removeCallbacks(timerRunnable);
                        stopbtnUI();
                        timelogViewModel.getTimeLogs(id, new ApiResponseCallback<TimeLogResponse>() {
                            @Override
                            public void onSuccess(TimeLogResponse data, String message) {
                                String actualhours = String.format(Locale.US, "%.2f", data.getActual_hours());
                                binding.totalLoggedHours.setText(actualhours);
                            }

                            @Override
                            public void onError(String message) {

                            }
                        });
                    }

                    @Override
                    public void onError(String message) {

                    }
                });

            }
        });

        binding.manualTimeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
showDialogue();
            }
        });
        commentsViewModel.getApiComments(id, new ResponseCallback<List<Comment>>() {
            @Override
            public void onSuccess(List<Comment> data, String message) {
                commentList.addAll(data);
                commentsAdapter.notifyDataSetChanged();
                Toast.makeText(getContext(), "" + message, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });

        apiTaskViewModel.getCheckList(id, new ResponseCallback<List<CheckList>>() {
            @Override
            public void onSuccess(List<CheckList> data, String message) {
                checkLists.clear();
                checkLists.addAll(data);
                binding.checklist.setText("Deliverable Checklists(" + data.size() + ")");
                checkListAdapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });

        apiTaskViewModel.getAttachment(id, new ResponseCallback<List<Attachement>>() {
            @Override
            public void onSuccess(List<Attachement> data, String message) {
                attachementList.clear();
                attachementList.addAll(data);
                binding.customImage.setAttachments(attachementList);

            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });
        checkListAdapter.setOnCheckBoxCLick(new CheckListAdapter.OnCheckBoxCLick() {
            @Override
            public void onClick(int Id, int position) {
                apiTaskViewModel.toggleCheclist(id, Id, new ResponseCallback<CheckList>() {
                    @Override
                    public void onSuccess(CheckList data, String message) {
                        CheckList updatedItem = data;

                        checkLists.set(position, updatedItem);

                        checkListAdapter.notifyItemChanged(position);


                    }

                    @Override
                    public void onError(String message) {
                        materialDialogues.ErrorDialogue(message);
                    }
                });
            }
        });

        binding.additem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String item = binding.checklistitem.getText().toString();
                RequestCheckList req = new RequestCheckList();
                req.setTitle(item);
                apiTaskViewModel.creatCheckList(id, req, new ResponseCallback<CheckList>() {
                    @Override
                    public void onSuccess(CheckList data, String message) {
                        binding.checklistitem.setText("");
                        checkLists.add(data);
                        checkListAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onError(String message) {
                        materialDialogues.ErrorDialogue(message);
                    }
                });
            }
        });

        binding.materialbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(getContext(), TaskHistoryActivity.class);
                intent.putExtra("Activityid", id);
                startActivity(intent);
            }
        });
//statusName.add("Status");
//statusAdapter=new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item,statusName);
        //      statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //    spinner.setAdapter(statusAdapter);
        //  statusViewModel.getList(new ResponseCallback<List<Status>>() {
        //    @Override
        //  public void onSuccess(List<Status> data, String message) {
        //    statusList.clear();
        //  statusList.addAll(data);
        //statusName.clear();
        //    statusName.add("Status");
        //  for (Status status:data){
        //    statusName.add(status.getName());

        //      }
        //    statusAdapter.notifyDataSetChanged();
        // setSelectedStatus();
        //   }

        //    @Override
        //  public void onError(String message) {

//            }
        //      });
        //   statusApiRepository.getStatusList(new ResponseCallback<List<String>>() {
        //     @Override
        //   public void onSuccess(List<String> data, String message) {
        //     statusAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, data);
        //   statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //  spinner.setAdapter(statusAdapter);
        //  }

        //  @Override
        //  public void onError(String message) {

        // }
        //  });
        //  categoryName.add("Category");
        //  categoryAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, categoryName);
        //  categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //  binding.categoryspinner.setAdapter(categoryAdapter);
        //  categoryViewModel.getList(new ResponseCallback<List<Category>>() {
        //    @Override
        //  public void onSuccess(List<Category> data, String message) {
        //    categories.clear();
        //  categories.addAll(data);
        //    for (Category category : data) {
        //      categoryName.add(category.getName());

        //  }
        //  categoryAdapter.notifyDataSetChanged();
        //setSelectedCategory();
        //  }

        //  @Override
        //  public void onError(String message) {

        //  }
        // });
        //     periorityName.add("Periority");
        //   periorityAdapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, periorityName);
        //   periorityAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // binding.periorityspinner.setAdapter(periorityAdapter);
        //  periorityViewModel.getList(new ResponseCallback<List<Periority>>() {
        //    @Override
        //  public void onSuccess(List<Periority> data, String message) {
        //    periorities.clear();
        //  periorities.addAll(data);
        //   for (Periority periority : data) {
        //     periorityName.add(periority.getName());
        //  }
        //    periorityAdapter.notifyDataSetChanged();
        //  setSelectedPeriority();
        //  }

        //  @Override
        //  public void onError(String message) {

        // }
        //  });


        apiTaskViewModel.getSingleTask(id, new ResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                Log.e("API ", "onSuccess: " + data.getTitle());
                Log.e("API ", "onSuccess: " + data.getDescription());
                binding.title.setText(data.getTitle() + "");
                binding.discript.setText(data.getDescription() + "");
                binding.taskreference.setText(data.getReference_code());
                binding.status.setText(data.getStatus().getLabel());
                binding.priority.setText(data.getPriority().getLabel());
                binding.category.setText(data.getCategory());
                binding.estimatedHours.setText(data.getEstimated_hours());
                Log.e("API Task", "transitionData: " + data.getAllowed_transitions());
                showTransition(data.getAllowed_transitions());
                Toast.makeText(getContext(), "" + message, Toast.LENGTH_SHORT).show();


                userList = data.getAssignees();

                binding.customUser.hideLoader();
                binding.customUser.setUsers(userList);
                binding.customUser.setShowCheckbox(false);


            }

            @Override
            public void onError(String message) {
                materialDialogues.ErrorDialogue(message);
            }
        });

        //   taskViewModel.getSingleTask(id, new ResponseCallback<Task>() {

        //     @Override
        //   public void onSuccess(Task data, String message) {
        //      title.setText(data.getTitle());
        //    discript.setText(data.getDiscription());

        //    Timestamp time=data.getTimes_tamp();
        //  Date date1=time.toDate();
        //    SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        //    date.setText("Date : "+sdf.format(date1));
        //  statusId=data.getStatusId();
        //   categoryID=data.getCategoryId();
        //         periorityId= data.getPeriorityId();
        //       setSelectedStatus();
        //     setSelectedCategory();
        //   setSelectedPeriority();

        //      if (data.getSelectedImges() != null) {
        //        customImage.hideLoader();
        //      customImage.uriList.clear();
        //    customImage.uriList.addAll(data.getSelectedImges());
        //  customImage.imageAdpter.notifyDataSetChanged();
        //   }

        // if (data.getSelecteduser() != null) {
        //   customUser.hideLoader();
        // customUser.showUsersByIds(data.getSelecteduser());
        //  }

        //   }

        // @Override
        //     public void onError(String message) {

        //   }
        //  });


//            commentsViewModel.getList(id, new ResponseCallback<List<Comment>>() {

        //              @Override
        //            public void onSuccess(List<Comment> data, String message) {

        //              commentList.clear();
        //            commentList.addAll(data);
        //          commentsAdapter.notifyDataSetChanged();
        //    }

        //  @Override
        //public void onError(String message) {

        //  }
        //  });

         /*   taskViewModel.getTaskActivity(id, new ResponseCallback<List<TaskActivity>>() {

                @Override
                public void onSuccess(List<TaskActivity> data, String message) {
                  //  binding.periorityspinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long itemId) {
                            String selecteedPeriority = parent.getItemAtPosition(position).toString().trim();
                            taskViewModel.updatePeriority(id, selecteedPeriority, new ResponseCallback<Periority>() {
                                @Override
                                public void onSuccess(Periority data, String message) {

                                }

                                @Override
                                public void onError(String message) {

                                }
                            });
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });
                    binding.categoryspinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long ItemId) {
                            String selectedCategory = parent.getItemAtPosition(position).toString().trim();
                            taskViewModel.updateCategory(id, selectedCategory, new ResponseCallback<Category>() {
                                @Override
                                public void onSuccess(Category data, String message) {

                                }

                                @Override
                                public void onError(String message) {

                                }
                            });
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });


                    binding.spinner.setOnItemSelectedListener(
                            new AdapterView.OnItemSelectedListener() {

                                @Override
                                public void onItemSelected(AdapterView<?> parent, View view, int position, long itemId) {
                                    String selectedSpinner = parent.getItemAtPosition(position).toString().trim();

                                    if (selectedSpinner.equals("Status")) {
                                        return;
                                    }


                                    taskViewModel.updateStatus(id, selectedSpinner, new ResponseCallback() {
                                        @Override
                                        public void onSuccess(Object data, String message) {


                                        }

                                        @Override
                                        public void onError(String message) {

                                        }
                                    });
                                }

                                @Override
                                public void onNothingSelected(
                                        AdapterView<?> parent) {

                                }
                            }
                    );


                }

          */


        binding.customImage.setOnImageClick(new CustomImagView.OnImageClick() {
            @Override
            public void OnClick(String imagUrl, Attachement attachement) {
                Intent intent =
                        new Intent(getContext(), PhotoZoomActivity.class);

                intent.putExtra("ImageUrl", imagUrl);
                intent.putExtra("taskId", attachement.getTask_id());
                intent.putExtra("attachmentId", attachement.getId());
                intent.putExtra("fileName", attachement.getFile_name());
                startActivity(intent);

            }
        });


        commentsAdapter.setOnBtnClick(new CommentAdapter.OnBtnClick() {
            @Override
            public void Onclick(int Id, int positon) {
                commentsViewModel.DeleteComment(id, Id, new ResponseCallback<Comment>() {
                    @Override
                    public void onSuccess(Comment data, String message) {
                        commentList.remove(positon);
                        commentsAdapter.notifyItemRemoved(positon);
                    }

                    @Override
                    public void onError(String message) {
                        materialDialogues.ErrorDialogue(message);
                    }
                });
            }
        });
        binding.customImage.setOnGallerClick(new CustomImagView.OnGallerClick() {
            @Override
            public void onClick() {
                opengallary();
            }
        });
        binding.customImage.setOnCameraClick(new CustomImagView.OnCameraClick() {
            @Override
            public void onClick() {
                opencamera();
            }
        });
        binding.customImage.setOnDeletBtn(new ImageAdpter.OnDeletBtn() {
            @Override
            public void OnClick(int Id, int position) {
                apiTaskViewModel.deletAttachement(id, Id, new ResponseCallback<Attachement>() {
                    @Override
                    public void onSuccess(Attachement data, String message) {
                        attachementList.remove(position);
                        binding.customImage.setAttachments(attachementList);
                        binding.customImage.imageAdpter.notifyItemRemoved(position);
                    }

                    @Override
                    public void onError(String message) {
                        materialDialogues.ErrorDialogue(message);
                    }
                });
            }
        });

        binding.imgbtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                View view1 = getLayoutInflater().inflate(R.layout.dialogue_input, null);

                TextInputLayout commentedit = view1.findViewById(R.id.commentedit);

                new AlertDialog.Builder(getContext()).setView(view1)

                        .setPositiveButton(
                                "Send",
                                (dialog, which) -> {

                                    String comment = commentedit.getEditText().getText().toString();
                                    RequestComment requestComment = new RequestComment();
                                    requestComment.setComment(comment);
                                    commentsViewModel.creatApiComment(requestComment, id, new ResponseCallback<Comment>() {
                                        @Override
                                        public void onSuccess(Comment data, String message) {
                                            commentList.add(data);
                                            categoryAdapter.notifyDataSetChanged();
                                        }

                                        @Override
                                        public void onError(String message) {
                                            materialDialogues.ErrorDialogue(message);
                                        }
                                    });

                                    //    commentsViewModel.saveComment(id, comment, new ResponseCallback<Comment>() {

                                    //              @Override
                                    //            public void onSuccess(Comment data, String message) {

                                    //          }

                                    //        @Override
                                    //      public void onError(String message) {

                                    //  }
                                    //  }
                                    // );
                                }
                        )

                        .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())

                        .show();
            }
        });

        return binding.getRoot();
    }

    private void showDialogue() {
        MaterialAlertDialogBuilder dialogBuilder=new MaterialAlertDialogBuilder(requireContext());
        View view=getLayoutInflater().inflate(R.layout.manual_time_dialogue,null);
        dialogBuilder.setView(view);
        TextView recordHours = view.findViewById(R.id.record_hours);
        TextInputEditText hours = view.findViewById(R.id.hours);
        TextInputEditText date = view.findViewById(R.id.date);
        TextInputEditText description = view.findViewById(R.id.description);
        Button cancelbtn=view.findViewById(R.id.cancelbtn);
        Button addbtn=view.findViewById(R.id.addbtn);
androidx.appcompat.app.AlertDialog alertDialog=dialogBuilder.create();
alertDialog.setCancelable(false);
        date.setFocusable(false);
        date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
openDatePicker(date);
            }
        });
        addbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String hour=hours.getEditableText().toString();
                String discp=description.getEditableText().toString();
                ManualTimeLogRequest manualTimeLogRequest=new ManualTimeLogRequest();
                manualTimeLogRequest.setHours(Double.parseDouble(String.valueOf(hour)));
                manualTimeLogRequest.setDescription(discp);
                manualTimeLogRequest.setStarted_at(startDate);
                timelogViewModel.createManualTime(id, manualTimeLogRequest, new ApiResponseCallback<TimeLogs>() {
                    @Override
                    public void onSuccess(TimeLogs data, String message) {
                        Toast.makeText(getContext(), ""+message, Toast.LENGTH_SHORT).show();
                        alertDialog.dismiss();
                        timelogViewModel.getTimeLogs(id, new ApiResponseCallback<TimeLogResponse>() {
                            @Override
                            public void onSuccess(TimeLogResponse data, String message) {
                                String actualhours = String.format(Locale.US, "%.2f", data.getActual_hours());
                                binding.totalLoggedHours.setText(actualhours);
                            }

                            @Override
                            public void onError(String message) {

                            }
                        });
                    }

                    @Override
                    public void onError(String message) {

                    }
                });
            }
        });
        cancelbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                alertDialog.dismiss();
            }
        });

        alertDialog.show();

    }

    private void openDatePicker(TextInputEditText dateField) {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                requireContext(),

                (view, year, month, dayOfMonth) -> {

                    String selectedDate = String.format(
                            Locale.US,
                            "%04d-%02d-%02d",
                            year,
                            month + 1,
                            dayOfMonth
                    );
startDate=selectedDate;
                    dateField.setText(selectedDate);
                },

                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.show();
    }

    private void stopbtnUI() {
        binding.liveTask.setVisibility(View.VISIBLE);
        binding.activesession.setVisibility(View.GONE);

        binding.startdate.setVisibility(View.GONE);

        binding.runningbtn.setVisibility(View.GONE);

        binding.stopBtn.setVisibility(View.GONE);
        binding.btnlayout.setVisibility(View.VISIBLE);

        binding.timerCounter.setText("00:00:00");

        binding.timerCard.setCardBackgroundColor(
                MaterialColors.getColor(
                        binding.timerCard,
                        com.google.android.material.R.attr.colorSurface
                )
        );
    }

    private void startbtnUi(String formateddate) {
        binding.liveTask.setVisibility(View.GONE);
        binding.activesession.setVisibility(View.VISIBLE);

        binding.startdate.setVisibility(View.VISIBLE);
        binding.startdate.setText("Started at " + formateddate);

        binding.runningbtn.setVisibility(View.VISIBLE);

        binding.stopBtn.setVisibility(View.VISIBLE);
        binding.btnlayout.setVisibility(View.GONE);

        binding.timerCard.setCardBackgroundColor(
                ContextCompat.getColor(requireContext(), R.color.timercard)
        );
    }

    private long convertStartedAtToMillis(String startedAt) {
        try {
            String s = startedAt.trim().replace(' ', 'T');
            String base = s.substring(0, 19);
            String zone = s.substring(19).replaceFirst("^\\.\\d+", "");

            TimeZone tz;
            if (zone.equalsIgnoreCase("Z")) {
                tz = TimeZone.getTimeZone("UTC");
            } else if (zone.matches("[+-]\\d{2}:?\\d{2}")) {
                tz = TimeZone.getTimeZone("GMT" + zone);
            } else {
                tz = TimeZone.getTimeZone("Asia/Karachi"); // server ka timezone
            }

            SimpleDateFormat format =
                    new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            format.setTimeZone(tz);
            return format.parse(base).getTime();

        } catch (Exception e) {
            Log.e("Timer", "Date conversion error", e);
            return 0;
        }
    }
    private void showTransition(List<StatusTransition> transitions) {

        binding.statusActions.removeAllViews();

        if (transitions == null || transitions.isEmpty()) {
            return;
        }

        for (StatusTransition transition : transitions) {

            Button button = new Button(requireContext());

            button.setText(transition.getLabel());

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(8, 4, 8, 4);

            button.setLayoutParams(params);
            button.setOnClickListener(v -> {

                updateStatus(transition);
            });

            binding.statusActions.addView(button);
        }
    }

    public void opencamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        cameraLauncher.launch(intent);
    }

    public void opengallary() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        galleryLauncher.launch(intent);

    }
   /* public void setSelectedStatus() {
        if (statusId != null) {
            for (int i = 0; i < statusList.size(); i++) {
                Status status = statusList.get(i);
                if (statusId.equals(status.getId())) {
                    binding.spinner.setSelection(i + 1);
                    break;
                }
            }
        }
    }

    public void setSelectedCategory() {
        if (categoryID != null) {
            for (int i = 0; i < categories.size(); i++) {
                Category category = categories.get(i);
                if (categoryID.equals(category.getId())) {
                    binding.categoryspinner.setSelection(i + 1);
                    break;
                }
            }
        }
    }


    */

    private void uploadSelectedFile() {

        if (selectedFile == null || !selectedFile.exists()) {
            return;
        }

        binding.customImage.showLoader();

        apiTaskViewModel.uploadAttachment(id,
                selectedFile,
                new ResponseCallback<Attachement>() {

                    @Override
                    public void onSuccess(Attachement data, String message) {

                        binding.customImage.hideLoader();

                        Toast.makeText(getContext(),
                                "Attachment uploaded successfully",
                                Toast.LENGTH_SHORT).show();

                        // Refresh attachment list
                        apiTaskViewModel.getAttachment(
                                id,
                                new ResponseCallback<List<Attachement>>() {
                                    @Override
                                    public void onSuccess(
                                            List<Attachement> data,
                                            String message
                                    ) {
                                        attachementList.clear();
                                        attachementList.addAll(data);

                                        binding.customImage.setAttachments(
                                                attachementList
                                        );
                                    }

                                    @Override
                                    public void onError(String message) {
                                        Toast.makeText(getContext(),
                                                message,
                                                Toast.LENGTH_SHORT).show();
                                    }
                                }
                        );
                    }

                    @Override
                    public void onError(String message) {

                        binding.customImage.hideLoader();

                        Toast.makeText(getContext(),
                                message,
                                Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    private File uriToFile(Uri uri) throws IOException {

        File file = new File(
                requireContext().getCacheDir(),
                "gallery_" + System.currentTimeMillis() + ".jpg"
        );

        InputStream inputStream =
                requireContext().getContentResolver().openInputStream(uri);

        if (inputStream == null) {
            throw new IOException("Unable to read selected image");
        }

        FileOutputStream outputStream = new FileOutputStream(file);

        byte[] buffer = new byte[4096];
        int length;

        while ((length = inputStream.read(buffer)) != -1) {
            outputStream.write(buffer, 0, length);
        }

        inputStream.close();
        outputStream.close();

        return file;
    }

    /*  public void setSelectedPeriority() {
          if (periorityId != null) {
              for (int i = 0; i < periorities.size(); i++) {
                  Periority periority = periorities.get(i);
                  if (periorityId.equals(periority.getId())) {
                      binding.periorityspinner.setSelection(i + 1);
                      break;
                  }
              }
          }


      }

     */
    public void updateStatus(StatusTransition statusTransition) {
        if (statusTransition.isRequires_reason()) {
            alertDialogue(statusTransition);
            return;
        }
        sendTransition(statusTransition, null);

    }

    private void alertDialogue(StatusTransition statusTransition) {

        View view = getLayoutInflater().inflate(R.layout.status_dialogue, null);

        TextView status = view.findViewById(R.id.status);
        TextInputLayout reason = view.findViewById(R.id.reason);
        MaterialButton cancelbtn = view.findViewById(R.id.cancelbtn);
        MaterialButton confirmbtn = view.findViewById(R.id.confirmbtn);

        status.setText("Transition to " + statusTransition.getLabel());
        reason.setHint(statusTransition.getReason_label());

        androidx.appcompat.app.AlertDialog dialog =
                new MaterialAlertDialogBuilder(requireContext())
                        .setView(view)
                        .setCancelable(false)
                        .create();

        cancelbtn.setOnClickListener(v -> dialog.dismiss());

        confirmbtn.setOnClickListener(v -> {

            String description = reason.getEditText()
                    .getText().toString().trim();

            if (description.length() < statusTransition.getMin_characters()) {

                reason.setError("Minimum "
                        + statusTransition.getMin_characters()
                        + " characters required");

                return;
            }

            reason.setError(null);

            dialog.dismiss();

            sendTransition(statusTransition, description);
        });

        dialog.show();
    }

    private void sendTransition(StatusTransition transition, String reasonText) {


        TransitionRequest request =
                new TransitionRequest(transition.getValue());


        if (reasonText != null) {

            switch (transition.getValue()) {

                case "on_hold":
                    request.setHoldReason(reasonText);
                    break;

                case "in_review":
                    request.setCompletionNotes(reasonText);
                    break;

                case "changes_requested":
                    request.setReviewFeedback(reasonText);
                    break;

                case "cancelled":
                    request.setCancellationReason(reasonText);
                    break;
            }
        }


        apiTaskViewModel.updateStatus(id, request, new ResponseCallback<Task>() {

            @Override
            public void onSuccess(Task data, String message) {

                Toast.makeText(getContext(),
                        "Status Updated Successfully",
                        Toast.LENGTH_SHORT).show();


                apiTaskViewModel.getSingleTask(id, new ResponseCallback<Task>() {

                    @Override
                    public void onSuccess(Task data, String message) {

                        binding.status.setText(data.getStatus().getLabel());

                        showTransition(data.getAllowed_transitions());
                    }

                    @Override
                    public void onError(String message) {
                        materialDialogues.ErrorDialogue(message);
                    }
                });
            }

            @Override
            public void onError(String message) {

                materialDialogues.ErrorDialogue(message);
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        ((AdminActivity) requireActivity()).setToolbarText(getResources().getString(R.string.taskDetail));
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();

        timeHandler.removeCallbacks(timerRunnable);
        binding = null;
    }
}