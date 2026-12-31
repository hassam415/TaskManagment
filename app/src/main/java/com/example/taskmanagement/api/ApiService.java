package com.example.taskmanagement.api;

import com.example.taskmanagement.DeletteDeviceToken;
import com.example.taskmanagement.DeviceTokenRequest;
import com.example.taskmanagement.LoginResponse;
import com.example.taskmanagement.LogoutRequest;
import com.example.taskmanagement.task.Attachement;
import com.example.taskmanagement.calendar.Calendar;
import com.example.taskmanagement.calendar.CalenderTask;
import com.example.taskmanagement.task.CheckList;
import com.example.taskmanagement.task.Comment;
import com.example.taskmanagement.dashboard.DashboardData;
import com.example.taskmanagement.department.DepartmentReq;
import com.example.taskmanagement.kanbanboard.KanbanColum;
import com.example.taskmanagement.kanbanboard.KanbanTask;
import com.example.taskmanagement.LoginRequest;
import com.example.taskmanagement.project.Project;
import com.example.taskmanagement.project.ProjectRequest;
import com.example.taskmanagement.report.Report;
import com.example.taskmanagement.task.RequestCheckList;
import com.example.taskmanagement.task.RequestComment;
import com.example.taskmanagement.timeworkload.ActiveTime;
import com.example.taskmanagement.timeworkload.DeletTimeLog;
import com.example.taskmanagement.timeworkload.ManualTimeLogRequest;
import com.example.taskmanagement.timeworkload.StartTimerRequest;
import com.example.taskmanagement.timeworkload.StopTimeRequest;
import com.example.taskmanagement.timeworkload.TimeLogResponse;
import com.example.taskmanagement.timeworkload.TimeLogs;
import com.example.taskmanagement.user.PasswordReq;
import com.example.taskmanagement.user.PasswordRequest;
import com.example.taskmanagement.user.RequestUser;
import com.example.taskmanagement.user.Role;
import com.example.taskmanagement.task.Task;
import com.example.taskmanagement.task.TaskActivity;
import com.example.taskmanagement.task.Team;
import com.example.taskmanagement.team.TeamDepartment;
import com.example.taskmanagement.team.TeamRequest;
import com.example.taskmanagement.task.TransitionRequest;
import com.example.taskmanagement.profile.UpdateProfileRequest;
import com.example.taskmanagement.task.UpdateTask;
import com.example.taskmanagement.user.User;
import com.example.taskmanagement.response.APIResponse;
import com.example.taskmanagement.response.LogoutResponse;
import com.example.taskmanagement.response.PaginateResponse;
import com.google.gson.JsonObject;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.HTTP;
import retrofit2.http.Multipart;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.Streaming;

public interface ApiService {
    @POST("auth/login")
    Call<APIResponse<LoginResponse>> login(@Body LoginRequest request);

    @POST("tasks")
    Call<APIResponse<Task>> createTask(@Body JsonObject request);

    @GET("tasks")
    Call<PaginateResponse<Task>> getTasks(@Query("page") int page,@Query("search")String search,@Query("status")String status,@Query("priority")String priority,@Query("project_id") Integer projectId,@Query("team_id")Integer teamId);

    @GET("dashboard")
    Call<APIResponse<DashboardData>> getDashboard();

    @GET("tasks/{id}")
    Call<APIResponse<Task>> getSingleTask(@Path("id") String taskid);

    @GET("users/assignable")
    Call<APIResponse<List<User>>> getUsers();

    @DELETE("tasks/{id}")
    Call<APIResponse<Task>> deletTask(@Path("id") String taskId);

    @PUT("tasks/{id}")
    Call<APIResponse<Task>> updateTask(
            @Path("id") String taskID,
            @Body UpdateTask updateTask
    );

    @GET("teams")
    Call<APIResponse<List<Team>>> getTeam();

    @GET("roles")
    Call<APIResponse<List<Role>>> getRole();

    @GET("teams")
    Call<APIResponse<List<Team>>> getteam();

    @POST("users")
    Call<APIResponse<User>> creatUser(@Body RequestUser userRequest);

    @GET("users")
    Call<APIResponse<List<User>>> getUser();

    @DELETE("users/{id}")
    Call<APIResponse<User>> delete(@Path("id") int id);

    @PUT("users/{id}")
    Call<APIResponse<User>> updateUser(@Path("id") int id,
                          @Body RequestUser requestUser);

    @POST("projects")
    Call<APIResponse<Project>> creatProject(@Body ProjectRequest requestProject);

    @GET("projects")
    Call<APIResponse<List<Project>>> getProject();

    @DELETE("projects/{id}")
    Call<APIResponse<Project>> deleteProject(@Path("id") int id);

    @PUT("projects/{id}")
    Call<APIResponse<Project>> updateProject(@Path("id") int id,
                                @Body ProjectRequest projectRequest);

    @POST("teams")
    Call<APIResponse<Team>> creatTeam(@Body TeamRequest teamRequest);

    @GET("teams")
    Call<APIResponse<List<Team>>> getTeamList();

    @DELETE("teams/{id}")
    Call<APIResponse<Team>> deletTeam(@Path("id") int id);

    @PUT("teams/{id}")
    Call<APIResponse<Team>> updateTeam(@Path("id") int id,
                          @Body TeamRequest teamRequest);

