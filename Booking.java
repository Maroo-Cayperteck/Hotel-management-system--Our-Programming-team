// كلاس لتخزين كل بيانات الحجز
public class Booking {
    // تواريخ الحجز
    public String checkInDate = "";
    public String checkOutDate = "";

    // بيانات الغرفة
    public String roomType = "";
    public double totalPrice = 0;

    // التفضيلات
    public boolean seeView = false;
    public boolean gardenView = false;
    public boolean breakfast = false;
    public boolean lunch = false;
    public boolean dinner = false;
    public boolean gym = false;
    public boolean spa = false;
    public boolean privatPool = false;
    public boolean transportation = false;
    public boolean nonSmoking = false;

    // بيانات الضيف
    public String firstName = "";
    public String lastName = "";
    public String nationality = "";
    public String country = "";
    public String dateOfBirth = "";
    public String guestEmail = "";
    public String phone = "";
    public String passportId = "";

    // طريقة الدفع
    public String paymentMethod = ""; // "cash" أو "credit"

    // بيانات الكريديت كارد
    public String cardNumber = "";
    public String cardExpiry = "";
    public String cvv = "";
}