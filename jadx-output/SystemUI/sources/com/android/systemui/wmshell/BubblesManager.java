package com.android.systemui.wmshell;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.provider.Settings;
import android.service.dreams.IDreamManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.service.notification.ZenModeConfig;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.model.SysUiState;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.NotificationChannelHelper;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener;
import com.android.systemui.statusbar.notification.collection.notifcollection.UpdateSource;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionProvider;
import com.android.systemui.statusbar.phone.StatusBarWindowCallback;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionController;
import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.topui.TopUiController;
import com.android.wm.shell.bubbles.BubbleEntry;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class BubblesManager {
    public final IStatusBarService mBarService;
    public final Bubbles mBubbles;
    public final List mCallbacks = new ArrayList();
    public final CommonNotifCollection mCommonNotifCollection;
    public final Context mContext;
    public final IDreamManager mDreamManager;
    public boolean mDreamingOrInPreview;
    public boolean mKeyguardShowing;
    public final KeyguardStateController mKeyguardStateController;
    public final NotificationLockscreenUserManager mNotifUserManager;
    public final INotificationManager mNotificationManager;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public boolean mPanelExpanded;
    public final SensitiveNotificationProtectionController mSensitiveNotifProtectionController;
    public final AnonymousClass4 mSensitiveStateChangedListener;
    public final ShadeController mShadeController;
    public final StatusBarWindowCallback mStatusBarWindowCallback;
    public final Executor mSysuiMainExecutor;
    public final AnonymousClass5 mSysuiProxy;
    public final Executor mSysuiUiBgExecutor;
    public final TopUiController mTopUiController;
    public final NotificationVisibilityProvider mVisibilityProvider;
    public final VisualInterruptionDecisionProvider mVisualInterruptionDecisionProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            BubblesManager bubblesManager = this.this$0;
            Executor executor = bubblesManager.mSysuiUiBgExecutor;
            BubblesManager$$ExternalSyntheticLambda1 bubblesManager$$ExternalSyntheticLambda1 = new BubblesManager$$ExternalSyntheticLambda1();
            bubblesManager$$ExternalSyntheticLambda1.f$0 = bubblesManager;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$$ExternalSyntheticLambda1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$2, reason: invalid class name */
    public final class AnonymousClass2 implements ZenModeController.Callback {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onConfigChanged(ZenModeConfig zenModeConfig) {
            this.this$0.mBubbles.onZenStateChanged();
        }

        @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
        public final void onZenChanged(int i) {
            this.this$0.mBubbles.onZenStateChanged();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$3, reason: invalid class name */
    public final class AnonymousClass3 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onCurrentProfilesChanged(SparseArray sparseArray) {
            this.this$0.mBubbles.onCurrentProfilesChanged(sparseArray);
        }

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            this.this$0.mBubbles.onUserChanged(i);
        }

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserRemoved(int i) {
            this.this$0.mBubbles.onUserRemoved(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ BubblesManager this$0;
        public /* synthetic */ Bubbles val$bubbles;

        @Override // java.lang.Runnable
        public final void run() {
            this.val$bubbles.onSensitiveNotificationProtectionStateChanged(((SensitiveNotificationProtectionControllerImpl) this.this$0.mSensitiveNotifProtectionController).isSensitiveStateActive());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$5, reason: invalid class name */
    public final class AnonymousClass5 implements Bubbles.SysuiProxy {
        public /* synthetic */ BubblesManager this$0;
        public /* synthetic */ SysUiState val$sysUiState;
        public /* synthetic */ Executor val$sysuiMainExecutor;

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void getPendingOrActiveEntry(String str, Consumer consumer) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda2 bubblesManager$5$$ExternalSyntheticLambda2 = new BubblesManager$5$$ExternalSyntheticLambda2(1);
            bubblesManager$5$$ExternalSyntheticLambda2.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda2.f$1 = str;
            bubblesManager$5$$ExternalSyntheticLambda2.f$2 = consumer;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void getShouldRestoredEntries(Set set, Consumer consumer) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda2 bubblesManager$5$$ExternalSyntheticLambda2 = new BubblesManager$5$$ExternalSyntheticLambda2(0);
            bubblesManager$5$$ExternalSyntheticLambda2.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda2.f$1 = set;
            bubblesManager$5$$ExternalSyntheticLambda2.f$2 = consumer;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void isNotificationPanelExpand(Consumer consumer) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(5);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void notifyInvalidateNotifications(String str) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(1);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void notifyRemoveNotification(String str, int i) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(0);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void onManageMenuExpandChanged(boolean z) {
            Executor executor = this.val$sysuiMainExecutor;
            SysUiState sysUiState = this.val$sysUiState;
            BubblesManager$5$$ExternalSyntheticLambda7 bubblesManager$5$$ExternalSyntheticLambda7 = new BubblesManager$5$$ExternalSyntheticLambda7(0);
            bubblesManager$5$$ExternalSyntheticLambda7.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda7.f$1 = sysUiState;
            bubblesManager$5$$ExternalSyntheticLambda7.f$2 = z;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void onStackExpandChanged(boolean z) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, "Updating bubbles_expanded sys flag to %b", new Object[]{Boolean.valueOf(z)});
            Executor executor = this.val$sysuiMainExecutor;
            SysUiState sysUiState = this.val$sysUiState;
            BubblesManager$5$$ExternalSyntheticLambda7 bubblesManager$5$$ExternalSyntheticLambda7 = new BubblesManager$5$$ExternalSyntheticLambda7(1);
            bubblesManager$5$$ExternalSyntheticLambda7.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda7.f$1 = sysUiState;
            bubblesManager$5$$ExternalSyntheticLambda7.f$2 = z;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void onUnbubbleConversation(String str) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(4);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void requestTopUi(boolean z, String str) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda7 bubblesManager$5$$ExternalSyntheticLambda7 = new BubblesManager$5$$ExternalSyntheticLambda7(2);
            bubblesManager$5$$ExternalSyntheticLambda7.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda7.f$2 = z;
            bubblesManager$5$$ExternalSyntheticLambda7.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public void setNotificationInterruption(String str) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(3);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy
        public final void updateNotificationBubbleButton(String str) {
            Executor executor = this.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(2);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = this;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.wmshell.BubblesManager$6, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass6 implements NotifCollectionListener {
        public /* synthetic */ BubblesManager this$0;

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryAdded(NotificationEntry notificationEntry) {
            BubblesManager bubblesManager = this.this$0;
            if (bubblesManager.mVisualInterruptionDecisionProvider.makeAndLogBubbleDecision(notificationEntry).getShouldInterrupt() && notificationEntry.isBubble()) {
                bubblesManager.mBubbles.onEntryAdded(bubblesManager.notifToBubbleEntry(notificationEntry));
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryRemoved(NotificationEntry notificationEntry, int i) {
            if (i == 8 || i == 9 || i == 7 || i == 5) {
                BubblesManager bubblesManager = this.this$0;
                bubblesManager.mBubbles.onEntryRemoved(bubblesManager.notifToBubbleEntry(notificationEntry));
            }
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onEntryUpdated(NotificationEntry notificationEntry, UpdateSource updateSource) {
            BubblesManager bubblesManager = this.this$0;
            boolean z = false;
            boolean z2 = updateSource != UpdateSource.SystemUi;
            if (notificationEntry.getBubbleMetadata() != null && bubblesManager.mVisualInterruptionDecisionProvider.makeAndLogBubbleDecision(notificationEntry).getShouldInterrupt()) {
                z = true;
            }
            bubblesManager.mBubbles.onEntryUpdated(bubblesManager.notifToBubbleEntry(notificationEntry), z, z2);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            this.this$0.mBubbles.onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }

        @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifCollectionListener
        public final void onRankingUpdate(NotificationListenerService.RankingMap rankingMap) {
            BubblesManager bubblesManager = this.this$0;
            String[] orderedKeys = rankingMap.getOrderedKeys();
            HashMap<String, Pair<BubbleEntry, Boolean>> map = new HashMap<>();
            for (String str : orderedKeys) {
                NotificationEntry entry = bubblesManager.mCommonNotifCollection.getEntry(str);
                map.put(str, new Pair<>(entry != null ? bubblesManager.notifToBubbleEntry(entry) : null, Boolean.valueOf(entry != null ? bubblesManager.mVisualInterruptionDecisionProvider.makeAndLogBubbleDecision(entry).getShouldInterrupt() : false)));
            }
            bubblesManager.mBubbles.onRankingUpdated(rankingMap, map);
        }
    }

    @VisibleForTesting
    public BubblesManager(Context context, Bubbles bubbles, NotificationShadeWindowController notificationShadeWindowController, TopUiController topUiController, KeyguardStateController keyguardStateController, ShadeController shadeController, IStatusBarService iStatusBarService, INotificationManager iNotificationManager, IDreamManager iDreamManager, NotificationVisibilityProvider notificationVisibilityProvider, VisualInterruptionDecisionProvider visualInterruptionDecisionProvider, ZenModeController zenModeController, NotificationLockscreenUserManager notificationLockscreenUserManager, SensitiveNotificationProtectionController sensitiveNotificationProtectionController, CommonNotifCollection commonNotifCollection, NotifPipeline notifPipeline, SysUiState sysUiState, FeatureFlags featureFlags, Executor executor, Executor executor2) {
        this.mContext = context;
        this.mBubbles = bubbles;
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        this.mTopUiController = topUiController;
        this.mKeyguardStateController = keyguardStateController;
        this.mShadeController = shadeController;
        this.mNotificationManager = iNotificationManager;
        this.mDreamManager = iDreamManager;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mVisualInterruptionDecisionProvider = visualInterruptionDecisionProvider;
        this.mNotifUserManager = notificationLockscreenUserManager;
        this.mSensitiveNotifProtectionController = sensitiveNotificationProtectionController;
        this.mCommonNotifCollection = commonNotifCollection;
        this.mSysuiMainExecutor = executor;
        this.mSysuiUiBgExecutor = executor2;
        this.mBarService = iStatusBarService == null ? IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR)) : iStatusBarService;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        notifPipeline.addCollectionListener(anonymousClass6);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) anonymousClass1);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        ((ZenModeControllerImpl) zenModeController).addCallback(anonymousClass2);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).addUserChangedListener(anonymousClass3);
        BubblesManager$$ExternalSyntheticLambda0 bubblesManager$$ExternalSyntheticLambda0 = new BubblesManager$$ExternalSyntheticLambda0();
        bubblesManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarWindowCallback = bubblesManager$$ExternalSyntheticLambda0;
        ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).registerCallback(bubblesManager$$ExternalSyntheticLambda0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$bubbles = bubbles;
        VarHandle.storeStoreFence();
        this.mSensitiveStateChangedListener = anonymousClass4;
        ((SensitiveNotificationProtectionControllerImpl) sensitiveNotificationProtectionController).registerSensitiveStateListener(anonymousClass4);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        anonymousClass5.val$sysuiMainExecutor = executor;
        anonymousClass5.val$sysUiState = sysUiState;
        VarHandle.storeStoreFence();
        this.mSysuiProxy = anonymousClass5;
        bubbles.setSysuiProxy(anonymousClass5);
    }

    public static boolean areBubblesEnabled(Context context, UserHandle userHandle) {
        return userHandle.getIdentifier() < 0 ? Settings.Secure.getInt(context.getContentResolver(), "notification_bubbles", 0) == 1 : Settings.Secure.getIntForUser(context.getContentResolver(), "notification_bubbles", 0, userHandle.getIdentifier()) == 1;
    }

    @VisibleForTesting
    public BubbleEntry notifToBubbleEntry(NotificationEntry notificationEntry) {
        boolean z;
        StatusBarNotification sbn = notificationEntry.getSbn();
        NotificationListenerService.Ranking ranking = notificationEntry.getRanking();
        if (notificationEntry.mSbn.isNonDismissable()) {
            z = false;
        } else {
            notificationEntry.mSbn.isOngoing();
            z = true;
        }
        return new BubbleEntry(sbn, ranking, z, notificationEntry.shouldSuppressVisualEffect(64), notificationEntry.shouldSuppressVisualEffect(256), notificationEntry.shouldSuppressVisualEffect(16));
    }

    public final void onUserChangedBubble(NotificationEntry notificationEntry, boolean z) {
        NotificationChannel channel = notificationEntry.getChannel();
        String packageName = notificationEntry.getSbn().getPackageName();
        int uid = notificationEntry.getSbn().getUid();
        if (channel == null || packageName == null) {
            return;
        }
        notificationEntry.setFlagBubble(z);
        try {
            this.mBarService.onNotificationBubbleChanged(notificationEntry.getKey(), z, 3);
        } catch (RemoteException unused) {
        }
        NotificationChannel notificationChannelCreateConversationChannelIfNeeded = NotificationChannelHelper.createConversationChannelIfNeeded(this.mContext, this.mNotificationManager, notificationEntry.getRanking(), notificationEntry.getSbn(), channel);
        notificationChannelCreateConversationChannelIfNeeded.setAllowBubbles(z);
        try {
            int bubblePreferenceForPackage = this.mNotificationManager.getBubblePreferenceForPackage(packageName, uid);
            if (z && bubblePreferenceForPackage == 0) {
                this.mNotificationManager.setBubblesAllowed(packageName, uid, 2);
            }
            this.mNotificationManager.updateNotificationChannelForPackage(packageName, uid, notificationChannelCreateConversationChannelIfNeeded);
        } catch (RemoteException e) {
            Log.e("Bubbles", e.getMessage());
        }
        if (z) {
            this.mShadeController.collapseShade(true);
            if (notificationEntry.getRow() != null) {
                notificationEntry.getRow().updateBubbleButton();
            }
        }
    }
}
