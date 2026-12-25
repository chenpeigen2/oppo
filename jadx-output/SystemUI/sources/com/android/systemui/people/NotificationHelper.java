package com.android.systemui.people;

import android.annotation.Nullable;
import android.app.Notification;
import android.app.Person;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.util.ArrayUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationHelper {
    public static final AnonymousClass1 notificationEntryComparator = new AnonymousClass1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.people.NotificationHelper$1, reason: invalid class name */
    public final class AnonymousClass1 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Notification notification = ((NotificationEntry) obj).getSbn().getNotification();
            Notification notification2 = ((NotificationEntry) obj2).getSbn().getNotification();
            boolean zIsMissedCall = NotificationHelper.isMissedCall(notification);
            boolean zIsMissedCall2 = NotificationHelper.isMissedCall(notification2);
            if (zIsMissedCall && !zIsMissedCall2) {
                return -1;
            }
            if (!zIsMissedCall && zIsMissedCall2) {
                return 1;
            }
            List<Notification.MessagingStyle.Message> messagingStyleMessages = NotificationHelper.getMessagingStyleMessages(notification);
            List<Notification.MessagingStyle.Message> messagingStyleMessages2 = NotificationHelper.getMessagingStyleMessages(notification2);
            if (messagingStyleMessages != null && messagingStyleMessages2 != null) {
                return (int) (messagingStyleMessages2.get(0).getTimestamp() - messagingStyleMessages.get(0).getTimestamp());
            }
            if (messagingStyleMessages == null) {
                return 1;
            }
            if (messagingStyleMessages2 == null) {
                return -1;
            }
            return (int) (notification2.getWhen() - notification.getWhen());
        }
    }

    public static String getContactUri(StatusBarNotification statusBarNotification) {
        Person senderPerson;
        String uri;
        ArrayList parcelableArrayList = statusBarNotification.getNotification().extras.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null && parcelableArrayList.get(0) != null && (uri = ((Person) parcelableArrayList.get(0)).getUri()) != null && !uri.isEmpty()) {
            return uri;
        }
        List<Notification.MessagingStyle.Message> messagingStyleMessages = getMessagingStyleMessages(statusBarNotification.getNotification());
        if (messagingStyleMessages == null || messagingStyleMessages.isEmpty() || (senderPerson = messagingStyleMessages.get(0).getSenderPerson()) == null || senderPerson.getUri() == null || senderPerson.getUri().isEmpty()) {
            return null;
        }
        return senderPerson.getUri();
    }

    @VisibleForTesting
    @Nullable
    public static List<Notification.MessagingStyle.Message> getMessagingStyleMessages(Notification notification) {
        Bundle bundle;
        if (notification != null && notification.isStyle(Notification.MessagingStyle.class) && (bundle = notification.extras) != null) {
            Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
            if (!ArrayUtils.isEmpty(parcelableArray)) {
                List<Notification.MessagingStyle.Message> messagesFromBundleArray = Notification.MessagingStyle.Message.getMessagesFromBundleArray(parcelableArray);
                messagesFromBundleArray.sort(Collections.reverseOrder(Comparator.comparing(new NotificationHelper$$ExternalSyntheticLambda1())));
                return messagesFromBundleArray;
            }
        }
        return null;
    }

    public static boolean isMissedCall(Notification notification) {
        return notification != null && Objects.equals(notification.category, "missed_call");
    }

    public static boolean isMissedCallOrHasContent(NotificationEntry notificationEntry) {
        List<Notification.MessagingStyle.Message> messagingStyleMessages;
        if (notificationEntry == null || notificationEntry.getSbn().getNotification() == null || !isMissedCall(notificationEntry.getSbn().getNotification())) {
            return (notificationEntry == null || (messagingStyleMessages = getMessagingStyleMessages(notificationEntry.getSbn().getNotification())) == null || messagingStyleMessages.isEmpty()) ? false : true;
        }
        return true;
    }
}
