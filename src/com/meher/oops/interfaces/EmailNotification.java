package com.meher.oops.interfaces;

public class EmailNotification implements NotificationService{
    @Override
    public void sendNotification() {
        System.out.println("Send Notification Via Email?");
    }

    @Override
    public void cancelNotification() {
        System.out.println("Cancel Notifications Via Email?");

    }


}
