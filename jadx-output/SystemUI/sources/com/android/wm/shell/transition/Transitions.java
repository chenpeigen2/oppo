package com.android.wm.shell.transition;

import android.R;
import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.util.Slog;
import android.util.SparseBooleanArray;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.animation.Transformation;
import android.window.ITransitionPlayer;
import android.window.RemoteTransition;
import android.window.StartingWindowRemovalInfo;
import android.window.TransitionFilter;
import android.window.TransitionInfo;
import android.window.TransitionMetrics;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.qs.external.TileLifecycleManager$$ExternalSyntheticOutline0;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.activityembedding.OplusActivityEmbeddingAnimationRunner;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeTransitionTypes;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.IFocusTransitionListener;
import com.android.wm.shell.shared.IHomeTransitionListener;
import com.android.wm.shell.shared.IOplusTaskListener;
import com.android.wm.shell.shared.IOverviewOverlayLeashInvalidationCallback;
import com.android.wm.shell.shared.IShellTransitions;
import com.android.wm.shell.shared.ShellTransitions;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ExternalThread;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.ITransitionAnimation;
import com.android.wm.shell.transition.tracing.PerfettoTransitionTracer;
import com.android.wm.shell.transition.tracing.TransitionTracer;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import com.google.protobuf.Internal$$ExternalSyntheticBUOutline0;
import com.oplus.flexibletask.animation.OplusFlexibleTaskRotationController;
import com.oplus.flexibletask.seekbar.FlexibleSeekBarManager;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.transition.OplusShellDynamicLogConfig;
import com.oplus.transition.OplusTransitionReflectionHelper;
import com.oplus.transition.SharedReflectionHelper;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.transition.ShellContinuousTransitionUtils;
import com.oplus.uifirst.OplusUIFirstManager;
import com.oplus.zoom.common.ZoomUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class Transitions implements RemoteCallable<Transitions>, ShellCommandHandler.ShellCommandActionHandler {
    private static final int DARK_MODE_STATE_DEFAULT = 0;
    private static final String DARK_WALLPAPER_SETTINGS_STATE = "oplus_customize_settings_dark_wallpaper";
    static final boolean DEBUG_FINISH_TRANSITION;
    static final boolean DEBUG_START_TRANSITION;
    public static final boolean ENABLE_SHELL_TRANSITIONS = true;
    private static final int MAX_PENDING_TRANSITIONS_NUM = 30;
    public static final boolean SHELL_TRANSITIONS_ROTATION;
    private static final int SYNC_ALLOWANCE_MS = 120;
    static final String TAG = "ShellTransitions";
    public static final int TRANSIT_BUBBLE_CONVERT_FLOATING_TO_BAR = 1025;
    public static final int TRANSIT_CLEANUP_PIP_EXIT = 1019;
    public static final int TRANSIT_CONVERT_TO_BUBBLE = 1024;
    public static final int TRANSIT_DESKTOP_MODE_TYPES = 1100;
    public static final int TRANSIT_END_RECENTS_TRANSITION = 1022;
    public static final int TRANSIT_EXCHANGE_FULLSCREEN_TO_FLEXIBLE = 1107;
    public static final int TRANSIT_EXIT_PIP = 1001;
    public static final int TRANSIT_EXIT_PIP_TO_SPLIT = 1002;
    public static final int TRANSIT_FLAG_EX_CHANGE_APP = 268435456;
    public static final int TRANSIT_HANDLE_FULLSCREEN_TO_FREEFORM = 1106;
    public static final int TRANSIT_MAXIMIZE = 1008;
    public static final int TRANSIT_MINIMIZE = 1020;
    public static final int TRANSIT_MOVE_LETTERBOX_REACHABILITY = 1023;
    public static final int TRANSIT_OPLUS_FIRST_CUSTOM = 100;
    public static final int TRANSIT_PIP_BOUNDS_CHANGE = 1016;
    public static final int TRANSIT_REMOVE_PIP = 1003;
    public static final int TRANSIT_RESTORE_FROM_MAXIMIZE = 1009;
    public static final int TRANSIT_SPLIT_CANCEL = 1026;
    public static final int TRANSIT_SPLIT_DISMISS = 1007;
    public static final int TRANSIT_SPLIT_DISMISS_SNAP = 1006;
    public static final int TRANSIT_SPLIT_PASSTHROUGH = 1018;
    public static final int TRANSIT_SPLIT_SCREEN_OPEN_TO_SIDE = 1005;
    public static final int TRANSIT_SPLIT_SCREEN_PAIR_OPEN = 1004;
    public static final int TRANSIT_START_RECENTS_TRANSITION = 1021;
    public static final int TRANSIT_TASK_FRAGMENT_DRAG_RESIZE = 1017;
    public static final int TRANSIT_ZOOM_CLOSE = 1105;
    private static final ConcurrentHashMap<String, Float> mBackAnimContinueCornerRadiusMap;
    private static final ConcurrentHashMap<IBinder, ArrayMap<Integer, Transformation>> mBackAnimContinueTransformations;
    private static final ConcurrentHashMap<IBinder, Boolean> mDefaultTransitionContinueStates;
    private static final ConcurrentHashMap<IBinder, TransitionInfo> mPendingInfos;
    private final ActivityPlanner mActivityPlanner;
    private final ShellExecutor mAnimExecutor;
    private final ArrayList<SurfaceControl> mCleanupSurfaces;
    private final Context mContext;
    private final DefaultTransitionHandler mDefaultTransitionHandler;
    private boolean mDisableForceSync;
    private final DisplayController mDisplayController;
    private FocusTransitionObserver mFocusTransitionObserver;
    private final ArrayList<TransitionHandler> mHandlers;
    private HomeTransitionObserver mHomeTransitionObserver;
    private final ShellTransitionImpl mImpl;
    private final ArrayMap<IBinder, ActiveTransition> mKnownTransitions;
    private final ShellExecutor mMainExecutor;
    private final ArrayList<MixpatchAnimationWrapper> mMixpatchAnimations;
    private final MixpatchLegacyPlanner mMixpatchLegacyPlanner;
    final MixpatchLegacyPrePlanner mMixpatchLegacyPrePlanner;
    private final TransitionMixpatcher mMixpatcher;
    private final ArrayList<TransitionObserver> mObservers;
    private final ShellTaskOrganizer mOrganizer;
    private final ArrayList<ActiveTransition> mPendingTransitions;
    private final TransitionPlayerImpl mPlayerImpl;
    private final ArrayList<ActiveTransition> mReadyDuringSync;
    private RecentsTransitionHandler mRecentsHandler;
    private final RemoteTransitionHandler mRemoteTransitionHandler;
    private final ArrayList<Runnable> mRunWhenIdleQueue;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final SleepHandler mSleepHandler;
    private final WindowContainerToken mSleepOrKeyguardProxy;
    private final ArrayList<Track> mTracks;
    private final TransactionPool mTransactionPool;
    private float mTransitionAnimationScaleSetting;
    private final TransitionLeashManager mTransitionLeashManager;
    private final TransitionTracer mTransitionTracer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ActiveTransition {
        public boolean mAborted;
        public SurfaceControl.Transaction mFinishT;
        public TransitionHandler mHandler;
        public TransitionInfo mInfo;
        public List<ITransitionPlanner> mInterestedPlanners;
        public ArrayList<ActiveTransition> mMerged;
        MixpatchAnimationWrapper mMixpatchWrapper;
        public SurfaceControl.Transaction mStartT;
        public long mStartTime;
        public final IBinder mToken;
        public boolean mIsNormalTaskMergeIntoRemote = false;
        public boolean mWillReorderHome = false;
        public int mLastOpenTaskForRecent = -1;
        public boolean mIsFlexibleFixRotationAnimatingOnReadyStage = false;
        private boolean mReleaseSyncAnim = false;

        public ActiveTransition(IBinder iBinder) {
            this.mStartTime = 0L;
            this.mToken = iBinder;
            this.mStartTime = SystemClock.elapsedRealtime();
        }

        public int getTrack() {
            TransitionInfo transitionInfo = this.mInfo;
            if (transitionInfo != null) {
                return transitionInfo.getTrack();
            }
            return -1;
        }

        public boolean isSync() {
            return (this.mInfo.getFlags() & 2097152) != 0;
        }

        public String toString() {
            TransitionInfo transitionInfo = this.mInfo;
            if (transitionInfo == null || transitionInfo.getDebugId() < 0) {
                StringBuilder sb = new StringBuilder();
                IBinder iBinder = this.mToken;
                sb.append(iBinder != null ? iBinder.toString() : "mToken null");
                sb.append("@");
                sb.append(getTrack());
                return sb.toString();
            }
            return "(#" + this.mInfo.getDebugId() + ") " + this.mToken + "@" + getTrack();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class DarkWallpaperSettingsChangeObserver extends ContentObserver {
        public DarkWallpaperSettingsChangeObserver() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            TransitionAnimationUtil.updateDarkWallpaperState(Settings.Secure.getInt(Transitions.this.mContext.getContentResolver(), Transitions.DARK_WALLPAPER_SETTINGS_STATE, 0));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IShellTransitionsImpl extends IShellTransitions.Stub implements ExternalInterfaceBinder {
        private Transitions mTransitions;

        public IShellTransitionsImpl(Transitions transitions) {
            this.mTransitions = transitions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$getHomeTaskOverlayContainer$8(SurfaceControl[] surfaceControlArr, Transitions transitions) {
            surfaceControlArr[0] = transitions.getHomeTaskOverlayContainer();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$getOverviewOverlayContainer$5(SurfaceControl[] surfaceControlArr, int i, Transitions transitions) {
            surfaceControlArr[0] = transitions.getOverviewOverlayContainer(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$registerRemote$0(RemoteTransition remoteTransition, Transitions transitions) {
            transitions.mRemoteTransitionHandler.addFiltered(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$registerRemoteForTakeover$1(RemoteTransition remoteTransition, Transitions transitions) {
            transitions.mRemoteTransitionHandler.addFilteredForTakeover(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$registerRemoteTaskListener$9(IOplusTaskListener iOplusTaskListener, Transitions transitions) {
            ShellTaskOrganizer shellTaskOrganizer = transitions.mOrganizer;
            if (shellTaskOrganizer == null || iOplusTaskListener == null) {
                return;
            }
            shellTaskOrganizer.registerRemoteTaskListener(iOplusTaskListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$setFocusTransitionListener$4(IFocusTransitionListener iFocusTransitionListener, Transitions transitions) {
            transitions.mFocusTransitionObserver.setRemoteFocusTransitionListener(transitions, iFocusTransitionListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$setHomeTransitionListener$3(IHomeTransitionListener iHomeTransitionListener, int i, Transitions transitions) {
            transitions.mHomeTransitionObserver.setHomeTransitionListener(transitions, iHomeTransitionListener, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$unregisterRemote$2(RemoteTransition remoteTransition, Transitions transitions) {
            transitions.mRemoteTransitionHandler.removeFiltered(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$unregisterRemoteTaskListener$10(IOplusTaskListener iOplusTaskListener, Transitions transitions) {
            ShellTaskOrganizer shellTaskOrganizer = transitions.mOrganizer;
            if (shellTaskOrganizer == null || iOplusTaskListener == null) {
                return;
            }
            shellTaskOrganizer.unregisterRemoteTaskListener(iOplusTaskListener);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void forceCancelRecentsTransition() {
            TransitionLog.always("forceCancelRecentsTransition, callingPid: " + Binder.getCallingPid() + ", callingUid: " + Binder.getCallingUid() + ", caller: " + Debug.getCallers(5));
            executeRemoteCallWithTaskPermission(this.mTransitions, "forceCancelRecentsTransition", new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda0());
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public SurfaceControl getHomeTaskOverlayContainer() {
            SurfaceControl[] surfaceControlArr = new SurfaceControl[1];
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3(0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3.f$0 = surfaceControlArr;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "getHomeTaskOverlayContainer", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3, true);
            if (surfaceControlArr[0] == null) {
                StringBuilder sb = new StringBuilder("Null home task overlay surface, mTransitions=%s");
                sb.append(this.mTransitions != null);
                Log.wtf("WindowManagerShell", sb.toString());
            }
            return new SurfaceControl(surfaceControlArr[0], "Transitions.HomeOverlay");
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public SurfaceControl getOverviewOverlayContainer(int i) {
            SurfaceControl[] surfaceControlArr = new SurfaceControl[1];
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(1 == true ? 1 : 0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$0 = surfaceControlArr;
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "getOverviewOverlayContainer", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2, true);
            if (surfaceControlArr[0] == null) {
                StringBuilder sb = new StringBuilder("Null overview overlay surface, mTransitions=%s");
                sb.append(this.mTransitions != null);
                sb.append("displayId: ");
                sb.append(i);
                Log.wtf("WindowManagerShell", sb.toString());
            }
            return new SurfaceControl(surfaceControlArr[0], "Transitions.OverviewOverlay");
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public IBinder getShellApplyToken() {
            return SurfaceControl.Transaction.getDefaultApplyToken();
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mTransitions.mHomeTransitionObserver.invalidate(this.mTransitions);
            this.mTransitions = null;
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void notifyLauncherStateChange(int i, Bundle bundle) {
            TransitionLog.always("notifyLauncherStateChange event: " + i);
            AdaptiveSmoothShellAnimManager.getInstance().notifyLauncherStateChange(i, bundle);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9(1);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9.f$0 = i;
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9.f$1 = iOverviewOverlayLeashInvalidationCallback;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "registerOverviewOverlayLeashInvalidationListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9, false);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemote(@NonNull RemoteTransition remoteTransition) {
            AdaptiveSmoothShellAnimManager.getInstance().markUserIdTransition(remoteTransition);
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(1);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1.f$0 = remoteTransition;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "registerRemote", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemoteForTakeover(@NonNull RemoteTransition remoteTransition) {
            StringBuilder sb = new StringBuilder("registerRemoteForTakeover: callingPid:");
            sb.append(Binder.getCallingPid());
            sb.append(" callingUid:");
            sb.append(Binder.getCallingUid());
            sb.append(" ");
            sb.append(remoteTransition == null ? Debug.getCallers(10) : " ");
            Slog.i(Transitions.TAG, sb.toString());
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(2);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1.f$0 = remoteTransition;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "registerRemoteForTakeover", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5(0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5.f$0 = iOplusTaskListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "registerRemoteTaskListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void setFocusTransitionListener(IFocusTransitionListener iFocusTransitionListener) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3(1);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3.f$0 = iFocusTransitionListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "setFocusTransitionListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void setHomeTransitionListener(IHomeTransitionListener iHomeTransitionListener, int i) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2(0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$0 = iHomeTransitionListener;
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "setHomeTransitionListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9(0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9.f$0 = i;
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9.f$1 = iOverviewOverlayLeashInvalidationCallback;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "unregisterOverviewOverlayLeashInvalidationCallback", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda9, false);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterRemote(@NonNull RemoteTransition remoteTransition) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1(0);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1.f$0 = remoteTransition;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "unregisterRemote", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void unregisterRemoteTaskListener(@NonNull IOplusTaskListener iOplusTaskListener) {
            Transitions transitions = this.mTransitions;
            Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5 transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5 = new Transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5(1);
            transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5.f$0 = iOplusTaskListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(transitions, "unregisterRemoteTaskListener", transitions$IShellTransitionsImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.shared.IShellTransitions
        public void updateRemoteTransitionState(IBinder iBinder) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class MixpatchAnimationWrapper implements ITransitionAnimation {
        final SurfaceControl.Transaction mFinishT;
        final SurfaceControl.Transaction mStartT;
        final IBinder mTransition;
        TransitionInfo mInfo = null;
        ITransitionAnimation.IFinishedCallback mFinishCB = null;

        public MixpatchAnimationWrapper(@NonNull IBinder iBinder) {
            this.mStartT = Transitions.this.mTransactionPool.acquire();
            this.mFinishT = Transitions.this.mTransactionPool.acquire();
            this.mTransition = iBinder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$start$0(TransitionInfo.Change change) {
            return change.getContainer() == Transitions.this.mSleepOrKeyguardProxy;
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public DetachResult detach(@NonNull List<WindowContainerToken> list, @NonNull SurfaceControl.Transaction transaction) {
            ArrayList arrayList = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                WindowAnimationState windowAnimationState = new WindowAnimationState();
                arrayList.add(windowAnimationState);
                TransitionInfo.Change change = this.mInfo.getChange(list.get(i));
                if (change == null) {
                    Log.wtf(Transitions.TAG, "Trying to detach container that was never in animation");
                } else {
                    windowAnimationState.bounds = new RectF(change.getEndAbsBounds());
                    windowAnimationState.scale = 1.0f;
                    windowAnimationState.timestamp = System.currentTimeMillis();
                }
            }
            return new DetachResult(arrayList);
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public String getDebugName() {
            return "LegacyAnim";
        }

        @Override // com.android.wm.shell.transition.ITransitionAnimation
        public void start(@NonNull TransitionInfo transitionInfo, @NonNull List<WindowAnimationState> list, @NonNull ITransitionAnimation.IFinishedCallback iFinishedCallback) {
            this.mInfo = transitionInfo;
            this.mFinishCB = iFinishedCallback;
            Transitions.this.mMixpatchAnimations.add(this);
            List changes = transitionInfo.getChanges();
            Transitions$MixpatchAnimationWrapper$$ExternalSyntheticLambda0 transitions$MixpatchAnimationWrapper$$ExternalSyntheticLambda0 = new Transitions$MixpatchAnimationWrapper$$ExternalSyntheticLambda0();
            transitions$MixpatchAnimationWrapper$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            changes.removeIf(transitions$MixpatchAnimationWrapper$$ExternalSyntheticLambda0);
            Transitions.this.onTransitionReadyInner(this.mTransition, transitionInfo, this.mStartT, this.mFinishT);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class MixpatchLegacyPlanner implements ITransitionPlanner {

        @Nullable
        private final TransitionHandler mInterest;

        public MixpatchLegacyPlanner(@Nullable TransitionHandler transitionHandler) {
            this.mInterest = transitionHandler;
        }

        public static ActiveTransition ensureActive(@NonNull Transitions transitions, @NonNull IBinder iBinder) {
            int iFindByToken = Transitions.findByToken(transitions.mPendingTransitions, iBinder);
            if (iFindByToken >= 0) {
                return (ActiveTransition) transitions.mPendingTransitions.get(iFindByToken);
            }
            ActiveTransition activeTransition = new ActiveTransition(iBinder);
            transitions.mKnownTransitions.put(activeTransition.mToken, activeTransition);
            transitions.mPendingTransitions.add(activeTransition);
            return activeTransition;
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        @NonNull
        public String getDebugName() {
            return "LegacyDispatch";
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
            if (transitionInfo2.getChanges().isEmpty()) {
                int iFindByToken = Transitions.findByToken(Transitions.this.mPendingTransitions, iBinder);
                if (iFindByToken < 0) {
                    TransitionHandler transitionHandler = this.mInterest;
                    if (transitionHandler != null) {
                        transitionHandler.onTransitionConsumed(iBinder, true, transaction);
                        return;
                    }
                    return;
                }
                if (((ActiveTransition) Transitions.this.mPendingTransitions.get(iFindByToken)).mMixpatchWrapper == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Pending transition registered outside mixpatch");
                    return;
                }
            }
            ActiveTransition activeTransitionEnsureActive = ensureActive(Transitions.this, iBinder);
            if (activeTransitionEnsureActive.mMixpatchWrapper == null) {
                MixpatchAnimationWrapper mixpatchAnimationWrapper = Transitions.this.new MixpatchAnimationWrapper(iBinder);
                activeTransitionEnsureActive.mMixpatchWrapper = mixpatchAnimationWrapper;
                SurfaceControl.Transaction transaction2 = mixpatchAnimationWrapper.mStartT;
                activeTransitionEnsureActive.mStartT = transaction2;
                transaction2.merge(transaction);
            }
            for (int i = 0; i < transitionInfo2.getChanges().size(); i++) {
                animationPlan.setAnimation(((TransitionInfo.Change) transitionInfo2.getChanges().get(i)).getContainer(), activeTransitionEnsureActive.mMixpatchWrapper);
            }
            if (activeTransitionEnsureActive.mHandler == null) {
                activeTransitionEnsureActive.mHandler = this.mInterest;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class SettingsObserver extends ContentObserver {
        public SettingsObserver() {
            super(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onChange$0() {
            Transitions transitions = Transitions.this;
            transitions.dispatchAnimScaleSetting(transitions.mTransitionAnimationScaleSetting);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            Transitions transitions = Transitions.this;
            transitions.mTransitionAnimationScaleSetting = transitions.getTransitionAnimationScaleSetting();
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$$ExternalSyntheticLambda9 transitions$$ExternalSyntheticLambda9 = new Transitions$$ExternalSyntheticLambda9(1);
            transitions$$ExternalSyntheticLambda9.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$$ExternalSyntheticLambda9);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface TransitionFinishCallback {
        void onTransitionFinished(@Nullable WindowContainerTransaction windowContainerTransaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TransitionObserver {
        default void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
        }

        default void onTransitionMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
        }

        default void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        }

        default void onTransitionStarting(@NonNull IBinder iBinder) {
        }
    }

    static {
        boolean z = Build.IS_DEBUGGABLE;
        DEBUG_START_TRANSITION = z && SystemProperties.getBoolean("persist.wm.debug.start_shell_transition", false);
        DEBUG_FINISH_TRANSITION = z && SystemProperties.getBoolean("persist.wm.debug.finish_shell_transition", false);
        SHELL_TRANSITIONS_ROTATION = SystemProperties.getBoolean("persist.wm.debug.shell_transit_rotate", false);
        mDefaultTransitionContinueStates = new ConcurrentHashMap<>(1);
        mBackAnimContinueTransformations = new ConcurrentHashMap<>(1);
        mPendingInfos = new ConcurrentHashMap<>();
        mBackAnimContinueCornerRadiusMap = new ConcurrentHashMap<>();
    }

    public Transitions(@NonNull Context context, @NonNull ShellInit shellInit, @Nullable ShellCommandHandler shellCommandHandler, @NonNull ShellController shellController, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull TransactionPool transactionPool, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull ShellExecutor shellExecutor, @NonNull Handler handler, @NonNull ShellExecutor shellExecutor2, @NonNull TransitionLeashManager transitionLeashManager, @NonNull RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, @NonNull HomeTransitionObserver homeTransitionObserver, @NonNull FocusTransitionObserver focusTransitionObserver) {
        int i = 0;
        this.mImpl = new ShellTransitionImpl(this, i);
        this.mSleepHandler = new SleepHandler();
        ArrayList<TransitionHandler> arrayList = new ArrayList<>();
        this.mHandlers = arrayList;
        this.mObservers = new ArrayList<>();
        this.mRunWhenIdleQueue = new ArrayList<>();
        this.mCleanupSurfaces = new ArrayList<>();
        this.mTransitionAnimationScaleSetting = 1.0f;
        this.mDisableForceSync = false;
        this.mKnownTransitions = new ArrayMap<>();
        this.mPendingTransitions = new ArrayList<>();
        this.mReadyDuringSync = new ArrayList<>();
        this.mTracks = new ArrayList<>();
        this.mMixpatchLegacyPlanner = new MixpatchLegacyPlanner(null);
        this.mMixpatchLegacyPrePlanner = new MixpatchLegacyPrePlanner(this, i);
        this.mMixpatchAnimations = new ArrayList<>();
        this.mSleepOrKeyguardProxy = WindowContainerToken.createProxy("LegacySleepOrKG");
        this.mOrganizer = shellTaskOrganizer;
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        TransitionAnimationUtil.setAnimationThreadUx(shellExecutor);
        this.mAnimExecutor = shellExecutor2;
        this.mTransitionLeashManager = transitionLeashManager;
        this.mDisplayController = displayController;
        this.mPlayerImpl = new TransitionPlayerImpl(this, i);
        DefaultTransitionHandler defaultTransitionHandler = new DefaultTransitionHandler(context, shellInit, displayController, displayInsetsController, transactionPool, shellExecutor, handler, shellExecutor2, rootTaskDisplayAreaOrganizer, InteractionJankMonitor.getInstance());
        this.mDefaultTransitionHandler = defaultTransitionHandler;
        RemoteTransitionHandler remoteTransitionHandler = new RemoteTransitionHandler(shellExecutor, transitionLeashManager);
        this.mRemoteTransitionHandler = remoteTransitionHandler;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        arrayList.add(defaultTransitionHandler);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -6160073112438359978L, 0L, null);
        }
        arrayList.add(remoteTransitionHandler);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -2436748845961170270L, 0L, null);
        }
        Transitions$$ExternalSyntheticLambda9 transitions$$ExternalSyntheticLambda9 = new Transitions$$ExternalSyntheticLambda9(i);
        transitions$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(transitions$$ExternalSyntheticLambda9, this);
        this.mHomeTransitionObserver = homeTransitionObserver;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mTransactionPool = transactionPool;
        this.mTransitionTracer = new PerfettoTransitionTracer();
        AdaptiveSmoothShellAnimManager adaptiveSmoothShellAnimManager = AdaptiveSmoothShellAnimManager.getInstance();
        adaptiveSmoothShellAnimManager.setTransitions(this);
        adaptiveSmoothShellAnimManager.init(context, handler, displayController, shellExecutor, shellExecutor2, transactionPool);
        registerObserver(remoteTransitionHandler.getTransitionObserver());
        AdaptiveSmoothShellAnimManager.getInstance().getGcThreadInfo();
        OplusPanoramaWorkBranchAnimController.getInstance().setTransitions(this);
        this.mMixpatcher = null;
        this.mActivityPlanner = null;
        OplusFlexibleTaskRotationController.getInstance().initOnce(context, displayController, transactionPool, this);
    }

    private boolean areTracksIdle() {
        for (int i = 0; i < this.mTracks.size(); i++) {
            if (!this.mTracks.get(i).isIdle()) {
                return false;
            }
        }
        return true;
    }

    public static int calculateAnimLayer(@NonNull TransitionInfo.Change change, int i, int i2, int i3) {
        if (change == null) {
            Log.e(TAG, "calculateAnimLayer: change is null.");
            return -1;
        }
        int i4 = i2 + 1;
        boolean zIsOpeningType = TransitionUtil.isOpeningType(i3);
        boolean zIsClosingType = TransitionUtil.isClosingType(i3);
        int mode = change.getMode();
        if (mode == 1 || mode == 3) {
            if (!zIsOpeningType && zIsClosingType) {
                return i4 - i;
            }
        } else if (mode == 2 || mode == 4) {
            if (zIsOpeningType || change.hasFlags(2)) {
                return i4 - i;
            }
        } else if (zIsClosingType || TransitionUtil.isOrderOnly(change)) {
            return i4 - i;
        }
        return (i4 + i2) - i;
    }

    public static void clearBackAnimContinueStates(IBinder iBinder) {
        if (iBinder != null) {
            mBackAnimContinueTransformations.remove(iBinder);
            mDefaultTransitionContinueStates.remove(iBinder);
        }
        AdaptiveSmoothShellAnimManager.getInstance().setDefaultContinuous(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IShellTransitionsImpl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAnimScaleSetting(float f) {
        for (int size = this.mHandlers.size() - 1; size >= 0; size--) {
            this.mHandlers.get(size).setAnimScaleSetting(f);
        }
        TransitionMixpatcher transitionMixpatcher = this.mMixpatcher;
        if (transitionMixpatcher != null) {
            transitionMixpatcher.setAnimScaleSetting(f);
        }
    }

    private RequestResult dispatchRequestWithTracing(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo, @Nullable TransitionHandler transitionHandler) {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "dispatchRequest: " + transitTypeToString(transitionRequestInfo.getType()));
        }
        RequestResult requestResultDispatchRequest = dispatchRequest(iBinder, transitionRequestInfo, transitionHandler);
        if (zIsTagEnabled) {
            if (requestResultDispatchRequest != null) {
                Trace.instant(32L, requestResultDispatchRequest.mHandler.getClass().getSimpleName() + "#handleRequest handled " + transitTypeToString(transitionRequestInfo.getType()));
            }
            Trace.traceEnd(32L);
        }
        return requestResultDispatchRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(@NonNull PrintWriter printWriter, String str) {
        printWriter.println(str + TAG);
        String str2 = str + "  ";
        printWriter.println(str + "Handlers (ordered by priority):");
        for (int size = this.mHandlers.size() + (-1); size >= 0; size += -1) {
            TransitionHandler transitionHandler = this.mHandlers.get(size);
            printWriter.print(str2);
            printWriter.print(transitionHandler.getClass().getSimpleName());
            printWriter.println(" (" + Integer.toHexString(System.identityHashCode(transitionHandler)) + ")");
        }
        this.mRemoteTransitionHandler.dump(printWriter, str);
        printWriter.println(str + "Observers:");
        ArrayList<TransitionObserver> arrayList = this.mObservers;
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            TransitionObserver transitionObserver = arrayList.get(i);
            i++;
            printWriter.print(str2);
            printWriter.println(transitionObserver.getClass().getSimpleName());
        }
        printWriter.println(str + "Pending Transitions:");
        ArrayList<ActiveTransition> arrayList2 = this.mPendingTransitions;
        int size3 = arrayList2.size();
        int i2 = 0;
        while (true) {
            String simpleName = null;
            if (i2 >= size3) {
                break;
            }
            ActiveTransition activeTransition = arrayList2.get(i2);
            i2++;
            ActiveTransition activeTransition2 = activeTransition;
            printWriter.print(str2.concat("token="));
            printWriter.println(activeTransition2.mToken);
            printWriter.print(str2.concat("id="));
            TransitionInfo transitionInfo = activeTransition2.mInfo;
            printWriter.println(transitionInfo != null ? transitionInfo.getDebugId() : -1);
            printWriter.print(str2.concat("handler="));
            TransitionHandler transitionHandler2 = activeTransition2.mHandler;
            if (transitionHandler2 != null) {
                simpleName = transitionHandler2.getClass().getSimpleName();
            }
            printWriter.println(simpleName);
        }
        if (this.mPendingTransitions.isEmpty()) {
            printWriter.println(str2.concat(PersonalityData.NONE_LIVE_CLOCK));
        }
        printWriter.println(str + "Ready-during-sync Transitions:");
        ArrayList<ActiveTransition> arrayList3 = this.mReadyDuringSync;
        int size4 = arrayList3.size();
        int i3 = 0;
        while (i3 < size4) {
            ActiveTransition activeTransition3 = arrayList3.get(i3);
            i3++;
            ActiveTransition activeTransition4 = activeTransition3;
            printWriter.print(str2.concat("token="));
            printWriter.println(activeTransition4.mToken);
            printWriter.print(str2.concat("id="));
            TransitionInfo transitionInfo2 = activeTransition4.mInfo;
            printWriter.println(transitionInfo2 != null ? transitionInfo2.getDebugId() : -1);
            printWriter.print(str2.concat("handler="));
            TransitionHandler transitionHandler3 = activeTransition4.mHandler;
            printWriter.println(transitionHandler3 != null ? transitionHandler3.getClass().getSimpleName() : null);
        }
        if (this.mReadyDuringSync.isEmpty()) {
            printWriter.println(str2.concat(PersonalityData.NONE_LIVE_CLOCK));
        }
        printWriter.println(str + "Tracks:");
        for (int i4 = 0; i4 < this.mTracks.size(); i4++) {
            ActiveTransition activeTransition5 = this.mTracks.get(i4).mActiveTransition;
            printWriter.println(str2 + "Track #" + i4);
            printWriter.print(str2.concat("active="));
            printWriter.println(activeTransition5);
            if (activeTransition5 != null) {
                printWriter.print(str2.concat("hander="));
                printWriter.println(activeTransition5.mHandler);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int findByToken(ArrayList<ActiveTransition> arrayList, IBinder iBinder) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).mToken == iBinder) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: finishForSync, reason: merged with bridge method [inline-methods] */
    public void lambda$finishForSync$6(IBinder iBinder, int i, @Nullable ActiveTransition activeTransition) {
        if (!this.mKnownTransitions.containsKey(iBinder)) {
            Log.d(TAG, "finishForSleep: already played sync transition " + iBinder);
            return;
        }
        Track track = this.mTracks.get(i);
        if (activeTransition != null) {
            Track track2 = this.mTracks.get(activeTransition.getTrack());
            if (track2 != track) {
                Log.e(TAG, "finishForSleep: mismatched Tracks between forceFinish and logic " + activeTransition.getTrack() + " vs " + i);
            }
            if (track2.mActiveTransition == activeTransition) {
                Log.e(TAG, "Forcing transition to finish due to sync timeout: " + activeTransition);
                activeTransition.mAborted = true;
                if (activeTransition.mHandler != null) {
                    Log.i(TAG, "forceFinish.mHandler = " + activeTransition.mHandler);
                    activeTransition.mHandler.onTransitionConsumed(activeTransition.mToken, true, null);
                }
                TransitionHandler transitionHandler = activeTransition.mHandler;
                if ((transitionHandler instanceof DefaultTransitionHandler) || (transitionHandler instanceof FlexibleTaskTransitionHandler)) {
                    activeTransition.mReleaseSyncAnim = true;
                }
                lambda$playTransition$3(activeTransition.mToken, null);
            }
        }
        if (track.isIdle() || this.mReadyDuringSync.isEmpty()) {
            return;
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        TransitionInfo transitionInfo = new TransitionInfo(12, 0);
        while (track.mActiveTransition != null && !this.mReadyDuringSync.isEmpty()) {
            ActiveTransition activeTransition2 = track.mActiveTransition;
            ActiveTransition activeTransition3 = this.mReadyDuringSync.get(0);
            if (!activeTransition3.isSync()) {
                Log.e(TAG, "Somehow blocked on a non-sync transition? " + activeTransition3);
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8650312174245760311L, 0L, String.valueOf(activeTransition3), String.valueOf(activeTransition2));
            }
            TransitionHandler transitionHandler2 = activeTransition2.mHandler;
            if (transitionHandler2 != null) {
                transitionHandler2.mergeAnimation(activeTransition3.mToken, transitionInfo, transaction, transaction, activeTransition2.mToken, new Transitions$$ExternalSyntheticLambda2());
            } else {
                Log.e(TAG, "finishForSync, playing handler null, do not send mergeAnimation");
            }
            if (track.mActiveTransition == activeTransition2) {
                if (this.mDisableForceSync) {
                    return;
                }
                ShellExecutor shellExecutor = this.mMainExecutor;
                Transitions$$ExternalSyntheticLambda3 transitions$$ExternalSyntheticLambda3 = new Transitions$$ExternalSyntheticLambda3();
                transitions$$ExternalSyntheticLambda3.f$0 = this;
                transitions$$ExternalSyntheticLambda3.f$1 = iBinder;
                transitions$$ExternalSyntheticLambda3.f$2 = i;
                transitions$$ExternalSyntheticLambda3.f$3 = activeTransition2;
                VarHandle.storeStoreFence();
                shellExecutor.executeDelayed(transitions$$ExternalSyntheticLambda3, 120L);
                return;
            }
        }
    }

    private void finishMixWrapAnim(@NonNull IBinder iBinder, @Nullable SurfaceControl.Transaction transaction) {
        for (int size = this.mMixpatchAnimations.size() - 1; size >= 0; size--) {
            MixpatchAnimationWrapper mixpatchAnimationWrapper = this.mMixpatchAnimations.get(size);
            if (mixpatchAnimationWrapper.mTransition == iBinder) {
                mixpatchAnimationWrapper.mFinishCB.onFinished(transaction);
                this.mMixpatchAnimations.remove(size);
                return;
            }
        }
        Log.wtf(TAG, "Couldn't find mixpatch animation for " + iBinder);
    }

    public static ConcurrentHashMap<String, Float> getBackAnimContinueCornerRadiusMap() {
        return mBackAnimContinueCornerRadiusMap;
    }

    public static ArrayMap<Integer, Transformation> getBackAnimContinueTransformMap(IBinder iBinder) {
        ArrayMap<Integer, Transformation> orDefault;
        if (iBinder == null || (orDefault = mBackAnimContinueTransformations.getOrDefault(iBinder, null)) == null || orDefault.size() < 2) {
            return null;
        }
        return orDefault;
    }

    public static boolean getDefaultTransitionContinueState(IBinder iBinder) {
        if (iBinder == null) {
            return false;
        }
        ConcurrentHashMap<IBinder, Boolean> concurrentHashMap = mDefaultTransitionContinueStates;
        return !concurrentHashMap.isEmpty() && concurrentHashMap.getOrDefault(iBinder, Boolean.FALSE).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SurfaceControl getHomeTaskOverlayContainer() {
        return this.mOrganizer.getHomeTaskOverlayContainer();
    }

    private Track getOrCreateTrack(int i) {
        while (true) {
            int size = this.mTracks.size();
            ArrayList<Track> arrayList = this.mTracks;
            if (i < size) {
                return arrayList.get(i);
            }
            arrayList.add(new Track(0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public SurfaceControl getOverviewOverlayContainer(int i) {
        return this.mOrganizer.getOverviewOverlayContainer(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getTransitionAnimationScaleSetting() {
        return WindowManager.fixScale(Settings.Global.getFloat(this.mContext.getContentResolver(), "transition_animation_scale", this.mContext.getResources().getFloat(R.dimen.config_wallpaperMinScale)));
    }

    private boolean isAnimating() {
        return (this.mReadyDuringSync.isEmpty() && areTracksIdle()) ? false : true;
    }

    private boolean isIdle() {
        return this.mPendingTransitions.isEmpty() && !isAnimating();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$finishForSync$5(WindowContainerTransaction windowContainerTransaction) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processReadyQueue$1(ActiveTransition activeTransition, Track track, ActiveTransition activeTransition2, IBinder iBinder, IBinder iBinder2, WindowContainerTransaction windowContainerTransaction) {
        if (SharedReflectionHelper.getRemoteContinuous(windowContainerTransaction) && (activeTransition.mHandler instanceof RecentsTransitionHandler) && track.mActiveTransition == activeTransition2 && ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION) {
            AdaptiveSmoothShellAnimManager.getInstance().continueRecents(activeTransition2, activeTransition, this.mRecentsHandler, this.mOrganizer);
            track.mActiveTransition = null;
            processReadyQueue(track);
        } else {
            onMerged(iBinder, iBinder2);
            TransitionHandler transitionHandler = activeTransition.mHandler;
            if (transitionHandler instanceof TaskViewTransitions) {
                ((TaskViewTransitions) transitionHandler).removePendingWhenMerge(activeTransition.mToken);
            }
        }
    }

    private void onAbort(ActiveTransition activeTransition) {
        Track track = this.mTracks.get(activeTransition.getTrack());
        activeTransition.mAborted = true;
        this.mTransitionTracer.logAborted(activeTransition.mInfo.getDebugId());
        this.mRemoteTransitionHandler.abortPreReadyTransition(activeTransition.mToken, activeTransition.mInfo);
        AdaptiveSmoothShellAnimManager.getInstance().onBackAnimationAbort(activeTransition.mInfo);
        TransitionHandler transitionHandler = activeTransition.mHandler;
        if (transitionHandler != null) {
            transitionHandler.onTransitionConsumed(activeTransition.mToken, true, activeTransition.mFinishT);
        }
        OplusPipShellExt.getInstance().handleExitingPipOnTransitionAbort(activeTransition.mInfo);
        lambda$releaseSurfaces$4(activeTransition.mInfo);
        if (track.mReadyTransitions.size() <= 1) {
            processReadyQueue(track);
            return;
        }
        TransitionLog.always("There are already transitions waiting in the queue, so just return, readyTransitions:" + track.mReadyTransitions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onFinish, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$playTransition$3(IBinder iBinder, @Nullable WindowContainerTransaction windowContainerTransaction) {
        WindowContainerTransaction windowContainerTransaction2;
        SurfaceControl.Transaction transactionHookTransitionFinish;
        WindowContainerTransaction windowContainerTransaction3;
        ArrayList<ActiveTransition> arrayList;
        TransitionInfo transitionInfo;
        SurfaceControl.Transaction transaction;
        SurfaceControl.Transaction transaction2;
        AdaptiveSmoothShellAnimManager.getInstance().resetGcThreadPriority();
        this.mMainExecutor.assertCurrentThread();
        ActiveTransition activeTransition = this.mKnownTransitions.get(iBinder);
        if (activeTransition == null) {
            Log.e(TAG, "Trying to finish a non-existent transition: " + iBinder);
            return;
        }
        if (DEBUG_FINISH_TRANSITION) {
            TransitionHandler transitionHandler = activeTransition.mHandler;
            String name = transitionHandler != null ? transitionHandler.getClass().getName() : "null";
            StringBuilder sb = new StringBuilder("finishTransition: type=");
            sb.append(transitTypeToString(activeTransition.mInfo.getType()));
            sb.append(" wct=");
            windowContainerTransaction2 = windowContainerTransaction;
            sb.append(windowContainerTransaction2);
            sb.append(" handler=");
            sb.append(name);
            Log.d(TAG, sb.toString(), new Throwable());
        } else {
            windowContainerTransaction2 = windowContainerTransaction;
        }
        Track track = this.mTracks.get(activeTransition.getTrack());
        if (track == null || track.mActiveTransition != activeTransition) {
            Log.e(TAG, "Trying to finish a non-running transition. Either remote crashed or  a handler didn't properly deal with a merge. " + activeTransition, new RuntimeException());
            return;
        }
        track.mActiveTransition = null;
        for (int i = 0; i < this.mObservers.size(); i++) {
            this.mObservers.get(i).onTransitionFinished(activeTransition.mToken, activeTransition.mAborted);
        }
        TransitionLog.debug("Transition animation finished, aborted= " + activeTransition.mAborted + ", active= " + activeTransition + ", active.mMerged= " + activeTransition.mMerged);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5216177164274512366L, 3L, Boolean.valueOf(activeTransition.mAborted), String.valueOf(activeTransition));
        }
        SurfaceControl.Transaction transaction3 = activeTransition.mStartT;
        if (transaction3 != null) {
            transaction3.clear();
        }
        SurfaceControl.Transaction transaction4 = activeTransition.mFinishT;
        SurfaceControl.Transaction transaction5 = new SurfaceControl.Transaction();
        ActiveTransition tmpRemoteFromRecent = getTmpRemoteFromRecent(activeTransition);
        if (tmpRemoteFromRecent != null && (transaction2 = tmpRemoteFromRecent.mFinishT) != null) {
            ZoomUtil.updateFinishTransition(activeTransition.mHandler, transaction2, tmpRemoteFromRecent.mInfo);
            SurfaceControl.Transaction transaction6 = tmpRemoteFromRecent.mFinishT;
            AdaptiveSmoothShellAnimManager.getInstance().finishTmpRemoteTransition(activeTransition, tmpRemoteFromRecent, transaction6, transaction5, this.mRecentsHandler, windowContainerTransaction2, this.mObservers, this.mOrganizer);
            transaction6.merge(activeTransition.mFinishT);
            this.mKnownTransitions.remove(tmpRemoteFromRecent.mToken);
            transaction4 = transaction6;
        }
        if (activeTransition.mMerged != null) {
            transactionHookTransitionFinish = transaction4;
            int i2 = 0;
            windowContainerTransaction3 = windowContainerTransaction;
            while (i2 < activeTransition.mMerged.size()) {
                ActiveTransition activeTransition2 = activeTransition.mMerged.get(i2);
                SurfaceControl.Transaction transaction7 = activeTransition2.mStartT;
                if (transaction7 != null) {
                    if (transactionHookTransitionFinish == null) {
                        transactionHookTransitionFinish = transaction7;
                    } else {
                        transactionHookTransitionFinish.merge(transaction7);
                    }
                }
                SurfaceControl.Transaction transaction8 = activeTransition2.mFinishT;
                if (transaction8 != null) {
                    ZoomUtil.updateFinishTransition(activeTransition.mHandler, transaction8, activeTransition2.mInfo);
                    transaction = activeTransition2.mFinishT;
                    if (transactionHookTransitionFinish != null) {
                        transactionHookTransitionFinish.merge(transaction);
                        transaction = transactionHookTransitionFinish;
                    }
                } else {
                    transaction = transactionHookTransitionFinish;
                }
                if (activeTransition2.mInfo.getType() == 13) {
                    Log.d(TAG, "wct restoreBacknavi");
                    if (windowContainerTransaction3 == null) {
                        windowContainerTransaction3 = new WindowContainerTransaction();
                    }
                    windowContainerTransaction3.restoreBackNavi();
                }
                WindowContainerTransaction windowContainerTransaction4 = windowContainerTransaction3;
                SurfaceControl.Transaction transaction9 = transaction5;
                AdaptiveSmoothShellAnimManager.getInstance().updateMergeRemoteTask(activeTransition.mInfo, activeTransition2.mInfo, transaction, transaction9, windowContainerTransaction4);
                transaction5 = transaction9;
                i2++;
                transactionHookTransitionFinish = transaction;
                windowContainerTransaction3 = windowContainerTransaction4;
            }
        } else {
            transactionHookTransitionFinish = transaction4;
            windowContainerTransaction3 = windowContainerTransaction;
        }
        OplusPanoramaWorkBranchAnimController.getInstance().finalizeFlexibleTaskState(this, activeTransition.mInfo, transaction5, windowContainerTransaction3);
        SurfaceControl.Transaction transactionTakeDeferredRecentPanoramaFinishTransaction = OplusPanoramaWorkBranchAnimController.getInstance().takeDeferredRecentPanoramaFinishTransaction(activeTransition.mToken);
        if (transactionTakeDeferredRecentPanoramaFinishTransaction != null && transactionTakeDeferredRecentPanoramaFinishTransaction.mNativeObject != 0) {
            transaction5.merge(transactionTakeDeferredRecentPanoramaFinishTransaction);
            transactionTakeDeferredRecentPanoramaFinishTransaction.close();
        }
        transactionHookTransitionFinish.merge(transaction5);
        transaction5.close();
        if (AdaptiveSmoothShellAnimManager.getInstance().isRecentFinishToHome()) {
            AdaptiveSmoothShellAnimManager.getInstance().setRecentFinishToHome(false);
        }
        if (this.mMixpatchAnimations.isEmpty()) {
            transactionHookTransitionFinish = AdaptiveSmoothShellAnimManager.getInstance().hookTransitionFinish(activeTransition.mInfo, transactionHookTransitionFinish, !track.mReadyTransitions.isEmpty() ? track.mReadyTransitions.get(0) : null, windowContainerTransaction3, this.mOrganizer);
            AdaptiveSmoothShellAnimManager.getInstance().hookTransitionFinishForFlexibleMinimize(activeTransition, transactionHookTransitionFinish);
            transactionHookTransitionFinish.apply();
            TransitionLog.debug("Transition animation finished, fullFinish.apply, fullFinish=" + transactionHookTransitionFinish);
            releaseSurfaces(activeTransition.mInfo, activeTransition.mReleaseSyncAnim);
            AdaptiveSmoothShellAnimManager.getInstance().isLandScapeExitScene(activeTransition.mToken, activeTransition.mHandler, this.mOrganizer, this.mRemoteTransitionHandler, activeTransition.mInfo, this.mContext);
            OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 1);
            this.mOrganizer.finishTransition(activeTransition.mToken, windowContainerTransaction3);
        } else {
            finishMixWrapAnim(activeTransition.mToken, transactionHookTransitionFinish);
            if (windowContainerTransaction3 != null && !windowContainerTransaction3.isEmpty()) {
                this.mOrganizer.applyTransaction(windowContainerTransaction3);
                Log.w(TAG, "Applying finishWCT out-of-band for #" + activeTransition.mInfo.getDebugId());
            }
        }
        if (activeTransition.mMerged != null) {
            WindowContainerTransaction windowContainerTransactionFillupFinishWctForActiveMerged = OplusFlexibleTaskRotationController.getInstance().fillupFinishWctForActiveMerged(windowContainerTransaction3, null);
            int i3 = 0;
            while (true) {
                int size = activeTransition.mMerged.size();
                arrayList = activeTransition.mMerged;
                if (i3 >= size) {
                    break;
                }
                ActiveTransition activeTransition3 = arrayList.get(i3);
                if (this.mMixpatchAnimations.isEmpty()) {
                    TransitionHandler transitionHandler2 = activeTransition.mHandler;
                    if ((!(transitionHandler2 instanceof RecentsTransitionHandler) && (!(transitionHandler2 instanceof FlexibleTaskTransitionHandler) || !FlexibleUtils.FLEXIBLE_EX_CHANGE_V2 || !FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation())) || !ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION || (activeTransition3.mHandler instanceof RecentsTransitionHandler) || ((transitionInfo = activeTransition3.mInfo) != null && transitionInfo.getType() == 1107)) {
                        this.mOrganizer.finishTransition(activeTransition3.mToken, windowContainerTransactionFillupFinishWctForActiveMerged);
                    }
                    releaseSurfaces(activeTransition3.mInfo, activeTransition.mReleaseSyncAnim);
                } else {
                    finishMixWrapAnim(activeTransition3.mToken, transactionHookTransitionFinish);
                }
                this.mKnownTransitions.remove(activeTransition3.mToken);
                i3++;
            }
            arrayList.clear();
        }
        OplusUIFirstManager.getInstance().setBinderThreadUxFlag(-1, 0);
        this.mOrganizer.onTransitionFinish(activeTransition.mHandler instanceof RecentsTransitionHandler, activeTransition.mInfo.getDebugId(), activeTransition.mAborted);
        this.mKnownTransitions.remove(iBinder);
        processReadyQueue(track);
        OplusTransitionReflectionHelper.callGcDesupression();
        AdaptiveSmoothShellAnimManager.getInstance().deleteTimeoutPendingTransitions(this.mPendingTransitions, this.mKnownTransitions, isAnimating());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mOrganizer.shareTransactionQueue();
        ShellController shellController = this.mShellController;
        Transitions$$ExternalSyntheticLambda7 transitions$$ExternalSyntheticLambda7 = new Transitions$$ExternalSyntheticLambda7();
        transitions$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IShellTransitions.DESCRIPTOR, transitions$$ExternalSyntheticLambda7, this);
        ContentResolver contentResolver = this.mContext.getContentResolver();
        float transitionAnimationScaleSetting = getTransitionAnimationScaleSetting();
        this.mTransitionAnimationScaleSetting = transitionAnimationScaleSetting;
        dispatchAnimScaleSetting(transitionAnimationScaleSetting);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, new SettingsObserver());
        contentResolver.registerContentObserver(Settings.Secure.getUriFor(DARK_WALLPAPER_SETTINGS_STATE), false, new DarkWallpaperSettingsChangeObserver());
        TransitionAnimationUtil.updateDarkWallpaperState(Settings.Secure.getInt(this.mContext.getContentResolver(), DARK_WALLPAPER_SETTINGS_STATE, 0));
        this.mOrganizer.registerTransitionPlayer(this.mPlayerImpl);
        TransitionMetrics.getInstance();
        this.mShellCommandHandler.addCommandCallback("transitions", this, this);
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        Transitions$$ExternalSyntheticLambda8 transitions$$ExternalSyntheticLambda8 = new Transitions$$ExternalSyntheticLambda8();
        transitions$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(transitions$$ExternalSyntheticLambda8, this);
    }

    private void onMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
        int iIndexOf;
        this.mMainExecutor.assertCurrentThread();
        ActiveTransition activeTransition = this.mKnownTransitions.get(iBinder);
        if (activeTransition == null) {
            Log.e(TAG, "Merging into a non-existent transition: " + iBinder);
            return;
        }
        ActiveTransition activeTransition2 = this.mKnownTransitions.get(iBinder2);
        if (activeTransition2 == null) {
            Log.e(TAG, "Merging a non-existent transition: " + iBinder2);
            return;
        }
        if (activeTransition.getTrack() != activeTransition2.getTrack()) {
            throw new IllegalStateException("Can't merge across tracks: " + activeTransition2 + " into " + activeTransition);
        }
        Track track = this.mTracks.get(activeTransition.getTrack());
        boolean z = false;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7347095270847821413L, 0L, String.valueOf(activeTransition2), String.valueOf(activeTransition));
        }
        TransitionLog.always("Transition was merged: " + activeTransition2 + " into " + activeTransition);
        if (track.mReadyTransitions.isEmpty() || track.mReadyTransitions.get(0) != activeTransition2) {
            Log.e(TAG, "Merged transition out-of-order? " + activeTransition2);
            iIndexOf = track.mReadyTransitions.indexOf(activeTransition2);
            if (iIndexOf < 0) {
                Log.e(TAG, "Merged a transition that is no-longer queued? " + activeTransition2);
                return;
            }
        } else {
            iIndexOf = 0;
        }
        if (SystemProperties.getBoolean("persist.wm.enable.predictive.continuous", true) && activeTransition2.mInfo.getType() == 13) {
            Log.d(TAG, "merged.mInfo: " + activeTransition2.mInfo);
            ArrayList<TransitionHandler> arrayList = this.mHandlers;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                TransitionHandler transitionHandler = arrayList.get(i);
                i++;
                TransitionHandler transitionHandler2 = transitionHandler;
                if (transitionHandler2 instanceof BackAnimationController.BackTransitionHandler) {
                    ((BackAnimationController.BackTransitionHandler) transitionHandler2).cancelOpenTransition(activeTransition.mToken, iBinder2, this.mOrganizer);
                }
            }
        }
        try {
            track.mReadyTransitions.remove(iIndexOf);
        } catch (IndexOutOfBoundsException e) {
            Log.e(TAG, "mReadyTransitions remove error, e: " + e);
        }
        AdaptiveSmoothShellAnimManager.getInstance().restoreCompactActivityScaleIfNeeded(activeTransition, activeTransition2);
        if (activeTransition.mMerged == null) {
            activeTransition.mMerged = new ArrayList<>();
        }
        activeTransition.mMerged.add(activeTransition2);
        OplusFlexibleTaskRotationController.getInstance().onTransitionMergedBeforeConsumed(activeTransition, activeTransition2);
        TransitionHandler transitionHandler3 = activeTransition2.mHandler;
        if (transitionHandler3 != null && !activeTransition2.mAborted) {
            transitionHandler3.onTransitionConsumed(activeTransition2.mToken, false, activeTransition2.mFinishT);
        }
        for (int i2 = 0; i2 < this.mObservers.size(); i2++) {
            this.mObservers.get(i2).onTransitionMerged(activeTransition2.mToken, activeTransition.mToken);
        }
        this.mTransitionTracer.logMerged(activeTransition2.mInfo.getDebugId(), activeTransition.mInfo.getDebugId());
        TransitionHandler transitionHandler4 = activeTransition.mHandler;
        if ((transitionHandler4 instanceof RecentsTransitionHandler) || ((transitionHandler4 instanceof FlexibleTaskTransitionHandler) && FlexibleUtils.isSupportFlexibleExchangeContinuousAnimation())) {
            z = true;
        }
        AdaptiveSmoothShellAnimManager.getInstance().notifyTransitionMerged(activeTransition.mToken, activeTransition2.mToken, z, this.mOrganizer);
        processReadyQueue(track);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTransitionReadyInner(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        transitionInfo.setUnreleasedWarningCallSiteForAllSurfaces("Transitions.onTransitionReady");
        int size = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 1354476626241269833L, 1L, Long.valueOf(transitionInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(transitionInfo.toString("    ")));
        }
        int iFindByToken = findByToken(this.mPendingTransitions, iBinder);
        TransitionLog.debug("onTransitionReady, info: " + transitionInfo + ", mPendingTransitions: " + this.mPendingTransitions);
        if (iFindByToken < 0) {
            ActiveTransition activeTransition = this.mKnownTransitions.get(iBinder);
            if (activeTransition == null) {
                StringBuilder sbM = TileLifecycleManager$$ExternalSyntheticOutline0.m(iBinder, "Got transitionReady for non-pending transition ", ". expecting one of ");
                sbM.append(Arrays.toString(this.mPendingTransitions.stream().map(new Transitions$$ExternalSyntheticLambda1()).toArray()));
                Log.wtf(TAG, sbM.toString());
                ActiveTransition activeTransition2 = new ActiveTransition(iBinder);
                this.mKnownTransitions.put(iBinder, activeTransition2);
                this.mPendingTransitions.add(activeTransition2);
                size = this.mPendingTransitions.size() - 1;
            } else {
                if (activeTransition.mInfo != null) {
                    Log.e(TAG, "Got duplicate transitionReady for " + iBinder);
                    transaction.apply();
                    SurfaceControl.Transaction transaction3 = activeTransition.mFinishT;
                    if (transaction3 != null) {
                        transaction3.merge(transaction2);
                        return;
                    } else {
                        activeTransition.mFinishT = transaction2;
                        return;
                    }
                }
                TransitionLog.always("onTransitionReady for timed-out pending transition, dispatch it: " + iBinder);
                activeTransition.mStartTime = System.currentTimeMillis();
                this.mPendingTransitions.add(0, activeTransition);
            }
        } else {
            size = iFindByToken;
        }
        ActiveTransition activeTransitionRemove = this.mPendingTransitions.remove(size);
        activeTransitionRemove.mInfo = transitionInfo;
        activeTransitionRemove.mStartT = transaction;
        activeTransitionRemove.mFinishT = transaction2;
        if (size > 0) {
            Log.i(TAG, "Transition might be ready out-of-order " + size + " for " + activeTransitionRemove + ". This is ok if it's on a different track.");
        }
        AdaptiveSmoothShellAnimManager.getInstance().notifyLauncherStartActivity(transitionInfo, this.mOrganizer, iBinder, this.mRemoteTransitionHandler);
        forceAbortReadyDuringSyncIfNeed(activeTransitionRemove);
        if (this.mReadyDuringSync.isEmpty()) {
            dispatchReady(activeTransitionRemove);
            return;
        }
        TransitionLog.always("onTransitionReady abort, for readyDuringSync not empty, active:" + activeTransitionRemove + ", readyDuringSync:" + this.mReadyDuringSync);
        this.mReadyDuringSync.add(activeTransitionRemove);
    }

    private void playTransition(@NonNull ActiveTransition activeTransition) {
        int i = 0;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7933815964243868580L, 0L, String.valueOf(activeTransition));
        }
        IBinder iBinder = activeTransition.mToken;
        for (int i2 = 0; i2 < this.mObservers.size(); i2++) {
            this.mObservers.get(i2).onTransitionStarting(iBinder);
        }
        setupAnimHierarchy(activeTransition.mInfo, activeTransition.mStartT, activeTransition);
        TransitionHandler transitionHandler = activeTransition.mHandler;
        if (transitionHandler != null) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5057565356781286066L, 0L, String.valueOf(transitionHandler));
            }
            TransitionHandler transitionHandler2 = activeTransition.mHandler;
            TransitionInfo transitionInfo = activeTransition.mInfo;
            SurfaceControl.Transaction transaction = activeTransition.mStartT;
            SurfaceControl.Transaction transaction2 = activeTransition.mFinishT;
            Transitions$$ExternalSyntheticLambda4 transitions$$ExternalSyntheticLambda4 = new Transitions$$ExternalSyntheticLambda4(i);
            transitions$$ExternalSyntheticLambda4.f$0 = this;
            transitions$$ExternalSyntheticLambda4.f$1 = iBinder;
            VarHandle.storeStoreFence();
            boolean zStartAnimation = transitionHandler2.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitions$$ExternalSyntheticLambda4);
            TransitionLog.always("playTransition, active.mHandler: " + activeTransition.mHandler + ", consumed: " + zStartAnimation);
            if (zStartAnimation) {
                if (activeTransition.mHandler instanceof RecentsTransitionHandler) {
                    ArrayList<TransitionHandler> arrayList = this.mHandlers;
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        TransitionHandler transitionHandler3 = arrayList.get(i3);
                        i3++;
                        TransitionHandler transitionHandler4 = transitionHandler3;
                        if (transitionHandler4 instanceof BackAnimationController.BackTransitionHandler) {
                            ((BackAnimationController.BackTransitionHandler) transitionHandler4).notifyRecentsTransitionPlaying(activeTransition.mInfo.getTrack());
                        }
                    }
                }
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 2542068187878801251L, 0L, null);
                }
                this.mTransitionTracer.logDispatched(activeTransition.mInfo.getDebugId(), activeTransition.mHandler);
                if (Trace.isTagEnabled(32L)) {
                    Trace.instant(32L, activeTransition.mHandler.getClass().getSimpleName() + "#startAnimation animated " + transitTypeToString(activeTransition.mInfo.getType()));
                    return;
                }
                return;
            }
        }
        TransitionInfo transitionInfo2 = activeTransition.mInfo;
        SurfaceControl.Transaction transaction3 = activeTransition.mStartT;
        SurfaceControl.Transaction transaction4 = activeTransition.mFinishT;
        Transitions$$ExternalSyntheticLambda4 transitions$$ExternalSyntheticLambda42 = new Transitions$$ExternalSyntheticLambda4(1);
        transitions$$ExternalSyntheticLambda42.f$0 = this;
        transitions$$ExternalSyntheticLambda42.f$1 = iBinder;
        VarHandle.storeStoreFence();
        activeTransition.mHandler = dispatchTransition(iBinder, transitionInfo2, transaction3, transaction4, transitions$$ExternalSyntheticLambda42, activeTransition.mHandler);
    }

    private void playTransitionWithTracing(@NonNull ActiveTransition activeTransition) {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "playTransition: " + transitTypeToString(activeTransition.mInfo.getType()));
        }
        playTransition(activeTransition);
        if (zIsTagEnabled) {
            Trace.traceEnd(32L);
        }
    }

    public static void recordReleaseSurfaces(@NonNull ArrayList<SurfaceControl> arrayList, @NonNull List<TransitionInfo.Change> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            TransitionInfo.Change change = list.get(size);
            SurfaceControl leash = change.getLeash();
            if (leash.isValid()) {
                arrayList.add(leash);
            }
            SurfaceControl snapshot = change.getSnapshot();
            if (snapshot != null && snapshot.isValid()) {
                arrayList.add(snapshot);
            }
            SurfaceControl topCompatActivityLeash = change.getTopCompatActivityLeash();
            if (topCompatActivityLeash != null && topCompatActivityLeash.isValid()) {
                arrayList.add(topCompatActivityLeash);
            }
        }
    }

    private void releaseCleanupSurfaces() {
        int size = this.mCleanupSurfaces.size();
        if (size == 0) {
            return;
        }
        while (true) {
            size--;
            ArrayList<SurfaceControl> arrayList = this.mCleanupSurfaces;
            if (size < 0) {
                arrayList.clear();
                return;
            }
            arrayList.get(size).release();
        }
    }

    private void releaseSurfaces(@Nullable TransitionInfo transitionInfo, boolean z) {
        if (!z || transitionInfo == null) {
            lambda$releaseSurfaces$4(transitionInfo);
            return;
        }
        Log.d(TAG, " post to anim thread releaseSurfaces for sync transition#" + transitionInfo.getDebugId());
        ShellExecutor shellExecutor = this.mAnimExecutor;
        Transitions$$ExternalSyntheticLambda6 transitions$$ExternalSyntheticLambda6 = new Transitions$$ExternalSyntheticLambda6(0);
        transitions$$ExternalSyntheticLambda6.f$0 = this;
        transitions$$ExternalSyntheticLambda6.f$1 = transitionInfo;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(transitions$$ExternalSyntheticLambda6, 1000L);
    }

    public static void saveBackAnimContinueCornerRadiusMap(ConcurrentHashMap<String, Float> concurrentHashMap) {
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        ConcurrentHashMap<String, Float> concurrentHashMap2 = mBackAnimContinueCornerRadiusMap;
        concurrentHashMap2.clear();
        concurrentHashMap2.putAll(concurrentHashMap);
    }

    public static void saveBackAnimContinueTransformMap(IBinder iBinder, ArrayMap<Integer, Transformation> arrayMap) {
        if (iBinder == null || arrayMap == null) {
            return;
        }
        ConcurrentHashMap<IBinder, ArrayMap<Integer, Transformation>> concurrentHashMap = mBackAnimContinueTransformations;
        concurrentHashMap.clear();
        concurrentHashMap.put(iBinder, arrayMap);
    }

    public static void saveDefaultTransitionContinueState(IBinder iBinder, boolean z) {
        if (iBinder != null) {
            ConcurrentHashMap<IBinder, Boolean> concurrentHashMap = mDefaultTransitionContinueStates;
            concurrentHashMap.clear();
            concurrentHashMap.put(iBinder, Boolean.valueOf(z));
        }
    }

    public static void setRunningRemoteTransitionDelegate(IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        try {
            ActivityTaskManager.getService().setRunningRemoteTransitionDelegate(iBinder);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        } catch (SecurityException unused) {
            Log.e(TAG, "Unable to boost animation process. This should only happen during unit tests");
        }
    }

    private static void setupAnimHierarchy(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, ActiveTransition activeTransition) {
        TransitionInfo.Change change;
        boolean z;
        if (AdaptiveSmoothShellAnimManager.getInstance().isRemoteContinuous() || AdaptiveSmoothShellAnimManager.getInstance().isDefaultContinuous()) {
            TransitionLog.always("remote continuous, setupAnimHierarchy return");
            return;
        }
        for (int i = 0; i < transitionInfo.getRootCount(); i++) {
            transaction.show(transitionInfo.getRoot(i).getLeash());
        }
        ArraySet<Integer> arraySetCollectSkipSetPositionTaskIds = OplusFlexibleTaskRotationController.getInstance().collectSkipSetPositionTaskIds();
        int fixRotationFlexibleTaskCount = OplusFlexibleTaskRotationController.getInstance().getFixRotationFlexibleTaskCount(transitionInfo, activeTransition);
        int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1);
        while (iM >= 0) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
            boolean zNotReparentLeashOnSetupHierarchy = AdaptiveSmoothShellAnimManager.getInstance().notReparentLeashOnSetupHierarchy(transitionInfo, change2.getLeash(), TransitionUtil.getRootFor(change2, transitionInfo).getLeash(), change2, activeTransition);
            boolean z2 = (arraySetCollectSkipSetPositionTaskIds == null || change2.getTaskInfo() == null || !arraySetCollectSkipSetPositionTaskIds.contains(Integer.valueOf(change2.getTaskInfo().taskId))) ? false : true;
            if (zNotReparentLeashOnSetupHierarchy || z2) {
                change = change2;
                z = true;
            } else {
                change = change2;
                z = false;
            }
            int i2 = fixRotationFlexibleTaskCount;
            int i3 = iM;
            TransitionUtil.setUpSurface(change, transitionInfo, i3, transaction, z, i2);
            iM = i3 - 1;
            fixRotationFlexibleTaskCount = i2;
        }
    }

    @VisibleForTesting
    public static void setupStartState(@NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, ActiveTransition activeTransition) {
        SurfaceControl.Transaction transaction3;
        if (AdaptiveSmoothShellAnimManager.getInstance().isRemoteContinuous() || AdaptiveSmoothShellAnimManager.getInstance().isDefaultContinuous()) {
            TransitionLog.always("remote continuous, setupStartState return");
            return;
        }
        OplusPanoramaWorkBranchAnimController.getInstance().initFlexibleTaskMatrix4x4ForRotation(transaction, transitionInfo);
        new SparseBooleanArray();
        boolean zSkipSetupStartState4FixRotationFlexibleChange = OplusFlexibleTaskRotationController.getInstance().skipSetupStartState4FixRotationFlexibleChange(transitionInfo, transaction, activeTransition);
        int i = 0;
        while (i < transitionInfo.getChanges().size()) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
            if (change.hasFlags(65792)) {
                transaction3 = transaction;
            } else {
                SurfaceControl leash = change.getLeash();
                int mode = change.getMode();
                if (mode == 3) {
                    if (!OplusPanoramaWorkBranchAnimController.getInstance().skipSetPosition(change, transitionInfo, activeTransition, 1)) {
                        transaction.setPosition(leash, change.getEndRelOffset().x, change.getEndRelOffset().y);
                    }
                    if (change.getActivityTransitionInfo() == null) {
                        transaction.setWindowCrop(leash, change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
                    }
                }
                if (TransitionInfo.isIndependent(change, transitionInfo)) {
                    boolean zIsOpeningType = TransitionUtil.isOpeningType(transitionInfo.getType());
                    if (mode == 1 || mode == 3) {
                        if (AdaptiveSmoothShellAnimManager.getInstance().shouldShowOpeningSurface(change, transitionInfo)) {
                            transaction.show(leash);
                        }
                        float fAdjustScaleForChange = OplusPanoramaWorkBranchAnimController.getInstance().adjustScaleForChange(transitionInfo, change, activeTransition.mToken);
                        transaction3 = transaction;
                        transaction3.setMatrix(leash, fAdjustScaleForChange, 0.0f, 0.0f, fAdjustScaleForChange);
                        if (zIsOpeningType && (change.getFlags() & 8) == 0 && !AdaptiveSmoothShellAnimManager.getInstance().shouldAvoidSetAlpha(transitionInfo, change, activeTransition)) {
                            transaction3.setAlpha(leash, 0.0f);
                        }
                        transaction2.show(leash);
                    } else if (mode == 2 || mode == 4) {
                        OplusActivityEmbeddingAnimationRunner.getInstance().setWindowCrop(transaction, transitionInfo, change);
                        if (AdaptiveSmoothShellAnimManager.getInstance().shouldHideSurface(change)) {
                            transaction2.hide(leash);
                        }
                    } else if ((zIsOpeningType || AdaptiveSmoothShellAnimManager.getInstance().hookIsOpening(transitionInfo, change)) && mode == 6) {
                        transaction.show(leash);
                        AdaptiveSmoothShellAnimManager.getInstance().showLeashOnFinishIfNeed(transaction2, change);
                        transaction2.show(leash);
                    } else if ((transitionInfo.getType() == 2 || AdaptiveSmoothShellAnimManager.getInstance().needShowLeash(transitionInfo)) && mode == 6 && change.getTaskInfo() != null && change.getTaskInfo().getActivityType() == 2 && change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE)) {
                        transaction.show(leash);
                        transaction2.show(leash);
                    }
                } else if (mode == 1 || mode == 3 || mode == 6) {
                    transaction.show(leash);
                    if (!OplusPanoramaWorkBranchAnimController.getInstance().shouldSkipSetMatrix(transitionInfo, change) && !OplusFlexibleTaskRotationController.getInstance().skipSetMatrix4Change(zSkipSetupStartState4FixRotationFlexibleChange, change)) {
                        transaction.setMatrix(leash, 1.0f, 0.0f, 0.0f, 1.0f);
                    }
                    float alpha = FlexibleSeekBarManager.getInstance().getAlpha(change.getTaskInfo());
                    if (!OplusPanoramaWorkBranchAnimController.getInstance().skipRotationChangeSetAlphaIfNeed(transitionInfo, change) && !OplusFlexibleTaskRotationController.getInstance().skipRotationChangeSetAlphaIfNeed(change, alpha)) {
                        transaction.setAlpha(leash, alpha);
                    }
                    transaction.setPosition(leash, change.getEndRelOffset().x, change.getEndRelOffset().y);
                    if (change.getActivityTransitionInfo() == null) {
                        transaction.setWindowCrop(leash, change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
                    }
                }
                transaction3 = transaction;
            }
            i++;
            transaction = transaction3;
        }
    }

    public static String transitTypeToString(int i) {
        String strTransitTypeToString;
        if (i < 1000) {
            return WindowManager.transitTypeToString(i);
        }
        if (i == 1024) {
            strTransitTypeToString = "CONVERT_TO_BUBBLE";
        } else if (i != 1025) {
            switch (i) {
                case 1001:
                    strTransitTypeToString = "EXIT_PIP";
                    break;
                case 1002:
                    strTransitTypeToString = "EXIT_PIP_TO_SPLIT";
                    break;
                case 1003:
                    strTransitTypeToString = "REMOVE_PIP";
                    break;
                case 1004:
                    strTransitTypeToString = "SPLIT_SCREEN_PAIR_OPEN";
                    break;
                case 1005:
                    strTransitTypeToString = "SPLIT_SCREEN_OPEN_TO_SIDE";
                    break;
                case 1006:
                    strTransitTypeToString = "SPLIT_DISMISS_SNAP";
                    break;
                case 1007:
                    strTransitTypeToString = "SPLIT_DISMISS";
                    break;
                case 1008:
                    strTransitTypeToString = "MAXIMIZE";
                    break;
                case 1009:
                    strTransitTypeToString = "RESTORE_FROM_MAXIMIZE";
                    break;
                default:
                    switch (i) {
                        case TRANSIT_PIP_BOUNDS_CHANGE /* 1016 */:
                            strTransitTypeToString = "PIP_BOUNDS_CHANGE";
                            break;
                        case TRANSIT_TASK_FRAGMENT_DRAG_RESIZE /* 1017 */:
                            strTransitTypeToString = "TASK_FRAGMENT_DRAG_RESIZE";
                            break;
                        case TRANSIT_SPLIT_PASSTHROUGH /* 1018 */:
                            strTransitTypeToString = "SPLIT_PASSTHROUGH";
                            break;
                        case 1019:
                            strTransitTypeToString = "CLEANUP_PIP_EXIT";
                            break;
                        case 1020:
                            strTransitTypeToString = "MINIMIZE";
                            break;
                        case TRANSIT_START_RECENTS_TRANSITION /* 1021 */:
                            strTransitTypeToString = "START_RECENTS_TRANSITION";
                            break;
                        case TRANSIT_END_RECENTS_TRANSITION /* 1022 */:
                            strTransitTypeToString = "END_RECENTS_TRANSITION";
                            break;
                        default:
                            strTransitTypeToString = "";
                            break;
                    }
            }
        } else {
            strTransitTypeToString = "BUBBLE_CONVERT_FLOATING_TO_BAR";
        }
        if (strTransitTypeToString.isEmpty()) {
            strTransitTypeToString = DesktopModeTransitionTypes.transitTypeToString(Integer.valueOf(i));
        }
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(strTransitTypeToString, "(FIRST_CUSTOM+");
        sbM16m.append(i - 1000);
        sbM16m.append(")");
        return sbM16m.toString();
    }

    public void addHandler(@NonNull TransitionHandler transitionHandler) {
        if (this.mHandlers.isEmpty()) {
            a$$ExternalSyntheticBUOutline0.m("Unexpected handler added prior to initialization, please use ShellInit callbacks to ensure proper ordering");
            return;
        }
        this.mHandlers.add(transitionHandler);
        transitionHandler.setAnimScaleSetting(this.mTransitionAnimationScaleSetting);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6809365603763764620L, 0L, transitionHandler.getClass().getSimpleName());
        }
    }

    public void addPlanner(@NonNull ITransitionPlanner iTransitionPlanner) {
    }

    public ShellTransitions asRemoteTransitions() {
        return this.mImpl;
    }

    public boolean dispatchReady(ActiveTransition activeTransition) {
        ActiveTransition activeTransition2;
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionInfo transitionInfo = activeTransition.mInfo;
        Track orCreateTrack = getOrCreateTrack(transitionInfo.getTrack());
        TransitionLog.always("dispatchReady, active:" + activeTransition + ", isSync=" + activeTransition.isSync() + ", track:" + orCreateTrack);
        if ((transitionInfo.getType() == 12 || activeTransition.isSync()) && !AdaptiveSmoothShellAnimManager.getInstance().skipFinishForSync(orCreateTrack.mActiveTransition, transitionInfo)) {
            this.mReadyDuringSync.add(0, activeTransition);
            boolean z = false;
            for (int i = 0; i < this.mTracks.size(); i++) {
                if (!this.mTracks.get(i).isIdle()) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7942742606586919691L, 1L, Long.valueOf(i));
                    }
                    lambda$finishForSync$6(activeTransition.mToken, i, null);
                    z = true;
                }
            }
            if (z) {
                return false;
            }
            this.mReadyDuringSync.remove(activeTransition);
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null && DesktopWallpaperActivity.isWallpaperTask(change.getTaskInfo())) {
                change.setFlags(change.getFlags() | 268435456);
            }
        }
        orCreateTrack.mReadyTransitions.add(activeTransition);
        for (int i2 = 0; i2 < this.mObservers.size(); i2++) {
            boolean zIsTagEnabled = Trace.isTagEnabled(32L);
            if (zIsTagEnabled) {
                Trace.traceBegin(32L, this.mObservers.get(i2).getClass().getSimpleName() + "#onTransitionReady: " + transitTypeToString(transitionInfo.getType()));
            }
            try {
                this.mObservers.get(i2).onTransitionReady(activeTransition.mToken, transitionInfo, activeTransition.mStartT, activeTransition.mFinishT);
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
            } catch (IndexOutOfBoundsException e) {
                TransitionLog.e(e, "dispatching transition ready error");
                onAbort(activeTransition);
                if (zIsTagEnabled) {
                    Trace.traceEnd(32L);
                }
                return true;
            }
        }
        if (transitionInfo.getRootCount() == 0 && !KeyguardTransitionHandler.handles(transitionInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 3980123572601110375L, 0L, String.valueOf(activeTransition));
            }
            onAbort(activeTransition);
            return true;
        }
        if (AdaptiveSmoothShellAnimManager.getInstance().abortTransitionIfNeeded(activeTransition, orCreateTrack.mActiveTransition, this)) {
            TransitionLog.debug("abort transition = " + activeTransition);
            onAbort(activeTransition);
            return true;
        }
        int size = transitionInfo.getChanges().size();
        boolean z2 = size > 0;
        boolean z3 = false;
        boolean zHasFlags = false;
        int i3 = 0;
        boolean z4 = false;
        for (int i4 = size - 1; i4 >= 0; i4--) {
            TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(i4);
            z3 |= change2.getTaskInfo() != null;
            zHasFlags |= change2.hasFlags(8);
            if (change2.hasAllFlags(278528) || change2.hasAllFlags(16896)) {
                i3++;
            }
            if (change2.hasFlags(32768)) {
                if (change2.hasAllFlags(294912)) {
                    transitionInfo.getChanges().remove(i4);
                }
            } else {
                z2 = false;
            }
            if (change2.getTaskInfo() != null && change2.getTaskInfo().getWindowingMode() == 100) {
                z4 = true;
            }
        }
        if (((!z3 && ((zHasFlags || i3 == size) && size >= 1)) || ((transitionInfo.getType() == 4 || transitionInfo.getType() == 3) && z2)) && !AdaptiveSmoothShellAnimManager.getInstance().ignoreAbort(transitionInfo)) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -8508011197847096775L, 0L, String.valueOf(activeTransition));
            }
            onAbort(activeTransition);
            return true;
        }
        if (transitionInfo.getChanges().size() == 1 && (activeTransition2 = orCreateTrack.mActiveTransition) != null && (activeTransition2.mHandler instanceof RecentsTransitionHandler)) {
            TransitionInfo.Change change3 = (TransitionInfo.Change) transitionInfo.getChanges().get(0);
            if ((TransitionUtil.isOpeningType(change3.getMode()) || TransitionUtil.isOrderOnly(change3)) && (taskInfo = change3.getTaskInfo()) != null && taskInfo.topActivityType == 2) {
                Log.d(TAG, " May return to recents, non-visible home anim so try abort!");
                onAbort(activeTransition);
                return true;
            }
        }
        TransitionInfo transitionInfo2 = activeTransition.mInfo;
        if (z4) {
            ZoomUtil.setupZoomStartState(transitionInfo2, activeTransition.mStartT, activeTransition.mFinishT, this.mOrganizer);
        } else {
            setupStartState(transitionInfo2, activeTransition.mStartT, activeTransition.mFinishT, activeTransition);
        }
        if (orCreateTrack.mReadyTransitions.size() <= 1) {
            processReadyQueue(orCreateTrack);
            return true;
        }
        if (orCreateTrack.mReadyTransitions.size() < 30) {
            TransitionLog.always("dispatchReady, There are already transitions waiting in the queue, so just return, mReadyTransitions" + orCreateTrack.mReadyTransitions);
            return true;
        }
        Log.d(TAG, " still active transition " + orCreateTrack.mActiveTransition);
        for (int i5 = 0; i5 < orCreateTrack.mReadyTransitions.size(); i5++) {
            Log.d(TAG, " waiting in the queue:" + orCreateTrack.mReadyTransitions.get(i5));
        }
        a$$ExternalSyntheticBUOutline0.m("Too much readying transitions pending!!!");
        return false;
    }

    public RequestResult dispatchRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo, @Nullable TransitionHandler transitionHandler) {
        RequestResult requestResultHandleRequestOnly;
        for (int size = this.mHandlers.size() - 1; size >= 0; size--) {
            if (this.mHandlers.get(size) != transitionHandler && (requestResultHandleRequestOnly = this.mHandlers.get(size).handleRequestOnly(iBinder, transitionRequestInfo)) != null) {
                return requestResultHandleRequestOnly;
            }
        }
        return null;
    }

    public TransitionHandler dispatchTransition(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TransitionFinishCallback transitionFinishCallback, @Nullable TransitionHandler transitionHandler) {
        for (int size = this.mHandlers.size() - 1; size >= 0; size--) {
            if (this.mHandlers.get(size) != transitionHandler) {
                boolean zStartAnimation = this.mHandlers.get(size).startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
                TransitionLog.debug("dispatchTransition, mHandler: " + this.mHandlers.get(size) + ", consumed: " + zStartAnimation);
                if (zStartAnimation) {
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                        ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5292399587644158186L, 0L, String.valueOf(this.mHandlers.get(size)));
                    }
                    TransitionLog.always("dispatchTransition, animated mHandler: " + this.mHandlers.get(size));
                    this.mTransitionTracer.logDispatched(transitionInfo.getDebugId(), this.mHandlers.get(size));
                    if (Trace.isTagEnabled(32L)) {
                        Trace.instant(32L, this.mHandlers.get(size).getClass().getSimpleName() + "#startAnimation animated " + transitTypeToString(transitionInfo.getType()));
                    }
                    return this.mHandlers.get(size);
                }
            } else if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8716556112614799549L, 0L, String.valueOf(this.mHandlers.get(size)));
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$1("This shouldn't happen, maybe the default handler is broken.");
        return null;
    }

    public void forceAbortLegacyReadyIfNeed(ActiveTransition activeTransition, Track track) {
        if (!ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION || track.mReadyTransitions.isEmpty() || activeTransition == null) {
            return;
        }
        ActiveTransition activeTransition2 = track.mReadyTransitions.get(0);
        if (activeTransition2.getTrack() == activeTransition.getTrack() && activeTransition.getTrack() == 10) {
            ActiveTransition activeTransition3 = track.mActiveTransition;
            TransitionLog.always("forceAbortLegacyReadyIfNeed track=" + track + ", playing=" + activeTransition3 + ", legacyReady=" + activeTransition2 + ", active=" + activeTransition + ", readyTransitions=" + track.mReadyTransitions + ", mPendingTransitions=" + this.mPendingTransitions);
            if (activeTransition3 == null || !(activeTransition.mHandler instanceof RecentsTransitionHandler)) {
                return;
            }
            TransitionLog.always("force finish playing=" + activeTransition3);
            lambda$playTransition$3(activeTransition3.mToken, null);
        }
    }

    public void forceAbortReadyDuringSyncIfNeed(ActiveTransition activeTransition) {
        if (!ShellContinuousTransitionUtils.ENABLE_ADAPTIVE_SMOOTH_ANIM_TRANSITION || this.mReadyDuringSync.isEmpty() || activeTransition == null) {
            return;
        }
        ActiveTransition activeTransition2 = this.mReadyDuringSync.get(0);
        if (activeTransition2.getTrack() == activeTransition.getTrack() && activeTransition.getTrack() == 10) {
            TransitionLog.always("forceAbortReadyDuringSyncIfNeed , playing=" + this.mTracks.get(activeTransition2.getTrack()).mActiveTransition + ", duringSync=" + activeTransition2 + ", active=" + activeTransition + ", mReadyDuringSync=" + this.mReadyDuringSync + ", mPendingTransitions=" + this.mPendingTransitions);
            if (activeTransition.mHandler instanceof RecentsTransitionHandler) {
                TransitionLog.always("force clear and abort ReadyDuringSync:" + this.mReadyDuringSync);
                this.mReadyDuringSync.clear();
                onAbort(activeTransition2);
            }
        }
    }

    public void forceCancelRecentsTransition() throws Resources.NotFoundException {
        TransitionLog.always("forceCancelRecentsTransition mTracks = " + this.mTracks);
        for (int i = 0; i < this.mTracks.size(); i++) {
            Track track = this.mTracks.get(i);
            ActiveTransition activeTransition = track.mActiveTransition;
            if (activeTransition != null) {
                TransitionHandler transitionHandler = activeTransition.mHandler;
                if (transitionHandler instanceof RecentsTransitionHandler) {
                    ((RecentsTransitionHandler) transitionHandler).forceCancelAll();
                }
            }
            for (int i2 = 0; i2 < track.mReadyTransitions.size(); i2++) {
                ActiveTransition activeTransition2 = track.mReadyTransitions.get(i2);
                if (activeTransition2 != null && (activeTransition2.mHandler instanceof RecentsTransitionHandler)) {
                    track.mReadyTransitions.remove(activeTransition2);
                    ((RecentsTransitionHandler) activeTransition2.mHandler).forceCancelAll();
                }
            }
        }
    }

    public ActiveTransition getActiveTransition(int i) {
        Track track;
        if (i < 0 || this.mTracks.isEmpty() || (track = this.mTracks.get(i)) == null) {
            return null;
        }
        return track.mActiveTransition;
    }

    public ShellExecutor getAnimExecutor() {
        return this.mAnimExecutor;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Nullable
    public TransitionHandler getHandlerForTakeover(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
        ArrayList<TransitionHandler> arrayList = this.mHandlers;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TransitionHandler transitionHandler = arrayList.get(i);
            i++;
            TransitionHandler handlerForTakeover = transitionHandler.getHandlerForTakeover(iBinder, transitionInfo);
            if (handlerForTakeover != null) {
                return handlerForTakeover;
            }
        }
        return null;
    }

    public ArrayMap<IBinder, ActiveTransition> getKnownTransitions() {
        return this.mKnownTransitions;
    }

    public TransitionLeashManager getLeashManager() {
        return this.mTransitionLeashManager;
    }

    public ShellExecutor getMainExecutor() {
        return this.mMainExecutor;
    }

    public ConcurrentHashMap<IBinder, TransitionInfo> getPendingInfos() {
        return mPendingInfos;
    }

    public ArrayList<ActiveTransition> getPendingTransitions() {
        return this.mPendingTransitions;
    }

    public ActiveTransition getPlayingRecents() {
        for (int i = 0; i < this.mTracks.size(); i++) {
            ActiveTransition activeTransition = this.mTracks.get(i).mActiveTransition;
            if (activeTransition != null && (activeTransition.mHandler instanceof RecentsTransitionHandler)) {
                return activeTransition;
            }
        }
        return null;
    }

    public ArrayList<ActiveTransition> getPlayingTransitions() {
        ArrayList<ActiveTransition> arrayList = new ArrayList<>();
        for (int i = 0; i < this.mTracks.size(); i++) {
            ActiveTransition activeTransition = this.mTracks.get(i).mActiveTransition;
            if (activeTransition != null) {
                arrayList.add(activeTransition);
            }
        }
        return arrayList;
    }

    public RecentsTransitionHandler getRecentsTransitionHandler() {
        return this.mRecentsHandler;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public RemoteTransitionHandler getRemoteTransitionHandler() {
        return this.mRemoteTransitionHandler;
    }

    public ShellTaskOrganizer getShellTaskOrganizer() {
        return this.mOrganizer;
    }

    public ActiveTransition getTmpRemoteFromRecent(ActiveTransition activeTransition) {
        RecentsTransitionHandler recentsTransitionHandler;
        if (activeTransition == null || (recentsTransitionHandler = this.mRecentsHandler) == null || recentsTransitionHandler.getRecentController(activeTransition.mToken) == null) {
            return null;
        }
        return this.mRecentsHandler.getRecentController(activeTransition.mToken).getTmpRemote();
    }

    public boolean isOpenFromRecentsSlide(IBinder iBinder) {
        ActiveTransition activeTransition = this.mKnownTransitions.get(iBinder);
        return activeTransition != null && ShellContinuousTransitionUtils.isStartFromRecentsSlide(activeTransition.mInfo);
    }

    public boolean isRemoteOpenRequestedFrom(IBinder iBinder, String str) {
        RemoteTransition remoteTransition;
        ArrayMap<IBinder, RemoteTransition> requestedRemotes = this.mRemoteTransitionHandler.getRequestedRemotes();
        if (requestedRemotes == null || (remoteTransition = requestedRemotes.get(iBinder)) == null || !str.equals(remoteTransition.getDebugName())) {
            return false;
        }
        TransitionLog.always("Transition: " + iBinder + " isRemoteOpenRequestedFrom " + str);
        return true;
    }

    public boolean isTransitionAnimating() {
        return isAnimating();
    }

    public boolean isTransitionsIdle() {
        return this.mPendingTransitions.isEmpty() && !isAnimating();
    }

    public boolean matchesRemoteFilter(TransitionInfo transitionInfo) {
        ArrayList<Pair<TransitionFilter, RemoteTransition>> arrayList = this.mRemoteTransitionHandler.mFilters;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Pair<TransitionFilter, RemoteTransition> pair = arrayList.get(i);
            i++;
            if (((TransitionFilter) pair.first).matches(transitionInfo)) {
                return true;
            }
        }
        return false;
    }

    public ActiveTransition nextReadyTransition(int i) {
        Track track;
        if (i >= this.mTracks.size() || (track = this.mTracks.get(i)) == null || track.mReadyTransitions.isEmpty()) {
            return null;
        }
        return track.mReadyTransitions.get(0);
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public boolean onShellCommand(String[] strArr, PrintWriter printWriter) {
        if (OplusShellDynamicLogConfig.doDump(printWriter, strArr)) {
            return true;
        }
        if (strArr.length == 0) {
            printShellCommandHelp(printWriter, "");
            return false;
        }
        String str = strArr[0];
        str.hashCode();
        if (str.equals("tracing")) {
            printWriter.println("Command not supported. Use the Perfetto command instead to start and stop this trace instead.");
            return false;
        }
        printWriter.println("Invalid command: " + strArr[0]);
        printShellCommandHelp(printWriter, "");
        return false;
    }

    public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        mPendingInfos.remove(iBinder);
        if (AdaptiveSmoothShellAnimManager.getInstance().wmsAbortedTransition(iBinder, transitionInfo, this.mPendingTransitions)) {
            this.mKnownTransitions.remove(iBinder);
        } else {
            AdaptiveSmoothShellAnimManager.getInstance().setGcThreadPriority();
            onTransitionReadyInner(iBinder, transitionInfo, transaction, transaction2);
        }
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public void printShellCommandHelp(PrintWriter printWriter, String str) {
    }

    public void processReadyQueue(Track track) {
        ActiveTransition activeTransition;
        int i = 0;
        if (!track.mReadyTransitions.isEmpty()) {
            ActiveTransition activeTransition2 = track.mReadyTransitions.get(0);
            if (SharedReflectionHelper.getIsMergedWithPredictive(activeTransition2.mInfo) && activeTransition2.mInfo.getType() == 13 && (activeTransition = track.mActiveTransition) != null) {
                if (isRemoteOpenRequestedFrom(activeTransition.mToken, "QuickstepLaunch")) {
                    if (!TransitionAnimationUtil.hasSameTaskIdOrMatchInfo(activeTransition.mInfo, activeTransition2.mInfo)) {
                        AdaptiveSmoothShellAnimManager.getInstance().resetSurfacePositionForAnimationLeash(activeTransition2.mStartT, activeTransition2.mInfo);
                    }
                } else if (!(activeTransition.mHandler instanceof RecentsTransitionHandler)) {
                    AdaptiveSmoothShellAnimManager.getInstance().resetSurfacePositionForAnimationLeash(activeTransition2.mStartT, activeTransition2.mInfo);
                }
            }
            ActiveTransition activeTransition3 = track.mActiveTransition;
            if (activeTransition3 == null) {
                track.mReadyTransitions.remove(0);
                track.mActiveTransition = activeTransition2;
                if (!activeTransition2.mAborted) {
                    playTransitionWithTracing(activeTransition2);
                    AdaptiveSmoothShellAnimManager.getInstance().hookProcessReady();
                    processReadyQueue(track);
                    return;
                } else {
                    SurfaceControl.Transaction transaction = activeTransition2.mStartT;
                    if (transaction != null) {
                        transaction.apply();
                    }
                    AdaptiveSmoothShellAnimManager.getInstance().resetBackTransitionHandler(activeTransition2);
                    OplusFlexibleTaskRotationController.getInstance().handleFlexibleRotationOnAbortIfNeed(activeTransition2);
                    lambda$playTransition$3(activeTransition2.mToken, null);
                    return;
                }
            }
            IBinder iBinder = activeTransition3.mToken;
            IBinder iBinder2 = activeTransition2.mToken;
            if (activeTransition2.mAborted) {
                AdaptiveSmoothShellAnimManager.getInstance().applyStartTransactionOnAbortIfNeed(activeTransition3, activeTransition2);
                OplusFlexibleTaskRotationController.getInstance().handleFlexibleRotationOnAbortIfNeed(activeTransition2);
                onMerged(iBinder, iBinder2);
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8857561493841984889L, 0L, String.valueOf(activeTransition2), String.valueOf(activeTransition3));
            }
            if (activeTransition3.mHandler == null) {
                Log.e(TAG, "processReadyQueue, playing handler null, do not send mergeAnimation");
                return;
            }
            this.mTransitionTracer.logMergeRequested(activeTransition2.mInfo.getDebugId(), activeTransition3.mInfo.getDebugId());
            TransitionHandler transitionHandler = activeTransition3.mHandler;
            IBinder iBinder3 = activeTransition2.mToken;
            TransitionInfo transitionInfo = activeTransition2.mInfo;
            SurfaceControl.Transaction transaction2 = activeTransition2.mStartT;
            SurfaceControl.Transaction transaction3 = activeTransition2.mFinishT;
            IBinder iBinder4 = activeTransition3.mToken;
            Transitions$$ExternalSyntheticLambda0 transitions$$ExternalSyntheticLambda0 = new Transitions$$ExternalSyntheticLambda0();
            transitions$$ExternalSyntheticLambda0.f$0 = this;
            transitions$$ExternalSyntheticLambda0.f$1 = activeTransition2;
            transitions$$ExternalSyntheticLambda0.f$2 = track;
            transitions$$ExternalSyntheticLambda0.f$3 = activeTransition3;
            transitions$$ExternalSyntheticLambda0.f$4 = iBinder;
            transitions$$ExternalSyntheticLambda0.f$5 = iBinder2;
            VarHandle.storeStoreFence();
            transitionHandler.mergeAnimation(iBinder3, transitionInfo, transaction2, transaction3, iBinder4, transitions$$ExternalSyntheticLambda0);
            return;
        }
        if (track.mActiveTransition != null) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, -1071245984949193362L, 1L, Long.valueOf(this.mTracks.indexOf(track)));
        }
        if (!areTracksIdle()) {
            return;
        }
        if (!this.mReadyDuringSync.isEmpty()) {
            while (!this.mReadyDuringSync.isEmpty() && dispatchReady(this.mReadyDuringSync.remove(0))) {
            }
            return;
        }
        if (!this.mPendingTransitions.isEmpty()) {
            return;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 5665710760068723116L, 0L, null);
        }
        this.mKnownTransitions.clear();
        while (true) {
            int size = this.mRunWhenIdleQueue.size();
            ArrayList<Runnable> arrayList = this.mRunWhenIdleQueue;
            if (i >= size) {
                arrayList.clear();
                releaseCleanupSurfaces();
                return;
            } else {
                arrayList.get(i).run();
                i++;
            }
        }
    }

    public void registerObserver(@NonNull TransitionObserver transitionObserver) {
        this.mObservers.add(transitionObserver);
    }

    public void registerOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        this.mOrganizer.registerOverviewOverlayLeashInvalidationCallback(i, iOverviewOverlayLeashInvalidationCallback);
    }

    public void registerRemote(@NonNull RemoteTransition remoteTransition) {
        this.mRemoteTransitionHandler.addFiltered(remoteTransition);
    }

    public void registerRemoteForTakeover(@NonNull RemoteTransition remoteTransition) {
        StringBuilder sb = new StringBuilder("registerRemoteForTakeover: callingPid:");
        sb.append(Binder.getCallingPid());
        sb.append(" callingUid:");
        sb.append(Binder.getCallingUid());
        sb.append(" ");
        sb.append(remoteTransition == null ? Debug.getCallers(10) : " ");
        Slog.i(TAG, sb.toString());
        this.mRemoteTransitionHandler.addFilteredForTakeover(remoteTransition);
    }

    public void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
        this.mOrganizer.removeStartingWindow(startingWindowRemovalInfo);
    }

    @VisibleForTesting
    public void replaceDefaultHandlerForTest(TransitionHandler transitionHandler) {
        this.mHandlers.set(0, transitionHandler);
    }

    public void requestStartTransition(@NonNull IBinder iBinder, @Nullable TransitionRequestInfo transitionRequestInfo) {
        WindowContainerTransaction windowContainerTransaction;
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 319134872409225255L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()), String.valueOf(iBinder), String.valueOf(transitionRequestInfo));
        }
        if (iBinder == null) {
            Gson$$ExternalSyntheticBUOutline0.m(transitionRequestInfo, "Null transitionToken specified for request=");
            return;
        }
        if (this.mKnownTransitions.containsKey(iBinder)) {
            Internal$$ExternalSyntheticBUOutline0.m(iBinder, "Transition already started ");
            return;
        }
        ActiveTransition activeTransition = new ActiveTransition(iBinder);
        if (transitionRequestInfo.getType() == 12) {
            this.mSleepHandler.handleRequestOnly(iBinder, transitionRequestInfo);
            activeTransition.mHandler = this.mSleepHandler;
            windowContainerTransaction = null;
        } else {
            RequestResult requestResultDispatchRequestWithTracing = dispatchRequestWithTracing(iBinder, transitionRequestInfo, null);
            if (requestResultDispatchRequestWithTracing != null) {
                activeTransition.mHandler = requestResultDispatchRequestWithTracing.mHandler;
                activeTransition.mInterestedPlanners = requestResultDispatchRequestWithTracing.mInterest;
                windowContainerTransaction = requestResultDispatchRequestWithTracing.mWct;
                TransitionLog.debug("requestStartTransition, wct != null, active.mHandler: " + activeTransition.mHandler);
                if (activeTransition.mHandler != null && ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8651619095650909722L, 1L, Long.valueOf(transitionRequestInfo.getDebugId()), activeTransition.mHandler.getClass().getSimpleName());
                }
            } else {
                windowContainerTransaction = null;
            }
            if (transitionRequestInfo.getDisplayChanges() != null) {
                List displayChanges = transitionRequestInfo.getDisplayChanges();
                for (int i = 0; i < displayChanges.size(); i++) {
                    TransitionRequestInfo.DisplayChange displayChange = (TransitionRequestInfo.DisplayChange) displayChanges.get(i);
                    if (displayChange.getStartRotation() != displayChange.getEndRotation() || (displayChange.getStartAbsBounds() != null && !displayChange.getStartAbsBounds().equals(displayChange.getEndAbsBounds()))) {
                        if (windowContainerTransaction == null) {
                            windowContainerTransaction = new WindowContainerTransaction();
                        }
                        WindowContainerTransaction windowContainerTransaction2 = windowContainerTransaction;
                        this.mDisplayController.onDisplayChangeRequested(windowContainerTransaction2, displayChange.getDisplayId(), displayChange.getStartAbsBounds(), displayChange.getEndAbsBounds(), displayChange.getStartRotation(), displayChange.getEndRotation(), displayChange.getEndInsetsState(), displayChange.getEndDisplayAreaInfo());
                        windowContainerTransaction = windowContainerTransaction2;
                    }
                }
            }
        }
        if ((transitionRequestInfo.getType() == 8 || (transitionRequestInfo.getFlags() & 4096) != 0) && transitionRequestInfo.getTriggerTask() != null && transitionRequestInfo.getTriggerTask().getWindowingMode() == 5) {
            if (windowContainerTransaction == null) {
                windowContainerTransaction = new WindowContainerTransaction();
            }
            windowContainerTransaction.setWindowingMode(transitionRequestInfo.getTriggerTask().token, 1);
            windowContainerTransaction.setBounds(transitionRequestInfo.getTriggerTask().token, (Rect) null);
        }
        this.mKnownTransitions.put(iBinder, activeTransition);
        try {
            this.mOrganizer.startTransition(iBinder, windowContainerTransaction);
            this.mPendingTransitions.add(0, activeTransition);
            TransitionLog.debug("shell requestStartTransition, active:" + activeTransition + ", mPendingTransitions:" + this.mPendingTransitions);
        } catch (Exception e) {
            TransitionLog.e(e, "requestStartTransition, core startTransition exception");
        }
    }

    public void runOnIdle(Runnable runnable) {
        if (isIdle()) {
            runnable.run();
        } else {
            this.mRunWhenIdleQueue.add(runnable);
        }
    }

    public void setBackAnimTransitionHandler(BackAnimationController.BackTransitionHandler backTransitionHandler) {
        this.mDefaultTransitionHandler.setBackAnimTransitionHandler(backTransitionHandler);
    }

    public void setDisableForceSyncForTest(boolean z) {
        this.mDisableForceSync = z;
    }

    public void setRecentsTransitionHandler(RecentsTransitionHandler recentsTransitionHandler) {
        this.mRecentsHandler = recentsTransitionHandler;
        this.mRemoteTransitionHandler.setRecentsTransitionHandler(recentsTransitionHandler);
    }

    public IBinder startTransition(int i, @NonNull WindowContainerTransaction windowContainerTransaction, @Nullable TransitionHandler transitionHandler) {
        this.mMainExecutor.assertCurrentThread();
        if (i < 0) {
            Path$$ExternalSyntheticBUOutline0.m(ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Invalid transition type provided (", "), type must be > 0"));
            return null;
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 4018922785617165231L, 0L, String.valueOf(transitTypeToString(i)), String.valueOf(windowContainerTransaction), String.valueOf(transitionHandler));
        }
        if (DEBUG_START_TRANSITION) {
            StringBuilder sb = new StringBuilder("startTransition: type=");
            sb.append(transitTypeToString(i));
            sb.append(" wct=");
            sb.append(windowContainerTransaction);
            sb.append(" handler=");
            sb.append(transitionHandler != null ? transitionHandler.getClass().getName() : null);
            Log.d(TAG, sb.toString(), new Throwable());
        }
        ActiveTransition activeTransition = new ActiveTransition(this.mOrganizer.startNewTransition(i, windowContainerTransaction));
        activeTransition.mHandler = transitionHandler;
        TransitionLog.always("requestStartTransition by WMShell, startNewTransition type: " + i + ", handler: " + transitionHandler + ", active: " + activeTransition + ", mPendingTransitions: " + this.mPendingTransitions);
        if ((activeTransition.mHandler instanceof RecentsTransitionHandler) && activeTransition.mToken == null) {
            return null;
        }
        this.mKnownTransitions.put(activeTransition.mToken, activeTransition);
        this.mPendingTransitions.add(activeTransition);
        return activeTransition.mToken;
    }

    public void unregisterObserver(@NonNull TransitionObserver transitionObserver) {
        this.mObservers.remove(transitionObserver);
    }

    public void unregisterOverviewOverlayLeashInvalidationCallback(int i, IOverviewOverlayLeashInvalidationCallback iOverviewOverlayLeashInvalidationCallback) {
        this.mOrganizer.unregisterOverviewOverlayLeashInvalidationCallback(i, iOverviewOverlayLeashInvalidationCallback);
    }

    public void unregisterRemote(@NonNull RemoteTransition remoteTransition) {
        this.mRemoteTransitionHandler.removeFiltered(remoteTransition);
    }

    public void updateRemoteTransitionState(IBinder iBinder) {
        if (iBinder != null) {
            AdaptiveSmoothShellAnimManager.getInstance().updateRemoteTransitionState(iBinder, 2);
            TransitionLog.always("update Remote transiton: " + iBinder + " state SHELL_ANIM_STATE_FINISH");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    class MixpatchLegacyPrePlanner implements ITransitionPlanner {
        private MixpatchLegacyPrePlanner() {
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public String getDebugName() {
            return "LegacyPreDispatch";
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
            if (transitionInfo2.getType() == 12 || (transitionInfo2.getFlags() & 2097152) != 0 || KeyguardTransitionHandler.handles(transitionInfo2) || TransitionUtil.isDreamTransition(transitionInfo2)) {
                MixpatchAnimationWrapper mixpatchAnimationWrapper = Transitions.this.new MixpatchAnimationWrapper(iBinder);
                TransitionInfo.Change change = new TransitionInfo.Change(Transitions.this.mSleepOrKeyguardProxy, new SurfaceControl.Builder().setName("SleepKeyguardProxy").build());
                transitionInfo2.addChange(change);
                animationPlan.setAnimation(change.getContainer(), mixpatchAnimationWrapper);
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                    ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7998841128379035898L, 1L, Long.valueOf(transitionInfo2.getDebugId()));
                }
                ActiveTransition activeTransitionEnsureActive = MixpatchLegacyPlanner.ensureActive(Transitions.this, iBinder);
                activeTransitionEnsureActive.mMixpatchWrapper = mixpatchAnimationWrapper;
                SurfaceControl.Transaction transaction2 = mixpatchAnimationWrapper.mStartT;
                activeTransitionEnsureActive.mStartT = transaction2;
                transaction2.merge(transaction);
            }
        }

        public /* synthetic */ MixpatchLegacyPrePlanner(Transitions transitions, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @ExternalThread
    /* loaded from: classes4.dex */
    class ShellTransitionImpl implements ShellTransitions {
        private ShellTransitionImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerRemote$0(RemoteTransition remoteTransition) {
            Transitions.this.mRemoteTransitionHandler.addFiltered(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerRemoteForTakeover$1(RemoteTransition remoteTransition) {
            Transitions.this.mRemoteTransitionHandler.addFilteredForTakeover(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setFocusTransitionListener$3(FocusTransitionListener focusTransitionListener, Executor executor) {
            Transitions.this.mFocusTransitionObserver.setLocalFocusTransitionListener(focusTransitionListener, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unregisterRemote$2(RemoteTransition remoteTransition) {
            Transitions.this.mRemoteTransitionHandler.removeFiltered(remoteTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$unsetFocusTransitionListener$4(FocusTransitionListener focusTransitionListener) {
            Transitions.this.mFocusTransitionObserver.unsetLocalFocusTransitionListener(focusTransitionListener);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void forceCancelRecentsTransition() {
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void notifyLauncherStateChange(int i, Bundle bundle) {
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void registerRemote(@NonNull RemoteTransition remoteTransition) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(2);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$1 = remoteTransition;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void registerRemoteForTakeover(@NonNull RemoteTransition remoteTransition) {
            StringBuilder sb = new StringBuilder("registerRemoteForTakeover: callingPid:");
            sb.append(Binder.getCallingPid());
            sb.append(" callingUid:");
            sb.append(Binder.getCallingUid());
            sb.append(" ");
            sb.append(remoteTransition == null ? Debug.getCallers(10) : " ");
            Slog.i(Transitions.TAG, sb.toString());
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(0);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$1 = remoteTransition;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void registerRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void setFocusTransitionListener(FocusTransitionListener focusTransitionListener, Executor executor) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1(0);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$1 = focusTransitionListener;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$2 = executor;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void unregisterRemote(@NonNull RemoteTransition remoteTransition) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 transitions$ShellTransitionImpl$$ExternalSyntheticLambda0 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda0(1);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda0.f$1 = remoteTransition;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void unregisterRemoteTaskListener(IOplusTaskListener iOplusTaskListener) {
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void unsetFocusTransitionListener(FocusTransitionListener focusTransitionListener) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$$ExternalSyntheticLambda6 transitions$$ExternalSyntheticLambda6 = new Transitions$$ExternalSyntheticLambda6(1);
            transitions$$ExternalSyntheticLambda6.f$0 = this;
            transitions$$ExternalSyntheticLambda6.f$1 = focusTransitionListener;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.shared.ShellTransitions
        public void updateRemoteTransitionState(IBinder iBinder) {
        }

        public /* synthetic */ ShellTransitionImpl(Transitions transitions, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface TransitionHandler {
        @Nullable
        default TransitionHandler getHandlerForTakeover(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo) {
            return null;
        }

        @Nullable
        @Deprecated
        default WindowContainerTransaction handleRequest(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
            throw new UnsupportedOperationException("Must implement either handleRequestOnly (preferred) or handleRequest (deprecated)");
        }

        @Nullable
        default RequestResult handleRequestOnly(@NonNull IBinder iBinder, @NonNull TransitionRequestInfo transitionRequestInfo) {
            WindowContainerTransaction windowContainerTransactionHandleRequest = handleRequest(iBinder, transitionRequestInfo);
            if (windowContainerTransactionHandleRequest == null) {
                return null;
            }
            return new RequestResult(windowContainerTransactionHandleRequest, this);
        }

        default void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull IBinder iBinder2, @NonNull TransitionFinishCallback transitionFinishCallback) {
            mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, transitionFinishCallback);
        }

        default void onTransitionConsumed(@NonNull IBinder iBinder, boolean z, @Nullable SurfaceControl.Transaction transaction) {
        }

        default void setAnimScaleSetting(float f) {
        }

        boolean startAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TransitionFinishCallback transitionFinishCallback);

        default boolean startAnimation(@NonNull IBinder iBinder, @Nullable TransitionInfo transitionInfo, @NonNull TransitionDispatchState transitionDispatchState, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2, @NonNull TransitionFinishCallback transitionFinishCallback) {
            if (transitionInfo != null) {
                return startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
            }
            return false;
        }

        default boolean takeOverAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull TransitionFinishCallback transitionFinishCallback, @NonNull WindowAnimationState[] windowAnimationStateArr) {
            return false;
        }

        default void updateFinishT(IBinder iBinder, SurfaceControl.Transaction transaction) {
        }

        @Deprecated
        default void mergeAnimation(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull IBinder iBinder2, @NonNull TransitionFinishCallback transitionFinishCallback) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TransitionPlayerImpl extends ITransitionPlayer.Stub {
        private TransitionPlayerImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enterZoomFromRecent$3(Bundle bundle, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2) {
            ActiveTransition playingRecents;
            RecentsTransitionHandler.RecentsController zoomFinishRecentsController = AdaptiveSmoothShellAnimManager.getInstance().getZoomFinishRecentsController(bundle, Transitions.this.mRecentsHandler);
            if (zoomFinishRecentsController == null && (playingRecents = Transitions.this.getPlayingRecents()) != null) {
                zoomFinishRecentsController = Transitions.this.mRecentsHandler.getRecentController(playingRecents.mToken);
            }
            RecentsTransitionHandler.RecentsController recentsController = zoomFinishRecentsController;
            if (recentsController != null) {
                recentsController.enterZoomFromRecent(surfaceControl, surfaceControl2, surfaceControl3, rect, rect2, bundle);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$finish$2(boolean z, boolean z2) {
            RecentsTransitionHandler.RecentsController recentController;
            ActiveTransition playingRecents = Transitions.this.getPlayingRecents();
            if (playingRecents == null || (recentController = Transitions.this.mRecentsHandler.getRecentController(playingRecents.mToken)) == null) {
                return;
            }
            recentController.finish(z, z2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onTransitionReady$0(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            Transitions.this.onTransitionReady(iBinder, transitionInfo, transaction, transaction2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeStartingWindow$4(StartingWindowRemovalInfo startingWindowRemovalInfo) {
            Transitions.this.removeStartingWindow(startingWindowRemovalInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$requestStartTransition$1(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            Transitions.this.requestStartTransition(iBinder, transitionRequestInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startPreReadyRecents$5(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            AdaptiveSmoothShellAnimManager.getInstance().startPreReadyRecents(transitionInfo, transaction, transaction2);
        }

        public void enterZoomFromRecent(SurfaceControl surfaceControl, SurfaceControl surfaceControl2, SurfaceControl surfaceControl3, Rect rect, Rect rect2, Bundle bundle) {
            if (Transitions.this.mRecentsHandler == null) {
                return;
            }
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5 transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5 = new Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5();
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$0 = this;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$1 = bundle;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$2 = surfaceControl;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$3 = surfaceControl2;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$4 = surfaceControl3;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$5 = rect;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5.f$6 = rect2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$TransitionPlayerImpl$$ExternalSyntheticLambda5);
        }

        public void finish(boolean z, boolean z2) {
            if (Transitions.this.mRecentsHandler == null) {
                return;
            }
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4 transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4 = new Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4();
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4.f$0 = this;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4.f$1 = z;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4.f$2 = z2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$TransitionPlayerImpl$$ExternalSyntheticLambda4);
        }

        public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[0]) {
                ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 6541979577719206723L, 1L, Long.valueOf(transaction.getId()));
            }
            Transitions.mPendingInfos.put(iBinder, transitionInfo);
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2 transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2 = new Transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2();
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2.f$0 = this;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2.f$1 = iBinder;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2.f$2 = transitionInfo;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2.f$3 = transaction;
            transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2.f$4 = transaction2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$TransitionPlayerImpl$$ExternalSyntheticLambda2);
        }

        public void removeStartingWindow(StartingWindowRemovalInfo startingWindowRemovalInfo) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$$ExternalSyntheticLambda6 transitions$$ExternalSyntheticLambda6 = new Transitions$$ExternalSyntheticLambda6(2);
            transitions$$ExternalSyntheticLambda6.f$0 = this;
            transitions$$ExternalSyntheticLambda6.f$1 = startingWindowRemovalInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$$ExternalSyntheticLambda6);
        }

        public void requestStartTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            ShellExecutor shellExecutor = Transitions.this.mMainExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1(2);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$0 = this;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$1 = iBinder;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$2 = transitionRequestInfo;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda1);
        }

        public void startPreReadyRecents(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            if (Transitions.this.mRecentsHandler == null) {
                TransitionLog.always("TransitionPlayerImpl.startRecentsAnimation: no RecentsTransitionHandler");
                if (transaction != null) {
                    transaction.close();
                }
                if (transaction2 != null) {
                    transaction2.close();
                    return;
                }
                return;
            }
            ShellExecutor shellExecutor = Transitions.this.mAnimExecutor;
            Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 transitions$ShellTransitionImpl$$ExternalSyntheticLambda1 = new Transitions$ShellTransitionImpl$$ExternalSyntheticLambda1(1);
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$0 = transitionInfo;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$1 = transaction;
            transitions$ShellTransitionImpl$$ExternalSyntheticLambda1.f$2 = transaction2;
            VarHandle.storeStoreFence();
            shellExecutor.execute(transitions$ShellTransitionImpl$$ExternalSyntheticLambda1);
        }

        public /* synthetic */ TransitionPlayerImpl(Transitions transitions, int i) {
            this();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class RequestResult {
        public final TransitionHandler mHandler;
        List<ITransitionPlanner> mInterest;

        @NonNull
        public final WindowContainerTransaction mWct;

        public RequestResult(@NonNull WindowContainerTransaction windowContainerTransaction, @NonNull List<ITransitionPlanner> list) {
            List list2 = Collections.EMPTY_LIST;
            this.mWct = windowContainerTransaction;
            this.mHandler = null;
            this.mInterest = list;
        }

        public boolean hasInterestPlanners() {
            return !this.mInterest.isEmpty();
        }

        public RequestResult(@NonNull WindowContainerTransaction windowContainerTransaction) {
            this.mInterest = Collections.EMPTY_LIST;
            this.mWct = windowContainerTransaction;
            this.mHandler = null;
        }

        @Deprecated
        public RequestResult(@NonNull WindowContainerTransaction windowContainerTransaction, @NonNull TransitionHandler transitionHandler) {
            this.mInterest = Collections.EMPTY_LIST;
            this.mWct = windowContainerTransaction;
            this.mHandler = transitionHandler;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class Track {
        ActiveTransition mActiveTransition;
        final ArrayList<ActiveTransition> mReadyTransitions;

        private Track() {
            this.mReadyTransitions = new ArrayList<>();
            this.mActiveTransition = null;
        }

        public boolean isIdle() {
            return this.mActiveTransition == null && this.mReadyTransitions.isEmpty();
        }

        public /* synthetic */ Track(int i) {
            this();
        }
    }

    public ActiveTransition getActiveTransition(IBinder iBinder) {
        return this.mKnownTransitions.get(iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: releaseSurfaces, reason: merged with bridge method [inline-methods] */
    public void lambda$releaseSurfaces$4(@Nullable TransitionInfo transitionInfo) {
        if (transitionInfo == null) {
            return;
        }
        OplusFlexibleTaskRotationController.getInstance().releaseUnUsedByFlexibleRotationAnims(transitionInfo);
        transitionInfo.releaseAnimSurfaces();
        AdaptiveSmoothShellAnimManager.getInstance().releaseSurfaces(transitionInfo);
    }

    public boolean isRemoteOpenRequestedFrom(String str) {
        for (int i = 0; i < this.mTracks.size(); i++) {
            Track track = this.mTracks.get(i);
            ActiveTransition activeTransition = !track.mReadyTransitions.isEmpty() ? track.mReadyTransitions.get(0) : null;
            if (activeTransition != null && isRemoteOpenRequestedFrom(activeTransition.mToken, str)) {
                return true;
            }
        }
        return false;
    }

    public Transitions(@NonNull Context context, @NonNull ShellInit shellInit, @NonNull ShellController shellController, @NonNull ShellTaskOrganizer shellTaskOrganizer, @NonNull TransactionPool transactionPool, @NonNull DisplayController displayController, @NonNull DisplayInsetsController displayInsetsController, @NonNull ShellExecutor shellExecutor, @NonNull Handler handler, @NonNull ShellExecutor shellExecutor2, @NonNull TransitionLeashManager transitionLeashManager, @NonNull HomeTransitionObserver homeTransitionObserver, @NonNull FocusTransitionObserver focusTransitionObserver) {
        this(context, shellInit, new ShellCommandHandler(), shellController, shellTaskOrganizer, transactionPool, displayController, displayInsetsController, shellExecutor, handler, shellExecutor2, transitionLeashManager, new RootTaskDisplayAreaOrganizer(shellExecutor, context, shellInit), homeTransitionObserver, focusTransitionObserver);
    }
}
