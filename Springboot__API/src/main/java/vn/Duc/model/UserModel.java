package vn.Duc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {

    private String username;
    private String password;
    private String fullname;
    private String email;
    private Boolean admin;
    private String images;
    private Boolean isEdit; // nếu bạn dùng chung model cho EDIT thông tin người dùng
}
