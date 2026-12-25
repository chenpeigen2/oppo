package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.DependencyEx;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryAdapterFactory;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProvider;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManager;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.collection.render.NotifViewController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerLogger;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationRowStatsLogger;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.statusbar.policy.dagger.RemoteInputViewSubcomponent;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import com.oplus.systemui.notification.row.OplusNotificationPopupMenu;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ExpandableNotificationRowController implements NotifViewController {
    public static final Uri BUBBLES_SETTING_URI = Settings.Secure.getUriFor("notification_bubbles");
    public final ActivatableNotificationViewController mActivatableNotificationViewController;
    public final boolean mAllowLongPress;
    public final Optional mAutomationNotificationBackgroundProvider;
    public final BundleInteractionLogger mBundleInteractionLogger;
    public final NotificationChildrenContainerLogger mChildrenContainerLogger;
    public final SystemClock mClock;
    public final ColorUpdateLogger mColorUpdateLogger;
    public final Context mContext;
    public final NotificationDismissibilityProvider mDismissibilityProvider;
    public final ExpandableNotificationRowDragController mDragController;
    public final EntryAdapterFactory mEntryAdapterFactory;
    public final FalsingManager mFalsingManager;
    public final FeatureFlagsClassic mFeatureFlags;
    public final GroupExpansionManager mGroupExpansionManager;
    public final GroupMembershipManager mGroupMembershipManager;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardBypassController mKeyguardBypassController;
    public final NotificationListContainer mListContainer;
    public final NotificationRowLogger mLogBufferLogger;
    public final AnonymousClass2 mLoggerCallback;
    public final MSDLPlayer mMSDLPlayer;
    public final MetricsLogger mMetricsLogger;
    public final NotificationActivityStarter mNotificationActivityStarter;
    public final NotificationGutsManager mNotificationGutsManager;
    public final NotificationRebindingTracker mNotificationRebindingTracker;
    public final NotificationUiEligibilityChecker mNotificationUiEligibilityChecker;
    public final ExpandableNotificationRow.OnExpandClickListener mOnExpandClickListener;
    public final OnUserInteractionCallback mOnUserInteractionCallback;
    public final PeopleNotificationIdentifier mPeopleNotificationIdentifier;
    public final PluginManager mPluginManager;
    public final RemoteInputViewSubcomponent.Factory mRemoteInputViewSubcomponentFactory;
    public final RowContentBindStage mRowContentBindStage;
    public final NotificationSettingsController mSettingsController;
    final NotificationSettingsController.Listener mSettingsListener;
    public final SmartReplyConstants mSmartReplyConstants;
    public final SmartReplyController mSmartReplyController;
    public final NotificationRowStatsLogger mStatsLogger;
    public final IStatusBarService mStatusBarService;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateListener;
    public final UiEventLogger mUiEventLogger;
    public final ExpandableNotificationRow mView;
    public final WindowRootViewBlurInteractor mWindowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements NotificationSettingsController.Listener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        public final void onSettingChanged(String str, Uri uri, int i) {
            ExpandableNotificationRow expandableNotificationRow = this.this$0.mView;
            if (!ExpandableNotificationRowController.BUBBLES_SETTING_URI.equals(uri) || expandableNotificationRow.getEntryAdapter().getSbn() == null) {
                return;
            }
            int userId = expandableNotificationRow.getEntryAdapter().getSbn().getUserId();
            if (userId == -1 || userId == i) {
                expandableNotificationRow.getPrivateLayout().setBubblesEnabledForUser("1".equals(str));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 {
        public /* synthetic */ ExpandableNotificationRowController this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ExpandableNotificationRowController expandableNotificationRowController = this.this$0;
            ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
            ((SystemClockImpl) expandableNotificationRowController.mClock).getClass();
            expandableNotificationRow.setInitializationTime(android.os.SystemClock.elapsedRealtime());
            if (this.this$0.mView.getEntryAdapter().getSbn() != null) {
                ExpandableNotificationRowController expandableNotificationRowController2 = this.this$0;
                NotificationSettingsController notificationSettingsController = expandableNotificationRowController2.mSettingsController;
                Uri uri = ExpandableNotificationRowController.BUBBLES_SETTING_URI;
                NotificationSettingsController.Listener listener = expandableNotificationRowController2.mSettingsListener;
                notificationSettingsController.getClass();
                if (uri != null && listener != null) {
                    Trace.traceBegin(4096L, "NotificationSettingsController.addCallback");
                    synchronized (notificationSettingsController.mListeners) {
                        try {
                            ArrayList arrayList = (ArrayList) notificationSettingsController.mListeners.get(uri);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (!arrayList.contains(listener)) {
                                arrayList.add(listener);
                            }
                            notificationSettingsController.mListeners.put(uri, arrayList);
                            if (arrayList.size() == 1) {
                                Handler handler = notificationSettingsController.mBackgroundHandler;
                                NotificationSettingsController$$ExternalSyntheticLambda0 notificationSettingsController$$ExternalSyntheticLambda0 = new NotificationSettingsController$$ExternalSyntheticLambda0();
                                notificationSettingsController$$ExternalSyntheticLambda0.f$0 = notificationSettingsController;
                                notificationSettingsController$$ExternalSyntheticLambda0.f$1 = uri;
                                VarHandle.storeStoreFence();
                                handler.post(notificationSettingsController$$ExternalSyntheticLambda0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Handler handler2 = notificationSettingsController.mBackgroundHandler;
                    NotificationSettingsController$$ExternalSyntheticLambda1 notificationSettingsController$$ExternalSyntheticLambda1 = new NotificationSettingsController$$ExternalSyntheticLambda1();
                    notificationSettingsController$$ExternalSyntheticLambda1.f$0 = notificationSettingsController;
                    notificationSettingsController$$ExternalSyntheticLambda1.f$1 = uri;
                    notificationSettingsController$$ExternalSyntheticLambda1.f$2 = listener;
                    VarHandle.storeStoreFence();
                    handler2.post(notificationSettingsController$$ExternalSyntheticLambda1);
                    Trace.traceEnd(4096L);
                }
            }
            ExpandableNotificationRowController expandableNotificationRowController3 = this.this$0;
            expandableNotificationRowController3.mView.setOnKeyguard(expandableNotificationRowController3.mStatusBarStateController.getState() == 1);
            ExpandableNotificationRowController expandableNotificationRowController4 = this.this$0;
            expandableNotificationRowController4.mStatusBarStateController.addCallback(expandableNotificationRowController4.mStatusBarStateListener);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ExpandableNotificationRowController expandableNotificationRowController = this.this$0;
            expandableNotificationRowController.mStatusBarStateController.removeCallback(expandableNotificationRowController.mStatusBarStateListener);
            ExpandableNotificationRowController expandableNotificationRowController2 = this.this$0;
            NotificationSettingsController notificationSettingsController = expandableNotificationRowController2.mSettingsController;
            Uri uri = ExpandableNotificationRowController.BUBBLES_SETTING_URI;
            NotificationSettingsController.Listener listener = expandableNotificationRowController2.mSettingsListener;
            notificationSettingsController.getClass();
            Trace.traceBegin(4096L, "NotificationSettingsController.removeCallback");
            synchronized (notificationSettingsController.mListeners) {
                try {
                    ArrayList arrayList = (ArrayList) notificationSettingsController.mListeners.get(uri);
                    if (arrayList != null) {
                        arrayList.remove(listener);
                    }
                    if (arrayList == null || arrayList.size() == 0) {
                        notificationSettingsController.mListeners.remove(uri);
                    }
                    if (notificationSettingsController.mListeners.size() == 0) {
                        Handler handler = notificationSettingsController.mBackgroundHandler;
                        NotificationSettingsController$$ExternalSyntheticLambda2 notificationSettingsController$$ExternalSyntheticLambda2 = new NotificationSettingsController$$ExternalSyntheticLambda2();
                        notificationSettingsController$$ExternalSyntheticLambda2.f$0 = notificationSettingsController;
                        VarHandle.storeStoreFence();
                        handler.post(notificationSettingsController$$ExternalSyntheticLambda2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.traceEnd(4096L);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mView.setOnKeyguard(i == 1);
        }
    }

    public ExpandableNotificationRowController(ExpandableNotificationRow expandableNotificationRow, ActivatableNotificationViewController activatableNotificationViewController, RemoteInputViewSubcomponent.Factory factory, MetricsLogger metricsLogger, ColorUpdateLogger colorUpdateLogger, NotificationRowLogger notificationRowLogger, NotificationChildrenContainerLogger notificationChildrenContainerLogger, NotificationListContainer notificationListContainer, SmartReplyConstants smartReplyConstants, SmartReplyController smartReplyController, PluginManager pluginManager, SystemClock systemClock, Context context, KeyguardBypassController keyguardBypassController, GroupMembershipManager groupMembershipManager, GroupExpansionManager groupExpansionManager, RowContentBindStage rowContentBindStage, NotificationRowStatsLogger notificationRowStatsLogger, HeadsUpManager headsUpManager, ExpandableNotificationRow.OnExpandClickListener onExpandClickListener, StatusBarStateController statusBarStateController, NotificationGutsManager notificationGutsManager, boolean z, OnUserInteractionCallback onUserInteractionCallback, FalsingManager falsingManager, FeatureFlagsClassic featureFlagsClassic, PeopleNotificationIdentifier peopleNotificationIdentifier, NotificationSettingsController notificationSettingsController, ExpandableNotificationRowDragController expandableNotificationRowDragController, NotificationDismissibilityProvider notificationDismissibilityProvider, IStatusBarService iStatusBarService, UiEventLogger uiEventLogger, MSDLPlayer mSDLPlayer, NotificationRebindingTracker notificationRebindingTracker, EntryAdapterFactory entryAdapterFactory, WindowRootViewBlurInteractor windowRootViewBlurInteractor, BundleInteractionLogger bundleInteractionLogger, NotificationActivityStarter notificationActivityStarter, NotificationUiEligibilityChecker notificationUiEligibilityChecker, Optional<Object> optional) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSettingsListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLoggerCallback = anonymousClass2;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        this.mView = expandableNotificationRow;
        this.mContext = context;
        this.mListContainer = notificationListContainer;
        this.mRemoteInputViewSubcomponentFactory = factory;
        this.mActivatableNotificationViewController = activatableNotificationViewController;
        this.mPluginManager = pluginManager;
        this.mClock = systemClock;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mGroupMembershipManager = groupMembershipManager;
        this.mGroupExpansionManager = groupExpansionManager;
        this.mRowContentBindStage = rowContentBindStage;
        this.mStatsLogger = notificationRowStatsLogger;
        this.mHeadsUpManager = headsUpManager;
        this.mOnExpandClickListener = onExpandClickListener;
        this.mStatusBarStateController = statusBarStateController;
        this.mNotificationGutsManager = notificationGutsManager;
        this.mOnUserInteractionCallback = onUserInteractionCallback;
        this.mFalsingManager = falsingManager;
        this.mNotificationRebindingTracker = notificationRebindingTracker;
        this.mAllowLongPress = z;
        this.mFeatureFlags = featureFlagsClassic;
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifier;
        this.mSettingsController = notificationSettingsController;
        this.mDragController = expandableNotificationRowDragController;
        this.mMetricsLogger = metricsLogger;
        this.mChildrenContainerLogger = notificationChildrenContainerLogger;
        this.mColorUpdateLogger = colorUpdateLogger;
        this.mLogBufferLogger = notificationRowLogger;
        this.mSmartReplyConstants = smartReplyConstants;
        this.mSmartReplyController = smartReplyController;
        this.mDismissibilityProvider = notificationDismissibilityProvider;
        this.mStatusBarService = iStatusBarService;
        this.mUiEventLogger = uiEventLogger;
        this.mMSDLPlayer = mSDLPlayer;
        this.mEntryAdapterFactory = entryAdapterFactory;
        this.mWindowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.mBundleInteractionLogger = bundleInteractionLogger;
        this.mNotificationActivityStarter = notificationActivityStarter;
        this.mNotificationUiEligibilityChecker = notificationUiEligibilityChecker;
        this.mAutomationNotificationBackgroundProvider = optional;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void addChildAt(NodeController nodeController, int i) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) nodeController.getView();
        this.mView.addChildNotification((ExpandableNotificationRow) nodeController.getView(), i);
        this.mListContainer.notifyGroupChildAdded(expandableNotificationRow);
        expandableNotificationRow.setChangingPosition(false);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public final View getChildAt(int i) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
        if (notificationChildrenContainer == null || notificationChildrenContainer.getAttachedChildren().size() <= i) {
            return null;
        }
        return expandableNotificationRow.mChildrenContainer.getAttachedChildren().get(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public int getChildCount() {
        List<ExpandableNotificationRow> attachedChildren = this.mView.getAttachedChildren();
        if (attachedChildren != null) {
            return attachedChildren.size();
        }
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public String getNodeLabel() {
        return this.mView.getLoggingKey();
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public View getView() {
        return this.mView;
    }

    public final void init(PipelineEntry pipelineEntry) throws PackageManager.NameNotFoundException {
        StatusBarNotification sbn;
        this.mActivatableNotificationViewController.init();
        EntryAdapter entryAdapterCreate = this.mEntryAdapterFactory.create(pipelineEntry);
        Context context = this.mContext;
        String packageName = "";
        if ((pipelineEntry instanceof NotificationEntry) && (sbn = ((NotificationEntry) pipelineEntry).getSbn()) != null) {
            PackageManager packageManagerForUser = sbn.getPackageManagerForUser(context);
            packageName = sbn.getPackageName();
            try {
                ApplicationInfo applicationInfo = packageManagerForUser.getApplicationInfo(packageName, 8704);
                if (applicationInfo != null) {
                    packageName = String.valueOf(packageManagerForUser.getApplicationLabel(applicationInfo));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.mView.initialize(entryAdapterCreate, this.mRemoteInputViewSubcomponentFactory, packageName, pipelineEntry.getKey(), this.mLoggerCallback, this.mKeyguardBypassController, this.mGroupMembershipManager, this.mGroupExpansionManager, this.mHeadsUpManager, this.mRowContentBindStage, this.mOnExpandClickListener, this.mFalsingManager, this.mStatusBarStateController, this.mPeopleNotificationIdentifier, this.mOnUserInteractionCallback, this.mDismissibilityProvider, this.mMetricsLogger, this.mChildrenContainerLogger, this.mColorUpdateLogger, this.mSmartReplyConstants, this.mSmartReplyController, this.mStatusBarService, this.mUiEventLogger, this.mNotificationRebindingTracker, this.mBundleInteractionLogger, this.mNotificationActivityStarter, this.mNotificationUiEligibilityChecker);
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        expandableNotificationRow.setDescendantFocusability(393216);
        if (this.mAllowLongPress) {
            if (this.mFeatureFlags.isEnabled(Flags.NOTIFICATION_DRAG_TO_CONTENTS)) {
                expandableNotificationRow.setDragController(this.mDragController);
            }
            ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0 = new ExpandableNotificationRowController$$ExternalSyntheticLambda0();
            expandableNotificationRowController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            expandableNotificationRow.setLongPressListener(expandableNotificationRowController$$ExternalSyntheticLambda0);
        }
        if (NotificationRemoteInputManager.ENABLE_REMOTE_INPUT) {
            expandableNotificationRow.setDescendantFocusability(131072);
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        expandableNotificationRow.addOnAttachStateChangeListener(anonymousClass3);
        StateFlow stateFlowIsBlurCurrentlySupported = this.mWindowRootViewBlurInteractor.isBlurCurrentlySupported();
        ExpandableNotificationRowController$$ExternalSyntheticLambda1 expandableNotificationRowController$$ExternalSyntheticLambda1 = new ExpandableNotificationRowController$$ExternalSyntheticLambda1();
        expandableNotificationRowController$$ExternalSyntheticLambda1.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(expandableNotificationRow, stateFlowIsBlurCurrentlySupported, expandableNotificationRowController$$ExternalSyntheticLambda1);
        if (pipelineEntry instanceof NotificationEntry) {
            ((OplusNotificationPopupMenu) DependencyEx.sDependency.getDependency(OplusNotificationPopupMenu.class)).init((NotificationEntry) pipelineEntry, expandableNotificationRow);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void moveChildTo(NodeController nodeController, int i) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) nodeController.getView();
        expandableNotificationRow.setChangingPosition(true);
        ExpandableNotificationRow expandableNotificationRow2 = this.mView;
        expandableNotificationRow2.removeChildNotification(expandableNotificationRow);
        expandableNotificationRow2.addChildNotification(expandableNotificationRow, i);
        expandableNotificationRow.setChangingPosition(false);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        if (!expandableNotificationRow.getEntryAdapter().isParentDismissed()) {
            return false;
        }
        expandableNotificationRow.setKeepInParentForDismissAnimation(true);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void onViewAdded() {
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void removeChild(NodeController nodeController, boolean z) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) nodeController.getView();
        if (z) {
            expandableNotificationRow.setChangingPosition(true);
        }
        ExpandableNotificationRow expandableNotificationRow2 = this.mView;
        expandableNotificationRow2.removeChildNotification(expandableNotificationRow);
        if (z) {
            return;
        }
        this.mListContainer.notifyGroupChildRemoved(expandableNotificationRow, expandableNotificationRow2.getChildrenContainer());
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean removeFromParentIfKeptForAnimation() {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        ExpandableNotificationRow notificationParent = expandableNotificationRow.getNotificationParent();
        if (!expandableNotificationRow.mKeepInParentForDismissAnimation || notificationParent == null) {
            return false;
        }
        notificationParent.removeChildNotification(expandableNotificationRow);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void resetKeepInParentForAnimation() {
        this.mView.setKeepInParentForDismissAnimation(false);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NotifRowController
    public void setLastAudibleMs(long j) {
        this.mView.setLastAudiblyAlertedMs(j);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NotifGroupController
    public void setNotificationGroupWhen(long j) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        if (expandableNotificationRow.mIsSummaryWithChildren) {
            expandableNotificationRow.setNotificationGroupWhen(j);
            return;
        }
        Log.w("NotifRowController", "Called setNotificationTime(" + j + ") on a leaf row");
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NotifRowController
    public void setSystemExpanded(boolean z) {
        this.mView.setSystemExpanded(z);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NotifViewController, com.android.systemui.statusbar.notification.collection.render.NotifGroupController
    public void setUntruncatedChildCount(int i) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        if (expandableNotificationRow.mIsSummaryWithChildren) {
            expandableNotificationRow.setUntruncatedChildCount(i);
        } else {
            ChildHelper$$ExternalSyntheticOutline0.m(i, "Called setUntruncatedChildCount(", ") on a leaf row", "NotifRowController");
        }
    }
}
