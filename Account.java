// كلاس لتخزين بيانات كل حساب مسجل
public class Account {
    public String email;      // الإيميل
    public String username;   // اسم المستخدم
    public String password;   // كلمة المرور
    public String phone;      // رقم التليفون

    // كونستراكتور لإنشاء حساب جديد
    public Account(String email, String username, String password, String phone) {
        this.email = email;
        this.username = username;
        this.password = password;
        this.phone = phone;
    }
}