package com.android.systemui.statusbar.notification.row;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationGutsManager$$ExternalSyntheticLambda13 implements Runnable {
    public /* synthetic */ ExpandableNotificationRow f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ExpandableNotificationRow expandableNotificationRow = this.f$0;
        expandableNotificationRow.resetTranslation();
        expandableNotificationRow.updateContentAccessibilityImportanceForGuts(false);
    }
}
