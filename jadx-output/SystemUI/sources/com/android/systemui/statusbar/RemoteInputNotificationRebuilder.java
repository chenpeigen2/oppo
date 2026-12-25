package com.android.systemui.statusbar;

import android.annotation.NonNull;
import android.app.Notification;
import android.app.RemoteInputHistoryItem;
import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.text.SpanWatcher;
import android.text.Spannable;
import com.android.internal.annotations.VisibleForTesting;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntFunction;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class RemoteInputNotificationRebuilder {
    public final Context mContext;

    public RemoteInputNotificationRebuilder(Context context) {
        this.mContext = context;
    }

    @NonNull
    @VisibleForTesting
    public StatusBarNotification rebuildWithRemoteInputInserted(NotificationEntry notificationEntry, CharSequence charSequence, boolean z, String str, Uri uri) {
        StatusBarNotification sbn = notificationEntry.getSbn();
        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(this.mContext, sbn.getNotification().clone());
        if (notificationEntry.remoteInputs == null) {
            notificationEntry.remoteInputs = new ArrayList();
        }
        final int i = 0;
        if (charSequence != null && (charSequence instanceof Spannable)) {
            Spannable spannable = (Spannable) charSequence;
            SpanWatcher[] spanWatcherArr = (SpanWatcher[]) spannable.getSpans(0, charSequence.length(), SpanWatcher.class);
            int length = spanWatcherArr.length;
            for (SpanWatcher spanWatcher : spanWatcherArr) {
                spannable.removeSpan(spanWatcher);
            }
        }
        if (charSequence != null || uri != null) {
            notificationEntry.remoteInputs.add(0, uri != null ? new RemoteInputHistoryItem(str, uri, charSequence) : new RemoteInputHistoryItem(charSequence));
        }
        Parcelable[] parcelableArray = sbn.getNotification().extras.getParcelableArray("android.remoteInputHistoryItems");
        List list = notificationEntry.remoteInputs;
        final int i2 = 1;
        builderRecoverBuilder.setRemoteInputHistory(parcelableArray != null ? (RemoteInputHistoryItem[]) Stream.concat(list.stream(), Arrays.stream(parcelableArray).map(new RemoteInputNotificationRebuilder$$ExternalSyntheticLambda0())).toArray(new IntFunction() { // from class: com.android.systemui.statusbar.RemoteInputNotificationRebuilder$$ExternalSyntheticLambda1
            @Override // java.util.function.IntFunction
            public final Object apply(int i3) {
                switch (i) {
                    case 0:
                        return new RemoteInputHistoryItem[i3];
                    default:
                        return new RemoteInputHistoryItem[i3];
                }
            }
        }) : (RemoteInputHistoryItem[]) list.toArray(new IntFunction() { // from class: com.android.systemui.statusbar.RemoteInputNotificationRebuilder$$ExternalSyntheticLambda1
            @Override // java.util.function.IntFunction
            public final Object apply(int i3) {
                switch (i2) {
                    case 0:
                        return new RemoteInputHistoryItem[i3];
                    default:
                        return new RemoteInputHistoryItem[i3];
                }
            }
        }));
        builderRecoverBuilder.setShowRemoteInputSpinner(z);
        builderRecoverBuilder.setHideSmartReplies(true);
        Notification notificationBuild = builderRecoverBuilder.build();
        notificationBuild.contentView = sbn.getNotification().contentView;
        notificationBuild.bigContentView = sbn.getNotification().bigContentView;
        notificationBuild.headsUpContentView = sbn.getNotification().headsUpContentView;
        return new StatusBarNotification(sbn.getPackageName(), sbn.getOpPkg(), sbn.getId(), sbn.getTag(), sbn.getUid(), sbn.getInitialPid(), notificationBuild, sbn.getUser(), sbn.getOverrideGroupKey(), sbn.getPostTime());
    }
}
