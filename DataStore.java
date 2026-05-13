import java.util.ArrayList;

// كلاس لحفظ كل البيانات في الميموري طول ما البرنامج شغال
public class DataStore {

    // قائمة بكل الحسابات المسجلة
    public static ArrayList<Account> accounts = new ArrayList<>();

    // اليوزر الحالي اللي عامل Login
    public static String currentUser = "";

    // بيانات الحجز الحالي
    public static Booking currentBooking = new Booking();

    // ========== دالة التسجيل ==========
    public static boolean register(String email, String username, String password, String phone) {
        // نتأكد إن اليوزرنيم مش موجود قبل كده
        for (Account acc : accounts) {
            if (acc.username.equals(username)) {
                return false; // اليوزرنيم موجود، مش هنسجل
            }
        }
        // نضيف الحساب الجديد للقائمة
        accounts.add(new Account(email, username, password, phone));
        return true; // تم التسجيل بنجاح
    }

    // ========== دالة تسجيل الدخول ==========
    public static boolean login(String username, String password) {
        // نبحث في القائمة عن الحساب ده
        for (Account acc : accounts) {
            if (acc.username.equals(username) && acc.password.equals(password)) {
                currentUser = username; // نحفظ اليوزر الحالي
                return true; // تسجيل دخول ناجح
            }
        }
        return false; // بيانات غلط
    }
    // ========== بيانات الإلغاء ==========
    public static boolean cancelRooms = false;      // هل الغرف اتلغت؟
    public static boolean cancelPayment = false;    // هل الدفع اتلغى؟

    // ========== بيانات الفيدباك ==========
    public static String feedbackText = "";         // نص الفيدباك
    public static int feedbackRating = 5;           // التقييم من الـ Slider

    // ========== تقييمات الخدمات ==========
    public static String restaurantRating = "";     // تقييم المطعم
    public static String barRating = "";            // تقييم البار
    public static String staffRating = "";          // تقييم الستاف

    // ========== دالة حساب عدد الليالي ==========
    public static int calculateNights() {
        try {
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd/MM/yyyy");
            java.util.Date checkIn  = sdf.parse(currentBooking.checkInDate);
            java.util.Date checkOut = sdf.parse(currentBooking.checkOutDate);
            long diff = checkOut.getTime() - checkIn.getTime();
            return (int)(diff / (1000 * 60 * 60 * 24)); // تحويل ميلي ثانية لأيام
        } catch (Exception e) {
            return 1; // لو في مشكلة رجّع يوم واحد
        }
    }

    // ========== دالة حساب السعر الإجمالي ==========
    public static double calculateTotalPrice() {
        int nights = calculateNights();
        double total = currentBooking.totalPrice * nights; // سعر الغرفة × الليالي

        // إضافة تكلفة التفضيلات لكل ليلة
        if (currentBooking.seeView)       total += 20 * nights;
        if (currentBooking.gardenView)    total += 20 * nights;
        if (currentBooking.breakfast)     total += 15 * nights;
        if (currentBooking.lunch)         total += 15 * nights;
        if (currentBooking.dinner)        total += 15 * nights;
        if (currentBooking.gym)           total += 5  * nights;
        if (currentBooking.spa)           total += 10 * nights;
        if (currentBooking.privatPool)    total += 50 * nights;
        if (currentBooking.transportation) total += 30; // تكلفة ثابتة

        return total;
    }

