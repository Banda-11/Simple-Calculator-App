module com.mycompany.task_1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    
    // السطر ده اللي هيشيل كل الخطوط الحمراء ويشغل الأقواس
    requires exp4j; 

    opens com.mycompany.task_1 to javafx.fxml;
    exports com.mycompany.task_1;
}