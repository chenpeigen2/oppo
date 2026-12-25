package com.android.systemui.statusbar.notification.collection.inflation;

import android.content.pm.PackageManager;
import android.util.ArrayMap;
import com.android.systemui.flags.Flags;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.NotifBindPipelineLogger;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter$$ExternalSyntheticLambda4;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class NotificationRowBinderImpl$$ExternalSyntheticLambda0 implements RowInflaterTask.RowInflationFinishedListener {
    public /* synthetic */ NotificationRowBinderImpl f$0;
    public /* synthetic */ NotificationEntry f$1;
    public /* synthetic */ NotifInflater.Params f$2;
    public /* synthetic */ NotifInflaterImpl.AnonymousClass1 f$3;

    @Override // com.android.systemui.statusbar.notification.row.RowInflaterTask.RowInflationFinishedListener
    public final void onInflationFinished(ExpandableNotificationRow expandableNotificationRow) throws PackageManager.NameNotFoundException {
        NotificationRowBinderImpl notificationRowBinderImpl = this.f$0;
        NotificationEntry notificationEntry = this.f$1;
        NotifInflater.Params params = this.f$2;
        NotifInflaterImpl.AnonymousClass1 anonymousClass1 = this.f$3;
        notificationRowBinderImpl.mLogger.logInflatedRow(notificationEntry);
        ExpandableNotificationRowComponent.Builder builder = notificationRowBinderImpl.mExpandableNotificationRowComponentBuilder;
        ExpandableNotificationRowComponent expandableNotificationRowComponentBuild = builder.expandableNotificationRow(expandableNotificationRow).pipelineEntry(notificationEntry).onExpandClickListener(notificationRowBinderImpl.mPresenter).build();
        notificationRowBinderImpl.mCleanRowComponentBuilderEx.releaseExpandableNotificationRowComponentBuilder(builder);
        ExpandableNotificationRowController expandableNotificationRowController = expandableNotificationRowComponentBuild.getExpandableNotificationRowController();
        expandableNotificationRowController.init(notificationEntry);
        notificationEntry.setRowController(expandableNotificationRowController);
        if (notificationRowBinderImpl.mFeatureFlags.isEnabled(Flags.BIGPICTURE_NOTIFICATION_LAZY_LOADING)) {
            expandableNotificationRow.setBigPictureIconManager(expandableNotificationRowComponentBuild.getBigPictureIconManager());
        }
        notificationRowBinderImpl.mListContainer.bindRow(expandableNotificationRow);
        expandableNotificationRow.setRemoteInputController(notificationRowBinderImpl.mNotificationRemoteInputManager.mRemoteInputController);
        notificationEntry.setRow(expandableNotificationRow);
        NotifBindPipeline notifBindPipeline = notificationRowBinderImpl.mNotifBindPipeline;
        NotifBindPipelineLogger notifBindPipelineLogger = notifBindPipeline.mLogger;
        notifBindPipelineLogger.logManagedRow(notificationEntry);
        notifBindPipelineLogger.logManagedRow(notificationEntry);
        NotifBindPipeline.BindEntry bindEntry = (NotifBindPipeline.BindEntry) ((ArrayMap) notifBindPipeline.mBindEntries).get(notificationEntry);
        if (bindEntry != null) {
            bindEntry.row = expandableNotificationRow;
            if (bindEntry.invalidated) {
                notifBindPipeline.requestPipelineRun(notificationEntry);
            }
        }
        StatusBarNotificationPresenter statusBarNotificationPresenter = (StatusBarNotificationPresenter) notificationRowBinderImpl.mPresenter;
        expandableNotificationRow.setAboveShelfChangedListener(statusBarNotificationPresenter.mAboveShelfObserver);
        KeyguardStateController keyguardStateController = statusBarNotificationPresenter.mKeyguardStateController;
        Objects.requireNonNull(keyguardStateController);
        StatusBarNotificationPresenter$$ExternalSyntheticLambda4 statusBarNotificationPresenter$$ExternalSyntheticLambda4 = new StatusBarNotificationPresenter$$ExternalSyntheticLambda4();
        statusBarNotificationPresenter$$ExternalSyntheticLambda4.f$0 = keyguardStateController;
        VarHandle.storeStoreFence();
        expandableNotificationRow.setSecureStateProvider(statusBarNotificationPresenter$$ExternalSyntheticLambda4);
        notificationRowBinderImpl.updateRow(notificationEntry, expandableNotificationRow);
        notificationRowBinderImpl.inflateContentViews(notificationEntry, params, expandableNotificationRow, anonymousClass1);
        notificationRowBinderImpl.mExt.bindRowForBlurController(expandableNotificationRow, notificationEntry);
    }
}
