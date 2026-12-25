package com.android.systemui.statusbar.notification.logging;

import android.app.Notification;
import android.app.Person;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationMemoryMeter {
    private static final String AUTOGROUP_KEY = "ranker_group";
    private static final String CAR_EXTENSIONS = "android.car.EXTENSIONS";
    private static final String CAR_EXTENSIONS_LARGE_ICON = "large_icon";
    public static final NotificationMemoryMeter INSTANCE = new NotificationMemoryMeter();
    private static final String TV_EXTENSIONS = "android.tv.EXTENSIONS";
    private static final String WEARABLE_EXTENSIONS = "android.wearable.EXTENSIONS";
    private static final String WEARABLE_EXTENSIONS_BACKGROUND = "background";

    private NotificationMemoryMeter() {
    }

    public static int computeBitmapUse(Bitmap bitmap, HashSet hashSet) {
        int iIdentityHashCode = System.identityHashCode(bitmap);
        if (hashSet != null && hashSet.contains(Integer.valueOf(iIdentityHashCode))) {
            return 0;
        }
        if (hashSet != null) {
            hashSet.add(Integer.valueOf(iIdentityHashCode));
        }
        return bitmap.getAllocationByteCount();
    }

    public static int computeBundleSize(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            bundle.writeToParcel(parcelObtain, 0);
            return parcelObtain.dataSize();
        } finally {
            parcelObtain.recycle();
        }
    }

    public static int computeIconUse(Icon icon, HashSet hashSet) {
        Integer numValueOf = icon != null ? Integer.valueOf(icon.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return computeBitmapUse(icon.getBitmap(), hashSet);
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            return computeBitmapUse(icon.getBitmap(), hashSet);
        }
        if (numValueOf == null || numValueOf.intValue() != 3) {
            return 0;
        }
        int iIdentityHashCode = System.identityHashCode(icon.getDataBytes());
        if (hashSet.contains(Integer.valueOf(iIdentityHashCode))) {
            return 0;
        }
        hashSet.add(Integer.valueOf(iIdentityHashCode));
        return icon.getDataLength();
    }

    public static int computeParcelableUse(Bundle bundle, String str, HashSet hashSet) {
        Parcelable parcelable = bundle != null ? bundle.getParcelable(str) : null;
        if (parcelable instanceof Bitmap) {
            return computeBitmapUse((Bitmap) parcelable, hashSet);
        }
        if (parcelable instanceof Icon) {
            return computeIconUse((Icon) parcelable, hashSet);
        }
        if (parcelable instanceof Person) {
            return computeIconUse(((Person) parcelable).getIcon(), hashSet);
        }
        return 0;
    }

    public final NotificationObjectUsage notificationMemoryUse(Notification notification, HashSet<Integer> hashSet) {
        int iComputeIconUse;
        int iComputeBundleSize;
        int iComputeBundleSize2;
        int iComputeBundleSize3;
        int i;
        Bundle bundle = notification.extras;
        int iComputeIconUse2 = computeIconUse(notification.getSmallIcon(), hashSet);
        int iComputeIconUse3 = computeIconUse(notification.getLargeIcon(), hashSet);
        int iComputeParcelableUse = computeParcelableUse(bundle, "android.largeIcon.big", hashSet);
        int iComputeParcelableUse2 = computeParcelableUse(bundle, "android.pictureIcon", hashSet) + computeParcelableUse(bundle, "android.picture", hashSet);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null) {
            int size = parcelableArrayList.size();
            iComputeIconUse = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = parcelableArrayList.get(i2);
                i2++;
                NotificationMemoryMeter notificationMemoryMeter = INSTANCE;
                Icon icon = ((Person) obj).getIcon();
                notificationMemoryMeter.getClass();
                iComputeIconUse += computeIconUse(icon, hashSet);
            }
        } else {
            iComputeIconUse = 0;
        }
        int iComputeParcelableUse3 = computeParcelableUse(bundle, "android.callPerson", hashSet);
        int iComputeParcelableUse4 = computeParcelableUse(bundle, "android.verificationIcon", hashSet);
        int iComputeIconUse4 = 0;
        for (Notification.MessagingStyle.Message message : Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages"))) {
            NotificationMemoryMeter notificationMemoryMeter2 = INSTANCE;
            Person senderPerson = message.getSenderPerson();
            Icon icon2 = senderPerson != null ? senderPerson.getIcon() : null;
            notificationMemoryMeter2.getClass();
            iComputeIconUse4 += computeIconUse(icon2, hashSet);
        }
        int iComputeIconUse5 = 0;
        for (Notification.MessagingStyle.Message message2 : Notification.MessagingStyle.Message.getMessagesFromBundleArray(bundle.getParcelableArray("android.messages.historic"))) {
            NotificationMemoryMeter notificationMemoryMeter3 = INSTANCE;
            Person senderPerson2 = message2.getSenderPerson();
            Icon icon3 = senderPerson2 != null ? senderPerson2.getIcon() : null;
            notificationMemoryMeter3.getClass();
            iComputeIconUse5 += computeIconUse(icon3, hashSet);
        }
        Bundle bundle2 = bundle.getBundle(CAR_EXTENSIONS);
        if (bundle2 != null) {
            INSTANCE.getClass();
            iComputeBundleSize = computeBundleSize(bundle2);
        } else {
            iComputeBundleSize = 0;
        }
        int iComputeParcelableUse5 = computeParcelableUse(bundle2, CAR_EXTENSIONS_LARGE_ICON, hashSet);
        Bundle bundle3 = bundle.getBundle(TV_EXTENSIONS);
        if (bundle3 != null) {
            INSTANCE.getClass();
            iComputeBundleSize2 = computeBundleSize(bundle3);
        } else {
            iComputeBundleSize2 = 0;
        }
        Bundle bundle4 = bundle.getBundle(WEARABLE_EXTENSIONS);
        if (bundle4 != null) {
            INSTANCE.getClass();
            iComputeBundleSize3 = computeBundleSize(bundle4);
        } else {
            iComputeBundleSize3 = 0;
        }
        int iComputeParcelableUse6 = computeParcelableUse(bundle4, WEARABLE_EXTENSIONS_BACKGROUND, hashSet);
        if (Intrinsics.areEqual(notification.getGroup(), AUTOGROUP_KEY)) {
            i = 8;
        } else {
            Class notificationStyle = notification.getNotificationStyle();
            String name = notificationStyle != null ? notificationStyle.getName() : null;
            i = name == null ? 0 : name.equals(Notification.BigTextStyle.class.getName()) ? 2 : name.equals(Notification.BigPictureStyle.class.getName()) ? 1 : name.equals(Notification.InboxStyle.class.getName()) ? 5 : name.equals(Notification.MediaStyle.class.getName()) ? 6 : name.equals(Notification.DecoratedCustomViewStyle.class.getName()) ? 4 : name.equals(Notification.MessagingStyle.class.getName()) ? 7 : name.equals(Notification.CallStyle.class.getName()) ? 3 : -1000;
        }
        return new NotificationObjectUsage(iComputeIconUse2, iComputeIconUse3, computeBundleSize(bundle), i, iComputeParcelableUse + iComputeIconUse + iComputeParcelableUse3 + iComputeParcelableUse4 + iComputeIconUse4 + iComputeIconUse5, iComputeParcelableUse2, iComputeBundleSize + iComputeParcelableUse5 + iComputeBundleSize2 + iComputeBundleSize3 + iComputeParcelableUse6, (notification.contentView == null && notification.bigContentView == null) ? false : true);
    }

    public final NotificationMemoryUsage notificationMemoryUse(NotificationEntry notificationEntry, HashSet<Integer> hashSet) {
        return new NotificationMemoryUsage(notificationEntry.getSbn().getPackageName(), notificationEntry.getSbn().getUid(), NotificationUtils.logKey(notificationEntry.getSbn().getKey()), notificationEntry.getSbn().getNotification(), notificationMemoryUse(notificationEntry.getSbn().getNotification(), hashSet), NotificationMemoryViewWalker.INSTANCE.getViewUsage(notificationEntry.getRow()));
    }

    public final List<NotificationMemoryUsage> notificationMemoryUse(Collection<? extends NotificationEntry> collection) {
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(collection), new NotificationMemoryMeter$$ExternalSyntheticLambda0()));
    }
}