    // ========== دالة بناء الفاتورة الكاملة ==========
    public static String buildInvoice() {
        Booking b = currentBooking;
        int nights = calculateNights();
        double roomCost   = b.totalPrice * nights;
        double extrasTotal = 0;

        StringBuilder sb = new StringBuilder();
        sb.append("========== فاتورة الحجز ==========\n");
        sb.append("الضيف:         ").append(b.firstName).append(" ").append(b.lastName).append("\n");
        sb.append("الإيميل:       ").append(b.guestEmail).append("\n");
        sb.append("الجنسية:       ").append(b.nationality).append("\n");
        sb.append("رقم الباسبور: ").append(b.passportId).append("\n");
        sb.append("----------------------------------\n");
        sb.append("تاريخ الوصول:  ").append(b.checkInDate).append("\n");
        sb.append("تاريخ المغادرة:").append(b.checkOutDate).append("\n");
        sb.append("عدد الليالي:   ").append(nights).append(" ليلة\n");
        sb.append("نوع الغرفة:    ").append(b.roomType).append("\n");
        sb.append("سعر الغرفة/ليلة: $").append(b.totalPrice).append("\n");
        sb.append("تكلفة الغرفة: $").append(roomCost).append("\n");
        sb.append("----------------------------------\n");
        sb.append("التفضيلات المختارة:\n");

        if (b.seeView)        { sb.append("  • Sea View:       $").append(20*nights).append("\n"); extrasTotal+=20*nights; }
        if (b.gardenView)     { sb.append("  • Garden View:    $").append(20*nights).append("\n"); extrasTotal+=20*nights; }
        if (b.breakfast)      { sb.append("  • Breakfast:      $").append(15*nights).append("\n"); extrasTotal+=15*nights; }
        if (b.lunch)          { sb.append("  • Lunch:          $").append(15*nights).append("\n"); extrasTotal+=15*nights; }
        if (b.dinner)         { sb.append("  • Dinner:         $").append(15*nights).append("\n"); extrasTotal+=15*nights; }
        if (b.gym)            { sb.append("  • Gym:            $").append(5*nights).append("\n");  extrasTotal+=5*nights;  }
        if (b.spa)            { sb.append("  • Spa:            $").append(10*nights).append("\n"); extrasTotal+=10*nights; }
        if (b.privatPool)     { sb.append("  • Private Pool:   $").append(50*nights).append("\n"); extrasTotal+=50*nights; }
        if (b.transportation) { sb.append("  • Transportation: $30\n");                             extrasTotal+=30;        }
        if (b.nonSmoking)     { sb.append("  • Non-Smoking:    Free\n"); }
        if (extrasTotal == 0) { sb.append("  (لا يوجد تفضيلات مدفوعة)\n"); }

        sb.append("----------------------------------\n");
        sb.append("إجمالي التفضيلات: $").append(extrasTotal).append("\n");
        sb.append("==================================\n");
        sb.append("الإجمالي الكلي:   $").append(calculateTotalPrice()).append("\n");
        sb.append("طريقة الدفع:     ").append(b.paymentMethod).append("\n");
        sb.append("==================================\n");

        return sb.toString();
    }

    // ========== دالة بناء ملخص الإلغاء ==========
    public static String buildCancellationInfo(boolean cancelRooms, boolean cancelPayment) {
        StringBuilder sb = new StringBuilder();
        sb.append("======= معلومات الإلغاء =======\n");
        sb.append("الضيف: ").append(currentBooking.firstName)
          .append(" ").append(currentBooking.lastName).append("\n\n");

        if (cancelRooms) {
            sb.append("✓ تم إلغاء الغرفة:\n");
            sb.append("  النوع: ").append(currentBooking.roomType).append("\n");
            sb.append("  الوصول: ").append(currentBooking.checkInDate).append("\n");
            sb.append("  المغادرة: ").append(currentBooking.checkOutDate).append("\n");
        } else {
            sb.append("✗ الغرفة محتفظ بها (لم تُلغَ)\n");
        }

        sb.append("\n");

        if (cancelPayment) {
            sb.append("✓ تم إلغاء الدفع:\n");
            sb.append("  المبلغ المسترد: $").append(calculateTotalPrice()).append("\n");
        } else {
            sb.append("✗ الدفع محتفظ به (لم يُلغَ)\n");
        }

        sb.append("================================\n");
        return sb.toString();
    }
}