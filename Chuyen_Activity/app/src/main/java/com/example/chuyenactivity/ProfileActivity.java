package com.example.chuyenactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private ImageButton btnSettings;
    private ImageView imgProfile;
    private TextView txtName, txtFriends, txtFollowers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Ánh xạ các view
        btnSettings = findViewById(R.id.btnSettings);
        imgProfile = findViewById(R.id.imgProfile);
        txtName = findViewById(R.id.txtName);
        txtFriends = findViewById(R.id.txtFriends);
        txtFollowers = findViewById(R.id.txtFollowers);

        // Nhận dữ liệu từ LoginActivity (nếu có)
        String username = getIntent().getStringExtra("username");
        if (username != null && !username.isEmpty()) {
            txtName.setText(username);
        } else {
            txtName.setText("Nguyễn Bảo Trung");
        }

        // Xử lý khi nhấn nút Cài đặt
        btnSettings.setOnClickListener(v -> {
            // Hiện thông báo đăng xuất
            Toast.makeText(ProfileActivity.this, "Đã đăng xuất thành công", Toast.LENGTH_SHORT).show();

            // Chuyển về màn hình đăng nhập
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            // Xóa stack để không quay lại Profile bằng nút Back
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            // Hiệu ứng chuyển cảnh nhẹ
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });
    }
}
