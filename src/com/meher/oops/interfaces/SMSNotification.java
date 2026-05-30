package com.meher.oops.interfaces;

public class SMSNotification implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Send Notification Via SMS?");
    }

    @Override
    public void cancelNotification() {

        System.out.println("Cancel Notifications Via SMS?");

    }
}
