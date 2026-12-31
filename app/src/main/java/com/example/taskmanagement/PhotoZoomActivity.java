package com.example.taskmanagement;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.databinding.DataBindingUtil;

import com.example.taskmanagement.api.ApiClient;
import com.example.taskmanagement.databinding.ActivityPhotoZoomBinding;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class PhotoZoomActivity extends MyBaseActivity {
ActivityPhotoZoomBinding binding;


    @Override
    public String gettoolbartitle() {
        return "Photo";
    }

    @Override
    public View getView() {
        binding=DataBindingUtil.inflate(getLayoutInflater(),R.layout.activity_photo_zoom,null,false);
        String imagurl = getIntent().getStringExtra("ImageUrl");

        int taskId = getIntent().getIntExtra("taskId", -1);

        int attachmentId = getIntent().getIntExtra("attachmentId", -1);

        String fileName = getIntent().getStringExtra("fileName");
        binding.downldBtn.setOnClickListener(v -> {

            if (taskId == -1 || attachmentId == -1) {
                Toast.makeText(this,
                        "Attachment information missing",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            binding.downldBtn.setEnabled(false);

            ApiClient.getApiService()
                    .downloadAttachment(String.valueOf(taskId), attachmentId)
                    .enqueue(new Callback<ResponseBody>() {

                        @Override
                        public void onResponse(
                                Call<ResponseBody> call,
                                Response<ResponseBody> response) {

                            if (response.isSuccessful() && response.body() != null) {

                               saveImage(response.body(), fileName);

                            } else {

                                binding.downldBtn.setEnabled(true);

                                Toast.makeText(PhotoZoomActivity.this,
                                        "Download failed: " + response.code(),
                                        Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onFailure(
                                Call<ResponseBody> call,
                                Throwable throwable) {

                            binding.downldBtn.setEnabled(true);

                            Toast.makeText(PhotoZoomActivity.this,
                                    throwable.getMessage(),
                                    Toast.LENGTH_SHORT).show();
                        }
                    });
        });
        PicasoUtility.loadImage(this,imagurl,binding.photoView);
        return binding.getRoot();
    }

    private void saveImage(ResponseBody body, String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            fileName = "image_" + System.currentTimeMillis() + ".jpg";
        }

        String finalFileName = fileName;
        new Thread(() -> {

            try {


                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

                    ContentValues values = new ContentValues();
                    values.put(MediaStore.MediaColumns.DISPLAY_NAME, finalFileName);
                    values.put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg");
                    values.put(MediaStore.MediaColumns.RELATIVE_PATH,
                            Environment.DIRECTORY_DOWNLOADS);

                    Uri uri = getContentResolver().insert(
                            MediaStore.Downloads.EXTERNAL_CONTENT_URI,
                            values
                    );

                    if (uri == null) {
                        throw new IOException("Unable to create download file");
                    }

                    try (InputStream inputStream = body.byteStream();
                         OutputStream outputStream =
                                 getContentResolver().openOutputStream(uri)) {

                        if (outputStream == null) {
                            throw new IOException("Unable to open output stream");
                        }

                        byte[] buffer = new byte[8192];
                        int length;

                        while ((length = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, length);
                        }
                    }

                } else {

                    File downloadsDir = Environment.getExternalStoragePublicDirectory(
                            Environment.DIRECTORY_DOWNLOADS
                    );

                    if (!downloadsDir.exists()) {
                        downloadsDir.mkdirs();
                    }

                    File file = new File(downloadsDir, finalFileName);

                    try (InputStream inputStream = body.byteStream();
                         FileOutputStream outputStream = new FileOutputStream(file)) {

                        byte[] buffer = new byte[8192];
                        int length;

                        while ((length = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, length);
                        }
                    }
                }

                runOnUiThread(() ->
                        Toast.makeText(this,
                                "Image downloaded successfully",
                                Toast.LENGTH_LONG).show()
                );

            } catch (Exception e) {

                runOnUiThread(() ->
                        Toast.makeText(this,
                                "Download error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show()
                );

            }
        }).start();
    }
}