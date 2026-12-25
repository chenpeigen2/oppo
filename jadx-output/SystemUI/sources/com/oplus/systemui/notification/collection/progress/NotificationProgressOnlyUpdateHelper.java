package com.oplus.systemui.notification.collection.progress;

import android.R;
import android.app.Notification;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RemoteViews;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationProgressOnlyUpdateHelper {
    private static final String TAG = "NotifProgressOnlyUpdate";
    public static final NotificationProgressOnlyUpdateHelper INSTANCE = new NotificationProgressOnlyUpdateHelper();
    private static final Set<String> PROGRESS_ONLY_UPDATE_BLACKLIST = SetsKt__SetsJVMKt.setOf("com.apkpure.aegon");
    private static final String[] UI_EXTRAS_KEYS = {"android.title", "android.title.big", "android.text", "android.bigText", "android.subText", "android.infoText", "android.summaryText", "android.showWhen", "android.showChronometer", "android.chronometerCountDown", "android.colorized", "android.template", "android.substName", "android.largeIcon.big"};

    public static boolean applyProgress(int i, int i2, View view, boolean z) {
        if (view == null) {
            return false;
        }
        View viewFindViewById = view.findViewById(R.id.progress);
        if (!(viewFindViewById instanceof ProgressBar)) {
            return false;
        }
        ProgressBar progressBar = (ProgressBar) viewFindViewById;
        if (progressBar.getMax() != i2) {
            progressBar.setMax(i2);
        }
        if (progressBar.isIndeterminate() != z) {
            progressBar.setIndeterminate(z);
        }
        if (z || progressBar.getProgress() == i) {
            return true;
        }
        progressBar.setProgress(i);
        return true;
    }

    public static boolean hasAppCustomRemoteViews(Notification notification, String str) {
        String str2;
        String str3;
        String str4;
        if (str == null || str.length() == 0) {
            return false;
        }
        RemoteViews remoteViews = notification.contentView;
        if (remoteViews != null && (str4 = remoteViews.getPackage()) != null && str4.equals(str)) {
            return true;
        }
        RemoteViews remoteViews2 = notification.bigContentView;
        if (remoteViews2 != null && (str3 = remoteViews2.getPackage()) != null && str3.equals(str)) {
            return true;
        }
        RemoteViews remoteViews3 = notification.headsUpContentView;
        return (remoteViews3 == null || (str2 = remoteViews3.getPackage()) == null || !str2.equals(str)) ? false : true;
    }

    public static boolean remoteViewsSameLayout(RemoteViews remoteViews, RemoteViews remoteViews2) {
        if (remoteViews == null && remoteViews2 == null) {
            return true;
        }
        return remoteViews != null && remoteViews2 != null && remoteViews.getLayoutId() == remoteViews2.getLayoutId() && TextUtils.equals(remoteViews.getPackage(), remoteViews2.getPackage());
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean tryUpdateProgressOnly(com.android.systemui.statusbar.notification.collection.NotificationEntry r14, android.service.notification.StatusBarNotification r15) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.collection.progress.NotificationProgressOnlyUpdateHelper.tryUpdateProgressOnly(com.android.systemui.statusbar.notification.collection.NotificationEntry, android.service.notification.StatusBarNotification):boolean");
    }
}