    @GET("calendar/summary")
    Call<APIResponse<Calendar>> getCalender(@Query("month") String month);

    @GET("calendar/tasks")
    Call<CalenderTask> getCalenderTasks(@Query("date") String date, @Query("date_type") String dateType);

    @GET("reports")
    Call<APIResponse<Report>> getReport();

    @GET("reports")
    Call<APIResponse<Report>> getfilterReport(@Query("date_preset") String datePreset,
                                         @Query("start_date") String startDate,
                                         @Query("end_date") String endDate,
                                         @Query("team_id") int id);

    @GET("auth/me")
    Call<APIResponse<User>> getAuthMe();

    @PUT("auth/me")
    Call<APIResponse<User>> UpdateAuth(@Body UpdateProfileRequest request);

    @POST("auth/logout")
    Call<LogoutResponse> logout(@Body LogoutRequest response);


    @GET("tasks/{task}/comments")
    Call<PaginateResponse<Comment>> getApiComment(@Path("task") String taskid);

    @POST("tasks/{task}/comments")
    Call<APIResponse<Comment>> creatComment(@Body RequestComment requestComment, @Path("task") String idTask);

    @DELETE("tasks/{task}/comments/{comment}")
    Call<APIResponse<Comment>> DeleteComment(@Path("task") String taskId, @Path("comment") int id);

    @GET("tasks/{task}/checklists")
    Call<PaginateResponse<CheckList>> getCheckList(@Path("task") String taskID);

    @POST("tasks/{task}/checklists")
    Call<APIResponse<CheckList>> creatCheckList(@Body RequestCheckList checkList, @Path("task") String taskid);

    @DELETE("tasks/{task}/checklists/{checklist}")
    Call<APIResponse<CheckList>> deletCheckListt(@Path("task") String taskId, @Path("checklist") int id);

    @PATCH("tasks/{task}/checklists/{checklist}/toggle")
    Call<APIResponse<CheckList>> toggleCheckList(@Path("task") String taskId, @Path("checklist") int checkId);

    @GET("tasks/{task}/activities")
    Call<PaginateResponse<TaskActivity>> getTaskActivity(@Path("task") String taskId);

    @GET("tasks/{task}/attachments")
    Call<APIResponse<List<Attachement>>> getAttachment(@Path("task") String taskId);

    @Multipart
    @POST("tasks/{task}/attachments")
    Call<APIResponse<Attachement>> uploadAttachement(@Path("task") String taskid, @Part MultipartBody.Part file);

    @DELETE("tasks/{task}/attachments/{attachment}")
    Call<APIResponse<Attachement>> DeleteAttachemnt(@Path("task") String taskid, @Path("attachment") int attachemnt);

    @POST("tasks/{task}/transitions")
    Call<APIResponse<Task>> updateStatus(@Path("task") String taskid, @Body TransitionRequest request);

    @GET("kanban/statuses")
    Call<APIResponse<List<KanbanColum>>> getKanBanData();

    @GET("kanban/tasks")
    Call<APIResponse<List<KanbanTask>>> getTaskByStatus(@Query("status") String status);

    @GET("departments")
    Call<APIResponse<List<TeamDepartment>>> getDepartment();

    @POST("departments")
    Call<APIResponse<TeamDepartment>> creatDepartment(@Body DepartmentReq departmentReq);

    @DELETE("departments/{id}")
    Call<APIResponse<TeamDepartment>> deletDeparment(@Path("id") int id);

    @PUT("departments/{id}")
    Call<APIResponse<TeamDepartment>> updateDepartment(@Path("id") int id, @Body DepartmentReq departmentReq);
    @PUT("auth/password")
    Call<APIResponse<User>> changePassword(@Body PasswordReq passwordReq);
    @PUT("users/{user}/password")
    Call<APIResponse<User>> adminChangePassword(@Path("user")int id,@Body PasswordRequest passwordRequest);

@POST("device-tokens")
    Call<ResponseBody> postDeviceToken(@Body DeviceTokenRequest deviceTokenRequest);
@HTTP(method = "DELETE",path = "device-tokens",hasBody = true)
    Call<ResponseBody> deletToken(@Body DeletteDeviceToken token);
@Streaming
    @GET("tasks/{task}/attachments/{attachment}/download")
    Call<ResponseBody> downloadAttachment(@Path("task")String taskId,@Path("attachment")int attachmentId);
@GET("tasks/{task}/time-logs")
    Call<APIResponse<TimeLogResponse>> getTimeLogs(@Path("task")String taskId);
@POST("tasks/{task}/time-logs/start")
    Call<APIResponse<ActiveTime>> startTime(@Path("task")String task_id, @Body StartTimerRequest startTimerRequest);
@POST("tasks/{task}/time-logs/stop")
    Call<APIResponse<TimeLogs>> stopTime(@Path("task")String task_id, @Body StopTimeRequest stopTimeRequest);
@POST("tasks/{task}/time-logs")
    Call<APIResponse<TimeLogs>> creatManualTime(@Path("task")String task_id, @Body ManualTimeLogRequest manualTimeLogRequest);
@DELETE("task/{task}/time-logs/{timelog}")
    Call<APIResponse<DeletTimeLog>> deleteTimeLog(@Path("timelog")int timelog,@Path("task") String task_id);
}
