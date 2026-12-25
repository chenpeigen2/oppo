package com.android.systemui.statusbar.notification.row;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.IconDrawableFactory;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.settingslib.notification.ConversationIconFactory;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.WindowRootViewVisibilityInteractor;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewListener;
import com.android.systemui.statusbar.notification.collection.render.NotifGutsViewManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.PackageDemotionInteractor;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.NotificationInfo;
import com.android.systemui.statusbar.notification.row.icon.NotificationIconStyleProvider;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.phone.StatusBarNotificationPresenter;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.wmshell.BubblesManager;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationGutsManager implements NotifGutsViewManager, CoreStartable {
    public final AccessibilityManager mAccessibilityManager;
    public final ActivityManagerWrapper mActivityManagerWrapper;
    public final ActivityStarter mActivityStarter;
    public final AppIconProvider mAppIconProvider;
    public final Handler mBgHandler;
    public final Optional mBubblesManagerOptional;
    public final ChannelEditorDialogController mChannelEditorDialogController;
    public final Context mContext;
    public final UserContextProvider mContextTracker;
    public final DeviceProvisionedController mDeviceProvisionedController;
    public NotifGutsViewListener mGutsListener;
    public final NotificationIconStyleProvider mIconStyleProvider;
    public final JavaAdapter mJavaAdapter;
    public final LauncherApps mLauncherApps;
    public NotificationListContainer mListContainer;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final Handler mMainHandler;
    public final MetricsLogger mMetricsLogger;
    public NotificationActivityStarter mNotificationActivityStarter;
    public NotificationGuts mNotificationGutsExposed;
    public final INotificationManager mNotificationManager;
    public StatusBarNotificationPresenter.AnonymousClass2 mOnSettingsClickListener;
    public final OnUserInteractionCallback mOnUserInteractionCallback;
    public NotificationGutsManager$$ExternalSyntheticLambda1 mOpenRunnable;
    public final PackageDemotionInteractor mPackageDemotionInteractor;
    public final PeopleSpaceWidgetManager mPeopleSpaceWidgetManager;
    public final PowerInteractor mPowerInteractor;
    public NotificationPresenter mPresenter;
    public final ShadeController mShadeController;
    public final ShortcutManager mShortcutManager;
    public final StatusBarStateController mStatusBarStateController;
    public final UiEventLogger mUiEventLogger;
    public final UserManager mUserManager;
    public final WindowRootViewVisibilityInteractor mWindowRootViewVisibilityInteractor;

    public NotificationGutsManager(Context context, Handler handler, Handler handler2, JavaAdapter javaAdapter, AccessibilityManager accessibilityManager, HighPriorityProvider highPriorityProvider, INotificationManager iNotificationManager, AppIconProvider appIconProvider, NotificationIconStyleProvider notificationIconStyleProvider, UserManager userManager, PeopleSpaceWidgetManager peopleSpaceWidgetManager, LauncherApps launcherApps, ShortcutManager shortcutManager, ChannelEditorDialogController channelEditorDialogController, PackageDemotionInteractor packageDemotionInteractor, UserContextProvider userContextProvider, Optional<BubblesManager> optional, UiEventLogger uiEventLogger, OnUserInteractionCallback onUserInteractionCallback, ShadeController shadeController, WindowRootViewVisibilityInteractor windowRootViewVisibilityInteractor, NotificationLockscreenUserManager notificationLockscreenUserManager, StatusBarStateController statusBarStateController, DeviceProvisionedController deviceProvisionedController, MetricsLogger metricsLogger, HeadsUpManager headsUpManager, ActivityStarter activityStarter, ActivityManagerWrapper activityManagerWrapper, PowerInteractor powerInteractor) {
        this.mContext = context;
        this.mMainHandler = handler;
        this.mBgHandler = handler2;
        this.mJavaAdapter = javaAdapter;
        this.mAccessibilityManager = accessibilityManager;
        this.mNotificationManager = iNotificationManager;
        this.mAppIconProvider = appIconProvider;
        this.mIconStyleProvider = notificationIconStyleProvider;
        this.mUserManager = userManager;
        this.mPeopleSpaceWidgetManager = peopleSpaceWidgetManager;
        this.mLauncherApps = launcherApps;
        this.mShortcutManager = shortcutManager;
        this.mContextTracker = userContextProvider;
        this.mChannelEditorDialogController = channelEditorDialogController;
        this.mPackageDemotionInteractor = packageDemotionInteractor;
        this.mBubblesManagerOptional = optional;
        this.mUiEventLogger = uiEventLogger;
        this.mOnUserInteractionCallback = onUserInteractionCallback;
        this.mShadeController = shadeController;
        this.mWindowRootViewVisibilityInteractor = windowRootViewVisibilityInteractor;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mStatusBarStateController = statusBarStateController;
        this.mDeviceProvisionedController = deviceProvisionedController;
        this.mMetricsLogger = metricsLogger;
        this.mActivityStarter = activityStarter;
        this.mActivityManagerWrapper = activityManagerWrapper;
        this.mPowerInteractor = powerInteractor;
    }

    @VisibleForTesting
    public boolean bindGuts(ExpandableNotificationRow expandableNotificationRow, NotificationMenuRowPlugin.MenuItem menuItem) {
        StatusBarNotification sbn = expandableNotificationRow.getEntryAdapter().getSbn();
        NotificationListenerService.Ranking ranking = expandableNotificationRow.getEntryAdapter().getRanking();
        if ((sbn == null || ranking == null) && !expandableNotificationRow.mIsBundle) {
            return false;
        }
        expandableNotificationRow.setGutsView(menuItem);
        if (sbn != null) {
            expandableNotificationRow.setTag(sbn.getPackageName());
        }
        NotificationGuts guts = expandableNotificationRow.getGuts();
        NotificationGutsManager$$ExternalSyntheticLambda0 notificationGutsManager$$ExternalSyntheticLambda0 = new NotificationGutsManager$$ExternalSyntheticLambda0();
        notificationGutsManager$$ExternalSyntheticLambda0.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        guts.setClosedListener(notificationGutsManager$$ExternalSyntheticLambda0);
        Object gutsContent = menuItem.getGutsContent();
        try {
            if (gutsContent instanceof NotificationSnooze) {
                NotificationSnooze notificationSnooze = (NotificationSnooze) gutsContent;
                NotificationGuts guts2 = expandableNotificationRow.getGuts();
                notificationSnooze.setSnoozeListener(this.mListContainer.getSwipeActionHelper());
                notificationSnooze.setStatusBarNotification(sbn);
                notificationSnooze.setSnoozeOptions(ranking.getSnoozeCriteria());
                NotificationGutsManager$$ExternalSyntheticLambda0 notificationGutsManager$$ExternalSyntheticLambda02 = new NotificationGutsManager$$ExternalSyntheticLambda0();
                notificationGutsManager$$ExternalSyntheticLambda02.f$0 = this;
                notificationGutsManager$$ExternalSyntheticLambda02.f$1 = expandableNotificationRow;
                VarHandle.storeStoreFence();
                guts2.setHeightChangedListener(notificationGutsManager$$ExternalSyntheticLambda02);
                return true;
            }
            if (gutsContent instanceof NotificationConversationInfo) {
                initializeConversationNotificationInfo(expandableNotificationRow, sbn, ranking, (NotificationConversationInfo) gutsContent);
                return true;
            }
            if (gutsContent instanceof PartialConversationInfo) {
                initializePartialConversationNotificationInfo(expandableNotificationRow, sbn, ranking, (PartialConversationInfo) gutsContent);
                return true;
            }
            if (gutsContent instanceof PromotedPermissionGutsContent) {
                NotificationGutsManager$$ExternalSyntheticLambda11 notificationGutsManager$$ExternalSyntheticLambda11 = new NotificationGutsManager$$ExternalSyntheticLambda11();
                notificationGutsManager$$ExternalSyntheticLambda11.f$0 = this;
                notificationGutsManager$$ExternalSyntheticLambda11.f$1 = sbn;
                VarHandle.storeStoreFence();
                ((PromotedPermissionGutsContent) gutsContent).setOnDemoteAction(notificationGutsManager$$ExternalSyntheticLambda11);
                return true;
            }
            if (gutsContent instanceof BundledNotificationInfo) {
                initializeBundledNotificationInfo(expandableNotificationRow, sbn, ranking, (BundledNotificationInfo) gutsContent);
                return true;
            }
            if (!(gutsContent instanceof NotificationInfo)) {
                return true;
            }
            initializeNotificationInfo(expandableNotificationRow, sbn, ranking, (NotificationInfo) gutsContent);
            return true;
        } catch (Exception e) {
            Log.e("NotificationGutsManager", "error binding guts", e);
            return false;
        }
    }

    public final void closeAndSaveGuts(boolean z, boolean z2, boolean z3, boolean z4) {
        NotificationListContainer notificationListContainer;
        NotificationGuts notificationGuts = this.mNotificationGutsExposed;
        if (notificationGuts != null) {
            notificationGuts.removeCallbacks(this.mOpenRunnable);
            NotificationGuts notificationGuts2 = this.mNotificationGutsExposed;
            NotificationGuts.GutsContent gutsContent = notificationGuts2.mGutsContent;
            if (gutsContent != null && ((gutsContent.isLeavebehind() && z) || (!notificationGuts2.mGutsContent.isLeavebehind() && z3))) {
                notificationGuts2.closeControls(-1, -1, notificationGuts2.mGutsContent.shouldBeSavedOnClose(), z2);
            }
        }
        if (!z4 || (notificationListContainer = this.mListContainer) == null) {
            return;
        }
        notificationListContainer.resetExposedMenuView(false, true);
    }

    public NotificationGuts getExposedGuts() {
        return this.mNotificationGutsExposed;
    }

    @VisibleForTesting
    public void initializeBundledNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationInfo notificationInfo) {
        NotificationGuts guts = expandableNotificationRow.getGuts();
        String packageName = statusBarNotification.getPackageName();
        PackageManager packageManagerForUser = statusBarNotification.getPackageManagerForUser(this.mContext);
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3 = new NotificationGutsManager$$ExternalSyntheticLambda3(4);
        notificationGutsManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda3.f$1 = guts;
        notificationGutsManager$$ExternalSyntheticLambda3.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda3.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda32 = new NotificationGutsManager$$ExternalSyntheticLambda3(1);
        notificationGutsManager$$ExternalSyntheticLambda32.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda32.f$1 = guts;
        notificationGutsManager$$ExternalSyntheticLambda32.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda32.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationInfo.bindNotification(packageManagerForUser, this.mNotificationManager, this.mAppIconProvider, this.mIconStyleProvider, this.mOnUserInteractionCallback, this.mChannelEditorDialogController, this.mPackageDemotionInteractor, packageName, ranking, statusBarNotification, expandableNotificationRow.getEntryAdapter(), notificationGutsManager$$ExternalSyntheticLambda3, null, notificationGutsManager$$ExternalSyntheticLambda32, this.mUiEventLogger, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned(), !expandableNotificationRow.getEntryAdapter().isBlockable(), expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.getEntryAdapter().isHighPriority(), this.mMetricsLogger, expandableNotificationRow.getDismissButtonOnClickListener());
    }

    @VisibleForTesting
    public void initializeConversationNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationConversationInfo notificationConversationInfo) throws Resources.NotFoundException {
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2;
        NotificationGuts guts = expandableNotificationRow.getGuts();
        String packageName = statusBarNotification.getPackageName();
        PackageManager packageManagerForUser = statusBarNotification.getPackageManagerForUser(this.mContext);
        int i = 0;
        if (!statusBarNotification.getUser().equals(UserHandle.ALL) || this.mLockscreenUserManager.getCurrentUserId() == 0) {
            NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda22 = new NotificationGutsManager$$ExternalSyntheticLambda2(i);
            notificationGutsManager$$ExternalSyntheticLambda22.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda22.f$1 = guts;
            notificationGutsManager$$ExternalSyntheticLambda22.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda22.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda22.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
            notificationGutsManager$$ExternalSyntheticLambda2 = notificationGutsManager$$ExternalSyntheticLambda22;
        } else {
            notificationGutsManager$$ExternalSyntheticLambda2 = null;
        }
        Context context = this.mContext;
        LauncherApps launcherApps = this.mLauncherApps;
        IconDrawableFactory.newInstance(context, false);
        ConversationIconFactory conversationIconFactory = new ConversationIconFactory(context, context.getResources().getConfiguration().densityDpi, this.mContext.getResources().getDimensionPixelSize(R.dimen.notification_guts_conversation_icon_size));
        conversationIconFactory.mLauncherApps = launcherApps;
        conversationIconFactory.mPackageManager = packageManagerForUser;
        context.getResources().getColor(R.color.important_conversation, null);
        VarHandle.storeStoreFence();
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3 = new NotificationGutsManager$$ExternalSyntheticLambda3(i);
        notificationGutsManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda3.f$1 = guts;
        notificationGutsManager$$ExternalSyntheticLambda3.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda3.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        UserManager userManager = this.mUserManager;
        INotificationManager iNotificationManager = this.mNotificationManager;
        EntryAdapter entryAdapter = expandableNotificationRow.getEntryAdapter();
        this.mContextTracker.getUserContext();
        notificationConversationInfo.bindNotification(packageManagerForUser, userManager, this.mPeopleSpaceWidgetManager, iNotificationManager, packageName, entryAdapter, ranking, statusBarNotification, notificationGutsManager$$ExternalSyntheticLambda2, notificationGutsManager$$ExternalSyntheticLambda3, conversationIconFactory, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned(), this.mMainHandler, this.mBgHandler, this.mBubblesManagerOptional, this.mShadeController, expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.getDismissButtonOnClickListener());
    }

    @VisibleForTesting
    public void initializeNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, NotificationInfo notificationInfo) {
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2;
        NotificationGuts guts = expandableNotificationRow.getGuts();
        String packageName = statusBarNotification.getPackageName();
        PackageManager packageManagerForUser = statusBarNotification.getPackageManagerForUser(this.mContext);
        NotificationInfo.OnAppSettingsClickListener notificationGutsManager$$ExternalSyntheticLambda4 = new NotificationGutsManager$$ExternalSyntheticLambda4();
        int i = 1;
        if (!statusBarNotification.getUser().equals(UserHandle.ALL) || this.mLockscreenUserManager.getCurrentUserId() == 0) {
            notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(i);
            notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda2.f$1 = guts;
            notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda2.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda2.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
        } else {
            notificationGutsManager$$ExternalSyntheticLambda2 = null;
        }
        NotificationInfo.OnSettingsClickListener onSettingsClickListener = notificationGutsManager$$ExternalSyntheticLambda2;
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3 = new NotificationGutsManager$$ExternalSyntheticLambda3(3);
        notificationGutsManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda3.f$1 = guts;
        notificationGutsManager$$ExternalSyntheticLambda3.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda3.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        notificationInfo.bindNotification(packageManagerForUser, this.mNotificationManager, this.mAppIconProvider, this.mIconStyleProvider, this.mOnUserInteractionCallback, this.mChannelEditorDialogController, this.mPackageDemotionInteractor, packageName, ranking, statusBarNotification, expandableNotificationRow.getEntryAdapter(), onSettingsClickListener, notificationGutsManager$$ExternalSyntheticLambda4, notificationGutsManager$$ExternalSyntheticLambda3, this.mUiEventLogger, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned(), !expandableNotificationRow.getEntryAdapter().isBlockable(), expandableNotificationRow.canViewBeDismissed(), expandableNotificationRow.getEntryAdapter().isHighPriority(), this.mMetricsLogger, expandableNotificationRow.getDismissButtonOnClickListener());
    }

    @VisibleForTesting
    public void initializePartialConversationNotificationInfo(ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, NotificationListenerService.Ranking ranking, PartialConversationInfo partialConversationInfo) {
        NotificationGutsManager$$ExternalSyntheticLambda2 notificationGutsManager$$ExternalSyntheticLambda2;
        NotificationGuts guts = expandableNotificationRow.getGuts();
        String packageName = statusBarNotification.getPackageName();
        PackageManager packageManagerForUser = statusBarNotification.getPackageManagerForUser(this.mContext);
        int i = 2;
        if (!statusBarNotification.getUser().equals(UserHandle.ALL) || this.mLockscreenUserManager.getCurrentUserId() == 0) {
            notificationGutsManager$$ExternalSyntheticLambda2 = new NotificationGutsManager$$ExternalSyntheticLambda2(i);
            notificationGutsManager$$ExternalSyntheticLambda2.f$0 = this;
            notificationGutsManager$$ExternalSyntheticLambda2.f$1 = guts;
            notificationGutsManager$$ExternalSyntheticLambda2.f$2 = statusBarNotification;
            notificationGutsManager$$ExternalSyntheticLambda2.f$3 = packageName;
            notificationGutsManager$$ExternalSyntheticLambda2.f$4 = expandableNotificationRow;
            VarHandle.storeStoreFence();
        } else {
            notificationGutsManager$$ExternalSyntheticLambda2 = null;
        }
        NotificationGutsManager$$ExternalSyntheticLambda3 notificationGutsManager$$ExternalSyntheticLambda3 = new NotificationGutsManager$$ExternalSyntheticLambda3(i);
        notificationGutsManager$$ExternalSyntheticLambda3.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda3.f$1 = guts;
        notificationGutsManager$$ExternalSyntheticLambda3.f$2 = statusBarNotification;
        notificationGutsManager$$ExternalSyntheticLambda3.f$3 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        partialConversationInfo.bindNotification(packageManagerForUser, this.mNotificationManager, this.mChannelEditorDialogController, packageName, ranking, statusBarNotification, notificationGutsManager$$ExternalSyntheticLambda2, notificationGutsManager$$ExternalSyntheticLambda3, ((DeviceProvisionedControllerImpl) this.mDeviceProvisionedController).isDeviceProvisioned(), !expandableNotificationRow.getEntryAdapter().isBlockable());
    }

    public final boolean openGuts(View view, int i, int i2, NotificationMenuRowPlugin.MenuItem menuItem) {
        Object gutsContent = menuItem.getGutsContent();
        if (!(gutsContent instanceof NotificationGuts.GutsContent) || !((NotificationGuts.GutsContent) gutsContent).needsFalsingProtection()) {
            return openGutsInternal(view, i, i2, menuItem);
        }
        StatusBarStateController statusBarStateController = this.mStatusBarStateController;
        int i3 = 1;
        if (statusBarStateController instanceof StatusBarStateControllerImpl) {
            ((StatusBarStateControllerImpl) statusBarStateController).setLeaveOpenOnKeyguardHide(true);
        }
        NotificationGutsManager$$ExternalSyntheticLambda1 notificationGutsManager$$ExternalSyntheticLambda1 = new NotificationGutsManager$$ExternalSyntheticLambda1(i3);
        notificationGutsManager$$ExternalSyntheticLambda1.f$0 = this;
        notificationGutsManager$$ExternalSyntheticLambda1.f$1 = view;
        notificationGutsManager$$ExternalSyntheticLambda1.f$3 = i;
        notificationGutsManager$$ExternalSyntheticLambda1.f$4 = i2;
        notificationGutsManager$$ExternalSyntheticLambda1.f$2 = menuItem;
        VarHandle.storeStoreFence();
        view.setPressed(false);
        this.mActivityStarter.executeRunnableDismissingKeyguard(notificationGutsManager$$ExternalSyntheticLambda1, null, false, true, true);
        this.mPowerInteractor.wakeUpIfDozing("NOTIFICATION_GUTS", 4);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean openGutsInternal(android.view.View r6, int r7, int r8, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem r9) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.statusbar.notification.row.ExpandableNotificationRow
            r1 = 0
            if (r0 == 0) goto Lb7
            r0 = r6
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r0
            android.os.IBinder r2 = r6.getWindowToken()
            if (r2 != 0) goto L16
            java.lang.String r5 = "NotificationGutsManager"
            java.lang.String r6 = "Trying to show notification guts, but not attached to window"
            android.util.Log.e(r5, r6)
            return r1
        L16:
            com.android.systemui.shared.system.ActivityManagerWrapper r2 = r5.mActivityManagerWrapper
            r2.getClass()
            r2 = 1
            android.app.IActivityTaskManager r3 = android.app.ActivityTaskManager.getService()     // Catch: android.os.RemoteException -> L28
            int r3 = r3.getLockTaskModeState()     // Catch: android.os.RemoteException -> L28
            if (r3 != r2) goto L28
            goto Lb7
        L28:
            com.android.systemui.statusbar.notification.collection.EntryAdapter r3 = r0.getEntryAdapter()
            boolean r3 = r3.isBundle()
            if (r3 == 0) goto L33
            goto L53
        L33:
            com.android.systemui.statusbar.notification.collection.EntryAdapter r3 = r0.getEntryAdapter()
            android.service.notification.StatusBarNotification r3 = r3.getSbn()
            int r3 = r3.getNormalizedUserId()
            android.os.UserManager r4 = r5.mUserManager
            boolean r4 = r4.isManagedProfile(r3)
            if (r4 == 0) goto L53
            com.android.systemui.statusbar.NotificationLockscreenUserManager r4 = r5.mLockscreenUserManager
            com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl r4 = (com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl) r4
            boolean r3 = r4.isLockscreenPublicMode(r3)
            if (r3 == 0) goto L53
            goto Lb7
        L53:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$LongPressListener r3 = r0.mLongPressListener
            if (r3 != 0) goto L59
            r3 = r1
            goto L73
        L59:
            boolean r3 = r0.areGutsExposed()
            if (r3 != 0) goto L61
            r3 = r2
            goto L73
        L61:
            com.android.systemui.statusbar.notification.row.NotificationGuts r3 = r0.mGuts
            if (r3 == 0) goto L71
            com.android.systemui.statusbar.notification.row.NotificationGuts$GutsContent r3 = r3.mGutsContent
            if (r3 == 0) goto L71
            boolean r3 = r3.isLeavebehind()
            if (r3 == 0) goto L71
            r3 = r2
            goto L72
        L71:
            r3 = r1
        L72:
            r3 = r3 ^ r2
        L73:
            if (r3 == 0) goto L78
            r6.performHapticFeedback(r1)
        L78:
            boolean r6 = r0.areGutsExposed()
            if (r6 == 0) goto L82
            r5.closeAndSaveGuts(r1, r1, r2, r2)
            return r1
        L82:
            com.android.systemui.statusbar.notification.row.NotificationGuts r6 = r0.mGuts
            if (r6 != 0) goto L8b
            android.view.ViewStub r6 = r0.mGutsStub
            r6.inflate()
        L8b:
            com.android.systemui.statusbar.notification.row.NotificationGuts r6 = r0.getGuts()
            r5.mNotificationGutsExposed = r6
            boolean r9 = r5.bindGuts(r0, r9)
            if (r9 != 0) goto L98
            goto Lb7
        L98:
            if (r6 != 0) goto L9b
            goto Lb7
        L9b:
            r9 = 4
            r6.setVisibility(r9)
            com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda1 r9 = new com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda1
            r9.<init>(r1)
            r9.f$0 = r5
            r9.f$1 = r0
            r9.f$2 = r6
            r9.f$3 = r7
            r9.f$4 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.mOpenRunnable = r9
            r6.post(r9)
            return r2
        Lb7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationGutsManager.openGutsInternal(android.view.View, int, int, com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin$MenuItem):boolean");
    }

    @VisibleForTesting
    public void setExposedGuts(NotificationGuts notificationGuts) {
        this.mNotificationGutsExposed = notificationGuts;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifGutsViewManager
    public void setGutsListener(NotifGutsViewListener notifGutsViewListener) {
        this.mGutsListener = notifGutsViewListener;
    }

    public void setNotificationActivityStarter(NotificationActivityStarter notificationActivityStarter) {
        this.mNotificationActivityStarter = notificationActivityStarter;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow stateFlowIsLockscreenOrShadeVisible = this.mWindowRootViewVisibilityInteractor.isLockscreenOrShadeVisible();
        NotificationGutsManager$$ExternalSyntheticLambda14 notificationGutsManager$$ExternalSyntheticLambda14 = new NotificationGutsManager$$ExternalSyntheticLambda14();
        notificationGutsManager$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(stateFlowIsLockscreenOrShadeVisible, notificationGutsManager$$ExternalSyntheticLambda14);
    }

    public final void startAppNotificationSettingsActivity(String str, int i, NotificationChannel notificationChannel, ExpandableNotificationRow expandableNotificationRow) {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", str);
        intent.putExtra("app_uid", i);
        if (notificationChannel != null) {
            Bundle bundle = new Bundle();
            intent.putExtra(":settings:fragment_args_key", notificationChannel.getId());
            bundle.putString(":settings:fragment_args_key", notificationChannel.getId());
            intent.putExtra(":settings:show_fragment_args", bundle);
        }
        this.mNotificationActivityStarter.startNotificationGutsIntent(intent, i, expandableNotificationRow);
    }
}
