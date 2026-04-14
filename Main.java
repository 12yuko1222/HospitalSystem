import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();
        ArrayList<Patient> patients = new ArrayList<>();


        try (Reader reader = new FileReader("Patients.json")) {
            patients = gson.fromJson(reader, new TypeToken<List<Patient>>(){}.getType());

            System.out.println("==================================================");
            System.out.println("   نظام إدارة مستشفى الجمهوري - تقرير المرضى      ");
            System.out.println("==================================================");
            System.out.println("تم تحميل " + patients.size() + " سجلات من قاعدة البيانات.");

            // ً(Priority 1)
            printCriticalAlerts(patients);


            printDepartmentSummary(patients, "Emergency");
            printDepartmentSummary(patients, "Internal Medicine");

        } catch (IOException e) {
            System.out.println(" تنبيه: تعذر الوصول إلى قاعدة بيانات المرضى (Patients.json). يرجى التحقق من مسار الملف.");
        }
    }

    // دالة فحص الحالات الحرجة
    public static void printCriticalAlerts(ArrayList<Patient> list) {
        System.out.println("\n [تنبيه الحالات الطارئة - أولوية قصوى]");
        System.out.println("--------------------------------------------------");
        for (Patient p : list) {
            if (p.getPriority() == 1) {
                System.out.println(" المريض: " + p.getName() + " | الحالة: " + p.getCondition() + " | غرفة: " + p.getRoomNumber());
            }
        }
    }

    // دالة عرض المرضى حسب القسم
    public static void printDepartmentSummary(ArrayList<Patient> list, String dept) {
        System.out.println("\n قائمة قسم [" + (dept.equals("Emergency") ? "الطوارئ" : "الباطنية") + "]:");
        for (Patient p : list) {
            if (p.getDepartment().equalsIgnoreCase(dept)) {
                System.out.println(" الاسم: " + p.getName() + " (" + p.getAge() + " سنة) | الطبيب: " + p.getDoctor());
            }
        }
    }
}