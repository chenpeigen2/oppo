package com.android.systemui.notifications.content;

import android.app.Notification;
import android.app.Person;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationExtKt {
    public static final boolean chronometerCountDown(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle != null) {
            return bundle.getBoolean("android.chronometerCountDown");
        }
        return false;
    }

    public static final CharSequence getCharSequenceExtraUnlessEmpty(Notification notification, String str) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(str)) == null || charSequence.length() == 0) {
            return null;
        }
        return charSequence;
    }

    public static final boolean preferSmallIcon(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle != null) {
            return bundle.getBoolean("android.app.preferSmallIcon");
        }
        return false;
    }

    public static final CharSequence subText(Notification notification) {
        return getCharSequenceExtraUnlessEmpty(notification, "android.subText");
    }

    public static final CharSequence text(Notification notification, boolean z) {
        Class notificationStyle = notification.getNotificationStyle();
        CharSequence charSequenceExtraUnlessEmpty = null;
        if (Intrinsics.areEqual(notificationStyle, Notification.MetricStyle.class)) {
            return null;
        }
        if (Intrinsics.areEqual(notificationStyle, Notification.BigTextStyle.class) && z) {
            charSequenceExtraUnlessEmpty = getCharSequenceExtraUnlessEmpty(notification, "android.bigText");
        }
        return charSequenceExtraUnlessEmpty == null ? getCharSequenceExtraUnlessEmpty(notification, "android.text") : charSequenceExtraUnlessEmpty;
    }

    public static final CharSequence title(Notification notification, boolean z) {
        CharSequence name;
        Class notificationStyle = notification.getNotificationStyle();
        CharSequence charSequenceExtraUnlessEmpty = null;
        if (Intrinsics.areEqual(notificationStyle, Notification.BigTextStyle.class) || Intrinsics.areEqual(notificationStyle, Notification.BigPictureStyle.class) || Intrinsics.areEqual(notificationStyle, Notification.InboxStyle.class)) {
            if (z) {
                charSequenceExtraUnlessEmpty = getCharSequenceExtraUnlessEmpty(notification, "android.title.big");
            }
        } else if (Intrinsics.areEqual(notificationStyle, Notification.CallStyle.class)) {
            Bundle bundle = notification.extras;
            Person person = bundle != null ? (Person) bundle.getParcelable("android.callPerson", Person.class) : null;
            if (person != null && (name = person.getName()) != null && name.length() != 0) {
                charSequenceExtraUnlessEmpty = name;
            }
        }
        return charSequenceExtraUnlessEmpty == null ? getCharSequenceExtraUnlessEmpty(notification, "android.title") : charSequenceExtraUnlessEmpty;
    }

    public static final Icon verificationIcon(Notification notification) {
        Icon icon = (Icon) notification.extras.getParcelable("android.verificationIcon", Icon.class);
        if (icon == null || !Intrinsics.areEqual(notification.getNotificationStyle(), Notification.CallStyle.class)) {
            return null;
        }
        return icon;
    }

    public static final CharSequence verificationText(Notification notification) {
        CharSequence charSequence;
        Bundle bundle = notification.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence("android.verificationText")) == null || charSequence.length() <= 0 || !Intrinsics.areEqual(notification.getNotificationStyle(), Notification.CallStyle.class)) {
            return null;
        }
        return charSequence;
    }
}
