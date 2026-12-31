package com.example.taskmanagement.task;

import android.util.Log;

import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.api.ApiService;
import com.example.taskmanagement.api.ApiSesson;
import com.example.taskmanagement.user.Role;
import com.example.taskmanagement.callback.ApiResponseCallback;
import com.example.taskmanagement.callback.ResponseCallback;
import com.example.taskmanagement.response.PaginateResponse;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.File;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ApiTaskRepository {
    private ApiService apiService;

    public ApiTaskRepository() {
        apiService = ApiClient.getRetrofit().create(ApiService.class);
    }

    public interface TaskCallBack {
        void OnSuccess(JsonObject jsonReader);

        void Onerror(String message);
    }

    public void creatTask(Task task, List<Integer> selectedUserIds, ResponseCallback<Task> callback) {

        String token = ApiSesson.getAccess_Token();

        if (token == null || token.trim().isEmpty()) {
            callback.onError("Access token nahi mila. Dobara login karo.");
            return;
        }

        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            callback.onError("Task title required hai.");
            return;
        }

        String priority = task.getPeriority();

        if (priority == null || priority.trim().isEmpty()) {
            callback.onError("Priority select karo.");
            return;
        }

        JsonObject request = new JsonObject();

        request.addProperty("title", task.getTitle().trim());
        request.addProperty(
                "priority",
                priority.trim().toLowerCase(java.util.Locale.ROOT)
        );
        request.addProperty("project_id", task.getProject_id());
        request.addProperty("team_id", task.getTeamId());

        request.addProperty("description", task.getDescription().trim());
        request.addProperty("reviewer_id", task.getReviewer_id());
        if (task.getCategory() != null
                && !task.getCategory().trim().isEmpty()) {
            request.addProperty("category", task.getCategory().trim());
        }
        if (task.getEstimated_hours() != null && !task.getEstimated_hours().trim().isEmpty()) {
            request.addProperty("estimated_hours", task.getEstimated_hours().trim());
        }

        // Selected users ki integer IDs
        if (selectedUserIds != null && !selectedUserIds.isEmpty()) {
            JsonArray assigneeIds = new JsonArray();

            for (Integer id : selectedUserIds) {
                if (id != null && id > 0) {
                    assigneeIds.add(id);
                }
            }

            if (assigneeIds.size() > 0) {
                request.add("assignee_ids", assigneeIds);
            }
        }
        // Start date
        if (task.getStart_date() != null
                && !task.getStart_date().trim().isEmpty()) {

            request.addProperty(
                    "start_date",
                    task.getStart_date().trim()
            );
        }


// Due date
        if (task.getDue_date() != null
                && !task.getDue_date().trim().isEmpty()) {

            request.addProperty(
                    "due_date",
                    task.getDue_date().trim()
            );
        }
        Log.d("TASK_API", "Assignee IDs being sent: "
                + request.get("assignee_ids"));

        Log.d("TASK_API", "Final Request JSON: " + request);

        Log.d("TASK_API", "Request JSON: " + request);

        apiService.createTask(request).enqueue(new ApiResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                callback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
                callback.onError(message);
            }
        });
    }

    public void getTask(int page,String search,String status,String prioirty,Integer projectId,Integer teamid, ResponseCallback<PaginateResponse<Task>> taskCallBack) {
        apiService.getTasks(page,search,status,prioirty,projectId,teamid).enqueue(new Callback<>() {
            @Override
            public void onResponse(Call<PaginateResponse<Task>> call, Response<PaginateResponse<Task>> response) {
                if (response.body() != null) {
                    taskCallBack.onSuccess(response.body(), "Sucess");
                }


                Log.e("onSuccess: ", response.message() + "");

            }

            @Override
            public void onFailure(Call<PaginateResponse<Task>> call, Throwable throwable) {
                taskCallBack.onError(throwable.getMessage());
                Log.e("onFailure: ", throwable.getLocalizedMessage() + "");

            }
        });
//        Response<Task>
    }

    public void getSingleTask(String taskId, ResponseCallback<Task> taskCallBack) {
        apiService.getSingleTask(taskId).enqueue(new ApiResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                taskCallBack.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
taskCallBack.onError(message);
            }
        });
    }

    public void DeleteTask(String id, ResponseCallback<Task>responseCallback) {
        apiService.deletTask(id).enqueue(new ApiResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });

    }

    public void updateTask(String id, UpdateTask task, ResponseCallback<Task> taskCallBack) {
        apiService.updateTask(id, task).enqueue(new ApiResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                taskCallBack.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
taskCallBack.onError(message);
            }
        });
    }

    public void getTeams(ResponseCallback<List<Team>> taskCallBack) {
        apiService.getTeam().enqueue(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                taskCallBack.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
taskCallBack.onError(message);
            }
        });
    }

    public void getteam(ResponseCallback responseCallback) {
        apiService.getteam().enqueue(new ApiResponseCallback<List<Team>>() {
            @Override
            public void onSuccess(List<Team> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getRole(ResponseCallback<List<Role>> responseCallback) {

        apiService.getRole().enqueue(new ApiResponseCallback<List<Role>>() {
            @Override
            public void onSuccess(List<Role> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getCheckList(String taskId, ResponseCallback<List<CheckList>> responseCallback) {
        apiService.getCheckList(taskId).enqueue(new Callback<PaginateResponse<CheckList>>() {
            @Override
            public void onResponse(Call<PaginateResponse<CheckList>> call, Response<PaginateResponse<CheckList>> response) {
                responseCallback.onSuccess(response.body().getData(), "Success");
            }

            @Override
            public void onFailure(Call<PaginateResponse<CheckList>> call, Throwable throwable) {
                responseCallback.onError(throwable.getMessage());
            }
        });
    }

    public void creatCheckList(String taskid, RequestCheckList checkList, ResponseCallback<CheckList> responseCallback) {
        apiService.creatCheckList(checkList, taskid).enqueue(new ApiResponseCallback<CheckList>() {
            @Override
            public void onSuccess(CheckList data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void deletCheckList(String taskId, int checkListId, ResponseCallback<CheckList> responseCallback) {
        apiService.deletCheckListt(taskId, checkListId).enqueue(new ApiResponseCallback<CheckList>() {
            @Override
            public void onSuccess(CheckList data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void toggleCheckList(String taskId, int checkListId, ResponseCallback<CheckList> responseCallback) {
        apiService.toggleCheckList(taskId, checkListId).enqueue(new ApiResponseCallback<CheckList>() {
            @Override
            public void onSuccess(CheckList data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void getTaskActivity(String taskid, ResponseCallback<List<TaskActivity>> responseCallback) {
        apiService.getTaskActivity(taskid).enqueue(new Callback<PaginateResponse<TaskActivity>>() {
            @Override
            public void onResponse(Call<PaginateResponse<TaskActivity>> call, Response<PaginateResponse<TaskActivity>> response) {
                responseCallback.onSuccess(response.body().getData(), "Success");
            }

            @Override
            public void onFailure(Call<PaginateResponse<TaskActivity>> call, Throwable throwable) {
                responseCallback.onError(throwable.getMessage());
            }
        });
    }

    public void getAttachement(String taskId, ResponseCallback<List<Attachement>> responseCallback) {
        apiService.getAttachment(taskId).enqueue(new ApiResponseCallback<List<Attachement>>() {
            @Override
            public void onSuccess(List<Attachement> data, String message) {
                responseCallback.onSuccess(data,message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void uploadAttachment(String taskid, File file, ResponseCallback<Attachement>
            responseCallback) {
        RequestBody requestBody = RequestBody.create(
                MediaType.parse("image/jpeg"),
                file
        );
        MultipartBody.Part filepart = MultipartBody.Part.createFormData("file", file.getName(), requestBody);
        apiService.uploadAttachement(taskid, filepart).enqueue(new ApiResponseCallback<Attachement>() {
            @Override
            public void onSuccess(Attachement data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void deleteAttachement(String taskId, int attachmentId, ResponseCallback<Attachement> responseCallback) {
        apiService.DeleteAttachemnt(taskId, attachmentId).enqueue(new ApiResponseCallback<Attachement>() {
            @Override
            public void onSuccess(Attachement data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
responseCallback.onError(message);
            }
        });
    }

    public void UpdateStatus(String taskId, TransitionRequest request, ResponseCallback<Task> responseCallback) {
        apiService.updateStatus(taskId, request).enqueue(new ApiResponseCallback<Task>() {
            @Override
            public void onSuccess(Task data, String message) {
                responseCallback.onSuccess(data, message);
            }

            @Override
            public void onError(String message) {
                responseCallback.onError(message);
            }
        });

    }
}
