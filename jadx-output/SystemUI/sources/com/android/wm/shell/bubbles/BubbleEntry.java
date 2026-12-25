package com.android.wm.shell.bubbles;

import android.app.Notification;
import android.content.LocusId;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BubbleEntry {
    private boolean mIsDismissable;
    private NotificationListenerService.Ranking mRanking;
    private StatusBarNotification mSbn;
    private boolean mShouldSuppressNotificationDot;
    private boolean mShouldSuppressNotificationList;
    private boolean mShouldSuppressPeek;

    public BubbleEntry(StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, boolean z, boolean z2, boolean z3, boolean z4) {
        this.mSbn = statusBarNotification;
        this.mRanking = ranking;
        this.mIsDismissable = z;
        this.mShouldSuppressNotificationDot = z2;
        this.mShouldSuppressNotificationList = z3;
        this.mShouldSuppressPeek = z4;
    }

    public boolean canBubble() {
        return this.mRanking.canBubble();
    }

    public Notification.BubbleMetadata getBubbleMetadata() {
        return getStatusBarNotification().getNotification().getBubbleMetadata();
    }

    public String getGroupKey() {
        return this.mSbn.getGroupKey();
    }

    public String getKey() {
        return this.mSbn.getKey();
    }

    public LocusId getLocusId() {
        return this.mSbn.getNotification().getLocusId();
    }

    public NotificationListenerService.Ranking getRanking() {
        return this.mRanking;
    }

    public StatusBarNotification getStatusBarNotification() {
        return this.mSbn;
    }

    public boolean isBubble() {
        return (this.mSbn.getNotification().flags & 4096) != 0;
    }

    public boolean isDismissable() {
        return this.mIsDismissable;
    }

    public boolean setFlagBubble(boolean z) {
        boolean zIsBubble = isBubble();
        if (!z) {
            this.mSbn.getNotification().flags &= -4097;
        } else if (getBubbleMetadata() != null && canBubble()) {
            this.mSbn.getNotification().flags |= 4096;
        }
        return zIsBubble != isBubble();
    }

    public boolean shouldSuppressNotificationDot() {
        return this.mShouldSuppressNotificationDot;
    }

    public boolean shouldSuppressNotificationList() {
        return this.mShouldSuppressNotificationList;
    }

    public boolean shouldSuppressPeek() {
        return this.mShouldSuppressPeek;
    }
}
