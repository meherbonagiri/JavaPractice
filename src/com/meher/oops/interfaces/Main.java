package com.meher.oops.interfaces;

public class Main {

    public static void main(String[] args) {

        NotificationService n1 = new EmailNotification();
        NotificationService n2 = new SMSNotification();


        n1.sendNotification();
        n1.cancelNotification();

        n2.sendNotification();
        n2.cancelNotification();
    }
}
