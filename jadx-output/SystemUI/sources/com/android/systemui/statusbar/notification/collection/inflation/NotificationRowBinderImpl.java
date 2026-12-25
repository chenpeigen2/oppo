package com.android.systemui.statusbar.notification.collection.inflation;

import android.app.Notification;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.view.ViewGroup;
import com.android.internal.util.NotificationMessagingUtil;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.notification.NotificationClicker;
import com.android.systemui.statusbar.notification.NotificationClicker$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.collection.CleanRowComponentBuilderEx;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotifInflaterImpl;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationRowBinderExt;
import com.android.systemui.statusbar.notification.collection.OplusResetContextFontScaleAndDensity;
import com.android.systemui.statusbar.notification.collection.inflation.NotifInflater;
import com.android.systemui.statusbar.notification.icon.IconManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotifBindPipeline;
import com.android.systemui.statusbar.notification.row.RowContentBindParams;
import com.android.systemui.statusbar.notification.row.RowContentBindStage;
import com.android.systemui.statusbar.notification.row.RowInflaterTask;
import com.android.systemui.statusbar.notification.row.dagger.ExpandableNotificationRowComponent;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationRowBinderImpl {
    public final CleanRowComponentBuilderEx mCleanRowComponentBuilderEx;
    public final Context mContext;
    public final ExpandableNotificationRowComponent.Builder mExpandableNotificationRowComponentBuilder;
    public final NotificationRowBinderExt mExt;
    public final FeatureFlags mFeatureFlags;
    public final IconManager mIconManager;
    public NotificationListContainer mListContainer;
    public final NotificationRowBinderLogger mLogger;
    public final NotifBindPipeline mNotifBindPipeline;
    public NotificationClicker mNotificationClicker;
    public final NotificationRemoteInputManager mNotificationRemoteInputManager;
    public NotificationPresenter mPresenter;
    public final RowContentBindStage mRowContentBindStage;
    public final Provider mRowInflaterTaskProvider;

    public NotificationRowBinderImpl(Context context, NotificationMessagingUtil notificationMessagingUtil, NotificationRemoteInputManager notificationRemoteInputManager, NotificationLockscreenUserManager notificationLockscreenUserManager, NotifBindPipeline notifBindPipeline, RowContentBindStage rowContentBindStage, Provider provider, ExpandableNotificationRowComponent.Builder builder, IconManager iconManager, NotificationRowBinderLogger notificationRowBinderLogger, Lazy lazy, NotificationRowBinderExt notificationRowBinderExt, OplusResetContextFontScaleAndDensity oplusResetContextFontScaleAndDensity, CleanRowComponentBuilderEx cleanRowComponentBuilderEx, FeatureFlags featureFlags) {
        this.mContext = context;
        oplusResetContextFontScaleAndDensity.createContextFontScaleAndDisplayDensity(context);
        this.mNotifBindPipeline = notifBindPipeline;
        this.mRowContentBindStage = rowContentBindStage;
        this.mNotificationRemoteInputManager = notificationRemoteInputManager;
        this.mRowInflaterTaskProvider = provider;
        this.mExpandableNotificationRowComponentBuilder = builder;
        this.mIconManager = iconManager;
        this.mLogger = notificationRowBinderLogger;
        this.mFeatureFlags = featureFlags;
        this.mExt = notificationRowBinderExt;
        this.mCleanRowComponentBuilderEx = cleanRowComponentBuilderEx;
    }

    public final void inflateContentViews(NotificationEntry notificationEntry, NotifInflater.Params params, ExpandableNotificationRow expandableNotificationRow, NotifInflaterImpl.AnonymousClass1 anonymousClass1) {
        boolean z = params.isMinimized;
        boolean z2 = params.isChildInGroup;
        expandableNotificationRow.setShowSnooze(params.getShowSnooze());
        RowContentBindStage rowContentBindStage = this.mRowContentBindStage;
        RowContentBindParams rowContentBindParams = (RowContentBindParams) rowContentBindStage.getStageParams(notificationEntry);
        rowContentBindParams.requireContentViews(1);
        rowContentBindParams.requireContentViews(2);
        rowContentBindParams.setUseMinimized(z);
        int redactionType = params.getRedactionType();
        rowContentBindParams.setRedactionType(redactionType);
        if (redactionType != 0) {
            rowContentBindParams.requireContentViews(8);
        } else {
            rowContentBindParams.markContentViewsFreeable(8);
        }
        boolean z3 = notificationEntry.getSbn().isGroup() && !notificationEntry.getSbn().getNotification().isGroupSummary() && notificationEntry.getParent() == GroupEntry.ROOT_ENTRY;
        if (z2 || z3) {
            rowContentBindParams.requireContentViews(16);
        } else {
            rowContentBindParams.markContentViewsFreeable(16);
        }
        if ((z2 || z3) && redactionType != 0) {
            rowContentBindParams.requireContentViews(128);
        } else {
            rowContentBindParams.markContentViewsFreeable(128);
        }
        if (params.isGroupSummary) {
            rowContentBindParams.requireContentViews(32);
            if (z) {
                rowContentBindParams.requireContentViews(64);
            }
        } else {
            rowContentBindParams.markContentViewsFreeable(32);
            rowContentBindParams.markContentViewsFreeable(64);
        }
        rowContentBindParams.mDirtyContentViews = rowContentBindParams.mContentViews;
        this.mLogger.logRequestingRebind(notificationEntry, params);
        NotificationRowBinderImpl$$ExternalSyntheticLambda1 notificationRowBinderImpl$$ExternalSyntheticLambda1 = new NotificationRowBinderImpl$$ExternalSyntheticLambda1();
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$0 = this;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$1 = notificationEntry;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$2 = expandableNotificationRow;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$3 = z;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$4 = redactionType;
        notificationRowBinderImpl$$ExternalSyntheticLambda1.f$5 = anonymousClass1;
        VarHandle.storeStoreFence();
        rowContentBindStage.requestRebind(notificationEntry, notificationRowBinderImpl$$ExternalSyntheticLambda1);
    }

    public final void inflateViews(NotificationEntry notificationEntry, NotifInflater.Params params, NotifInflaterImpl.AnonymousClass1 anonymousClass1) {
        ViewGroup viewParentForNotification = this.mListContainer.getViewParentForNotification();
        boolean zRowExists = notificationEntry.rowExists();
        IconManager iconManager = this.mIconManager;
        NotificationRowBinderLogger notificationRowBinderLogger = this.mLogger;
        if (zRowExists) {
            notificationRowBinderLogger.logUpdatingRow(notificationEntry, params);
            iconManager.updateIcons(notificationEntry, false);
            ExpandableNotificationRow row = notificationEntry.getRow();
            row.reset();
            updateRow(notificationEntry, row);
            inflateContentViews(notificationEntry, params, row, anonymousClass1);
            return;
        }
        notificationRowBinderLogger.logCreatingRow(notificationEntry, params);
        iconManager.createIcons(notificationEntry);
        notificationRowBinderLogger.logInflatingRow(notificationEntry);
        RowInflaterTask rowInflaterTask = (RowInflaterTask) this.mRowInflaterTaskProvider.get();
        Context context = this.mContext;
        NotificationRowBinderImpl$$ExternalSyntheticLambda0 notificationRowBinderImpl$$ExternalSyntheticLambda0 = new NotificationRowBinderImpl$$ExternalSyntheticLambda0();
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$0 = this;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$1 = notificationEntry;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$2 = params;
        notificationRowBinderImpl$$ExternalSyntheticLambda0.f$3 = anonymousClass1;
        VarHandle.storeStoreFence();
        rowInflaterTask.inflate(context, viewParentForNotification, notificationEntry, null, notificationRowBinderImpl$$ExternalSyntheticLambda0);
    }

    public void setNotificationClicker(NotificationClicker notificationClicker) {
        this.mNotificationClicker = notificationClicker;
    }

    public final void updateRow(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        int i = notificationEntry.targetSdk;
        expandableNotificationRow.setLegacy(i >= 9 && i < 21);
        View.OnClickListener onClickListener = this.mNotificationClicker;
        Objects.requireNonNull(onClickListener);
        StatusBarNotification sbn = notificationEntry.getSbn();
        boolean zIsBubble = expandableNotificationRow.getEntryAdapter().isBubble();
        Notification notification = sbn.getNotification();
        if (notification.contentIntent == null && notification.fullScreenIntent == null && !zIsBubble) {
            expandableNotificationRow.setBubbleClickListener(null);
        } else {
            NotificationClicker$$ExternalSyntheticLambda1 notificationClicker$$ExternalSyntheticLambda1 = new NotificationClicker$$ExternalSyntheticLambda1();
            notificationClicker$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            expandableNotificationRow.setBubbleClickListener(notificationClicker$$ExternalSyntheticLambda1);
        }
        expandableNotificationRow.setOnClickListener(onClickListener);
    }
}
