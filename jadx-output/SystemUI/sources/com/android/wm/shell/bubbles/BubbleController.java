package com.android.wm.shell.bubbles;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.LocusId;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.pm.UserInfo;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.service.notification.NotificationListenerService;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.IWindowManager;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.window.DisplayAreaInfo;
import android.window.ScreenCaptureInternal;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.statusbar.IStatusBarService;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.IBubbles;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserver;
import com.android.wm.shell.bubbles.fold.BubblesUnfoldListener;
import com.android.wm.shell.bubbles.logging.BubbleLogger;
import com.android.wm.shell.bubbles.logging.BubbleProtoLog;
import com.android.wm.shell.bubbles.logging.BubbleSessionTracker;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.bubbles.util.BubbleShellCommandHandler;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellBackgroundThread;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleBarUpdate;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.ContextUtils;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewController;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import kotlin.Unit;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BubbleController implements ConfigurationChangeListener, RemoteCallable<BubbleController>, Bubbles.SysuiProxy.Provider, BubbleTaskUnfoldTransitionMerger {
    private static final String SYSTEM_DIALOG_REASON_GESTURE_NAV = "gestureNav";
    private static final String SYSTEM_DIALOG_REASON_HOME_KEY = "homekey";
    private static final String SYSTEM_DIALOG_REASON_KEY = "reason";
    private static final String SYSTEM_DIALOG_REASON_RECENT_APPS = "recentapps";
    private static final String TAG = "Bubbles";
    private IBinder mActiveFoldDisplayTransition;
    private final ShellExecutor mBackgroundExecutor;
    private final IStatusBarService mBarService;
    private final BubbleData mBubbleData;
    private final BubbleHelper mBubbleHelper;
    private BubbleIconFactory mBubbleIconFactory;
    private BubbleMultitaskingDelegate mBubbleMultitaskingDelegate;
    private final BubblePositioner mBubblePositioner;
    private final BubbleShellCommandHandler mBubbleShellCommandHandler;
    private Bubbles.BubbleStateListener mBubbleStateListener;
    private final BubbleTaskViewFactory mBubbleTaskViewFactory;
    private final BubbleTransitions mBubbleTransitions;
    private BubbleViewCallback mBubbleViewCallback;
    private final BubbleViewInfoTask.Factory mBubbleViewInfoTaskFactory;
    private final Context mContext;
    private SparseArray<UserInfo> mCurrentProfiles;
    private int mCurrentUserId;
    private final BubbleDataRepository mDataRepository;
    private final DisplayController mDisplayController;
    private final DisplayImeController mDisplayImeController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final DragAndDropController mDragAndDropController;
    private Bubbles.BubbleExpandListener mExpandListener;
    private final BubbleExpandedViewManager mExpandedViewManager;
    private final BubbleFeatureConfig mFeatureConfig;
    private final FloatingContentCoordinator mFloatingContentCoordinator;
    private final BubblesFoldLockSettingsObserver mFoldLockSettingsObserver;
    private final HomeIntentProvider mHomeIntentProvider;
    private final BubblesImpl mImpl;
    private boolean mInflateSynchronously;
    private final LauncherApps mLauncherApps;
    private boolean mLauncherHasBubbleBar;
    private BubbleBarLayerView mLayerView;
    private final BubbleLogger mLogger;
    private final ShellExecutor mMainExecutor;
    private final Handler mMainHandler;
    private BubbleEntry mNotifEntryToExpandOnShadeUnlock;
    private Runnable mOnImeHidden;
    private final Optional<OneHandedController> mOneHandedOptional;
    private final ResizabilityChecker mResizabilityChecker;
    private final SparseArray<UserBubbleData> mSavedUserBubbleData;
    private final BubbleSessionTracker mSessionTracker;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final Lazy mSplitScreenController;
    private BubbleStackView mStackView;
    private final BubbleStackView.SurfaceSynchronizer mSurfaceSynchronizer;
    private Bubbles.SysuiProxy mSysuiProxy;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TaskStackListenerImpl mTaskStackListener;
    private final TaskViewController mTaskViewController;
    private NotificationListenerService.Ranking mTmpRanking;
    private final Transitions mTransitions;
    private final UserManager mUserManager;
    private WindowInsets mWindowInsets;
    private final WindowManager mWindowManager;
    private WindowManager.LayoutParams mWmLayoutParams;
    private final IWindowManager mWmService;
    private BubbleData.Listener mOverflowListener = null;
    private boolean mOverflowDataLoadNeeded = true;
    private boolean mAddedToWindowManager = false;
    private int mDensityDpi = 0;
    private final Rect mScreenBounds = new Rect();
    private float mFontScale = 0.0f;
    private Locale mLocale = null;
    private Boolean mIsNightMode = null;
    private int mLayoutDirection = -1;
    private boolean mIsStatusBarShade = true;
    private boolean mIsPrevNavModeGestures = true;
    private final BroadcastReceiver mBroadcastReceiver = new AnonymousClass5();
    private final BubbleViewCallback mBubbleStackViewCallback = new BubbleViewCallback() { // from class: com.android.wm.shell.bubbles.BubbleController.6
        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void addBubble(Bubble bubble) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.addBubble(bubble);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void bubbleOrderChanged(List<Bubble> list, boolean z) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.updateBubbleOrder(list, z);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void bubbleOverflowChanged(boolean z) {
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void expansionChanged(boolean z) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.setExpanded(z);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void hideJumpcutClosingBubble(Bubble bubble) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.hideJumpcutClosingBubble(bubble);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void removeBubble(Bubble bubble) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.removeBubble(bubble);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void selectionChanged(BubbleViewProvider bubbleViewProvider) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.setSelectedBubble(bubbleViewProvider);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void suppressionChanged(Bubble bubble, boolean z) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.setBubbleSuppressed(bubble, z);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void updateBubble(Bubble bubble) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.updateBubble(bubble);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void updateVisibility(boolean z) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.setVisibility(z ? 0 : 4);
            }
        }
    };
    private final BubbleViewCallback mBubbleBarViewCallback = new AnonymousClass7();
    private final BubbleData.Listener mBubbleDataListener = new BubbleData.Listener() { // from class: com.android.wm.shell.bubbles.BubbleController.8
        @Override // com.android.wm.shell.bubbles.BubbleData.Listener
        public void applyUpdate(BubbleData.Update update) {
            Bubble bubble = update.addedBubble;
            String key = bubble != null ? bubble.getKey() : "null";
            Boolean boolValueOf = Boolean.valueOf(!update.removedBubbles.isEmpty());
            Bubble bubble2 = update.updatedBubble;
            String key2 = bubble2 != null ? bubble2.getKey() : "null";
            Boolean boolValueOf2 = Boolean.valueOf(update.orderChanged);
            Boolean boolValueOf3 = Boolean.valueOf(update.expandedChanged);
            Boolean boolValueOf4 = Boolean.valueOf(update.expanded);
            Boolean boolValueOf5 = Boolean.valueOf(update.selectionChanged);
            BubbleViewProvider bubbleViewProvider = update.selectedBubble;
            String key3 = bubbleViewProvider != null ? bubbleViewProvider.getKey() : "null";
            Bubble bubble3 = update.suppressedBubble;
            String key4 = bubble3 != null ? bubble3.getKey() : "null";
            Bubble bubble4 = update.unsuppressedBubble;
            String key5 = bubble4 != null ? bubble4.getKey() : "null";
            Boolean boolValueOf6 = Boolean.valueOf(update.shouldShowEducation);
            Boolean boolValueOf7 = Boolean.valueOf(update.showOverflowChanged);
            BubbleBarLocation bubbleBarLocation = update.mBubbleBarLocation;
            BubbleLog.d("BubbleController.mBubbleDataListener#applyUpdate: added=%s removed=%b updated=%s orderChanged=%b expansionChanged=%b expanded=%b selectionChanged=%b selected=%s suppressed=%s unsupressed=%s shouldShowEducation=%b showOverflowChanged=%b bubbleBarLocation=%s", key, boolValueOf, key2, boolValueOf2, boolValueOf3, boolValueOf4, boolValueOf5, key3, key4, key5, boolValueOf6, boolValueOf7, bubbleBarLocation != null ? bubbleBarLocation.toString() : "null");
            BubbleController.this.ensureBubbleViewsAndWindowCreated();
            BubbleController.this.loadOverflowBubblesFromDisk();
            if (update.showOverflowChanged) {
                BubbleController.this.mBubbleViewCallback.bubbleOverflowChanged(!update.overflowBubbles.isEmpty());
            }
            BubbleController.this.updateOverflowButtonDot();
            if (BubbleController.this.mOverflowListener != null) {
                BubbleController.this.mOverflowListener.applyUpdate(update);
            }
            ArrayList arrayList = new ArrayList(update.removedBubbles);
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Pair pair = (Pair) obj;
                Bubble bubble5 = (Bubble) pair.first;
                int iIntValue = ((Integer) pair.second).intValue();
                BubbleController.this.mBubbleViewCallback.removeBubble(bubble5);
                if (bubble5.getClientToken() != null && BubbleController.this.mBubbleMultitaskingDelegate != null) {
                    BubbleController.this.mBubbleMultitaskingDelegate.onBubbleRemoved(bubble5.getClientToken(), iIntValue);
                }
                if (iIntValue != 8 && iIntValue != 14) {
                    if (iIntValue == 5 || iIntValue == 12) {
                        arrayList2.add(bubble5);
                    }
                    if (!BubbleController.this.mBubbleData.hasBubbleInStackWithKey(bubble5.getKey())) {
                        if (BubbleController.this.mBubbleData.hasOverflowBubbleWithKey(bubble5.getKey()) || !(!bubble5.showInShade() || iIntValue == 5 || iIntValue == 9)) {
                            if (bubble5.isBubble()) {
                                BubbleController.this.setIsBubble(bubble5, false);
                            }
                            BubbleController.this.mSysuiProxy.updateNotificationBubbleButton(bubble5.getKey());
                        } else {
                            BubbleController.this.mSysuiProxy.notifyRemoveNotification(bubble5.getKey(), 2);
                        }
                    }
                }
            }
            BubbleController.this.mDataRepository.removeBubbles(BubbleController.this.mCurrentUserId, arrayList2);
            if (update.jumpcutBubbleSwitchClosingBubble != null) {
                BubbleController.this.mBubbleViewCallback.hideJumpcutClosingBubble(update.jumpcutBubbleSwitchClosingBubble);
            }
            if (update.addedBubble != null) {
                BubbleController.this.mDataRepository.addBubble(BubbleController.this.mCurrentUserId, update.addedBubble);
                BubbleController.this.mBubbleViewCallback.addBubble(update.addedBubble);
            }
            if (update.updatedBubble != null) {
                BubbleController.this.mBubbleViewCallback.updateBubble(update.updatedBubble);
            }
            if (update.suppressedBubble != null) {
                BubbleController.this.mBubbleViewCallback.suppressionChanged(update.suppressedBubble, true);
            }
            if (update.unsuppressedBubble != null) {
                BubbleController.this.mBubbleViewCallback.suppressionChanged(update.unsuppressedBubble, false);
            }
            boolean z = update.expandedChanged && !update.expanded;
            if (update.orderChanged) {
                BubbleController.this.mDataRepository.addBubbles(BubbleController.this.mCurrentUserId, update.bubbles);
                BubbleController.this.mBubbleViewCallback.bubbleOrderChanged(update.bubbles, !z);
            }
            if (z) {
                BubbleController.this.mBubbleViewCallback.expansionChanged(false);
                BubbleController.this.mSysuiProxy.requestTopUi(false, "Bubbles");
            }
            if (update.selectionChanged) {
                BubbleController.this.mBubbleViewCallback.selectionChanged(update.selectedBubble);
            }
            if (update.expandedChanged && update.expanded) {
                BubbleController.this.mBubbleViewCallback.expansionChanged(true);
                BubbleController.this.mSysuiProxy.requestTopUi(true, "Bubbles");
            }
            if (!update.removedBubbles.isEmpty() && !BubbleController.this.mBubbleData.hasBubbles()) {
                BubbleController.this.mSysuiProxy.onStackExpandChanged(false);
            }
            BubbleController.this.mSysuiProxy.notifyInvalidateNotifications("BubbleData.Listener.applyUpdate");
            BubbleController.this.updateBubbleViews();
            BubbleController.this.mImpl.mCachedState.update(update);
            if (BubbleController.this.isShowingAsBubbleBar()) {
                BubbleBarUpdate bubbleBarUpdate = update.toBubbleBarUpdate();
                if (!bubbleBarUpdate.anythingChanged() || BubbleController.this.mBubbleStateListener == null) {
                    return;
                }
                BubbleController.this.mBubbleStateListener.onBubbleStateChange(bubbleBarUpdate);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleController$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements OneHandedTransitionCallback {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStartFinished$0(Rect rect) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.onVerticalOffsetChanged(rect.top);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStopFinished$1(Rect rect) {
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.onVerticalOffsetChanged(rect.top);
            }
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public void onStartFinished(Rect rect) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$2$$ExternalSyntheticLambda0 bubbleController$2$$ExternalSyntheticLambda0 = new BubbleController$2$$ExternalSyntheticLambda0(1);
            bubbleController$2$$ExternalSyntheticLambda0.f$0 = this;
            bubbleController$2$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$2$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public void onStopFinished(Rect rect) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$2$$ExternalSyntheticLambda0 bubbleController$2$$ExternalSyntheticLambda0 = new BubbleController$2$$ExternalSyntheticLambda0(0);
            bubbleController$2$$ExternalSyntheticLambda0.f$0 = this;
            bubbleController$2$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$2$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleController$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass5 extends BroadcastReceiver {
        public AnonymousClass5() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0(String str) {
            BubbleController.this.mBubbleData.removeBubblesWithPackageName(str, 13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$1() {
            BubbleController.this.collapseStack();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String restartedPackageName = BubbleController.getRestartedPackageName(intent);
            int i = 1;
            if (restartedPackageName != null) {
                BubbleLog.d("BubbleController received PACKAGE_RESTARTED package=%s", restartedPackageName);
                ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
                BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(i);
                bubbleController$$ExternalSyntheticLambda8.f$0 = this;
                bubbleController$$ExternalSyntheticLambda8.f$1 = restartedPackageName;
                VarHandle.storeStoreFence();
                shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
                return;
            }
            if (BubbleController.this.isStackExpanded()) {
                String action = intent.getAction();
                String stringExtra = intent.getStringExtra("reason");
                int i2 = 0;
                if (!"recentapps".equals(stringExtra) && !"homekey".equals(stringExtra) && !BubbleController.SYSTEM_DIALOG_REASON_GESTURE_NAV.equals(stringExtra)) {
                    i = 0;
                }
                if (((!"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) || i == 0) && !"android.intent.action.SCREEN_OFF".equals(action)) || BubbleController.this.isSelectedBubbleConvertingMode()) {
                    return;
                }
                ShellExecutor shellExecutor2 = BubbleController.this.mMainExecutor;
                BubbleController$5$$ExternalSyntheticLambda1 bubbleController$5$$ExternalSyntheticLambda1 = new BubbleController$5$$ExternalSyntheticLambda1(i2);
                bubbleController$5$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                shellExecutor2.executeDelayed(bubbleController$5$$ExternalSyntheticLambda1, 0L);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.bubbles.BubbleController$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass7 implements BubbleViewCallback {
        public AnonymousClass7() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeBubble$0(BubbleTransitions.BubbleTransition bubbleTransition) {
            if (bubbleTransition != null) {
                bubbleTransition.continueCollapse();
            }
            BubbleLog.d("BubbleController.BubbleViewCallback.removeBubble() - from bar - animationEndAction hasBubbles=%b stackExpanded=%b", Boolean.valueOf(BubbleController.this.mBubbleData.hasBubbles()), Boolean.valueOf(BubbleController.this.isStackExpanded()));
            if (BubbleController.this.mBubbleData.hasBubbles() || BubbleController.this.isStackExpanded()) {
                return;
            }
            if (BubbleController.this.mLayerView != null) {
                BubbleController.this.mLayerView.setVisibility(4);
            }
            BubbleController.this.removeFromWindowManagerMaybe();
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void addBubble(Bubble bubble) {
            BubbleController.this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_POSTED);
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void bubbleOrderChanged(List<Bubble> list, boolean z) {
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void bubbleOverflowChanged(boolean z) {
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void expansionChanged(boolean z) {
            if (!z) {
                BubbleController.this.collapseExpandedViewForBubbleBar();
            }
            BubbleLogger.Event event = z ? BubbleLogger.Event.BUBBLE_BAR_EXPANDED : BubbleLogger.Event.BUBBLE_BAR_COLLAPSED;
            BubbleViewProvider selectedBubble = BubbleController.this.mBubbleData.getSelectedBubble();
            boolean z2 = selectedBubble instanceof Bubble;
            BubbleController bubbleController = BubbleController.this;
            if (z2) {
                bubbleController.mLogger.log((Bubble) selectedBubble, event);
            } else {
                bubbleController.mLogger.log(event);
            }
            if (selectedBubble != null) {
                BubbleController bubbleController2 = BubbleController.this;
                if (z) {
                    bubbleController2.mSessionTracker.log(BubbleSessionTracker.SessionEvent.Started.forBubbleBar(BubbleSessionTracker.getBubblePackageForLogging(selectedBubble)));
                } else {
                    bubbleController2.mSessionTracker.log(BubbleSessionTracker.SessionEvent.Ended.forBubbleBar());
                }
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void hideJumpcutClosingBubble(Bubble bubble) {
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void removeBubble(Bubble bubble) {
            if (BubbleController.this.mLayerView != null) {
                BubbleTransitions.BubbleTransition currentTransition = bubble.getCurrentTransition();
                BubbleBarLayerView bubbleBarLayerView = BubbleController.this.mLayerView;
                BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(2);
                bubbleController$$ExternalSyntheticLambda8.f$0 = this;
                bubbleController$$ExternalSyntheticLambda8.f$1 = currentTransition;
                VarHandle.storeStoreFence();
                bubbleBarLayerView.removeBubble(bubble, bubbleController$$ExternalSyntheticLambda8);
            }
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void selectionChanged(BubbleViewProvider bubbleViewProvider) {
            if (BubbleController.this.mLayerView == null || !BubbleController.this.mLayerView.isExpanded()) {
                return;
            }
            Bubble bubble = bubbleViewProvider instanceof Bubble ? (Bubble) bubbleViewProvider : null;
            if (bubble == null || !bubble.isJumpcutBubbleSwitching()) {
                BubbleController.this.mLayerView.showExpandedView(bubbleViewProvider);
            }
            if (bubble != null) {
                BubbleController.this.mLogger.log((Bubble) bubbleViewProvider, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_SWITCHED);
            }
            BubbleController.this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.SwitchedBubble.forBubbleBar(BubbleSessionTracker.getBubblePackageForLogging(bubbleViewProvider)));
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void suppressionChanged(Bubble bubble, boolean z) {
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void updateBubble(Bubble bubble) {
            BubbleController.this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_UPDATED);
        }

        @Override // com.android.wm.shell.bubbles.BubbleController.BubbleViewCallback
        public void updateVisibility(boolean z) {
            if (BubbleController.this.mLayerView != null) {
                BubbleController.this.mLayerView.setVisibility(z ? 0 : 4);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    /* loaded from: classes4.dex */
    class BubbleTaskViewController implements TaskViewController {
        private final TaskViewTransitions mBaseTransitions;

        public BubbleTaskViewController(@NonNull TaskViewTransitions taskViewTransitions) {
            this.mBaseTransitions = taskViewTransitions;
        }

        private WindowContainerTransaction getTransactionToUpdateVisibility(TaskViewTaskController taskViewTaskController, boolean z) {
            Bubble bubbleInStackWithTaskId;
            if (!BubbleFlagHelper.enableRootTaskForBubble() || !BubbleController.this.mBubbleHelper.isAppBubbleTask(taskViewTaskController.getTaskInfo())) {
                return null;
            }
            WindowContainerToken appBubbleRootTaskToken = BubbleController.this.mBubbleHelper.getAppBubbleRootTaskToken();
            if (appBubbleRootTaskToken == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Bubble root task was not created yet");
                return null;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            if (z) {
                windowContainerTransaction.reorder(taskViewTaskController.getTaskInfo().token, true);
                windowContainerTransaction.setAlwaysOnTop(appBubbleRootTaskToken, true);
                return windowContainerTransaction;
            }
            if (BubbleController.this.mBubbleHelper.getAppBubbleVisibilityBarrierToken() != null) {
                windowContainerTransaction.reorder(taskViewTaskController.getTaskInfo().token, false);
            }
            if (!BubbleController.this.mBubbleData.isExpanded() || ((BubbleController.this.mLayerView != null && !BubbleController.this.mLayerView.isExpanded()) || (BubbleController.this.mBubbleData.getSelectedBubble() != null && ((bubbleInStackWithTaskId = BubbleController.this.mBubbleData.getBubbleInStackWithTaskId(BubbleController.this.mBubbleData.getSelectedBubble().getTaskId())) == null || !BubbleController.this.mBubbleHelper.isAppBubbleTask(bubbleInStackWithTaskId.getTaskView().getTaskInfo()))))) {
                windowContainerTransaction.setAlwaysOnTop(appBubbleRootTaskToken, false);
                windowContainerTransaction.reorder(appBubbleRootTaskToken, false);
            }
            return windowContainerTransaction;
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void moveTaskViewToFullscreen(@NonNull TaskViewTaskController taskViewTaskController) {
            Bubble bubbleInStackWithTaskId;
            ActivityManager.RunningTaskInfo taskInfo = taskViewTaskController.getTaskInfo();
            if (taskInfo == null || (bubbleInStackWithTaskId = BubbleController.this.mBubbleData.getBubbleInStackWithTaskId(((TaskInfo) taskInfo).taskId)) == null) {
                return;
            }
            BubbleController.this.mBubbleTransitions.startConvertFromBubble(bubbleInStackWithTaskId, taskInfo);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void registerTaskView(TaskViewTaskController taskViewTaskController) {
            this.mBaseTransitions.registerTaskView(taskViewTaskController);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void removeTaskView(@NonNull TaskViewTaskController taskViewTaskController, WindowContainerToken windowContainerToken) {
            this.mBaseTransitions.removeTaskView(taskViewTaskController, windowContainerToken);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect) {
            if (BubbleController.this.mBubblePositioner.isPendingBubbleBarTopOnScreenUpdate()) {
                BubbleLog.d("BubbleController.setTaskBounds skipped due to stale bubble bar position");
            } else {
                this.mBaseTransitions.setTaskBounds(taskViewTaskController, rect);
            }
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z) {
            Bubble bubbleInStackWithTaskId;
            if (taskViewTaskController.getTaskInfo() == null || (bubbleInStackWithTaskId = BubbleController.this.mBubbleData.getBubbleInStackWithTaskId(taskViewTaskController.getTaskInfo().taskId)) == null || !bubbleInStackWithTaskId.isConvertingToFloating()) {
                if (!BubbleFlagHelper.enableCreateAnyBubble()) {
                    this.mBaseTransitions.setTaskViewVisible(taskViewTaskController, z);
                } else if (z || BubbleController.this.mBubbleData.hasBubbleInStackWithTaskView(taskViewTaskController)) {
                    this.mBaseTransitions.setTaskViewVisible(taskViewTaskController, z, true, false, !z, getTransactionToUpdateVisibility(taskViewTaskController, z));
                }
            }
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void startActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull PendingIntent pendingIntent, Intent intent, @NonNull ActivityOptions activityOptions, Rect rect) {
            this.mBaseTransitions.startActivity(taskViewTaskController, pendingIntent, intent, activityOptions, rect);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void startRootTask(@NonNull TaskViewTaskController taskViewTaskController, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction) {
            this.mBaseTransitions.startRootTask(taskViewTaskController, runningTaskInfo, surfaceControl, windowContainerTransaction);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void startShortcutActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull ShortcutInfo shortcutInfo, @NonNull ActivityOptions activityOptions, Rect rect) {
            this.mBaseTransitions.startShortcutActivity(taskViewTaskController, shortcutInfo, activityOptions, rect);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public void unregisterTaskView(TaskViewTaskController taskViewTaskController) {
            this.mBaseTransitions.unregisterTaskView(taskViewTaskController);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface BubbleViewCallback {
        void addBubble(Bubble bubble);

        void bubbleOrderChanged(List<Bubble> list, boolean z);

        void bubbleOverflowChanged(boolean z);

        void expansionChanged(boolean z);

        void hideJumpcutClosingBubble(Bubble bubble);

        void removeBubble(Bubble bubble);

        void selectionChanged(BubbleViewProvider bubbleViewProvider);

        void suppressionChanged(Bubble bubble, boolean z);

        void updateBubble(Bubble bubble);

        void updateVisibility(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BubblesImeListener extends ImeListener implements DisplayImeController.ImePositionProcessor {
        public BubblesImeListener(DisplayController displayController, int i) {
            super(displayController, i);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public void onImePositionChanged(int i, int i2, SurfaceControl.Transaction transaction) {
            if (BubbleController.this.mContext.getDisplayId() == i && BubbleController.this.mLayerView != null) {
                BubbleController.this.mLayerView.onImeTopChanged(i2);
            }
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2, SurfaceControl.Transaction transaction) {
            if (BubbleController.this.mContext.getDisplayId() != i || z2) {
                return 0;
            }
            int i4 = i2 - i3;
            boolean z3 = i4 != BubbleController.this.mBubblePositioner.getImeHeight() + BubbleController.this.mBubblePositioner.getInsets().bottom;
            if (BubbleController.this.mStackView != null && BubbleController.this.mStackView.isRotationInProgress() && !z) {
                return 0;
            }
            BubbleController bubbleController = BubbleController.this;
            if (z) {
                bubbleController.mBubblePositioner.setImeVisible(true, i4);
            } else {
                bubbleController.mBubblePositioner.setImeVisible(false, 0);
            }
            if (BubbleController.this.mStackView != null) {
                BubbleController.this.mStackView.setImeVisible(z, z3);
            }
            return 0;
        }

        @Override // com.android.wm.shell.common.ImeListener
        public void onImeVisibilityChanged(boolean z, int i) {
            if (getDisplayId() != BubbleController.this.mContext.getDisplayId()) {
                return;
            }
            if (BubbleController.this.mOnImeHidden != null || BubbleController.this.mStackView != null) {
                BubbleLog.d("BubbleController.BubblesImeListener.onImeVisibilityChanged visible=%b runnable=%s stackView=%s", Boolean.valueOf(z), BubbleController.this.mOnImeHidden, BubbleController.this.mStackView);
            }
            boolean z2 = i != BubbleController.this.mBubblePositioner.getImeHeight();
            int i2 = BubbleController.this.mBubblePositioner.getInsets().bottom + i;
            if (BubbleController.this.mStackView == null || !BubbleController.this.mStackView.isRotationInProgress() || z) {
                if (i != 0 || (!z && BubbleController.this.mBubblePositioner.isImeVisible())) {
                    BubbleController.this.mBubblePositioner.setImeVisible(z, i2);
                    if (BubbleController.this.mStackView != null) {
                        BubbleController.this.mStackView.setImeVisible(z, z2);
                        if (z || BubbleController.this.mOnImeHidden == null) {
                            return;
                        }
                        BubbleController.this.mOnImeHidden.run();
                        BubbleController.this.mOnImeHidden = null;
                    }
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class IBubblesImpl extends IBubbles.Stub implements ExternalInterfaceBinder {
        private final Bubbles.BubbleStateListener mBubbleListener = new AnonymousClass1();
        private BubbleController mController;
        private final SingleInstanceRemoteListener<BubbleController, IBubblesListener> mListener;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.bubbles.BubbleController$IBubblesImpl$1, reason: invalid class name */
        class AnonymousClass1 implements Bubbles.BubbleStateListener {
            public AnonymousClass1() {
            }

            @Override // com.android.wm.shell.bubbles.Bubbles.BubbleStateListener
            public void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IBubblesImpl.this.mListener;
                BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0 bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0 = new BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0(0);
                bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0.f$0 = bubbleBarLocation;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0);
            }

            @Override // com.android.wm.shell.bubbles.Bubbles.BubbleStateListener
            public void onBubbleStateChange(BubbleBarUpdate bubbleBarUpdate) {
                Bundle bundle = new Bundle();
                bundle.setClassLoader(BubbleBarUpdate.class.getClassLoader());
                bundle.putParcelable(BubbleBarUpdate.BUNDLE_KEY, bubbleBarUpdate);
                SingleInstanceRemoteListener singleInstanceRemoteListener = IBubblesImpl.this.mListener;
                BubbleController$$ExternalSyntheticLambda14 bubbleController$$ExternalSyntheticLambda14 = new BubbleController$$ExternalSyntheticLambda14();
                bubbleController$$ExternalSyntheticLambda14.f$0 = bundle;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(bubbleController$$ExternalSyntheticLambda14);
            }

            @Override // com.android.wm.shell.bubbles.Bubbles.BubbleStateListener
            public void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IBubblesImpl.this.mListener;
                BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0 bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0 = new BubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0(1);
                bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0.f$0 = bubbleBarLocation;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(bubbleController$IBubblesImpl$1$$ExternalSyntheticLambda0);
            }
        }

        public IBubblesImpl(BubbleController bubbleController) {
            this.mController = bubbleController;
            int i = 2;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(i);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(bubbleController, bubbleController$IBubblesImpl$$ExternalSyntheticLambda3, new BubbleController$$ExternalSyntheticLambda16(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$collapseBubbles$7(BubbleController bubbleController) {
            if (!(BubbleController.this.mBubbleData.getSelectedBubble() instanceof Bubble) || ((Bubble) BubbleController.this.mBubbleData.getSelectedBubble()).getCurrentTransition() == null) {
                bubbleController.collapseStack();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$moveDraggedBubbleToFullscreen$15(String str, Point point, BubbleController bubbleController) {
            bubbleController.moveDraggedBubbleToFullscreen(str, point);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(BubbleController bubbleController) {
            bubbleController.registerBubbleStateListener(this.mBubbleListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerBubbleListener$2(IBubblesListener iBubblesListener) {
            this.mListener.register(iBubblesListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showExpandedView$14(BubbleController bubbleController) {
            if (BubbleController.this.mLayerView == null || !BubbleController.this.mBubbleData.isExpanded()) {
                return;
            }
            BubbleController.this.showExpandedViewForBubbleBar();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$showUserEducation$11(int i, int i2, BubbleController bubbleController) {
            bubbleController.showUserEducation(new Point(i, i2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$updateBubbleBarTopToScreenBottom$13(int i, BubbleController bubbleController) {
            BubbleController.this.mBubblePositioner.updateBubbleBarTopOnScreen(i);
            if (BubbleController.this.isSelectedBubbleConvertingMode()) {
                ((Bubble) BubbleController.this.mBubbleData.getSelectedBubble()).getCurrentTransition().continueConvert();
            }
            if (BubbleController.this.mLayerView != null) {
                BubbleController.this.mLayerView.updateExpandedView();
            }
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void collapseBubbles() {
            BubbleLog.record("IBubbles.collapseBubbles()");
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3222331628953157126L, 0L, null);
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(0);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "collapseBubbles", bubbleController$IBubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void dragBubbleToDismiss(String str, long j) {
            BubbleLog.record("IBubbles.dragBubbleToDismiss() key=%s time=%d", str, Long.valueOf(j));
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7836766149408901559L, 4L, String.valueOf(str), Long.valueOf(j));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda2 bubbleController$IBubblesImpl$$ExternalSyntheticLambda2 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda2();
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda2.f$0 = str;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda2.f$1 = j;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "dragBubbleToDismiss", bubbleController$IBubblesImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void moveDraggedBubbleToFullscreen(String str, Point point) {
            int i = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3113908755678248925L, 0L, String.valueOf(str), String.valueOf(point));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$$ExternalSyntheticLambda26 bubbleController$$ExternalSyntheticLambda26 = new BubbleController$$ExternalSyntheticLambda26(i);
            bubbleController$$ExternalSyntheticLambda26.f$0 = str;
            bubbleController$$ExternalSyntheticLambda26.f$1 = point;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "moveDraggedBubbleToFullscreen", bubbleController$$ExternalSyntheticLambda26);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void registerBubbleListener(IBubblesListener iBubblesListener) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(8);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = iBubblesListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void removeAllBubbles() {
            BubbleLog.record("IBubbles.removeAllBubbles()");
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -6007658557786539582L, 0L, null);
            }
            executeRemoteCallWithTaskPermission(this.mController, "removeAllBubbles", new BubbleController$$ExternalSyntheticLambda16(1));
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 1831514077152884475L, 4L, String.valueOf(bubbleBarLocation), Long.valueOf(i));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda4 bubbleController$IBubblesImpl$$ExternalSyntheticLambda4 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda4(0);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda4.f$0 = bubbleBarLocation;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "setBubbleBarLocation", bubbleController$IBubblesImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void setHasBubbleBar(boolean z) {
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda12 bubbleController$IBubblesImpl$$ExternalSyntheticLambda12 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda12();
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda12.f$0 = z;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "setHasBubbleBar", bubbleController$IBubblesImpl$$ExternalSyntheticLambda12);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showAppBubble(Intent intent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
            BubbleLog.record("IBubbles.showAppBubble() intent=%s user=%s loc=%s", intent, userHandle, bubbleBarLocation);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6176581512700375250L, 0L, String.valueOf(intent), String.valueOf(userHandle), String.valueOf(bubbleBarLocation));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda13 bubbleController$IBubblesImpl$$ExternalSyntheticLambda13 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda13();
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda13.f$0 = intent;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda13.f$1 = userHandle;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda13.f$2 = entryPoint;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda13.f$3 = bubbleBarLocation;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "showAppBubble", bubbleController$IBubblesImpl$$ExternalSyntheticLambda13);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showBubble(String str, int i) {
            BubbleLog.record("IBubbles.showBubble() key=%s bubbleBarTopToScreenBottom=%d", str, Integer.valueOf(i));
            int i2 = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3335686148816255588L, 4L, String.valueOf(str), Long.valueOf(i));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 bubbleController$IBubblesImpl$$ExternalSyntheticLambda14 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(i2);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$0 = str;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "showBubble", bubbleController$IBubblesImpl$$ExternalSyntheticLambda14);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showExpandedView() {
            int i = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -232518209672234727L, 0L, null);
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(i);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "showExpandedView", bubbleController$IBubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showShortcutBubble(ShortcutInfo shortcutInfo, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
            BubbleLog.record("IBubbles.showShortcutBubble() info=%s loc=%s", shortcutInfo, bubbleBarLocation);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8337564608332417795L, 0L, String.valueOf(shortcutInfo), String.valueOf(bubbleBarLocation));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda11 bubbleController$IBubblesImpl$$ExternalSyntheticLambda11 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda11();
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda11.f$0 = shortcutInfo;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda11.f$1 = entryPoint;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda11.f$2 = bubbleBarLocation;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "showShortcutBubble", bubbleController$IBubblesImpl$$ExternalSyntheticLambda11);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void showUserEducation(int i, int i2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2815822913820900837L, 5L, Long.valueOf(i), Long.valueOf(i2));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda8 bubbleController$IBubblesImpl$$ExternalSyntheticLambda8 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda8();
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda8.f$0 = i;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda8.f$1 = i2;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "showUserEducation", bubbleController$IBubblesImpl$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void startBubbleDrag(String str) {
            int i = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3279870581983922572L, 0L, String.valueOf(str));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$$ExternalSyntheticLambda12 bubbleController$$ExternalSyntheticLambda12 = new BubbleController$$ExternalSyntheticLambda12(i);
            bubbleController$$ExternalSyntheticLambda12.f$0 = str;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "startBubbleDrag", bubbleController$$ExternalSyntheticLambda12);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void stopBubbleDrag(BubbleBarLocation bubbleBarLocation, int i) {
            int i2 = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3500336698936932601L, 4L, String.valueOf(bubbleBarLocation), Long.valueOf(i));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda4 bubbleController$IBubblesImpl$$ExternalSyntheticLambda4 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda4(i2);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda4.f$0 = bubbleBarLocation;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda4.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "stopBubbleDrag", bubbleController$IBubblesImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void unregisterBubbleListener(IBubblesListener iBubblesListener) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            SingleInstanceRemoteListener<BubbleController, IBubblesListener> singleInstanceRemoteListener = this.mListener;
            Objects.requireNonNull(singleInstanceRemoteListener);
            BubbleController$5$$ExternalSyntheticLambda1 bubbleController$5$$ExternalSyntheticLambda1 = new BubbleController$5$$ExternalSyntheticLambda1(2);
            bubbleController$5$$ExternalSyntheticLambda1.f$0 = singleInstanceRemoteListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$5$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.bubbles.IBubbles
        public void updateBubbleBarTopToScreenBottom(int i) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4649080075109909438L, 1L, Long.valueOf(i));
            }
            BubbleController bubbleController = this.mController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 bubbleController$IBubblesImpl$$ExternalSyntheticLambda14 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(0);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$0 = this;
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(bubbleController, "updateBubbleBarTopToScreenBottom", bubbleController$IBubblesImpl$$ExternalSyntheticLambda14);
        }
    }

    /* renamed from: -$$Nest$mmoveDraggedBubbleToFullscreen, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7112$$Nest$mmoveDraggedBubbleToFullscreen(String str, Point point, BubbleController bubbleController) {
        bubbleController.moveDraggedBubbleToFullscreen(str, point);
    }

    public BubbleController(final Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, BubbleData bubbleData, BubbleStackView.SurfaceSynchronizer surfaceSynchronizer, FloatingContentCoordinator floatingContentCoordinator, BubbleDataRepository bubbleDataRepository, BubbleTransitions bubbleTransitions, IStatusBarService iStatusBarService, WindowManager windowManager, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, UserManager userManager, LauncherApps launcherApps, BubbleLogger bubbleLogger, TaskStackListenerImpl taskStackListenerImpl, final ShellTaskOrganizer shellTaskOrganizer, BubblePositioner bubblePositioner, DisplayController displayController, Optional<OneHandedController> optional, DragAndDropController dragAndDropController, @ShellMainThread final ShellExecutor shellExecutor, @ShellMainThread final Handler handler, @ShellBackgroundThread ShellExecutor shellExecutor2, @NonNull TaskViewTransitions taskViewTransitions, Transitions transitions, final SyncTransactionQueue syncTransactionQueue, IWindowManager iWindowManager, ResizabilityChecker resizabilityChecker, HomeIntentProvider homeIntentProvider, Lazy lazy, Optional<ShellUnfoldProgressProvider> optional2, BubblesFoldLockSettingsObserver bubblesFoldLockSettingsObserver, BubbleSessionTracker bubbleSessionTracker, BubbleViewInfoTask.Factory factory, BubbleHelper bubbleHelper, BubbleFeatureConfig bubbleFeatureConfig) {
        int i = 0;
        this.mImpl = new BubblesImpl(i, this);
        BubbleLog.addLogger(new BubbleProtoLog());
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mLauncherApps = launcherApps;
        this.mBarService = iStatusBarService == null ? IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR)) : iStatusBarService;
        this.mWindowManager = windowManager;
        this.mDisplayInsetsController = displayInsetsController;
        this.mDisplayImeController = displayImeController;
        this.mUserManager = userManager;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        this.mDataRepository = bubbleDataRepository;
        this.mLogger = bubbleLogger;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mBackgroundExecutor = shellExecutor2;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mSurfaceSynchronizer = surfaceSynchronizer;
        this.mCurrentUserId = ActivityManager.getCurrentUser();
        this.mBubblePositioner = bubblePositioner;
        this.mBubbleData = bubbleData;
        this.mSavedUserBubbleData = new SparseArray<>();
        this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), context.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), context.getResources().getColor(com.android.systemui.R.color.important_conversation), context.getResources().getDimensionPixelSize(android.R.dimen.item_touch_helper_swipe_escape_max_velocity));
        this.mDisplayController = displayController;
        this.mTaskViewController = new BubbleTaskViewController(taskViewTransitions);
        this.mTransitions = transitions;
        this.mOneHandedOptional = optional;
        this.mDragAndDropController = dragAndDropController;
        this.mWmService = iWindowManager;
        this.mBubbleTransitions = bubbleTransitions;
        bubbleTransitions.setBubbleController(this);
        this.mBubbleTaskViewFactory = new BubbleTaskViewFactory() { // from class: com.android.wm.shell.bubbles.BubbleController.1
            @Override // com.android.wm.shell.bubbles.BubbleTaskViewFactory
            public BubbleTaskView create() {
                return new BubbleTaskView(new TaskView(context, BubbleController.this.mTaskViewController, new TaskViewTaskController(context, shellTaskOrganizer, BubbleController.this.mTaskViewController, syncTransactionQueue), handler, true), shellExecutor, BubbleController.this);
            }
        };
        this.mExpandedViewManager = BubbleExpandedViewManager.fromBubbleController(this);
        this.mResizabilityChecker = resizabilityChecker;
        this.mHomeIntentProvider = homeIntentProvider;
        this.mSplitScreenController = lazy;
        this.mFoldLockSettingsObserver = bubblesFoldLockSettingsObserver;
        this.mSessionTracker = bubbleSessionTracker;
        this.mBubbleViewInfoTaskFactory = factory;
        this.mBubbleShellCommandHandler = new BubbleShellCommandHandler(this);
        this.mBubbleHelper = bubbleHelper;
        this.mFeatureConfig = bubbleFeatureConfig;
        BubbleController$$ExternalSyntheticLambda0 bubbleController$$ExternalSyntheticLambda0 = new BubbleController$$ExternalSyntheticLambda0(i);
        bubbleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(bubbleController$$ExternalSyntheticLambda0, this);
        if (optional2.isPresent()) {
            addUnfoldProgressProviderListener(optional2.get());
        }
    }

    private void addToWindowManagerMaybe() {
        if (this.mAddedToWindowManager) {
            return;
        }
        if (isShowingAsBubbleBar() && this.mLayerView == null) {
            return;
        }
        if (isShowingAsBubbleBar() || this.mStackView != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777256, -3);
            this.mWmLayoutParams = layoutParams;
            layoutParams.setTrustedOverlay();
            int i = 0;
            this.mWmLayoutParams.setFitInsetsTypes(0);
            WindowManager.LayoutParams layoutParams2 = this.mWmLayoutParams;
            layoutParams2.softInputMode = 16;
            layoutParams2.token = new Binder();
            this.mWmLayoutParams.setTitle("Bubbles!");
            this.mWmLayoutParams.packageName = this.mContext.getPackageName();
            WindowManager.LayoutParams layoutParams3 = this.mWmLayoutParams;
            layoutParams3.layoutInDisplayCutoutMode = 3;
            layoutParams3.privateFlags = 16 | layoutParams3.privateFlags;
            int i2 = 1;
            try {
                this.mAddedToWindowManager = true;
                registerBroadcastReceiver();
                boolean zIsShowingAsBubbleBar = isShowingAsBubbleBar();
                BubbleData bubbleData = this.mBubbleData;
                if (zIsShowingAsBubbleBar) {
                    bubbleData.getOverflow().initializeForBubbleBar(this.mExpandedViewManager, this.mBubblePositioner);
                } else {
                    bubbleData.getOverflow().initialize(this.mExpandedViewManager, this.mStackView, this.mBubblePositioner);
                }
                if (isShowingAsBubbleBar()) {
                    this.mWindowManager.addView(this.mLayerView, this.mWmLayoutParams);
                    BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
                    BubbleController$$ExternalSyntheticLambda20 bubbleController$$ExternalSyntheticLambda20 = new BubbleController$$ExternalSyntheticLambda20(i);
                    bubbleController$$ExternalSyntheticLambda20.f$0 = this;
                    VarHandle.storeStoreFence();
                    bubbleBarLayerView.setOnApplyWindowInsetsListener(bubbleController$$ExternalSyntheticLambda20);
                    return;
                }
                if (this.mStackView.isExpanded()) {
                    BubbleLog.w("BubbleController.addToWindowManagerMaybe() - BubbleStackView is already expanded!");
                    this.mStackView.overrideCollapsed();
                }
                this.mWindowManager.addView(this.mStackView, this.mWmLayoutParams);
                BubbleStackView bubbleStackView = this.mStackView;
                BubbleController$$ExternalSyntheticLambda20 bubbleController$$ExternalSyntheticLambda202 = new BubbleController$$ExternalSyntheticLambda20(i2);
                bubbleController$$ExternalSyntheticLambda202.f$0 = this;
                VarHandle.storeStoreFence();
                bubbleStackView.setOnApplyWindowInsetsListener(bubbleController$$ExternalSyntheticLambda202);
            } catch (IllegalStateException e) {
                e.printStackTrace();
            }
        }
    }

    private void addUnfoldProgressProviderListener(ShellUnfoldProgressProvider shellUnfoldProgressProvider) {
        BubbleData bubbleData = this.mBubbleData;
        BubblesFoldLockSettingsObserver bubblesFoldLockSettingsObserver = this.mFoldLockSettingsObserver;
        BubbleController$$ExternalSyntheticLambda29 bubbleController$$ExternalSyntheticLambda29 = new BubbleController$$ExternalSyntheticLambda29(1);
        bubbleController$$ExternalSyntheticLambda29.f$0 = this;
        VarHandle.storeStoreFence();
        shellUnfoldProgressProvider.addListener(this.mMainExecutor, new BubblesUnfoldListener(bubbleData, bubblesFoldLockSettingsObserver, bubbleController$$ExternalSyntheticLambda29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collapseExpandedViewForBubbleBar() {
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView == null || !bubbleBarLayerView.isExpanded()) {
            return;
        }
        if (this.mBubblePositioner.isImeVisible()) {
            hideCurrentInputMethod(null);
        }
        this.mLayerView.collapse();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IBubblesImpl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(PrintWriter printWriter, String str) {
        printWriter.print(str);
        printWriter.println("BubbleController state:");
        printWriter.print(str);
        printWriter.println("  currentUserId= " + this.mCurrentUserId);
        printWriter.print(str);
        printWriter.println("  isStatusBarShade= " + this.mIsStatusBarShade);
        printWriter.print(str);
        printWriter.println("  isShowingAsBubbleBar= " + isShowingAsBubbleBar());
        printWriter.print(str);
        printWriter.println("  launcherHasBubbleBar= " + this.mLauncherHasBubbleBar);
        printWriter.print(str);
        StringBuilder sb = new StringBuilder("  bubbleStateListenerSet= ");
        sb.append(this.mBubbleStateListener != null);
        printWriter.println(sb.toString());
        printWriter.print(str);
        StringBuilder sb2 = new StringBuilder("  stackViewSet= ");
        sb2.append(this.mStackView != null);
        printWriter.println(sb2.toString());
        printWriter.print(str);
        StringBuilder sb3 = new StringBuilder("  layerViewSet= ");
        sb3.append(this.mLayerView != null);
        printWriter.println(sb3.toString());
        printWriter.print(str);
        printWriter.println("  mOnImeHidden= " + this.mOnImeHidden);
        boolean zIsScrimEnabled = this.mFeatureConfig.isScrimEnabled(this.mContext.getDisplayId());
        printWriter.print(str);
        printWriter.println("  isScrimEnabled= " + zIsScrimEnabled);
        printWriter.print(str);
        printWriter.println("  areAppBubblesSupported= " + this.mFeatureConfig.areAppBubblesSupported());
        printWriter.println();
        this.mBubbleData.dump(printWriter);
        printWriter.println();
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.dump(printWriter);
        }
        printWriter.println();
        this.mImpl.mCachedState.dump(printWriter);
        printWriter.println();
        this.mBubbleTransitions.mTaskViewTransitions.dump(printWriter);
        this.mBubblePositioner.dump(printWriter);
        BubbleLog.dump(printWriter, str);
        printWriter.println();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureBubbleViewsAndWindowCreated() {
        this.mBubblePositioner.setShowingInBubbleBar(isShowingAsBubbleBar());
        int i = 0;
        if (isShowingAsBubbleBar()) {
            if (this.mLayerView == null) {
                BubbleBarLayerView bubbleBarLayerView = new BubbleBarLayerView(this.mContext, this, this.mBubbleData, this.mFeatureConfig, this.mLogger, this.mMainExecutor);
                this.mLayerView = bubbleBarLayerView;
                Bubbles.SysuiProxy sysuiProxy = this.mSysuiProxy;
                Objects.requireNonNull(sysuiProxy);
                BubbleController$$ExternalSyntheticLambda12 bubbleController$$ExternalSyntheticLambda12 = new BubbleController$$ExternalSyntheticLambda12(i);
                bubbleController$$ExternalSyntheticLambda12.f$0 = sysuiProxy;
                VarHandle.storeStoreFence();
                bubbleBarLayerView.setUnBubbleConversationCallback(bubbleController$$ExternalSyntheticLambda12);
            }
        } else if (this.mStackView == null) {
            BubbleStackView bubbleStackView = new BubbleStackView(this.mContext, BubbleStackViewManager.fromBubbleController(this), this.mBubblePositioner, this.mBubbleData, this.mSurfaceSynchronizer, this.mFloatingContentCoordinator, this, this.mMainExecutor, this.mSessionTracker);
            this.mStackView = bubbleStackView;
            bubbleStackView.onOrientationChanged();
            Bubbles.BubbleExpandListener bubbleExpandListener = this.mExpandListener;
            if (bubbleExpandListener != null) {
                this.mStackView.setExpandListener(bubbleExpandListener);
            }
            BubbleStackView bubbleStackView2 = this.mStackView;
            Bubbles.SysuiProxy sysuiProxy2 = this.mSysuiProxy;
            Objects.requireNonNull(sysuiProxy2);
            BubbleController$$ExternalSyntheticLambda12 bubbleController$$ExternalSyntheticLambda122 = new BubbleController$$ExternalSyntheticLambda12(i);
            bubbleController$$ExternalSyntheticLambda122.f$0 = sysuiProxy2;
            VarHandle.storeStoreFence();
            bubbleStackView2.setUnbubbleConversationCallback(bubbleController$$ExternalSyntheticLambda122);
        }
        addToWindowManagerMaybe();
    }

    private void expandStackAndSelectAppBubble(Bubble bubble, EntryPoint entryPoint, BubbleBarLocation.UpdateLocationRequest updateLocationRequest) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            if (entryPoint != null) {
                this.mLogger.logEntryPoint(isShowingAsBubbleBar(), entryPoint, bubble.getPackageName());
            }
            BubbleBarLocation location = (!isShowingAsBubbleBar() || updateLocationRequest == null) ? null : updateLocationRequest.getLocation();
            if (location != null) {
                updateExpandedViewForBubbleBarLocation(location, updateLocationRequest.getSource());
            }
            boolean zIsInflated = bubble.isInflated();
            BubbleData bubbleData = this.mBubbleData;
            if (zIsInflated) {
                bubbleData.setSelectedBubbleAndExpandStack(bubble, location);
                return;
            }
            if (bubbleData.hasOverflowBubbleWithKey(bubble.getKey())) {
                bubble = this.mBubbleData.getOrCreateBubble((BubbleEntry) null, bubble);
            }
            Bubble bubble2 = bubble;
            bubble2.enable(1);
            ensureBubbleViewsAndWindowCreated();
            this.mBubbleTransitions.startLaunchIntoOrConvertToBubble(bubble2, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mLayerView, this.mBubbleIconFactory, this.mInflateSynchronously, location);
        }
    }

    private ArrayList<Bubble> getBubblesInGroup(String str) {
        ArrayList<Bubble> arrayList = new ArrayList<>();
        if (str != null) {
            for (Bubble bubble : this.mBubbleData.getBubbles()) {
                if (bubble.getGroupKey() != null && str.equals(bubble.getGroupKey())) {
                    arrayList.add(bubble);
                }
            }
        }
        return arrayList;
    }

    public static PackageManager getPackageManagerForUser(Context context, int i) {
        if (i >= 0) {
            try {
                context = context.createPackageContextAsUser(context.getPackageName(), 4, new UserHandle(i));
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return context.getPackageManager();
    }

    @VisibleForTesting
    public static String getRestartedPackageName(Intent intent) {
        if (intent == null || !"android.intent.action.PACKAGE_RESTARTED".equals(intent.getAction()) || intent.getData() == null) {
            return null;
        }
        return intent.getData().getSchemeSpecificPart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleDismissalInterception(BubbleEntry bubbleEntry, List<BubbleEntry> list, IntConsumer intConsumer) {
        String groupKey = bubbleEntry.getStatusBarNotification().getGroupKey();
        if (this.mBubbleData.isSummarySuppressed(groupKey) && bubbleEntry.getKey().equals(this.mBubbleData.getSummaryKey(groupKey))) {
            return true;
        }
        if (isSummaryOfBubbles(bubbleEntry)) {
            handleSummaryDismissalInterception(bubbleEntry, list, intConsumer);
        } else {
            Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(bubbleEntry.getKey());
            if (bubbleInStackWithKey == null || !bubbleEntry.isBubble()) {
                bubbleInStackWithKey = this.mBubbleData.getOverflowBubbleWithKey(bubbleEntry.getKey());
            }
            if (bubbleInStackWithKey == null) {
                return false;
            }
            bubbleInStackWithKey.setSuppressNotification(true);
            bubbleInStackWithKey.setShowDot(false);
        }
        this.mSysuiProxy.notifyInvalidateNotifications("BubbleController.handleDismissalInterception");
        return true;
    }

    private void handleSummaryDismissalInterception(BubbleEntry bubbleEntry, List<BubbleEntry> list, IntConsumer intConsumer) {
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                BubbleEntry bubbleEntry2 = list.get(i);
                if (this.mBubbleData.hasAnyBubbleWithKey(bubbleEntry2.getKey())) {
                    Bubble anyBubbleWithKey = this.mBubbleData.getAnyBubbleWithKey(bubbleEntry2.getKey());
                    if (anyBubbleWithKey != null) {
                        anyBubbleWithKey.setSuppressNotification(true);
                        anyBubbleWithKey.setShowDot(false);
                    }
                } else {
                    intConsumer.accept(i);
                }
            }
        }
        intConsumer.accept(-1);
        this.mBubbleData.addSummaryToSuppress(bubbleEntry.getStatusBarNotification().getGroupKey(), bubbleEntry.getKey());
    }

    private boolean isCurrentProfile(int i) {
        if (i == -1) {
            return true;
        }
        SparseArray<UserInfo> sparseArray = this.mCurrentProfiles;
        return (sparseArray == null || sparseArray.get(i) == null) ? false : true;
    }

    private boolean isDeviceLocked() {
        return !this.mIsStatusBarShade;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSelectedBubbleConvertingMode() {
        if (this.mBubbleData.getSelectedBubble() instanceof Bubble) {
            return ((Bubble) this.mBubbleData.getSelectedBubble()).isConvertingToBar();
        }
        return false;
    }

    private boolean isSummaryOfBubbles(BubbleEntry bubbleEntry) {
        String groupKey = bubbleEntry.getStatusBarNotification().getGroupKey();
        return ((this.mBubbleData.isSummarySuppressed(groupKey) && this.mBubbleData.getSummaryKey(groupKey).equals(bubbleEntry.getKey())) || bubbleEntry.getStatusBarNotification().getNotification().isGroupSummary()) && !getBubblesInGroup(groupKey).isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets lambda$addToWindowManagerMaybe$5(View view, WindowInsets windowInsets) {
        onBubbleWindowInsetsChanged(windowInsets);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ WindowInsets lambda$addToWindowManagerMaybe$6(View view, WindowInsets windowInsets) {
        onBubbleWindowInsetsChanged(windowInsets);
        return windowInsets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$addUnfoldProgressProviderListener$0(Bubble bubble) {
        this.mBubbleTransitions.startBarToFloatingConversion(bubble, this.mBubblePositioner);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflateAndAdd$19(boolean z, boolean z2, BubbleBarLocation bubbleBarLocation, Bubble bubble) {
        this.mBubbleData.notificationEntryUpdated(bubble, z, z2, bubbleBarLocation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$isNotificationPanelExpanded$23(Consumer consumer, Boolean bool) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(9);
        bubbleController$$ExternalSyntheticLambda8.f$0 = consumer;
        bubbleController$$ExternalSyntheticLambda8.f$1 = bool;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$loadOverflowBubblesFromDisk$11(UserInfo userInfo) {
        return !userInfo.isQuietModeEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$loadOverflowBubblesFromDisk$12(UserInfo userInfo) {
        return Integer.valueOf(userInfo.id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadOverflowBubblesFromDisk$13(Bubble bubble, Bubble bubble2) {
        this.mBubbleData.doOverflow(15, bubble);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadOverflowBubblesFromDisk$14(Bubble bubble) {
        if (this.mBubbleData.hasAnyBubbleWithKey(bubble.getKey())) {
            return;
        }
        BubbleController$$ExternalSyntheticLambda25 bubbleController$$ExternalSyntheticLambda25 = new BubbleController$$ExternalSyntheticLambda25();
        bubbleController$$ExternalSyntheticLambda25.f$0 = this;
        bubbleController$$ExternalSyntheticLambda25.f$1 = bubble;
        VarHandle.storeStoreFence();
        bubble.inflate(bubbleController$$ExternalSyntheticLambda25, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, true, this.mBubbleViewInfoTaskFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$loadOverflowBubblesFromDisk$15(List list) {
        BubbleController$$ExternalSyntheticLambda5 bubbleController$$ExternalSyntheticLambda5 = new BubbleController$$ExternalSyntheticLambda5(1);
        bubbleController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        list.forEach(bubbleController$$ExternalSyntheticLambda5);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$1(String str) {
        removeBubble(str, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$2(Bubble bubble) {
        if (bubble.getPendingIntent() == null) {
            return;
        }
        String key = bubble.getKey();
        if (bubble.isPendingIntentActive() || this.mBubbleData.hasBubbleInStackWithKey(key)) {
            bubble.setPendingIntentCanceled();
            return;
        }
        BubbleLog.d("BubbleController.onInit() Removing bubble (%s) due to pending intent cancellation", key);
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(0);
        bubbleController$$ExternalSyntheticLambda8.f$0 = this;
        bubbleController$$ExternalSyntheticLambda8.f$1 = key;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$3(int i, LocusId locusId, boolean z) {
        this.mBubbleData.onLocusVisibilityChanged(i, locusId, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$4(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        BubbleStackView bubbleStackView;
        Rect rect = new Rect();
        if (displayAreaInfo != null) {
            rect = displayAreaInfo.configuration.windowConfiguration.getBounds();
        }
        boolean z = i2 != i3;
        if ((z || !rect.equals(this.mScreenBounds)) && (bubbleStackView = this.mStackView) != null) {
            if (z) {
                bubbleStackView.setRotationInProgress(true);
            }
            this.mStackView.onOrientationChanged();
            if (z) {
                updateExpandedBubbleBoundsForRotation(i, windowContainerTransaction);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeFromWindowManagerMaybe$7() {
        try {
            this.mContext.unregisterReceiver(this.mBroadcastReceiver);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreBubbles$8(List list, UserBubbleData userBubbleData) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BubbleEntry bubbleEntry = (BubbleEntry) it.next();
            if (canLaunchInTaskView(this.mContext, bubbleEntry)) {
                updateBubble(bubbleEntry, true, userBubbleData.isShownInShade(bubbleEntry.getKey()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$restoreBubbles$9(UserBubbleData userBubbleData, List list) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda23 bubbleController$$ExternalSyntheticLambda23 = new BubbleController$$ExternalSyntheticLambda23(0);
        bubbleController$$ExternalSyntheticLambda23.f$0 = this;
        bubbleController$$ExternalSyntheticLambda23.f$1 = list;
        bubbleController$$ExternalSyntheticLambda23.f$2 = userBubbleData;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleController$$ExternalSyntheticLambda23);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setExpandListener$10(Bubbles.BubbleExpandListener bubbleExpandListener, boolean z, String str) {
        if (bubbleExpandListener != null) {
            bubbleExpandListener.onBubbleExpandChanged(z, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIsBubble$20(BubbleEntry bubbleEntry, boolean z, Bubble bubble) {
        if (bubbleEntry != null) {
            setIsBubble(bubbleEntry, z, bubble.shouldAutoExpand());
        } else if (z) {
            Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble((BubbleEntry) null, bubble);
            inflateAndAdd(orCreateBubble, orCreateBubble.shouldAutoExpand(), !orCreateBubble.shouldAutoExpand());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIsBubble$21(boolean z, Bubble bubble, BubbleEntry bubbleEntry) {
        ShellExecutor shellExecutor = this.mMainExecutor;
        BubbleController$$ExternalSyntheticLambda24 bubbleController$$ExternalSyntheticLambda24 = new BubbleController$$ExternalSyntheticLambda24();
        bubbleController$$ExternalSyntheticLambda24.f$0 = this;
        bubbleController$$ExternalSyntheticLambda24.f$1 = bubbleEntry;
        bubbleController$$ExternalSyntheticLambda24.f$2 = z;
        bubbleController$$ExternalSyntheticLambda24.f$3 = bubble;
        VarHandle.storeStoreFence();
        shellExecutor.execute(bubbleController$$ExternalSyntheticLambda24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpBubbleViewsForMode$17(Bubble bubble) {
        if (this.mStackView == null) {
            Log.w("Bubbles", "Tried to add a bubble to the stack but the stack is null");
            return;
        }
        bubble.setSuppressFlyout(true);
        this.mStackView.addBubble(bubble);
        if (bubble.getKey().equals(this.mBubbleData.getSelectedBubbleKey())) {
            this.mStackView.setSelectedBubble(bubble);
            if (this.mBubbleData.isExpanded()) {
                this.mStackView.snapToExpanded();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpBubbleViewsForMode$18(Bubble bubble) {
        if (bubble.getKey().equals(this.mBubbleData.getSelectedBubbleKey())) {
            this.mLayerView.showExpandedView(bubble);
        }
    }

    private void logBubbleBarLocationIfChanged(BubbleBarLocation bubbleBarLocation, BubbleBarLocation bubbleBarLocation2, int i) {
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView == null) {
            return;
        }
        boolean zIsLayoutRtl = bubbleBarLayerView.isLayoutRtl();
        boolean zIsOnLeft = bubbleBarLocation2.isOnLeft(zIsLayoutRtl);
        boolean zIsOnLeft2 = bubbleBarLocation.isOnLeft(zIsLayoutRtl);
        if (zIsOnLeft == zIsOnLeft2) {
            return;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 7) {
                            this.mLogger.log(zIsOnLeft2 ? BubbleLogger.Event.BUBBLE_BAR_MOVED_LEFT_APP_ICON_DROP : BubbleLogger.Event.BUBBLE_BAR_MOVED_RIGHT_APP_ICON_DROP);
                            return;
                        } else {
                            if (i != 8) {
                                return;
                            }
                            this.mLogger.log(zIsOnLeft2 ? BubbleLogger.Event.BUBBLE_BAR_MOVED_LEFT_DRAG_TASK : BubbleLogger.Event.BUBBLE_BAR_MOVED_RIGHT_DRAG_TASK);
                            return;
                        }
                    }
                }
            }
            this.mLogger.log(zIsOnLeft2 ? BubbleLogger.Event.BUBBLE_BAR_MOVED_LEFT_DRAG_BUBBLE : BubbleLogger.Event.BUBBLE_BAR_MOVED_RIGHT_DRAG_BUBBLE);
            return;
        }
        this.mLogger.log(zIsOnLeft2 ? BubbleLogger.Event.BUBBLE_BAR_MOVED_LEFT_DRAG_BAR : BubbleLogger.Event.BUBBLE_BAR_MOVED_RIGHT_DRAG_BAR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveDraggedBubbleToFullscreen(String str, Point point) {
        this.mBubbleTransitions.startDraggedBubbleIconToFullscreen(this.mBubbleData.getBubbleInStackWithKey(str), point);
    }

    private void onBubbleWindowInsetsChanged(WindowInsets windowInsets) {
        if (windowInsets.equals(this.mWindowInsets)) {
            return;
        }
        this.mWindowInsets = windowInsets;
        DeviceConfig deviceConfigCreate = DeviceConfig.create(this.mContext, this.mWindowManager);
        if (deviceConfigCreate.equals(this.mBubblePositioner.getCurrentConfig())) {
            return;
        }
        this.mBubblePositioner.update(deviceConfigCreate);
        if (isShowingAsBubbleBar()) {
            BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
            if (bubbleBarLayerView != null) {
                bubbleBarLayerView.onDisplaySizeChanged();
                return;
            }
            return;
        }
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.onDisplaySizeChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEntryAdded(BubbleEntry bubbleEntry) {
        if (canLaunchInTaskView(this.mContext, bubbleEntry)) {
            this.mLogger.logEntryPoint(isShowingAsBubbleBar(), EntryPoint.NOTIFICATION, bubbleEntry.getStatusBarNotification().getPackageName());
            updateBubble(bubbleEntry);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEntryRemoved(BubbleEntry bubbleEntry) {
        if (!isSummaryOfBubbles(bubbleEntry)) {
            removeBubble(bubbleEntry.getKey(), 5);
            return;
        }
        String groupKey = bubbleEntry.getStatusBarNotification().getGroupKey();
        this.mBubbleData.removeSuppressedSummary(groupKey);
        ArrayList<Bubble> bubblesInGroup = getBubblesInGroup(groupKey);
        for (int i = 0; i < bubblesInGroup.size(); i++) {
            removeBubble(bubblesInGroup.get(i).getKey(), 9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNotificationPanelExpandedChanged(boolean z) {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null && bubbleStackView.isExpanded()) {
            BubbleLog.d("BubbleController.onNotificationPanelExpandedChanged() expanded=%b", Boolean.valueOf(z));
            BubbleStackView bubbleStackView2 = this.mStackView;
            if (z) {
                bubbleStackView2.stopMonitoringSwipeUpGesture();
            } else {
                bubbleStackView2.startMonitoringSwipeUpGesture();
            }
        }
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView == null || !bubbleBarLayerView.isExpanded()) {
            return;
        }
        BubbleLog.d("BubbleController.onNotificationPanelExpandedChanged() expanded=%b", Boolean.valueOf(z));
        BubbleBarLayerView bubbleBarLayerView2 = this.mLayerView;
        if (z) {
            bubbleBarLayerView2.stopMonitoringSwipeUpGesture();
        } else {
            bubbleBarLayerView2.startMonitoringSwipeUpGesture();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStatusBarVisibilityChanged(boolean z) {
        if (this.mStackView != null) {
            boolean z2 = false;
            z2 = false;
            z2 = false;
            Boolean bool = (Boolean) ((Optional) this.mSplitScreenController.get()).map(new BubbleController$$ExternalSyntheticLambda15(z2 ? 1 : 0)).orElse(Boolean.FALSE);
            boolean zBooleanValue = bool.booleanValue();
            BubbleStackView bubbleStackView = this.mStackView;
            if (!z && !isStackExpanded() && !zBooleanValue) {
                z2 = true;
            }
            bubbleStackView.setTemporarilyInvisible(z2);
            BubbleLog.d("BubbleController.onStatusBarVisibilityChanged() visible=%b stackExpanded=%b isSplitStatusBarImmersive=%b", Boolean.valueOf(z), Boolean.valueOf(isStackExpanded()), bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onZenStateChanged() {
        if (hasBubbles()) {
            BubbleLog.d("BubbleController.onZenStateChanged()");
        }
        for (Bubble bubble : this.mBubbleData.getBubbles()) {
            bubble.setShowDot(bubble.showInShade());
        }
    }

    private void registerBroadcastReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        this.mContext.registerReceiver(this.mBroadcastReceiver, intentFilter, 2);
        IntentFilter intentFilter2 = new IntentFilter("android.intent.action.PACKAGE_RESTARTED");
        intentFilter2.addDataScheme("package");
        this.mContext.registerReceiver(this.mBroadcastReceiver, intentFilter2, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerOneHandedState(OneHandedController oneHandedController) {
        oneHandedController.registerTransitionCallback(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFromWindowManagerMaybe() {
        if (this.mAddedToWindowManager) {
            this.mAddedToWindowManager = false;
            ShellExecutor shellExecutor = this.mBackgroundExecutor;
            BubbleController$$ExternalSyntheticLambda0 bubbleController$$ExternalSyntheticLambda0 = new BubbleController$$ExternalSyntheticLambda0(1);
            bubbleController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda0);
            try {
                if (this.mOnImeHidden != null) {
                    Log.w("Bubbles", "removing bubbles from window manager with non-null onImeHidden");
                }
                this.mOnImeHidden = null;
                BubbleStackView bubbleStackView = this.mStackView;
                if (bubbleStackView != null) {
                    if (bubbleStackView.isExpanded()) {
                        BubbleLog.w("BubbleController.removeFromWindowManagerMaybe() - BubbleStackView is expanded while being removed!");
                    }
                    this.mWindowManager.removeView(this.mStackView);
                    this.mBubbleData.getOverflow().cleanUpExpandedState();
                }
                BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
                if (bubbleBarLayerView != null) {
                    this.mWindowManager.removeView(bubbleBarLayerView);
                    this.mBubbleData.getOverflow().cleanUpExpandedState();
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    private void restoreBubbles(int i) {
        UserBubbleData userBubbleData = this.mSavedUserBubbleData.get(i);
        if (userBubbleData == null) {
            return;
        }
        Bubbles.SysuiProxy sysuiProxy = this.mSysuiProxy;
        Set<String> keys = userBubbleData.getKeys();
        BubbleController$$ExternalSyntheticLambda26 bubbleController$$ExternalSyntheticLambda26 = new BubbleController$$ExternalSyntheticLambda26(0);
        bubbleController$$ExternalSyntheticLambda26.f$0 = this;
        bubbleController$$ExternalSyntheticLambda26.f$1 = userBubbleData;
        VarHandle.storeStoreFence();
        sysuiProxy.getShouldRestoredEntries(keys, bubbleController$$ExternalSyntheticLambda26);
        this.mSavedUserBubbleData.remove(i);
    }

    private void saveBubbles(int i) {
        this.mSavedUserBubbleData.remove(i);
        UserBubbleData userBubbleData = new UserBubbleData(0);
        for (Bubble bubble : this.mBubbleData.getBubbles()) {
            userBubbleData.add(bubble.getKey(), bubble.showInShade());
        }
        this.mSavedUserBubbleData.put(i, userBubbleData);
    }

    private void sendInitialListenerUpdate() {
        if (this.mBubbleStateListener != null) {
            boolean zIsGestureNavigationMode = isGestureNavigationMode();
            if (this.mIsPrevNavModeGestures && !isGestureNavigationMode()) {
                this.mBubblePositioner.setBubbleBarLocation(ContextUtils.isRtl(this.mContext) ? BubbleBarLocation.RIGHT : BubbleBarLocation.LEFT);
            }
            this.mIsPrevNavModeGestures = zIsGestureNavigationMode;
            BubbleBarUpdate initialStateForBubbleBar = this.mBubbleData.getInitialStateForBubbleBar();
            initialStateForBubbleBar.bubbleRootTaskId = this.mBubbleHelper.getAppBubbleRootTaskId();
            this.mBubbleStateListener.onBubbleStateChange(initialStateForBubbleBar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsBubble(@NonNull Bubble bubble, boolean z) {
        Objects.requireNonNull(bubble);
        bubble.setIsBubble(z);
        boolean zHasOverflowBubbleWithKey = this.mBubbleData.hasOverflowBubbleWithKey(bubble.getKey());
        if (bubble.isApp() && z && zHasOverflowBubbleWithKey) {
            expandStackAndSelectAppBubble(bubble);
            return;
        }
        Bubbles.SysuiProxy sysuiProxy = this.mSysuiProxy;
        String key = bubble.getKey();
        BubbleController$$ExternalSyntheticLambda9 bubbleController$$ExternalSyntheticLambda9 = new BubbleController$$ExternalSyntheticLambda9();
        bubbleController$$ExternalSyntheticLambda9.f$0 = this;
        bubbleController$$ExternalSyntheticLambda9.f$1 = z;
        bubbleController$$ExternalSyntheticLambda9.f$2 = bubble;
        VarHandle.storeStoreFence();
        sysuiProxy.getPendingOrActiveEntry(key, bubbleController$$ExternalSyntheticLambda9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSysuiProxy(Bubbles.SysuiProxy sysuiProxy) {
        this.mSysuiProxy = sysuiProxy;
        sysuiProxy.onStackExpandChanged(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExpandedViewForBubbleBar() {
        BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -319737272930978406L, 0L, String.valueOf(selectedBubble));
        }
        if (selectedBubble == null) {
            return;
        }
        if (selectedBubble instanceof Bubble) {
            Bubble bubble = (Bubble) selectedBubble;
            if (bubble.getCurrentTransition() != null) {
                bubble.getCurrentTransition().continueExpand();
                return;
            }
        }
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView == null) {
            return;
        }
        bubbleBarLayerView.showExpandedView(selectedBubble);
    }

    private void updateExpandedBubbleBoundsForRotation(int i, WindowContainerTransaction windowContainerTransaction) {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView == null || !bubbleStackView.isExpanded()) {
            return;
        }
        BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
        WindowContainerToken taskTokenForBoundsUpdate = selectedBubble instanceof Bubble ? BubbleUtils.getTaskTokenForBoundsUpdate((Bubble) selectedBubble, this.mBubbleHelper) : null;
        if (taskTokenForBoundsUpdate == null) {
            return;
        }
        Context displayContext = this.mDisplayController.getDisplayContext(i);
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayContext == null || displayLayout == null) {
            return;
        }
        this.mBubblePositioner.update(DeviceConfig.create(displayContext, new Rect(0, 0, displayLayout.width(), displayLayout.height()), Insets.of(displayLayout.stableInsets())));
        Rect rect = new Rect();
        this.mBubblePositioner.getTaskViewRestBounds(rect);
        windowContainerTransaction.setBounds(taskTokenForBoundsUpdate, rect);
        this.mStackView.updateExpandedView(true);
    }

    private void updateExpandedViewForBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
        if (isShowingAsBubbleBar()) {
            BubbleBarLocation bubbleBarLocation2 = this.mBubblePositioner.getBubbleBarLocation();
            this.mBubblePositioner.setBubbleBarLocation(bubbleBarLocation);
            BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
            if (bubbleBarLayerView != null && !bubbleBarLayerView.isExpandedViewDragged()) {
                this.mLayerView.updateExpandedView();
            }
            logBubbleBarLocationIfChanged(bubbleBarLocation, bubbleBarLocation2, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOverflowButtonDot() {
        BubbleOverflow overflow = this.mBubbleData.getOverflow();
        if (overflow == null) {
            return;
        }
        Iterator<Bubble> it = this.mBubbleData.getOverflowBubbles().iterator();
        while (it.hasNext()) {
            if (it.next().showDot()) {
                overflow.setShowDot(true);
                return;
            }
        }
        overflow.setShowDot(false);
    }

    public void animateBubbleBarLocation(BubbleBarLocation bubbleBarLocation) {
        Bubbles.BubbleStateListener bubbleStateListener;
        if (!isShowingAsBubbleBar() || (bubbleStateListener = this.mBubbleStateListener) == null) {
            return;
        }
        bubbleStateListener.animateBubbleBarLocation(bubbleBarLocation);
    }

    @VisibleForTesting
    public Bubbles asBubbles() {
        return this.mImpl;
    }

    public boolean canLaunchInTaskView(Context context, BubbleEntry bubbleEntry) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            return true;
        }
        PendingIntent intent = bubbleEntry.getBubbleMetadata() != null ? bubbleEntry.getBubbleMetadata().getIntent() : null;
        if (bubbleEntry.getBubbleMetadata() != null && bubbleEntry.getBubbleMetadata().getShortcutId() != null) {
            return true;
        }
        if (intent != null) {
            return this.mResizabilityChecker.isResizableActivity(intent.getIntent(), getPackageManagerForUser(context, bubbleEntry.getStatusBarNotification().getUser().getIdentifier()), bubbleEntry.getKey());
        }
        Log.w("Bubbles", "Unable to create bubble -- no intent: " + bubbleEntry.getKey());
        return false;
    }

    public void clearImeHiddenRunnable() {
        BubbleLog.d("BubbleController.clearImeHiddenRunnable() runnable=%s", this.mOnImeHidden);
        this.mOnImeHidden = null;
    }

    public void collapseStack() {
        this.mBubbleData.setExpanded(false);
    }

    public void dismissBubble(Bubble bubble, int i) {
        dismissBubble(bubble.getKey(), i);
    }

    public void dragBubbleToDismiss(String str, long j) {
        String selectedBubbleKey = this.mBubbleData.getSelectedBubbleKey();
        Bubble anyBubbleWithKey = this.mBubbleData.getAnyBubbleWithKey(str);
        if (anyBubbleWithKey != null) {
            anyBubbleWithKey.setTaskShouldBeRemoved(true);
            this.mBubbleData.dismissBubbleWithKey(str, 18, j);
            this.mLogger.log(anyBubbleWithKey, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_DISMISSED_DRAG_BUBBLE);
        }
        if (this.mBubbleData.hasBubbles()) {
            showExpandedViewForBubbleBar();
            if (str.equals(selectedBubbleKey)) {
                BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
                if (selectedBubble instanceof Bubble) {
                    this.mLogger.log((Bubble) selectedBubble, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_SWITCHED);
                }
                if (selectedBubble != null) {
                    this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.SwitchedBubble.forBubbleBar(BubbleSessionTracker.getBubblePackageForLogging(selectedBubble)));
                }
            }
        }
    }

    public void expandStackAndSelectBubble(ActivityManager.RunningTaskInfo runningTaskInfo, BubbleTransitions.DragData dragData) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble(runningTaskInfo);
            BubbleLog.v("BubbleController.expandStackAndSelectBubble() taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
            BubbleBarLocation bubbleBarLocation = dragData != null ? dragData.isReleasedOnLeft() ? BubbleBarLocation.LEFT : BubbleBarLocation.RIGHT : null;
            if (orCreateBubble.isInflated()) {
                this.mBubbleData.setSelectedBubbleAndExpandStack(orCreateBubble, bubbleBarLocation);
                return;
            }
            if (bubbleBarLocation != null) {
                setBubbleBarLocation(bubbleBarLocation, 8);
            }
            orCreateBubble.enable(1);
            ensureBubbleViewsAndWindowCreated();
            this.mBubbleTransitions.startConvertToBubble(orCreateBubble, runningTaskInfo, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mLayerView, this.mBubbleIconFactory, this.mHomeIntentProvider, dragData, this.mInflateSynchronously);
        }
    }

    @NonNull
    public Transitions.TransitionHandler expandStackAndSelectBubbleForExistingTransition(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull IBinder iBinder, Consumer<Transitions.TransitionHandler> consumer) {
        Bubble bubbleInStackWithTaskId = this.mBubbleData.getBubbleInStackWithTaskId(runningTaskInfo.taskId);
        BubbleData bubbleData = this.mBubbleData;
        if (bubbleInStackWithTaskId != null) {
            bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithTaskId, null);
        } else {
            bubbleInStackWithTaskId = bubbleData.getOrCreateBubble(runningTaskInfo);
        }
        Bubble bubble = bubbleInStackWithTaskId;
        BubbleLog.v("BubbleController.expandStackAndSelectBubbleForExistingTransition() taskId=%d", Integer.valueOf(runningTaskInfo.taskId));
        bubble.enable(1);
        ensureBubbleViewsAndWindowCreated();
        return this.mBubbleTransitions.startLaunchNewTaskBubbleForExistingTransition(bubble, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, this.mInflateSynchronously, iBinder, consumer);
    }

    @VisibleForTesting
    public void expandStackAndSelectBubbleFromLauncher(String str, int i) {
        this.mBubblePositioner.updateBubbleBarTopOnScreen(i);
        boolean zEquals = BubbleOverflow.KEY.equals(str);
        BubbleData bubbleData = this.mBubbleData;
        if (zEquals) {
            bubbleData.expandAndSelectBubbleFromLauncher(bubbleData.getOverflow());
            this.mLayerView.showExpandedView(this.mBubbleData.getOverflow());
            this.mLogger.log(BubbleLogger.Event.BUBBLE_BAR_OVERFLOW_SELECTED);
            return;
        }
        Bubble anyBubbleWithKey = bubbleData.getAnyBubbleWithKey(str);
        if (anyBubbleWithKey == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("launcher attempting to expand a non-existent bubble: ", str, "Bubbles");
            return;
        }
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        boolean z = bubbleBarLayerView != null && bubbleBarLayerView.isExpanded();
        boolean zHasBubbleInStackWithKey = this.mBubbleData.hasBubbleInStackWithKey(anyBubbleWithKey.getKey());
        BubbleData bubbleData2 = this.mBubbleData;
        if (!zHasBubbleInStackWithKey) {
            if (bubbleData2.hasOverflowBubbleWithKey(anyBubbleWithKey.getKey())) {
                return;
            }
            MotionLayout$$ExternalSyntheticOutline0.m("didn't add bubble from launcher: ", str, "Bubbles");
            return;
        }
        bubbleData2.expandAndSelectBubbleFromLauncher(anyBubbleWithKey);
        this.mLayerView.showExpandedView(anyBubbleWithKey);
        BubbleLogger bubbleLogger = this.mLogger;
        if (z) {
            bubbleLogger.log(anyBubbleWithKey, BubbleLogger.Event.BUBBLE_BAR_BUBBLE_SWITCHED);
            this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.SwitchedBubble.forBubbleBar(BubbleSessionTracker.getBubblePackageForLogging(anyBubbleWithKey)));
        } else {
            bubbleLogger.log(anyBubbleWithKey, BubbleLogger.Event.BUBBLE_BAR_EXPANDED);
            this.mSessionTracker.log(BubbleSessionTracker.SessionEvent.Started.forBubbleBar(BubbleSessionTracker.getBubblePackageForLogging(anyBubbleWithKey)));
        }
    }

    public void expandStackWithSelectedBubble() {
        if (this.mBubbleData.getSelectedBubble() != null) {
            this.mBubbleData.setExpanded(true);
        }
    }

    public ShellExecutor getBackgroundExecutor() {
        return this.mBackgroundExecutor;
    }

    @VisibleForTesting
    public BroadcastReceiver getBroadcastReceiver() {
        return this.mBroadcastReceiver;
    }

    public Bubble getBubble(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo) {
        return this.mBubbleData.getBubbleInStackWithTaskId(runningTaskInfo.taskId);
    }

    public BubbleBarLocation getBubbleBarLocation() {
        if (isShowingAsBubbleBar()) {
            return this.mBubblePositioner.getBubbleBarLocation();
        }
        return null;
    }

    public float getBubbleCornerRadius(int i) {
        if (this.mBubbleData.getBubbleInStackWithTaskId(i) != null) {
            return this.mBubblePositioner.getCornerRadius();
        }
        return -1.0f;
    }

    public BubbleDropTargetBoundsProvider getBubbleDropTargetBoundsProvider() {
        return this.mBubblePositioner;
    }

    @NonNull
    public BubbleHelper getBubbleHelper() {
        return this.mBubbleHelper;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @VisibleForTesting
    public int getCurrentViewDisplayId() {
        BubbleStackView bubbleStackView;
        BubbleBarLayerView bubbleBarLayerView;
        if (isShowingAsBubbleBar() && (bubbleBarLayerView = this.mLayerView) != null && bubbleBarLayerView.getDisplay() != null) {
            return this.mLayerView.getDisplay().getDisplayId();
        }
        if (isShowingAsBubbleBar() || (bubbleStackView = this.mStackView) == null || bubbleStackView.getDisplay() == null) {
            return -1;
        }
        return this.mStackView.getDisplay().getDisplayId();
    }

    public BubbleIconFactory getIconFactory() {
        return this.mBubbleIconFactory;
    }

    @VisibleForTesting
    public BubblesImpl.CachedState getImplCachedState() {
        return this.mImpl.mCachedState;
    }

    @VisibleForTesting
    public BubbleBarLayerView getLayerView() {
        return this.mLayerView;
    }

    public ShellExecutor getMainExecutor() {
        return this.mMainExecutor;
    }

    public List<Bubble> getOverflowBubbles() {
        return this.mBubbleData.getOverflowBubbles();
    }

    @VisibleForTesting
    public BubblePositioner getPositioner() {
        return this.mBubblePositioner;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public void getScreenshotExcludingBubble(int i, ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListener) {
        ViewRootImpl viewRootImpl;
        SurfaceControl surfaceControl;
        try {
            View view = this.mStackView;
            if (view == null) {
                view = this.mLayerView;
            }
            this.mWmService.captureDisplay(i, (view == null || (viewRootImpl = view.getViewRootImpl()) == null || (surfaceControl = viewRootImpl.getSurfaceControl()) == null) ? null : new ScreenCaptureInternal.CaptureArgs.Builder().setExcludeLayers(new SurfaceControl[]{surfaceControl}).build(), synchronousScreenCaptureListener);
        } catch (RemoteException unused) {
            Log.e("Bubbles", "Failed to capture screenshot");
        }
    }

    @VisibleForTesting
    public BubbleStackView getStackView() {
        return this.mStackView;
    }

    @Override // com.android.wm.shell.bubbles.Bubbles.SysuiProxy.Provider
    public Bubbles.SysuiProxy getSysuiProxy() {
        return this.mSysuiProxy;
    }

    public ShellTaskOrganizer getTaskOrganizer() {
        return this.mTaskOrganizer;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handleBubbleBoundsMergedIntoFold(@android.annotation.NonNull android.os.IBinder r6, @android.annotation.NonNull android.os.IBinder r7) {
        /*
            r5 = this;
            com.android.wm.shell.bubbles.BubbleData r0 = r5.mBubbleData
            boolean r0 = r0.isExpanded()
            if (r0 != 0) goto L9
            goto L68
        L9:
            com.android.wm.shell.transition.Transitions r0 = r5.mTransitions
            com.android.wm.shell.transition.Transitions$ActiveTransition r0 = r0.getActiveTransition(r7)
            if (r0 == 0) goto L68
            android.window.TransitionInfo r1 = r0.mInfo
            if (r1 == 0) goto L68
            android.view.SurfaceControl$Transaction r1 = r0.mStartT
            if (r1 == 0) goto L68
            android.view.SurfaceControl$Transaction r1 = r0.mFinishT
            if (r1 != 0) goto L1e
            goto L68
        L1e:
            com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager r1 = com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager.getInstance()
            android.window.TransitionInfo r2 = r0.mInfo
            boolean r1 = r1.isFoldChangeOpen(r2)
            if (r1 != 0) goto L2b
            goto L68
        L2b:
            com.android.wm.shell.bubbles.BubbleData r1 = r5.mBubbleData
            com.android.wm.shell.bubbles.BubbleViewProvider r1 = r1.getSelectedBubble()
            boolean r2 = r1 instanceof com.android.wm.shell.bubbles.Bubble
            if (r2 == 0) goto L47
            r2 = r1
            com.android.wm.shell.bubbles.Bubble r2 = (com.android.wm.shell.bubbles.Bubble) r2
            com.android.wm.shell.taskview.TaskView r3 = r2.getTaskView()
            if (r3 == 0) goto L47
            com.android.wm.shell.taskview.TaskView r2 = r2.getTaskView()
            com.android.wm.shell.taskview.TaskViewTaskController r2 = r2.getController()
            goto L48
        L47:
            r2 = 0
        L48:
            com.android.wm.shell.bubbles.transitions.BubbleTransitions r3 = r5.mBubbleTransitions
            com.android.wm.shell.taskview.TaskViewTransitions r3 = r3.mTaskViewTransitions
            android.view.SurfaceControl$Transaction r4 = r0.mStartT
            android.view.SurfaceControl$Transaction r0 = r0.mFinishT
            boolean r6 = r3.applyBoundsMergedIntoFold(r6, r4, r0, r2)
            if (r6 != 0) goto L57
            goto L68
        L57:
            r5.mActiveFoldDisplayTransition = r7
            if (r1 == 0) goto L68
            com.android.wm.shell.bubbles.BubbleExpandedView r5 = r1.getExpandedView()
            if (r5 == 0) goto L68
            com.android.wm.shell.bubbles.BubbleExpandedView r5 = r1.getExpandedView()
            r5.onContainerClipUpdate()
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleController.handleBubbleBoundsMergedIntoFold(android.os.IBinder, android.os.IBinder):void");
    }

    public void handleFoldDisplayChangeTransitionFinished(@NonNull IBinder iBinder) {
        if (this.mActiveFoldDisplayTransition != iBinder) {
            return;
        }
        this.mActiveFoldDisplayTransition = null;
        WindowContainerTransaction windowContainerTransactionTakeFoldFinishWct = this.mBubbleTransitions.mTaskViewTransitions.takeFoldFinishWct();
        if (windowContainerTransactionTakeFoldFinishWct != null) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransactionTakeFoldFinishWct);
        }
    }

    public boolean hasBubbles() {
        if (this.mStackView == null && this.mLayerView == null) {
            return false;
        }
        return this.mBubbleData.hasBubbles() || this.mBubbleData.isShowingOverflow();
    }

    public boolean hasStableBubbleForTask(int i) {
        Bubble bubbleInStackWithTaskId = this.mBubbleData.getBubbleInStackWithTaskId(i);
        return bubbleInStackWithTaskId != null && bubbleInStackWithTaskId.getCurrentTransition() == null;
    }

    public void hideBubbleTaskView(Bubble bubble) {
        if (bubble == null || bubble.getTaskView() == null) {
            return;
        }
        TaskViewTaskController controller = bubble.getTaskView().getController();
        if (controller.getTaskInfo() == null) {
            return;
        }
        BubbleLog.d("BubbleController.hideBubbleTaskView() key=%s taskId=%d", bubble.getKey(), Integer.valueOf(controller.getTaskInfo().taskId));
        this.mTaskViewController.setTaskViewVisible(controller, false);
    }

    public void hideCurrentInputMethod(Runnable runnable) {
        boolean zIsDeviceLocked = isDeviceLocked();
        BubbleLog.d("BubbleController.hideCurrentInputMethod() runnable=%s, deviceLocked=%b", runnable, Boolean.valueOf(zIsDeviceLocked));
        this.mOnImeHidden = runnable;
        this.mBubblePositioner.setImeVisible(false, 0);
        int displayId = this.mWindowManager.getDefaultDisplay().getDisplayId();
        if (zIsDeviceLocked) {
            this.mDisplayImeController.hideImeForBubblesWhenLocked(displayId);
            return;
        }
        try {
            this.mBarService.hideCurrentInputMethodForBubbles(displayId);
        } catch (RemoteException e) {
            Log.e("Bubbles", "Failed to hide IME", e);
        }
    }

    @VisibleForTesting
    public void inflateAndAdd(Bubble bubble, boolean z, boolean z2, BubbleBarLocation bubbleBarLocation) {
        ensureBubbleViewsAndWindowCreated();
        bubble.setInflateSynchronously(this.mInflateSynchronously);
        BubbleController$$ExternalSyntheticLambda22 bubbleController$$ExternalSyntheticLambda22 = new BubbleController$$ExternalSyntheticLambda22();
        bubbleController$$ExternalSyntheticLambda22.f$0 = this;
        bubbleController$$ExternalSyntheticLambda22.f$1 = z;
        bubbleController$$ExternalSyntheticLambda22.f$2 = z2;
        bubbleController$$ExternalSyntheticLambda22.f$3 = bubbleBarLocation;
        VarHandle.storeStoreFence();
        bubble.inflate(bubbleController$$ExternalSyntheticLambda22, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, false, this.mBubbleViewInfoTaskFactory);
    }

    @VisibleForTesting
    public boolean isBubbleNotificationSuppressedFromShade(String str, String str2) {
        return (str.equals(this.mBubbleData.getSummaryKey(str2)) && this.mBubbleData.isSummarySuppressed(str2)) || (this.mBubbleData.hasAnyBubbleWithKey(str) && !this.mBubbleData.getAnyBubbleWithKey(str).showInShade());
    }

    public boolean isGestureNavigationMode() {
        SparseArray<UserInfo> sparseArray = this.mCurrentProfiles;
        if (sparseArray == null || !sparseArray.contains(this.mCurrentUserId)) {
            return this.mIsPrevNavModeGestures;
        }
        return ContextUtils.isGestureNavigationMode(this.mContext.createContextAsUser(this.mCurrentProfiles.get(this.mCurrentUserId).getUserHandle(), 4));
    }

    public void isNotificationPanelExpanded(Consumer<Boolean> consumer) {
        Bubbles.SysuiProxy sysuiProxy = this.mSysuiProxy;
        BubbleController$$ExternalSyntheticLambda26 bubbleController$$ExternalSyntheticLambda26 = new BubbleController$$ExternalSyntheticLambda26(2);
        bubbleController$$ExternalSyntheticLambda26.f$0 = this;
        bubbleController$$ExternalSyntheticLambda26.f$1 = consumer;
        VarHandle.storeStoreFence();
        sysuiProxy.isNotificationPanelExpand(bubbleController$$ExternalSyntheticLambda26);
    }

    public boolean isShowingAsBubbleBar() {
        return this.mBubblePositioner.isLargeScreen() && this.mLauncherHasBubbleBar;
    }

    public boolean isStackAnimating() {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            return bubbleStackView.isExpansionAnimating() || this.mStackView.isSwitchAnimating();
        }
        return false;
    }

    public boolean isStackExpanded() {
        return this.mBubbleData.isExpanded();
    }

    @NonNull
    public Transitions.TransitionHandler jumpcutBubbleSwitchTransition(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull ActivityManager.RunningTaskInfo runningTaskInfo2, @NonNull IBinder iBinder, @NonNull Consumer<Transitions.TransitionHandler> consumer) {
        Bubble bubbleInStackWithTaskId = this.mBubbleData.getBubbleInStackWithTaskId(runningTaskInfo2.taskId);
        if (bubbleInStackWithTaskId == null || this.mBubbleData.getSelectedBubble() != bubbleInStackWithTaskId || !this.mBubbleData.isExpanded()) {
            BubbleLog.w("BubbleController.jumpcutBubbleSwitchTransition() The existing Bubble for taskId=%d was not expanded, fallback to expandStackAndSelectBubbleForExistingTransition", Integer.valueOf(runningTaskInfo2.taskId));
            return expandStackAndSelectBubbleForExistingTransition(runningTaskInfo, iBinder, consumer);
        }
        if (this.mBubbleData.getBubbleInStackWithTaskId(runningTaskInfo.taskId) != null) {
            BubbleLog.w("BubbleController.jumpcutBubbleSwitchTransition() There is an existing Bubble for the new launch taskId=%d, fallback to expandStackAndSelectBubbleForExistingTransition", Integer.valueOf(runningTaskInfo2.taskId));
            return expandStackAndSelectBubbleForExistingTransition(runningTaskInfo, iBinder, consumer);
        }
        BubbleLog.v("BubbleController.jumpcutBubbleSwitchTransition() newTaskId=%d oldTaskId=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo2.taskId));
        Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble(runningTaskInfo);
        orCreateBubble.enable(1);
        return this.mBubbleTransitions.startJumpcutBubbleSwitchTransition(orCreateBubble, bubbleInStackWithTaskId, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, this.mInflateSynchronously, iBinder, consumer);
    }

    public void loadOverflowBubblesFromDisk() {
        if (this.mOverflowDataLoadNeeded) {
            this.mOverflowDataLoadNeeded = false;
            List<Integer> list = this.mUserManager.getAliveUsers().stream().filter(new BubbleController$$ExternalSyntheticLambda27()).map(new BubbleController$$ExternalSyntheticLambda15(1)).toList();
            BubbleDataRepository bubbleDataRepository = this.mDataRepository;
            int i = this.mCurrentUserId;
            BubbleController$$ExternalSyntheticLambda29 bubbleController$$ExternalSyntheticLambda29 = new BubbleController$$ExternalSyntheticLambda29(0);
            bubbleController$$ExternalSyntheticLambda29.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleDataRepository.loadBubbles(i, list, bubbleController$$ExternalSyntheticLambda29);
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleTaskUnfoldTransitionMerger
    public boolean mergeTaskWithUnfold(@NonNull ActivityManager.RunningTaskInfo runningTaskInfo, @NonNull TransitionInfo transitionInfo, @NonNull TransitionInfo.Change change, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        BubbleViewProvider selectedBubble;
        if (!this.mBubbleTransitions.mTaskViewTransitions.isTaskViewTask(runningTaskInfo) && !this.mBubbleHelper.isAppBubbleRootTask(runningTaskInfo)) {
            return false;
        }
        if (!isShowingAsBubbleBar()) {
            boolean zUpdateBoundsForUnfold = this.mBubbleTransitions.mTaskViewTransitions.updateBoundsForUnfold(change.getEndAbsBounds(), transaction, transaction2, change.getTaskInfo(), change.getLeash());
            if (zUpdateBoundsForUnfold && (selectedBubble = this.mBubbleData.getSelectedBubble()) != null && selectedBubble.getExpandedView() != null) {
                selectedBubble.getExpandedView().onContainerClipUpdate();
            }
            return zUpdateBoundsForUnfold;
        }
        if (transitionInfo.getType() != 1025 || !(this.mBubbleData.getSelectedBubble() instanceof Bubble)) {
            return false;
        }
        Bubble bubble = (Bubble) this.mBubbleData.getSelectedBubble();
        if (bubble.getCurrentTransition() == null) {
            return true;
        }
        bubble.getCurrentTransition().mergeWithUnfold(change.getLeash(), transaction2);
        return true;
    }

    public void onAllBubblesAnimatedOut() {
        if (hasBubbles()) {
            return;
        }
        this.mBubbleViewCallback.updateVisibility(false);
        removeFromWindowManagerMaybe();
    }

    @VisibleForTesting
    public void onBubbleMetadataFlagChanged(Bubble bubble) {
        BubbleLog.d("BubbleController.onBubbleMetadataFlagChanged() key=%s flags=%d", bubble.getKey(), Integer.valueOf(bubble.getFlags()));
        try {
            this.mBarService.onBubbleMetadataFlagChanged(bubble.getKey(), bubble.getFlags());
        } catch (RemoteException unused) {
        }
        this.mImpl.mCachedState.updateBubbleSuppressedState(bubble);
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        DeviceConfig deviceConfigCreate = DeviceConfig.create(this.mContext, this.mWindowManager);
        BubblePositioner bubblePositioner = this.mBubblePositioner;
        if (bubblePositioner != null) {
            bubblePositioner.update(deviceConfigCreate);
        }
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView != null) {
            bubbleBarLayerView.update(deviceConfigCreate);
        }
        if (configuration == null) {
            return;
        }
        BubbleOverflow overflow = this.mBubbleData.getOverflow();
        if (this.mStackView != null && (configuration.densityDpi != this.mDensityDpi || !configuration.windowConfiguration.getBounds().equals(this.mScreenBounds))) {
            this.mDensityDpi = configuration.densityDpi;
            this.mScreenBounds.set(configuration.windowConfiguration.getBounds());
            this.mBubbleData.onMaxBubblesChanged();
            Context context = this.mContext;
            this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), this.mContext.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), this.mContext.getResources().getColor(com.android.systemui.R.color.important_conversation), this.mContext.getResources().getDimensionPixelSize(android.R.dimen.item_touch_helper_swipe_escape_max_velocity));
            this.mStackView.onDisplaySizeChanged();
        }
        float f = configuration.fontScale;
        if (f != this.mFontScale) {
            this.mFontScale = f;
            BubbleStackView bubbleStackView = this.mStackView;
            if (bubbleStackView != null) {
                bubbleStackView.updateFontScale();
            }
            overflow.updateFontSize();
        }
        if (this.mStackView != null && configuration.getLayoutDirection() != this.mLayoutDirection) {
            int layoutDirection = configuration.getLayoutDirection();
            this.mLayoutDirection = layoutDirection;
            this.mStackView.onLayoutDirectionChanged(layoutDirection);
        }
        Locale locale = configuration.locale;
        if (locale != null && !locale.equals(this.mLocale)) {
            this.mLocale = locale;
            overflow.updateLocale();
        }
        boolean z = (configuration.uiMode & 48) == 32;
        Boolean bool = this.mIsNightMode;
        if (bool == null || bool.booleanValue() != z) {
            this.mIsNightMode = Boolean.valueOf(z);
            overflow.updateTheme();
        }
    }

    public void onCurrentProfilesChanged(SparseArray<UserInfo> sparseArray) {
        this.mCurrentProfiles = sparseArray;
    }

    @VisibleForTesting
    public void onEntryUpdated(BubbleEntry bubbleEntry, boolean z, boolean z2) {
        if (z2) {
            boolean z3 = z && canLaunchInTaskView(this.mContext, bubbleEntry);
            if (!z3 && this.mBubbleData.hasAnyBubbleWithKey(bubbleEntry.getKey())) {
                removeBubble(bubbleEntry.getKey(), 7);
            } else if (z3 && bubbleEntry.isBubble()) {
                if (!this.mBubbleData.hasAnyBubbleWithKey(bubbleEntry.getKey())) {
                    this.mLogger.logEntryPoint(isShowingAsBubbleBar(), EntryPoint.NOTIFICATION_BUBBLE_BUTTON, bubbleEntry.getStatusBarNotification().getPackageName());
                }
                updateBubble(bubbleEntry);
            }
        }
    }

    public void onInit() {
        this.mBubbleViewCallback = isShowingAsBubbleBar() ? this.mBubbleBarViewCallback : this.mBubbleStackViewCallback;
        this.mBubbleData.setListener(this.mBubbleDataListener);
        BubbleData bubbleData = this.mBubbleData;
        int i = 0;
        BubbleController$$ExternalSyntheticLambda1 bubbleController$$ExternalSyntheticLambda1 = new BubbleController$$ExternalSyntheticLambda1(i);
        bubbleController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleData.setSuppressionChangedListener(bubbleController$$ExternalSyntheticLambda1);
        BubbleDataRepository bubbleDataRepository = this.mDataRepository;
        BubbleController$$ExternalSyntheticLambda1 bubbleController$$ExternalSyntheticLambda12 = new BubbleController$$ExternalSyntheticLambda1(i);
        bubbleController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleDataRepository.setSuppressionChangedListener(bubbleController$$ExternalSyntheticLambda12);
        BubbleData bubbleData2 = this.mBubbleData;
        BubbleController$$ExternalSyntheticLambda1 bubbleController$$ExternalSyntheticLambda13 = new BubbleController$$ExternalSyntheticLambda1(3);
        bubbleController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        bubbleData2.setPendingIntentCancelledListener(bubbleController$$ExternalSyntheticLambda13);
        BubblesImeListener bubblesImeListener = new BubblesImeListener(this.mDisplayController, this.mContext.getDisplayId());
        this.mDisplayInsetsController.addInsetsChangedListener(this.mContext.getDisplayId(), bubblesImeListener);
        this.mDisplayImeController.addPositionProcessor(bubblesImeListener);
        this.mBubbleData.setCurrentUserId(this.mCurrentUserId);
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = new BubbleController$$ExternalSyntheticLambda3();
        bubbleController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellTaskOrganizer.addLocusIdListener(bubbleController$$ExternalSyntheticLambda3);
        this.mLauncherApps.registerCallback(new LauncherApps.Callback() { // from class: com.android.wm.shell.bubbles.BubbleController.3
            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageAdded(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageChanged(String str, UserHandle userHandle) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackageRemoved(String str, UserHandle userHandle) {
                BubbleController.this.mBubbleData.removeBubblesWithPackageName(str, 13);
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                for (String str : strArr) {
                    BubbleController.this.mBubbleData.removeBubblesWithPackageName(str, 13);
                }
            }

            @Override // android.content.pm.LauncherApps.Callback
            public void onShortcutsChanged(String str, List<ShortcutInfo> list, UserHandle userHandle) {
                super.onShortcutsChanged(str, list, userHandle);
                BubbleController.this.mBubbleData.removeBubblesWithInvalidShortcuts(str, list, 12);
            }
        }, this.mMainHandler);
        this.mTransitions.registerObserver(new BubblesTransitionObserver(this, this.mBubbleData, this.mBubbleTransitions.mTaskViewTransitions));
        this.mTaskStackListener.addListener(new BubbleTaskStackListener(this.mBubbleHelper, this.mBubbleData));
        DisplayController displayController = this.mDisplayController;
        BubbleController$$ExternalSyntheticLambda4 bubbleController$$ExternalSyntheticLambda4 = new BubbleController$$ExternalSyntheticLambda4();
        bubbleController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        displayController.addDisplayChangingController(bubbleController$$ExternalSyntheticLambda4);
        Optional<OneHandedController> optional = this.mOneHandedOptional;
        BubbleController$$ExternalSyntheticLambda5 bubbleController$$ExternalSyntheticLambda5 = new BubbleController$$ExternalSyntheticLambda5(i);
        bubbleController$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(bubbleController$$ExternalSyntheticLambda5);
        this.mDragAndDropController.addListener(new DragAndDropController.DragAndDropListener() { // from class: com.android.wm.shell.bubbles.BubbleController.4
            @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
            public void onDragStarted() {
                BubbleController.this.collapseStack();
            }
        });
        this.mDataRepository.sanitizeBubbles(this.mUserManager.getAliveUsers());
        SparseArray<UserInfo> sparseArray = new SparseArray<>();
        for (UserInfo userInfo : this.mUserManager.getProfiles(this.mCurrentUserId)) {
            sparseArray.put(userInfo.id, userInfo);
        }
        this.mCurrentProfiles = sparseArray;
        this.mShellController.addConfigurationChangeListener(this);
        ShellController shellController = this.mShellController;
        BubbleController$$ExternalSyntheticLambda6 bubbleController$$ExternalSyntheticLambda6 = new BubbleController$$ExternalSyntheticLambda6();
        bubbleController$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IBubbles.DESCRIPTOR, bubbleController$$ExternalSyntheticLambda6, this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        BubbleController$$ExternalSyntheticLambda7 bubbleController$$ExternalSyntheticLambda7 = new BubbleController$$ExternalSyntheticLambda7();
        bubbleController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(bubbleController$$ExternalSyntheticLambda7, this);
        this.mShellCommandHandler.addCommandCallback("bubbles", this.mBubbleShellCommandHandler, this);
    }

    @VisibleForTesting
    public void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        ArrayList arrayList = new ArrayList(this.mBubbleData.getOverflowBubbles());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Bubble bubble = (Bubble) arrayList.get(i2);
            if (Objects.equals(bubble.getShortcutId(), notificationChannel.getConversationId()) && bubble.getPackageName().equals(str) && bubble.getUser().getIdentifier() == userHandle.getIdentifier() && (!notificationChannel.canBubble() || notificationChannel.isDeleted())) {
                this.mBubbleData.dismissBubbleWithKey(bubble.getKey(), 7);
            }
        }
    }

    @VisibleForTesting
    public void onRankingUpdated(NotificationListenerService.RankingMap rankingMap, HashMap<String, Pair<BubbleEntry, Boolean>> map) {
        if (this.mTmpRanking == null) {
            this.mTmpRanking = new NotificationListenerService.Ranking();
        }
        for (String str : rankingMap.getOrderedKeys()) {
            Pair<BubbleEntry, Boolean> pair = map.get(str);
            BubbleEntry bubbleEntry = (BubbleEntry) pair.first;
            boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
            if (bubbleEntry != null && !isCurrentProfile(bubbleEntry.getStatusBarNotification().getUser().getIdentifier())) {
                return;
            }
            if (bubbleEntry != null && (bubbleEntry.shouldSuppressNotificationList() || bubbleEntry.getRanking().isSuspended())) {
                zBooleanValue = false;
            }
            rankingMap.getRanking(str, this.mTmpRanking);
            boolean zHasAnyBubbleWithKey = this.mBubbleData.hasAnyBubbleWithKey(str);
            this.mBubbleData.hasBubbleInStackWithKey(str);
            if (zHasAnyBubbleWithKey && !this.mTmpRanking.canBubble()) {
                this.mBubbleData.dismissBubbleWithKey(str, 4);
            } else if (!zHasAnyBubbleWithKey || zBooleanValue) {
                if (bubbleEntry != null && this.mTmpRanking.isBubble() && !zHasAnyBubbleWithKey) {
                    bubbleEntry.setFlagBubble(true);
                    onEntryUpdated(bubbleEntry, zBooleanValue, true);
                }
            } else if (this.mIsStatusBarShade) {
                this.mBubbleData.dismissBubbleWithKey(str, 14);
            }
        }
    }

    public void onSensitiveNotificationProtectionStateChanged(boolean z) {
        this.mBubbleData.setSensitiveNotificationProtectionActive(z);
        BubbleLog.d("BubbleController.onSensitiveNotificationProtectionStateChanged() active=%b", Boolean.valueOf(z));
    }

    @VisibleForTesting
    public void onStatusBarStateChanged(boolean z) {
        boolean z2 = this.mIsStatusBarShade != z;
        if (hasBubbles()) {
            Boolean boolValueOf = Boolean.valueOf(z);
            Boolean boolValueOf2 = Boolean.valueOf(z2);
            BubbleEntry bubbleEntry = this.mNotifEntryToExpandOnShadeUnlock;
            BubbleLog.d("BubbleController.onStatusBarStateChanged() isShade=%b didChange=%b mNotifEntryToExpandOnShadeUnlock=%s", boolValueOf, boolValueOf2, bubbleEntry != null ? bubbleEntry.getKey() : "null");
        }
        this.mIsStatusBarShade = z;
        if (!z && z2) {
            if (this.mBubbleData.isExpanded()) {
                if (this.mBubblePositioner.isImeVisible()) {
                    hideCurrentInputMethod(null);
                }
                collapseStack();
            } else {
                Runnable runnable = this.mOnImeHidden;
                if (runnable != null) {
                    hideCurrentInputMethod(runnable);
                }
            }
        }
        BubbleEntry bubbleEntry2 = this.mNotifEntryToExpandOnShadeUnlock;
        if (bubbleEntry2 != null) {
            expandStackAndSelectBubble(bubbleEntry2);
        }
        updateBubbleViews();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onThemeChanged() {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.onThemeChanged();
        }
        Context context = this.mContext;
        this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), this.mContext.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), this.mContext.getResources().getColor(com.android.systemui.R.color.important_conversation), this.mContext.getResources().getDimensionPixelSize(android.R.dimen.item_touch_helper_swipe_escape_max_velocity));
        Iterator<Bubble> it = this.mBubbleData.getBubbles().iterator();
        while (it.hasNext()) {
            it.next().inflate(null, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, false, this.mBubbleViewInfoTaskFactory);
        }
        Iterator<Bubble> it2 = this.mBubbleData.getOverflowBubbles().iterator();
        while (it2.hasNext()) {
            it2.next().inflate(null, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, true, this.mBubbleViewInfoTaskFactory);
        }
    }

    @VisibleForTesting
    public void onUserChanged(int i) {
        BubbleLog.d("BubbleController.onUserChanged() currentUser=%d newUser=%d", Integer.valueOf(this.mCurrentUserId), Integer.valueOf(i));
        saveBubbles(this.mCurrentUserId);
        this.mCurrentUserId = i;
        this.mBubbleData.dismissAll(8);
        this.mBubbleData.clearOverflow();
        this.mOverflowDataLoadNeeded = true;
        restoreBubbles(i);
        this.mBubbleData.setCurrentUserId(i);
        BubbleMultitaskingDelegate bubbleMultitaskingDelegate = this.mBubbleMultitaskingDelegate;
        if (bubbleMultitaskingDelegate != null) {
            bubbleMultitaskingDelegate.setCurrentUserId(i);
        }
    }

    public void onUserRemoved(int i) {
        UserInfo profileParent = this.mUserManager.getProfileParent(i);
        int identifier = profileParent != null ? profileParent.getUserHandle().getIdentifier() : -1;
        this.mBubbleData.removeBubblesForUser(i);
        this.mDataRepository.removeBubblesForUser(i, identifier);
    }

    public void promoteBubbleFromOverflow(Bubble bubble) {
        boolean zIsShowingAsBubbleBar = isShowingAsBubbleBar();
        BubbleLogger bubbleLogger = this.mLogger;
        if (zIsShowingAsBubbleBar) {
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_BAR_OVERFLOW_REMOVE_BACK_TO_BAR);
        } else {
            bubbleLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_BACK_TO_STACK);
        }
        BubbleLog.d("BubbleController.promoteBubbleFromOverflow() key=%s", bubble.getKey());
        bubble.setInflateSynchronously(this.mInflateSynchronously);
        bubble.setShouldAutoExpand(true);
        bubble.markAsAccessedAt(System.currentTimeMillis());
        setIsBubble(bubble, true);
    }

    @VisibleForTesting
    public void registerBubbleStateListener(Bubbles.BubbleStateListener bubbleStateListener) {
        if (!this.mBubblePositioner.isLargeScreen() || bubbleStateListener == null) {
            this.mBubbleStateListener = null;
            return;
        }
        this.mBubbleStateListener = bubbleStateListener;
        if (this.mLauncherHasBubbleBar) {
            sendInitialListenerUpdate();
        }
    }

    public void removeAllBubbles(int i) {
        this.mBubbleData.dismissAll(i);
        if (i == 1) {
            this.mLogger.log(BubbleLogger.Event.BUBBLE_BAR_DISMISSED_DRAG_BAR);
        }
    }

    public void removeBubble(String str, int i, int i2) {
        Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(str);
        if (bubbleInStackWithKey == null) {
            BubbleLog.d("BubbleController.removeBubble() key=%s taskId=%d no bubble for given key", str, Integer.valueOf(i));
            return;
        }
        int taskId = bubbleInStackWithKey.getTaskId();
        boolean z = taskId == -1 && i2 != 3;
        if (taskId == i || z) {
            this.mBubbleData.dismissBubbleWithKey(str, i2);
        } else {
            BubbleLog.d("BubbleController.removeBubble() key=%s taskId=%d bubbleTaskId=%d no bubble for given key and taskId", str, Integer.valueOf(i), Integer.valueOf(taskId));
        }
    }

    public void setBubbleBarLocation(BubbleBarLocation bubbleBarLocation, int i) {
        if (isShowingAsBubbleBar()) {
            updateExpandedViewForBubbleBarLocation(bubbleBarLocation, i);
            if (this.mBubbleStateListener != null) {
                BubbleBarUpdate bubbleBarUpdate = new BubbleBarUpdate();
                bubbleBarUpdate.bubbleBarLocation = bubbleBarLocation;
                this.mBubbleStateListener.onBubbleStateChange(bubbleBarUpdate);
            }
        }
    }

    @VisibleForTesting
    public void setExpandListener(Bubbles.BubbleExpandListener bubbleExpandListener) {
        BubbleController$$ExternalSyntheticLambda14 bubbleController$$ExternalSyntheticLambda14 = new BubbleController$$ExternalSyntheticLambda14();
        bubbleController$$ExternalSyntheticLambda14.f$0 = bubbleExpandListener;
        VarHandle.storeStoreFence();
        this.mExpandListener = bubbleController$$ExternalSyntheticLambda14;
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.setExpandListener(bubbleController$$ExternalSyntheticLambda14);
        }
    }

    @VisibleForTesting
    public void setInflateSynchronously(boolean z) {
        this.mInflateSynchronously = z;
    }

    @VisibleForTesting
    public void setLauncherHasBubbleBar(boolean z) {
        if (z == this.mLauncherHasBubbleBar) {
            return;
        }
        BubbleLog.d("BubbleController.setLauncherHasBubbleBar() %b", Boolean.valueOf(z));
        this.mLauncherHasBubbleBar = z;
        if (!z) {
            unregisterBubbleStateListener();
            setUpBubbleViewsForMode();
        } else {
            setUpBubbleViewsForMode();
            if (this.mBubbleStateListener != null) {
                sendInitialListenerUpdate();
            }
        }
    }

    public void setNoteBubbleTaskId(String str, int i) {
        this.mImpl.mCachedState.setNoteBubbleTaskId(str, i);
    }

    public void setOverflowListener(BubbleData.Listener listener) {
        this.mOverflowListener = listener;
    }

    public void setUpBubbleViewsForMode() {
        BubbleData bubbleData;
        Bubble bubble;
        int i = 1;
        if (this.mBubbleData.isExpanded() && !this.mBubbleData.isShowingOverflow() && isShowingAsBubbleBar() && (bubble = (Bubble) this.mBubbleData.getSelectedBubble()) != null) {
            this.mBubbleTransitions.startFloatingToBarConversion(bubble, this.mBubblePositioner);
            TaskView taskView = bubble.getTaskView();
            taskView.setIsMovingWindows(true);
            ((ViewGroup) taskView.getParent()).removeView(taskView);
        }
        this.mBubbleViewCallback = isShowingAsBubbleBar() ? this.mBubbleBarViewCallback : this.mBubbleStackViewCallback;
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.cancelClipAnimation();
            this.mStackView.resetOverflowView();
            this.mStackView.removeAllViews();
        }
        int i2 = 0;
        this.mBubbleData.getBubbles().forEach(new BubbleController$$ExternalSyntheticLambda16(i2));
        removeFromWindowManagerMaybe();
        BubbleController$$ExternalSyntheticLambda1 bubbleController$$ExternalSyntheticLambda1 = null;
        this.mLayerView = null;
        this.mStackView = null;
        if (this.mBubbleData.hasBubbles()) {
            ensureBubbleViewsAndWindowCreated();
            if (!isShowingAsBubbleBar()) {
                bubbleController$$ExternalSyntheticLambda1 = new BubbleController$$ExternalSyntheticLambda1(i);
                bubbleController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
            } else if (this.mBubbleData.isExpanded() && this.mBubbleData.getSelectedBubble() != null) {
                bubbleController$$ExternalSyntheticLambda1 = new BubbleController$$ExternalSyntheticLambda1(2);
                bubbleController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
            }
            BubbleController$$ExternalSyntheticLambda1 bubbleController$$ExternalSyntheticLambda12 = bubbleController$$ExternalSyntheticLambda1;
            BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
            if ((selectedBubble instanceof Bubble) && ((Bubble) selectedBubble).isConvertingToFloating()) {
                i2 = 1;
            }
            if (this.mStackView != null && this.mBubbleData.isExpanded() && i2 == 0) {
                this.mBubbleData.collapseNoUpdate();
            }
            int size = this.mBubbleData.getBubbles().size() - 1;
            while (true) {
                bubbleData = this.mBubbleData;
                if (size < 0) {
                    break;
                }
                bubbleData.getBubbles().get(size).inflate(bubbleController$$ExternalSyntheticLambda12, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mStackView, this.mLayerView, this.mBubbleIconFactory, false, this.mBubbleViewInfoTaskFactory);
                size--;
            }
            if (bubbleData.isShowingOverflow()) {
                BubbleOverflow overflow = this.mBubbleData.getOverflow();
                boolean zIsShowingAsBubbleBar = isShowingAsBubbleBar();
                BubbleExpandedViewManager bubbleExpandedViewManager = this.mExpandedViewManager;
                if (!zIsShowingAsBubbleBar) {
                    overflow.initialize(bubbleExpandedViewManager, this.mStackView, this.mBubblePositioner);
                } else {
                    overflow.initializeForBubbleBar(bubbleExpandedViewManager, this.mBubblePositioner);
                    this.mLayerView.showExpandedView(overflow);
                }
            }
        }
    }

    public void showBubbleBarDropTargetAt(BubbleBarLocation bubbleBarLocation) {
        Bubbles.BubbleStateListener bubbleStateListener;
        if (!isShowingAsBubbleBar() || (bubbleStateListener = this.mBubbleStateListener) == null) {
            return;
        }
        bubbleStateListener.showBubbleBarDropTargetAt(bubbleBarLocation);
    }

    public void showOrHideNotesBubble(Intent intent, UserHandle userHandle, Icon icon) {
        String str;
        if (intent == null || intent.getPackage() == null) {
            StringBuilder sb = new StringBuilder("Notes bubble failed to show, invalid intent: ");
            sb.append(intent);
            if (intent != null) {
                str = " with package: " + intent.getPackage();
            } else {
                str = " ";
            }
            ConstraintSet$$ExternalSyntheticOutline0.m(sb, str, "Bubbles");
            return;
        }
        String noteBubbleKeyForApp = Bubble.getNoteBubbleKeyForApp(intent.getPackage(), userHandle);
        if (this.mResizabilityChecker.isResizableActivity(intent, getPackageManagerForUser(this.mContext, userHandle.getIdentifier()), noteBubbleKeyForApp)) {
            Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(noteBubbleKeyForApp);
            BubbleStackView bubbleStackView = this.mStackView;
            BubbleLog.d("BubbleController.showOrHideNotesBubble() key=%s existingAppBubble=%s  stackVisibility=%s statusBarShade=%b", noteBubbleKeyForApp, bubbleInStackWithKey, bubbleStackView != null ? Integer.valueOf(bubbleStackView.getVisibility()) : "null", Boolean.valueOf(this.mIsStatusBarShade));
            BubbleData bubbleData = this.mBubbleData;
            if (bubbleInStackWithKey == null) {
                Bubble overflowBubbleWithKey = bubbleData.getOverflowBubbleWithKey(noteBubbleKeyForApp);
                if (overflowBubbleWithKey != null) {
                    this.mBubbleData.dismissBubbleWithKey(noteBubbleKeyForApp, 5);
                    overflowBubbleWithKey.setIntent(intent);
                } else {
                    overflowBubbleWithKey = Bubble.createNotesBubble(intent, userHandle, icon);
                }
                BubbleLog.d("BubbleController.showOrHideNotesBubble() inflateAndAdd %s", noteBubbleKeyForApp);
                overflowBubbleWithKey.setShouldAutoExpand(true);
                inflateAndAdd(overflowBubbleWithKey, true, false);
                return;
            }
            BubbleViewProvider selectedBubble = bubbleData.getSelectedBubble();
            if (!isStackExpanded()) {
                BubbleLog.d("BubbleController.showOrHideNotesBubble() %s", noteBubbleKeyForApp);
                this.mBubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithKey);
            } else if (selectedBubble == null || !noteBubbleKeyForApp.equals(selectedBubble.getKey())) {
                BubbleLog.d("BubbleController.showOrHideNotesBubble() setSelected for %s", noteBubbleKeyForApp);
                this.mBubbleData.setSelectedBubble(bubbleInStackWithKey);
            } else {
                BubbleLog.d("BubbleController.showOrHideNotesBubble() collapseStack for %s", noteBubbleKeyForApp);
                collapseStack();
            }
        }
    }

    public void showUserEducation(Point point) {
        BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
        if (bubbleBarLayerView == null) {
            return;
        }
        bubbleBarLayerView.showUserEducation(point);
    }

    public void startBubbleDrag(String str) {
        if (this.mBubbleData.getSelectedBubble() != null) {
            collapseExpandedViewForBubbleBar();
        }
        if (this.mBubbleStateListener != null) {
            boolean zEquals = BubbleOverflow.KEY.equals(str);
            Rect rect = new Rect();
            BubblePositioner bubblePositioner = this.mBubblePositioner;
            bubblePositioner.getBubbleBarExpandedViewBounds(bubblePositioner.isBubbleBarOnLeft(), zEquals, rect);
            BubbleBarUpdate bubbleBarUpdate = new BubbleBarUpdate();
            bubbleBarUpdate.expandedViewDropTargetSize = new Point(rect.width(), rect.height());
            this.mBubbleStateListener.onBubbleStateChange(bubbleBarUpdate);
        }
    }

    public void stopBubbleDrag(BubbleBarLocation bubbleBarLocation, int i) {
        this.mBubblePositioner.setBubbleBarLocation(bubbleBarLocation);
        this.mBubblePositioner.updateBubbleBarTopOnScreen(i);
        if (this.mBubbleData.getSelectedBubble() != null) {
            showExpandedViewForBubbleBar();
        }
    }

    @VisibleForTesting
    public void unregisterBubbleStateListener() {
        this.mBubbleStateListener = null;
    }

    @VisibleForTesting
    public void updateBubble(BubbleEntry bubbleEntry, boolean z, boolean z2) {
        this.mSysuiProxy.setNotificationInterruption(bubbleEntry.getKey());
        boolean z3 = (bubbleEntry.getRanking().isTextChanged() || bubbleEntry.getBubbleMetadata() == null || bubbleEntry.getBubbleMetadata().getAutoExpandBubble()) ? false : true;
        if (z3 && this.mBubbleData.hasOverflowBubbleWithKey(bubbleEntry.getKey())) {
            Bubble overflowBubbleWithKey = this.mBubbleData.getOverflowBubbleWithKey(bubbleEntry.getKey());
            if (bubbleEntry.isBubble()) {
                bubbleEntry.setFlagBubble(false);
            }
            updateNotNotifyingEntry(overflowBubbleWithKey, bubbleEntry, z2);
            return;
        }
        if (this.mBubbleData.hasAnyBubbleWithKey(bubbleEntry.getKey()) && z3) {
            Bubble anyBubbleWithKey = this.mBubbleData.getAnyBubbleWithKey(bubbleEntry.getKey());
            if (anyBubbleWithKey != null) {
                updateNotNotifyingEntry(anyBubbleWithKey, bubbleEntry, z2);
                return;
            }
            return;
        }
        boolean zIsSuppressedWithLocusId = this.mBubbleData.isSuppressedWithLocusId(bubbleEntry.getLocusId());
        BubbleData bubbleData = this.mBubbleData;
        if (zIsSuppressedWithLocusId) {
            Bubble suppressedBubbleWithKey = bubbleData.getSuppressedBubbleWithKey(bubbleEntry.getKey());
            if (suppressedBubbleWithKey != null) {
                updateNotNotifyingEntry(suppressedBubbleWithKey, bubbleEntry, z2);
                return;
            }
            return;
        }
        Bubble orCreateBubble = bubbleData.getOrCreateBubble(bubbleEntry, (Bubble) null);
        if (!bubbleEntry.shouldSuppressNotificationList()) {
            inflateAndAdd(orCreateBubble, z, z2);
            return;
        }
        if (orCreateBubble.shouldAutoExpand()) {
            orCreateBubble.setShouldAutoExpand(false);
        }
        this.mImpl.mCachedState.updateBubbleSuppressedState(orCreateBubble);
    }

    public void updateBubbleViews() {
        if (this.mStackView == null && this.mLayerView == null) {
            return;
        }
        BubbleLog.v("BubbleController.updateBubbleViews() mIsStatusBarShade=%b hasBubbles=%b", Boolean.valueOf(this.mIsStatusBarShade), Boolean.valueOf(hasBubbles()));
        if (!this.mIsStatusBarShade) {
            this.mBubbleViewCallback.updateVisibility(false);
        } else if (hasBubbles()) {
            this.mBubbleViewCallback.updateVisibility(true);
        }
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.updateContentDescription();
            this.mStackView.updateBubblesAccessibilityStates();
        }
    }

    public void updateNotNotifyingEntry(Bubble bubble, BubbleEntry bubbleEntry, boolean z) {
        boolean zShowInShade = bubble.showInShade();
        boolean z2 = isStackExpanded() && bubble.equals(this.mBubbleData.getSelectedBubble());
        bubble.setEntry(bubbleEntry);
        bubble.setSuppressNotification((!z2 && z && bubble.showInShade()) ? false : true);
        bubble.setShowDot(!z2);
        if (zShowInShade != bubble.showInShade()) {
            this.mImpl.mCachedState.updateBubbleSuppressedState(bubble);
        }
    }

    public void updateWindowFlagsForBackpress(boolean z) {
        if (this.mAddedToWindowManager) {
            BubbleLog.d("BubbleController.updateWindowFlagsForBackpress() interceptBack=%b", Boolean.valueOf(z));
            WindowManager.LayoutParams layoutParams = this.mWmLayoutParams;
            layoutParams.flags = (z ? 0 : 40) | 16777216;
            BubbleStackView bubbleStackView = this.mStackView;
            if (bubbleStackView != null) {
                this.mWindowManager.updateViewLayout(bubbleStackView, layoutParams);
                return;
            }
            BubbleBarLayerView bubbleBarLayerView = this.mLayerView;
            if (bubbleBarLayerView != null) {
                this.mWindowManager.updateViewLayout(bubbleBarLayerView, layoutParams);
            }
        }
    }

    public void dismissBubble(String str, int i) {
        this.mBubbleData.dismissBubbleWithKey(str, i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class UserBubbleData {
        private final Map<String, Boolean> mKeyToShownInShadeMap;

        private UserBubbleData() {
            this.mKeyToShownInShadeMap = new HashMap();
        }

        public void add(String str, boolean z) {
            this.mKeyToShownInShadeMap.put(str, Boolean.valueOf(z));
        }

        public Set<String> getKeys() {
            return this.mKeyToShownInShadeMap.keySet();
        }

        public boolean isShownInShade(String str) {
            return this.mKeyToShownInShadeMap.get(str).booleanValue();
        }

        public /* synthetic */ UserBubbleData(int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class BubblesImpl implements Bubbles {
        private CachedState mCachedState;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        @VisibleForTesting
        public class CachedState {
            private boolean mIsStackExpanded;
            private String mSelectedBubbleKey;
            private HashSet<String> mSuppressedBubbleKeys = new HashSet<>();
            private HashMap<String, String> mSuppressedGroupToNotifKeys = new HashMap<>();
            private HashMap<String, Bubble> mShortcutIdToBubble = new HashMap<>();
            private HashMap<String, Integer> mNoteBubbleTaskIds = new HashMap<>();
            private ArrayList<Bubble> mTmpBubbles = new ArrayList<>();

            public CachedState() {
            }

            public synchronized void dump(PrintWriter printWriter) {
                try {
                    printWriter.println("BubbleImpl.CachedState state:");
                    printWriter.println("mIsStackExpanded: " + this.mIsStackExpanded);
                    printWriter.println("mSelectedBubbleKey: " + this.mSelectedBubbleKey);
                    printWriter.println("mSuppressedBubbleKeys: " + this.mSuppressedBubbleKeys.size());
                    Iterator<String> it = this.mSuppressedBubbleKeys.iterator();
                    while (it.hasNext()) {
                        printWriter.println("   suppressing: " + it.next());
                    }
                    printWriter.print("mSuppressedGroupToNotifKeys: ");
                    printWriter.println(this.mSuppressedGroupToNotifKeys.size());
                    Iterator<String> it2 = this.mSuppressedGroupToNotifKeys.keySet().iterator();
                    while (it2.hasNext()) {
                        printWriter.println("   suppressing: " + it2.next());
                    }
                    printWriter.println("mNoteBubbleTaskIds: " + this.mNoteBubbleTaskIds.values());
                } catch (Throwable th) {
                    throw th;
                }
            }

            public synchronized Bubble getBubbleWithShortcutId(String str) {
                return this.mShortcutIdToBubble.get(str);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public synchronized boolean isBubbleExpanded(java.lang.String r2) {
                /*
                    r1 = this;
                    monitor-enter(r1)
                    boolean r0 = r1.mIsStackExpanded     // Catch: java.lang.Throwable -> Lf
                    if (r0 == 0) goto L11
                    java.lang.String r0 = r1.mSelectedBubbleKey     // Catch: java.lang.Throwable -> Lf
                    boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> Lf
                    if (r2 == 0) goto L11
                    r2 = 1
                    goto L12
                Lf:
                    r2 = move-exception
                    goto L14
                L11:
                    r2 = 0
                L12:
                    monitor-exit(r1)
                    return r2
                L14:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleController.BubblesImpl.CachedState.isBubbleExpanded(java.lang.String):boolean");
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public synchronized boolean isBubbleNotificationSuppressedFromShade(java.lang.String r2, java.lang.String r3) {
                /*
                    r1 = this;
                    monitor-enter(r1)
                    java.util.HashSet<java.lang.String> r0 = r1.mSuppressedBubbleKeys     // Catch: java.lang.Throwable -> L1e
                    boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L1e
                    if (r0 != 0) goto L22
                    java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.mSuppressedGroupToNotifKeys     // Catch: java.lang.Throwable -> L1e
                    boolean r0 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L1e
                    if (r0 == 0) goto L20
                    java.util.HashMap<java.lang.String, java.lang.String> r0 = r1.mSuppressedGroupToNotifKeys     // Catch: java.lang.Throwable -> L1e
                    java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L1e
                    boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L1e
                    if (r2 == 0) goto L20
                    goto L22
                L1e:
                    r2 = move-exception
                    goto L25
                L20:
                    r2 = 0
                    goto L23
                L22:
                    r2 = 1
                L23:
                    monitor-exit(r1)
                    return r2
                L25:
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
                    throw r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleController.BubblesImpl.CachedState.isBubbleNotificationSuppressedFromShade(java.lang.String, java.lang.String):boolean");
            }

            public synchronized boolean isStackExpanded() {
                return this.mIsStackExpanded;
            }

            public synchronized void setNoteBubbleTaskId(String str, int i) {
                this.mNoteBubbleTaskIds.put(str, Integer.valueOf(i));
            }

            public synchronized void update(BubbleData.Update update) {
                try {
                    if (update.selectionChanged) {
                        BubbleViewProvider bubbleViewProvider = update.selectedBubble;
                        this.mSelectedBubbleKey = bubbleViewProvider != null ? bubbleViewProvider.getKey() : null;
                    }
                    if (update.expandedChanged) {
                        this.mIsStackExpanded = update.expanded;
                    }
                    if (update.suppressedSummaryChanged) {
                        String summaryKey = BubbleController.this.mBubbleData.getSummaryKey(update.suppressedSummaryGroup);
                        HashMap<String, String> map = this.mSuppressedGroupToNotifKeys;
                        if (summaryKey != null) {
                            map.put(update.suppressedSummaryGroup, summaryKey);
                        } else {
                            map.remove(update.suppressedSummaryGroup);
                        }
                    }
                    this.mTmpBubbles.clear();
                    this.mTmpBubbles.addAll(update.bubbles);
                    this.mTmpBubbles.addAll(update.overflowBubbles);
                    this.mSuppressedBubbleKeys.clear();
                    this.mShortcutIdToBubble.clear();
                    this.mNoteBubbleTaskIds.clear();
                    ArrayList<Bubble> arrayList = this.mTmpBubbles;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Bubble bubble = arrayList.get(i);
                        i++;
                        Bubble bubble2 = bubble;
                        this.mShortcutIdToBubble.put(bubble2.getShortcutId(), bubble2);
                        updateBubbleSuppressedState(bubble2);
                        if (bubble2.isNote()) {
                            this.mNoteBubbleTaskIds.put(bubble2.getKey(), Integer.valueOf(bubble2.getTaskId()));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }

            public synchronized void updateBubbleSuppressedState(Bubble bubble) {
                try {
                    boolean zShowInShade = bubble.showInShade();
                    HashSet<String> hashSet = this.mSuppressedBubbleKeys;
                    if (zShowInShade) {
                        hashSet.remove(bubble.getKey());
                    } else {
                        hashSet.add(bubble.getKey());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private BubblesImpl() {
            this.mCachedState = new CachedState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$expandStackAndSelectBubble$0(BubbleEntry bubbleEntry) {
            BubbleController.this.expandStackAndSelectBubble(bubbleEntry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$expandStackAndSelectBubble$1(ShortcutInfo shortcutInfo) {
            BubbleController.this.expandStackAndSelectBubble(shortcutInfo, null, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$expandStackAndSelectBubble$2(Bubble bubble) {
            BubbleController.this.expandStackAndSelectBubble(bubble);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$getScreenshotExcludingBubble$4(int i, ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListener) {
            BubbleController.this.getScreenshotExcludingBubble(i, synchronousScreenCaptureListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$handleDismissalInterception$6(Executor executor, IntConsumer intConsumer, int i) {
            BubbleController$BubblesImpl$$ExternalSyntheticLambda7 bubbleController$BubblesImpl$$ExternalSyntheticLambda7 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda7(2);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$0 = intConsumer;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda7);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ Boolean lambda$handleDismissalInterception$7(BubbleEntry bubbleEntry, List list, IntConsumer intConsumer) {
            return Boolean.valueOf(BubbleController.this.handleDismissalInterception(bubbleEntry, list, intConsumer));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCurrentProfilesChanged$19(SparseArray sparseArray) {
            BubbleController.this.onCurrentProfilesChanged(sparseArray);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEntryAdded$10(BubbleEntry bubbleEntry) {
            BubbleController.this.onEntryAdded(bubbleEntry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEntryRemoved$12(BubbleEntry bubbleEntry) {
            BubbleController.this.onEntryRemoved(bubbleEntry);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onEntryUpdated$11(BubbleEntry bubbleEntry, boolean z, boolean z2) {
            BubbleController.this.onEntryUpdated(bubbleEntry, z, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNotificationChannelModified$14(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            BubbleController.this.onNotificationChannelModified(str, userHandle, notificationChannel, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onNotificationPanelExpandedChanged$21(boolean z) {
            BubbleController.this.onNotificationPanelExpandedChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRankingUpdated$13(NotificationListenerService.RankingMap rankingMap, HashMap map) {
            BubbleController.this.onRankingUpdated(rankingMap, map);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSensitiveNotificationProtectionStateChanged$22(boolean z) {
            BubbleController.this.onSensitiveNotificationProtectionStateChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusBarStateChanged$17(boolean z) {
            BubbleController.this.onStatusBarStateChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusBarVisibilityChanged$15(boolean z) {
            BubbleController.this.onStatusBarVisibilityChanged(z);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserChanged$18(int i) {
            BubbleController.this.onUserChanged(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserRemoved$20(int i) {
            BubbleController.this.onUserRemoved(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onZenStateChanged$16() {
            BubbleController.this.onZenStateChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setExpandListener$9(Bubbles.BubbleExpandListener bubbleExpandListener) {
            BubbleController.this.setExpandListener(bubbleExpandListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setSysuiProxy$8(Bubbles.SysuiProxy sysuiProxy) {
            BubbleController.this.setSysuiProxy(sysuiProxy);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showOrHideNoteBubble$3(Intent intent, UserHandle userHandle, Icon icon) {
            BubbleController.this.showOrHideNotesBubble(intent, userHandle, icon);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public boolean canShowBubbleNotification() {
            if (BubbleController.this.isShowingAsBubbleBar()) {
                return !BubbleController.this.mBubblePositioner.isImeVisible();
            }
            return true;
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void expandStackAndSelectBubble(BubbleEntry bubbleEntry) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(0);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntry;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public Bubble getBubbleWithShortcutId(String str) {
            return this.mCachedState.getBubbleWithShortcutId(str);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public ScreenCaptureInternal.SynchronousScreenCaptureListener getScreenshotExcludingBubble(int i) {
            ScreenCaptureInternal.SynchronousScreenCaptureListener synchronousScreenCaptureListenerCreateSyncCaptureListener = ScreenCaptureInternal.createSyncCaptureListener();
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda1 bubbleController$BubblesImpl$$ExternalSyntheticLambda1 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda1();
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$1 = i;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda1.f$2 = synchronousScreenCaptureListenerCreateSyncCaptureListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda1);
            return synchronousScreenCaptureListenerCreateSyncCaptureListener;
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public boolean handleDismissalInterception(BubbleEntry bubbleEntry, List<BubbleEntry> list, IntConsumer intConsumer, Executor executor) {
            BubbleController$BubblesImpl$$ExternalSyntheticLambda17 bubbleController$BubblesImpl$$ExternalSyntheticLambda17;
            if (intConsumer != null) {
                bubbleController$BubblesImpl$$ExternalSyntheticLambda17 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda17();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda17.f$0 = executor;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda17.f$1 = intConsumer;
                VarHandle.storeStoreFence();
            } else {
                bubbleController$BubblesImpl$$ExternalSyntheticLambda17 = null;
            }
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda18 bubbleController$BubblesImpl$$ExternalSyntheticLambda18 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda18();
            bubbleController$BubblesImpl$$ExternalSyntheticLambda18.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda18.f$1 = bubbleEntry;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda18.f$2 = list;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda18.f$3 = bubbleController$BubblesImpl$$ExternalSyntheticLambda17;
            VarHandle.storeStoreFence();
            Boolean bool = (Boolean) shellExecutor.executeBlockingForResultWithTimeout(bubbleController$BubblesImpl$$ExternalSyntheticLambda18, Boolean.class, 1, TimeUnit.SECONDS);
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public boolean isBubbleExpanded(String str) {
            return this.mCachedState.isBubbleExpanded(str);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public boolean isBubbleNotificationSuppressedFromShade(String str, String str2) {
            return this.mCachedState.isBubbleNotificationSuppressedFromShade(str, str2);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public boolean isNoteBubbleTaskId(int i) {
            return this.mCachedState.mNoteBubbleTaskIds.values().contains(Integer.valueOf(i));
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onCurrentProfilesChanged(SparseArray<UserInfo> sparseArray) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(6);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = sparseArray;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onEntryAdded(BubbleEntry bubbleEntry) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(1);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntry;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onEntryRemoved(BubbleEntry bubbleEntry) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda9 bubbleController$BubblesImpl$$ExternalSyntheticLambda9 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda9(2);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda9.f$1 = bubbleEntry;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda9);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onEntryUpdated(BubbleEntry bubbleEntry, boolean z, boolean z2) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda11 bubbleController$BubblesImpl$$ExternalSyntheticLambda11 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda11();
            bubbleController$BubblesImpl$$ExternalSyntheticLambda11.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda11.f$1 = bubbleEntry;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda11.f$2 = z;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda11.f$3 = z2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda11);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
            if (i == 2 || i == 3) {
                ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
                BubbleController$BubblesImpl$$ExternalSyntheticLambda6 bubbleController$BubblesImpl$$ExternalSyntheticLambda6 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda6();
                bubbleController$BubblesImpl$$ExternalSyntheticLambda6.f$0 = this;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda6.f$1 = str;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda6.f$2 = userHandle;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda6.f$3 = notificationChannel;
                bubbleController$BubblesImpl$$ExternalSyntheticLambda6.f$4 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda6);
            }
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onNotificationPanelExpandedChanged(boolean z) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda3 bubbleController$BubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda3(3);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onRankingUpdated(NotificationListenerService.RankingMap rankingMap, HashMap<String, Pair<BubbleEntry, Boolean>> map) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda23 bubbleController$$ExternalSyntheticLambda23 = new BubbleController$$ExternalSyntheticLambda23(1);
            bubbleController$$ExternalSyntheticLambda23.f$0 = this;
            bubbleController$$ExternalSyntheticLambda23.f$1 = rankingMap;
            bubbleController$$ExternalSyntheticLambda23.f$2 = map;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda23);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onSensitiveNotificationProtectionStateChanged(boolean z) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda3 bubbleController$BubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda3(1);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onStatusBarStateChanged(boolean z) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda3 bubbleController$BubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda3(0);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onStatusBarVisibilityChanged(boolean z) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda3 bubbleController$BubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda3(2);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda3.f$1 = z;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onUserChanged(int i) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda7 bubbleController$BubblesImpl$$ExternalSyntheticLambda7 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda7(1);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onUserRemoved(int i) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda7 bubbleController$BubblesImpl$$ExternalSyntheticLambda7 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda7(0);
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda7.f$1 = i;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda7);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void onZenStateChanged() {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$5$$ExternalSyntheticLambda1 bubbleController$5$$ExternalSyntheticLambda1 = new BubbleController$5$$ExternalSyntheticLambda1(1);
            bubbleController$5$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$5$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void setExpandListener(Bubbles.BubbleExpandListener bubbleExpandListener) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(3);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = bubbleExpandListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void setSysuiProxy(Bubbles.SysuiProxy sysuiProxy) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(5);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = sysuiProxy;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void showOrHideNoteBubble(Intent intent, UserHandle userHandle, Icon icon) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$BubblesImpl$$ExternalSyntheticLambda5 bubbleController$BubblesImpl$$ExternalSyntheticLambda5 = new BubbleController$BubblesImpl$$ExternalSyntheticLambda5();
            bubbleController$BubblesImpl$$ExternalSyntheticLambda5.f$0 = this;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda5.f$1 = intent;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda5.f$2 = userHandle;
            bubbleController$BubblesImpl$$ExternalSyntheticLambda5.f$3 = icon;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$BubblesImpl$$ExternalSyntheticLambda5);
        }

        public /* synthetic */ BubblesImpl(int i, BubbleController bubbleController) {
            this();
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void expandStackAndSelectBubble(ShortcutInfo shortcutInfo) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(4);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = shortcutInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.bubbles.Bubbles
        public void expandStackAndSelectBubble(Bubble bubble) {
            ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
            BubbleController$$ExternalSyntheticLambda8 bubbleController$$ExternalSyntheticLambda8 = new BubbleController$$ExternalSyntheticLambda8(7);
            bubbleController$$ExternalSyntheticLambda8.f$0 = this;
            bubbleController$$ExternalSyntheticLambda8.f$1 = bubble;
            VarHandle.storeStoreFence();
            shellExecutor.execute(bubbleController$$ExternalSyntheticLambda8);
        }
    }

    @VisibleForTesting
    public void inflateAndAdd(Bubble bubble, boolean z, boolean z2) {
        inflateAndAdd(bubble, z, z2, null);
    }

    private void setIsBubble(@NonNull BubbleEntry bubbleEntry, boolean z, boolean z2) {
        Objects.requireNonNull(bubbleEntry);
        bubbleEntry.setFlagBubble(z);
        try {
            this.mBarService.onNotificationBubbleChanged(bubbleEntry.getKey(), z, z2 ? 3 : 0);
        } catch (RemoteException unused) {
        }
    }

    public void removeBubble(String str, int i) {
        if (this.mBubbleData.hasAnyBubbleWithKey(str)) {
            this.mBubbleData.dismissBubbleWithKey(str, i);
        }
    }

    public void expandStackAndSelectBubble(ShortcutInfo shortcutInfo, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble(shortcutInfo);
            BubbleLog.v("BubbleController.expandStackAndSelectBubble() shortcutInfo=%s", shortcutInfo);
            expandStackAndSelectAppBubble(orCreateBubble, entryPoint, bubbleBarLocation == null ? null : new BubbleBarLocation.UpdateLocationRequest(bubbleBarLocation, 7));
        }
    }

    public void expandStackAndSelectBubble(Intent intent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble(intent, userHandle);
            BubbleLog.v("BubbleController.expandStackAndSelectBubble() intent=%s", intent);
            expandStackAndSelectAppBubble(orCreateBubble, entryPoint, bubbleBarLocation == null ? null : new BubbleBarLocation.UpdateLocationRequest(bubbleBarLocation, 7));
        }
    }

    public void expandStackAndSelectAppBubble(Bubble bubble) {
        expandStackAndSelectAppBubble(bubble, null, null);
    }

    public void expandStackAndSelectBubble(PendingIntent pendingIntent, UserHandle userHandle, EntryPoint entryPoint, BubbleBarLocation bubbleBarLocation) {
        if (BubbleFlagHelper.enableCreateAnyBubble()) {
            Bubble orCreateBubble = this.mBubbleData.getOrCreateBubble(pendingIntent, userHandle);
            BubbleLog.v("BubbleController.expandStackAndSelectBubble() pendingIntent=%s", pendingIntent);
            expandStackAndSelectAppBubble(orCreateBubble, entryPoint, bubbleBarLocation == null ? null : new BubbleBarLocation.UpdateLocationRequest(bubbleBarLocation, 7));
        }
    }

    public void expandStackAndSelectBubble(Bubble bubble) {
        if (bubble == null) {
            return;
        }
        boolean zHasBubbleInStackWithKey = this.mBubbleData.hasBubbleInStackWithKey(bubble.getKey());
        BubbleData bubbleData = this.mBubbleData;
        if (zHasBubbleInStackWithKey) {
            bubbleData.setSelectedBubbleAndExpandStack(bubble);
        } else if (bubbleData.hasOverflowBubbleWithKey(bubble.getKey())) {
            promoteBubbleFromOverflow(bubble);
        }
    }

    public void expandStackAndSelectBubble(BubbleEntry bubbleEntry) {
        BubbleLog.d("BubbleController.expandStackAndSelectBubble() opening bubble from notification key=%s mIsStatusBarShade=%b", bubbleEntry.getKey(), Boolean.valueOf(this.mIsStatusBarShade));
        if (this.mIsStatusBarShade) {
            this.mNotifEntryToExpandOnShadeUnlock = null;
            String key = bubbleEntry.getKey();
            Bubble bubbleInStackWithKey = this.mBubbleData.getBubbleInStackWithKey(key);
            BubbleData bubbleData = this.mBubbleData;
            if (bubbleInStackWithKey != null) {
                bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithKey);
                return;
            }
            Bubble overflowBubbleWithKey = bubbleData.getOverflowBubbleWithKey(key);
            if (overflowBubbleWithKey != null) {
                promoteBubbleFromOverflow(overflowBubbleWithKey);
                return;
            } else {
                if (bubbleEntry.canBubble()) {
                    setIsBubble(bubbleEntry, true, true);
                    return;
                }
                return;
            }
        }
        this.mNotifEntryToExpandOnShadeUnlock = bubbleEntry;
    }

    @VisibleForTesting
    public void updateBubble(BubbleEntry bubbleEntry) {
        int userId = bubbleEntry.getStatusBarNotification().getUserId();
        int i = 0;
        if (isCurrentProfile(userId)) {
            updateBubble(bubbleEntry, false, true);
            return;
        }
        this.mSavedUserBubbleData.get(userId, new UserBubbleData(i)).add(bubbleEntry.getKey(), true);
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(userId, "updateBubble, ignore update for non-active user=", " currentUser=");
        sbM.append(this.mCurrentUserId);
        Log.w("Bubbles", sbM.toString());
    }
}
