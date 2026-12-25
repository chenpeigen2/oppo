package com.oplus.systemui.notification.extbutton;

import com.oplus.systemui.notification.extbutton.ui.NotificationExtButtonView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonRowData {
    private Integer addRemoveContentBase;
    private Integer addRemoveHeightExtra;
    public boolean addRemovePendingDetach;
    public boolean extButtonPendingHide;
    private Integer groupAnimContentBase;
    private Integer groupExpansionExtButtonVisibleHeight;
    private Integer groupExpansionHeightExtra;
    public boolean groupPushExposeReported;
    private NotificationExtButtonView mirrorExtButtonView;
    private NotificationExtButtonView notificationExtButtonView;

    public final void clearAddRemove() {
        this.addRemoveHeightExtra = null;
        this.addRemoveContentBase = null;
        this.addRemovePendingDetach = false;
    }

    public final void clearGroupExpansion() {
        this.groupExpansionHeightExtra = null;
        this.groupAnimContentBase = null;
        this.groupExpansionExtButtonVisibleHeight = null;
    }

    public final Integer getAddRemoveContentBase() {
        return this.addRemoveContentBase;
    }

    public final Integer getAddRemoveHeightExtra() {
        return this.addRemoveHeightExtra;
    }

    public final boolean getAddRemovePendingDetach() {
        return this.addRemovePendingDetach;
    }

    public final boolean getExtButtonPendingHide() {
        return this.extButtonPendingHide;
    }

    public final Integer getGroupAnimContentBase() {
        return this.groupAnimContentBase;
    }

    public final Integer getGroupExpansionExtButtonVisibleHeight() {
        return this.groupExpansionExtButtonVisibleHeight;
    }

    public final Integer getGroupExpansionHeightExtra() {
        return this.groupExpansionHeightExtra;
    }

    public final boolean getGroupPushExposeReported() {
        return this.groupPushExposeReported;
    }

    public final NotificationExtButtonView getMirrorExtButtonView() {
        return this.mirrorExtButtonView;
    }

    public final NotificationExtButtonView getNotificationExtButtonView() {
        return this.notificationExtButtonView;
    }

    public final boolean hasAddRemoveHeightExtra() {
        return this.addRemoveHeightExtra != null;
    }

    public final void setAddRemoveContentBase(Integer num) {
        this.addRemoveContentBase = num;
    }

    public final void setAddRemoveHeightExtra(Integer num) {
        this.addRemoveHeightExtra = num;
    }

    public final void setAddRemovePendingDetach(boolean z) {
        this.addRemovePendingDetach = z;
    }

    public final void setExtButtonPendingHide(boolean z) {
        this.extButtonPendingHide = z;
    }

    public final void setGroupAnimContentBase(Integer num) {
        this.groupAnimContentBase = num;
    }

    public final void setGroupExpansionExtButtonVisibleHeight(Integer num) {
        this.groupExpansionExtButtonVisibleHeight = num;
    }

    public final void setGroupExpansionHeightExtra(Integer num) {
        this.groupExpansionHeightExtra = num;
    }

    public final void setGroupPushExposeReported(boolean z) {
        this.groupPushExposeReported = z;
    }

    public final void setMirrorExtButtonView(NotificationExtButtonView notificationExtButtonView) {
        this.mirrorExtButtonView = notificationExtButtonView;
    }

    public final void setNotificationExtButtonView(NotificationExtButtonView notificationExtButtonView) {
        this.notificationExtButtonView = notificationExtButtonView;
    }
}
