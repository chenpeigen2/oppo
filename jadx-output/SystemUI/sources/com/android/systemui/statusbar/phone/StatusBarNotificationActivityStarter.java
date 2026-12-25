package com.android.systemui.statusbar.phone;

import android.app.ActivityOptions;
import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.SystemClock;
import android.service.dreams.IDreamManager;
import android.util.EventLog;
import android.view.View;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.ActivityIntentHelper;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.activity.data.repository.ActivityIntentRepository;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.log.FrameworkStatsLogWrapper;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.NotificationClickNotifier;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationPresenter;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.NotificationLaunchAnimatorControllerProvider;
import com.android.systemui.statusbar.notification.collection.NotifCollection;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.LaunchFullScreenIntentProvider;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OnUserInteractionCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.JankUtils;
import com.android.systemui.util.NotificationJankUtils;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.oplusos.systemui.common.util.PerformanceUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class StatusBarNotificationActivityStarter implements NotificationActivityStarter {
    public final ActivityIntentHelper mActivityIntentHelper;
    public final ActivityStarter mActivityStarter;
    public final OplusStatusBarNotificationActivityStarterEx mActivityStarterEx;
    public final ActivityTransitionAnimator mActivityTransitionAnimator;
    public final Lazy mAssistManagerLazy;
    public final Optional mBubblesManagerOptional;
    public final NotificationClickNotifier mClickNotifier;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final ShadeDialogContextInteractor mContextInteractor;
    public final IDreamManager mDreamManager;
    public final FrameworkStatsLogWrapper mFrameworkStatsLogWrapper;
    public final HeadsUpManager mHeadsUpManager;
    public boolean mIsCollapsingToShowActivityOverLockscreen;
    public final KeyguardManager mKeyguardManager;
    public final KeyguardStateController mKeyguardStateController;
    public final LockPatternUtils mLockPatternUtils;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final StatusBarNotificationActivityStarterLogger mLogger;
    public final Executor mMainExecutor;
    public final Handler mMainThreadHandler;
    public final MetricsLogger mMetricsLogger;
    public final NotificationLaunchAnimatorControllerProvider mNotificationAnimationProvider;
    public final NotificationPanelViewControllerEx mNotificationPanelViewControllerEx;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public final OnUserInteractionCallback mOnUserInteractionCallback;
    public final PanelExpansionInteractor mPanelExpansionInteractor;
    public final PowerInteractor mPowerInteractor;
    public final NotificationPresenter mPresenter;
    public final NotificationRemoteInputManager mRemoteInputManager;
    public final ShadeAnimationInteractor mShadeAnimationInteractor;
    public final ShadeController mShadeController;
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public final StatusBarRemoteInputCallback mStatusBarRemoteInputCallback;
    public final Executor mUiBgExecutor;
    public final UserTracker mUserTracker;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ WouldPendingShowOverLockscreenCallbackParameters val$params;
        public /* synthetic */ boolean val$showOverLockscreen;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            WouldPendingShowOverLockscreenCallbackParameters wouldPendingShowOverLockscreenCallbackParameters = this.val$params;
            return wouldPendingShowOverLockscreenCallbackParameters.getAction().onDismiss(wouldPendingShowOverLockscreenCallbackParameters.getIntent(), wouldPendingShowOverLockscreenCallbackParameters.isActivityIntent, wouldPendingShowOverLockscreenCallbackParameters.getAnimate(), this.val$showOverLockscreen);
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$params.getAnimate();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass2 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ StatusBarNotificationActivityStarter this$0;
        public /* synthetic */ boolean val$animate;
        public /* synthetic */ int val$appUid;
        public /* synthetic */ int val$displayId;
        public /* synthetic */ Intent val$intent;
        public /* synthetic */ ExpandableNotificationRow val$row;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            ExpandableNotificationRow expandableNotificationRow = this.val$row;
            int i = this.val$displayId;
            boolean z = this.val$animate;
            Intent intent = this.val$intent;
            int i2 = this.val$appUid;
            StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0();
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$0 = this;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$1 = expandableNotificationRow;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$2 = i;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$3 = z;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$4 = intent;
            statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0.f$5 = i2;
            VarHandle.storeStoreFence();
            AsyncTask.execute(statusBarNotificationActivityStarter$2$$ExternalSyntheticLambda0);
            return true;
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$animate;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$3, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass3 implements ActivityStarter.OnDismissAction {
        public /* synthetic */ StatusBarNotificationActivityStarter this$0;
        public /* synthetic */ boolean val$animate;
        public /* synthetic */ int val$displayId;
        public /* synthetic */ NotificationActivityStarter.SettingsIntent val$intentInfo;
        public /* synthetic */ View val$view;

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean onDismiss() {
            NotificationActivityStarter.SettingsIntent settingsIntent = this.val$intentInfo;
            View view = this.val$view;
            int i = this.val$displayId;
            boolean z = this.val$animate;
            StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0();
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$0 = this;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$1 = settingsIntent;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$2 = view;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$3 = i;
            statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0.f$4 = z;
            VarHandle.storeStoreFence();
            AsyncTask.execute(statusBarNotificationActivityStarter$3$$ExternalSyntheticLambda0);
            return true;
        }

        @Override // com.android.systemui.plugins.ActivityStarter.OnDismissAction
        public final boolean willRunAnimationOnKeyguard() {
            return this.val$animate;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnKeyguardDismissedAction {
        boolean onDismiss(PendingIntent pendingIntent, boolean z, boolean z2, boolean z3);
    }

    public StatusBarNotificationActivityStarter(Context context, ShadeDialogContextInteractor shadeDialogContextInteractor, Handler handler, Executor executor, Executor executor2, CoroutineScope coroutineScope, NotificationVisibilityProvider notificationVisibilityProvider, HeadsUpManager headsUpManager, ActivityStarter activityStarter, CommandQueue commandQueue, NotificationClickNotifier notificationClickNotifier, StatusBarKeyguardViewManager statusBarKeyguardViewManager, KeyguardManager keyguardManager, IDreamManager iDreamManager, Optional<BubblesManager> optional, Lazy lazy, NotificationRemoteInputManager notificationRemoteInputManager, NotificationLockscreenUserManager notificationLockscreenUserManager, ShadeController shadeController, KeyguardStateController keyguardStateController, LockPatternUtils lockPatternUtils, StatusBarRemoteInputCallback statusBarRemoteInputCallback, ActivityIntentHelper activityIntentHelper, ActivityIntentRepository activityIntentRepository, MetricsLogger metricsLogger, StatusBarNotificationActivityStarterLogger statusBarNotificationActivityStarterLogger, OnUserInteractionCallback onUserInteractionCallback, NotificationPresenter notificationPresenter, PanelExpansionInteractor panelExpansionInteractor, NotificationShadeWindowController notificationShadeWindowController, ActivityTransitionAnimator activityTransitionAnimator, ShadeAnimationInteractor shadeAnimationInteractor, NotificationLaunchAnimatorControllerProvider notificationLaunchAnimatorControllerProvider, LaunchFullScreenIntentProvider launchFullScreenIntentProvider, PowerInteractor powerInteractor, KeyguardViewMediator keyguardViewMediator, UserTracker userTracker, FrameworkStatsLogWrapper frameworkStatsLogWrapper, OplusStatusBarNotificationActivityStarterEx oplusStatusBarNotificationActivityStarterEx, NotificationPanelViewControllerEx notificationPanelViewControllerEx) {
        this.mContext = context;
        this.mContextInteractor = shadeDialogContextInteractor;
        this.mMainThreadHandler = handler;
        this.mMainExecutor = executor;
        this.mUiBgExecutor = executor2;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mHeadsUpManager = headsUpManager;
        this.mActivityStarter = activityStarter;
        this.mCommandQueue = commandQueue;
        this.mClickNotifier = notificationClickNotifier;
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
        this.mKeyguardManager = keyguardManager;
        this.mDreamManager = iDreamManager;
        this.mBubblesManagerOptional = optional;
        this.mAssistManagerLazy = lazy;
        this.mRemoteInputManager = notificationRemoteInputManager;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mShadeController = shadeController;
        this.mKeyguardStateController = keyguardStateController;
        this.mLockPatternUtils = lockPatternUtils;
        this.mStatusBarRemoteInputCallback = statusBarRemoteInputCallback;
        this.mActivityIntentHelper = activityIntentHelper;
        this.mPanelExpansionInteractor = panelExpansionInteractor;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mShadeAnimationInteractor = shadeAnimationInteractor;
        this.mMetricsLogger = metricsLogger;
        this.mLogger = statusBarNotificationActivityStarterLogger;
        this.mOnUserInteractionCallback = onUserInteractionCallback;
        this.mPresenter = notificationPresenter;
        this.mActivityTransitionAnimator = activityTransitionAnimator;
        this.mNotificationAnimationProvider = notificationLaunchAnimatorControllerProvider;
        this.mPowerInteractor = powerInteractor;
        this.mUserTracker = userTracker;
        this.mFrameworkStatsLogWrapper = frameworkStatsLogWrapper;
        this.mActivityStarterEx = oplusStatusBarNotificationActivityStarterEx;
        this.mNotificationPanelViewControllerEx = notificationPanelViewControllerEx;
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4 statusBarNotificationActivityStarter$$ExternalSyntheticLambda4 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda4();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        launchFullScreenIntentProvider.registerListener(statusBarNotificationActivityStarter$$ExternalSyntheticLambda4);
    }

    public OplusStatusBarNotificationActivityStarterEx getActivityStarterEx() {
        return this.mActivityStarterEx;
    }

    public void launchFullScreenIntent(NotificationEntry notificationEntry) {
        boolean z = ((StatusBarNotificationPresenter) this.mPresenter).mVrMode;
        StatusBarNotificationActivityStarterLogger statusBarNotificationActivityStarterLogger = this.mLogger;
        if (z) {
            statusBarNotificationActivityStarterLogger.logFullScreenIntentSuppressedByVR(notificationEntry);
            return;
        }
        Executor executor = this.mUiBgExecutor;
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3 statusBarNotificationActivityStarter$$ExternalSyntheticLambda3 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda3(0);
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(statusBarNotificationActivityStarter$$ExternalSyntheticLambda3);
        PendingIntent pendingIntent = notificationEntry.getSbn().getNotification().fullScreenIntent;
        statusBarNotificationActivityStarterLogger.logSendingFullScreenIntent(notificationEntry, pendingIntent);
        try {
            EventLog.writeEvent(36002, notificationEntry.getKey());
            if (!this.mActivityStarterEx.needInterruptWakeUp(notificationEntry)) {
                this.mPowerInteractor.wakeUpForFullScreenIntent(notificationEntry.getSbn().getPackageName());
            }
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
            pendingIntent.sendAndReturnResult(null, 0, null, null, null, null, activityOptionsMakeBasic.toBundle());
            notificationEntry.interruption = true;
            notificationEntry.lastFullScreenIntentLaunchTime = SystemClock.elapsedRealtime();
            this.mMetricsLogger.count("note_fullscreen", 1);
            List listQueryIntentComponents = pendingIntent.queryIntentComponents(0);
            this.mFrameworkStatsLogWrapper.write(631, pendingIntent.getCreatorUid(), (listQueryIntentComponents.size() <= 0 || listQueryIntentComponents.get(0) == null || ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo == null || ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo.name == null) ? "" : ((ResolveInfo) listQueryIntentComponents.get(0)).activityInfo.name);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // com.android.systemui.statusbar.notification.NotificationActivityStarter
    public final void onDragSuccess(NotificationEntry notificationEntry) {
        NotificationVisibility notificationVisibilityObtain = this.mVisibilityProvider.obtain(notificationEntry, true);
        String key = notificationEntry.getKey();
        int i = 0;
        if ((notificationEntry.getSbn().getNotification().flags & 16) == 16) {
            NotifCollection.FutureDismissal futureDismissalRegisterFutureDismissal = ((OnUserInteractionCallbackImpl) this.mOnUserInteractionCallback).registerFutureDismissal(notificationEntry, 1);
            StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5 statusBarNotificationActivityStarter$$ExternalSyntheticLambda5 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda5(i);
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$0 = this;
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda5.f$1 = futureDismissalRegisterFutureDismissal;
            VarHandle.storeStoreFence();
            this.mMainThreadHandler.post(statusBarNotificationActivityStarter$$ExternalSyntheticLambda5);
        }
        this.mClickNotifier.onNotificationClick(key, notificationVisibilityObtain);
        this.mIsCollapsingToShowActivityOverLockscreen = false;
    }

    @Override // com.android.systemui.statusbar.notification.NotificationActivityStarter
    public final void onNotificationBubbleIconClicked(NotificationEntry notificationEntry) {
        BubbleLog.d("StatusBarNotificationActivityStarter.onNotificationBubbleIconClicked() CLICK");
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1 statusBarNotificationActivityStarter$$ExternalSyntheticLambda1 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda1(0);
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.f$0 = this;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.f$1 = notificationEntry;
        VarHandle.storeStoreFence();
        if (notificationEntry.isBubble()) {
            statusBarNotificationActivityStarter$$ExternalSyntheticLambda1.run();
            return;
        }
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2 statusBarNotificationActivityStarter$$ExternalSyntheticLambda2 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda2();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda2.f$0 = statusBarNotificationActivityStarter$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        performActionAfterKeyguardDismissed(notificationEntry, statusBarNotificationActivityStarter$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.statusbar.notification.NotificationActivityStarter
    public final void onNotificationClicked(NotificationEntry notificationEntry, ExpandableNotificationRow expandableNotificationRow) {
        JankUtils.gfxSceneEnd(this.mContext, 42);
        boolean zIsOnLockscreenNtfCenter = ((OplusLockscreenShadeTransitionControllerEx) DependencyEx.sDependency.getDependency(OplusLockscreenShadeTransitionControllerEx.class)).isOnLockscreenNtfCenter();
        boolean zIsPinned = expandableNotificationRow.mPinnedStatus.isPinned();
        KeyguardStateController keyguardStateController = this.mKeyguardStateController;
        int i = zIsPinned ? 1 : (expandableNotificationRow.mOnKeyguard || zIsOnLockscreenNtfCenter || ((KeyguardStateControllerImpl) keyguardStateController).mOccluded) ? 0 : 2;
        NotificationJankUtils.INSTANCE.setClickFlag(true);
        NotificationJankUtils.latencyClickSceneJudgeBegin(expandableNotificationRow.getContext(), i);
        PerformanceUtils.notifyAnimationNotification();
        this.mLogger.logStartingActivityFromClick(notificationEntry, expandableNotificationRow.isHeadsUpState(), keyguardStateController.isVisible(), this.mNotificationShadeWindowController.getPanelExpanded());
        StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0 statusBarNotificationActivityStarter$$ExternalSyntheticLambda0 = new StatusBarNotificationActivityStarter$$ExternalSyntheticLambda0();
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda0.f$0 = this;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda0.f$1 = notificationEntry;
        statusBarNotificationActivityStarter$$ExternalSyntheticLambda0.f$2 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        performActionAfterKeyguardDismissed(notificationEntry, statusBarNotificationActivityStarter$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performActionAfterKeyguardDismissed(com.android.systemui.statusbar.notification.collection.NotificationEntry r13, com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter.OnKeyguardDismissedAction r14) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter.performActionAfterKeyguardDismissed(com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter$OnKeyguardDismissedAction):void");
    }

    public final void removeHunAfterClick(ExpandableNotificationRow expandableNotificationRow) {
        String key = expandableNotificationRow.getKey();
        HeadsUpManager headsUpManager = this.mHeadsUpManager;
        if (headsUpManager == null || !headsUpManager.isHeadsUpEntry(key)) {
            return;
        }
        if (((StatusBarNotificationPresenter) this.mPresenter).mPanelExpansionInteractor.isFullyCollapsed()) {
            expandableNotificationRow.setTag(R.id.is_clicked_heads_up_tag, Boolean.TRUE);
        }
        headsUpManager.removeNotification(key, true, "removeHunAfterClick");
    }

    public void setActivityIntentRepository(ActivityIntentRepository activityIntentRepository) {
    }

    @Override // com.android.systemui.statusbar.notification.NotificationActivityStarter
    public final void startNotificationGutsIntent(Intent intent, int i, ExpandableNotificationRow expandableNotificationRow) {
        ActivityStarter activityStarter = this.mActivityStarter;
        boolean zShouldAnimateLaunch = activityStarter.shouldAnimateLaunch(true);
        int displayId = this.mContextInteractor.getContext().getDisplayId();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$row = expandableNotificationRow;
        anonymousClass2.val$displayId = displayId;
        anonymousClass2.val$animate = zShouldAnimateLaunch;
        anonymousClass2.val$intent = intent;
        anonymousClass2.val$appUid = i;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass2, null, this.mActivityStarterEx.afterKeyguardGone(this.mKeyguardStateController));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startNotificationIntent(android.app.PendingIntent r21, android.content.Intent r22, com.android.systemui.statusbar.notification.collection.NotificationEntry r23, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r24, boolean r25, boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.StatusBarNotificationActivityStarter.startNotificationIntent(android.app.PendingIntent, android.content.Intent, com.android.systemui.statusbar.notification.collection.NotificationEntry, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow, boolean, boolean, boolean):void");
    }

    @Override // com.android.systemui.statusbar.notification.NotificationActivityStarter
    public final void startSettingsIntent(View view, NotificationActivityStarter.SettingsIntent settingsIntent) {
        int displayId = this.mContextInteractor.getContext().getDisplayId();
        ActivityStarter activityStarter = this.mActivityStarter;
        boolean zShouldAnimateLaunch = activityStarter.shouldAnimateLaunch(true);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        anonymousClass3.val$intentInfo = settingsIntent;
        anonymousClass3.val$view = view;
        anonymousClass3.val$displayId = displayId;
        anonymousClass3.val$animate = zShouldAnimateLaunch;
        VarHandle.storeStoreFence();
        activityStarter.dismissKeyguardThenExecute(anonymousClass3, null, false);
    }
}
