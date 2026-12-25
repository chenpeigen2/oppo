package com.android.wm.shell.pip.phone;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowManagerGlobal;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.R;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.IPip;
import com.android.wm.shell.common.pip.IPipAnimationListener;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipKeepClearAlgorithmInterface;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.pip.PinnedStackListenerForwarder;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class PipController implements PipTransitionController.PipTransitionCallback, RemoteCallable<PipController>, ConfigurationChangeListener, KeyguardChangeListener, UserChangeListener {
    private static final long ENABLE_TOUCH_DELAY_MS = 200;
    private static final String LAUNCHER_KEEP_CLEAR_AREA_TAG = "hotseat";
    private static final long PIP_KEEP_CLEAR_AREAS_DELAY = SystemProperties.getLong("persist.wm.debug.pip_keep_clear_areas_delay", 200);
    private static final String TAG = "PipController";
    private PipAppOpsListener mAppOpsListener;
    private Context mContext;
    private DisplayController mDisplayController;
    private DisplayInsetsController mDisplayInsetsController;

    @VisibleForTesting
    final DisplayController.OnDisplaysChangedListener mDisplaysChangedListener;
    private final Runnable mEnableTouchCallback;
    private final int mEnterAnimationDuration;

    @ShellMainThread
    private final Handler mHandler;
    protected final PipImpl mImpl;
    private boolean mIsInFixedRotation;
    private boolean mIsKeyguardShowingOrAnimating;
    protected ShellExecutor mMainExecutor;
    private PipMediaController mMediaController;
    protected PhonePipMenuController mMenuController;
    private final Runnable mMovePipInResponseToKeepClearAreasChangeCallback;
    private final Map<Consumer<Boolean>, Executor> mOnIsInPipStateChangedListeners;
    private Optional<OneHandedController> mOneHandedController;
    private PipAnimationListener mPinnedStackAnimationRecentsCallback;
    protected PinnedStackListenerForwarder.PinnedTaskListener mPinnedTaskListener;
    private PipAnimationController mPipAnimationController;
    private PipBoundsAlgorithm mPipBoundsAlgorithm;
    private PipBoundsState mPipBoundsState;
    private PipDisplayLayoutState mPipDisplayLayoutState;
    private PipInputConsumer mPipInputConsumer;
    private PipKeepClearAlgorithmInterface mPipKeepClearAlgorithm;
    private PipMotionHelper mPipMotionHelper;
    private PipParamsChangedForwarder mPipParamsChangedForwarder;
    private PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    protected PipTaskOrganizer mPipTaskOrganizer;
    private PipTransitionController mPipTransitionController;
    private PipTransitionState mPipTransitionState;
    private final DisplayChangeController.OnDisplayChangingListener mRotationController;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private TabletopModeController mTabletopModeController;
    private TaskStackListenerImpl mTaskStackListener;
    private final Rect mTmpInsetBounds = new Rect();
    private PipTouchHandler mTouchHandler;
    private WindowManagerShellWrapper mWindowManagerShellWrapper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.pip.phone.PipController$4, reason: invalid class name */
    /* loaded from: classes7.dex */
    class AnonymousClass4 implements DisplayInsetsController.OnInsetsChangedListener {
        public AnonymousClass4() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$insetsChanged$0() {
            PipController pipController = PipController.this;
            pipController.onDisplayChangedUncheck(pipController.mDisplayController.getDisplayLayout(PipController.this.mPipDisplayLayoutState.getDisplayId()), false);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            DisplayLayout displayLayout = PipController.this.mDisplayController.getDisplayLayout(PipController.this.mPipDisplayLayoutState.getDisplayId());
            if (displayLayout == null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6947857911936697226L, 1L, Long.valueOf(PipController.this.mPipDisplayLayoutState.getDisplayId()));
                    return;
                }
                return;
            }
            if (PipController.this.mIsInFixedRotation || PipController.this.mIsKeyguardShowingOrAnimating || displayLayout.rotation() != PipController.this.mPipBoundsState.getDisplayLayout().rotation()) {
                return;
            }
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$4$$ExternalSyntheticLambda0 pipController$4$$ExternalSyntheticLambda0 = new PipController$4$$ExternalSyntheticLambda0(0);
            pipController$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.executeDelayed(pipController$4$$ExternalSyntheticLambda0, PipController.PIP_KEEP_CLEAR_AREAS_DELAY);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class IPipImpl extends IPip.Stub implements ExternalInterfaceBinder {
        private PipController mController;
        private final SingleInstanceRemoteListener<PipController, IPipAnimationListener> mListener;
        private final PipAnimationListener mPipAnimationListener = new AnonymousClass1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.pip.phone.PipController$IPipImpl$1, reason: invalid class name */
        class AnonymousClass1 implements PipAnimationListener {
            public AnonymousClass1() {
            }

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
            public void onExpandPip() {
                IPipImpl.this.mListener.call(new PipController$IPipImpl$1$$ExternalSyntheticLambda0(0));
            }

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
            public void onPipAnimationStarted() {
                IPipImpl.this.mListener.call(new PipController$IPipImpl$1$$ExternalSyntheticLambda0(1));
            }

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
            public void onPipResourceDimensionsChanged(IPipAnimationListener.PipResources pipResources) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IPipImpl.this.mListener;
                PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5();
                pipController$$ExternalSyntheticLambda5.f$0 = pipResources;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(pipController$$ExternalSyntheticLambda5);
            }
        }

        public IPipImpl(PipController pipController) {
            this.mController = pipController;
            int i = 1;
            PipController$$ExternalSyntheticLambda8 pipController$$ExternalSyntheticLambda8 = new PipController$$ExternalSyntheticLambda8(i);
            pipController$$ExternalSyntheticLambda8.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(pipController, pipController$$ExternalSyntheticLambda8, new PipController$IPipImpl$$ExternalSyntheticLambda2(i));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(PipController pipController) {
            pipController.setPinnedStackAnimationListener(this.mPipAnimationListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$new$1(PipController pipController) {
            pipController.setPinnedStackAnimationListener(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$setLauncherKeepClearAreaHeight$6(boolean z, int i, PipController pipController) {
            pipController.setLauncherKeepClearAreaHeight(z, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setPipAnimationListener$8(IPipAnimationListener iPipAnimationListener, PipController pipController) {
            SingleInstanceRemoteListener<PipController, IPipAnimationListener> singleInstanceRemoteListener = this.mListener;
            if (iPipAnimationListener != null) {
                singleInstanceRemoteListener.register(iPipAnimationListener);
            } else {
                singleInstanceRemoteListener.unregister();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$setPipAnimationTypeToAlpha$9(PipController pipController) {
            pipController.mPipAnimationController.setOneShotEnterAnimationType(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$setShelfHeight$5(boolean z, int i, PipController pipController) {
            pipController.setShelfHeight(z, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startSwipePipToHome$2(Rect[] rectArr, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, PipController pipController) {
            rectArr[0] = pipController.startSwipePipToHome(runningTaskInfo.topActivity, runningTaskInfo.topActivityInfo, runningTaskInfo.pictureInPictureParams, i, rect);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void abortSwipePipToHome(int i, ComponentName componentName) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda8 pipController$IPipImpl$$ExternalSyntheticLambda8 = new PipController$IPipImpl$$ExternalSyntheticLambda8();
            pipController$IPipImpl$$ExternalSyntheticLambda8.f$0 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda8.f$1 = componentName;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "abortSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda8);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherAppIconSize(int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda5 pipController$IPipImpl$$ExternalSyntheticLambda5 = new PipController$IPipImpl$$ExternalSyntheticLambda5();
            pipController$IPipImpl$$ExternalSyntheticLambda5.f$0 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setLauncherAppIconSize", pipController$IPipImpl$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherKeepClearAreaHeight(boolean z, int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda6 pipController$IPipImpl$$ExternalSyntheticLambda6 = new PipController$IPipImpl$$ExternalSyntheticLambda6(1);
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setLauncherKeepClearAreaHeight", pipController$IPipImpl$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationListener(IPipAnimationListener iPipAnimationListener) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda9 pipController$IPipImpl$$ExternalSyntheticLambda9 = new PipController$IPipImpl$$ExternalSyntheticLambda9();
            pipController$IPipImpl$$ExternalSyntheticLambda9.f$0 = this;
            pipController$IPipImpl$$ExternalSyntheticLambda9.f$1 = iPipAnimationListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setPipAnimationListener", pipController$IPipImpl$$ExternalSyntheticLambda9);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationTypeToAlpha() {
            executeRemoteCallWithTaskPermission(this.mController, "setPipAnimationTypeToAlpha", new PipController$IPipImpl$$ExternalSyntheticLambda2(0));
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setShelfHeight(boolean z, int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda6 pipController$IPipImpl$$ExternalSyntheticLambda6 = new PipController$IPipImpl$$ExternalSyntheticLambda6(0);
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setShelfHeight", pipController$IPipImpl$$ExternalSyntheticLambda6);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
            Rect[] rectArr = new Rect[1];
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda1 pipController$IPipImpl$$ExternalSyntheticLambda1 = new PipController$IPipImpl$$ExternalSyntheticLambda1();
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$0 = rectArr;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$1 = runningTaskInfo;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$2 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$3 = rect;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "startSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda1, true);
            return rectArr[0];
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
            if (surfaceControl != null) {
                surfaceControl.setUnreleasedWarningCallSite("PipController.stopSwipePipToHome");
            }
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda0 pipController$IPipImpl$$ExternalSyntheticLambda0 = new PipController$IPipImpl$$ExternalSyntheticLambda0();
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$0 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$1 = componentName;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$2 = rect;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$3 = surfaceControl;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$4 = rect2;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$5 = rect3;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "stopSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    interface PipAnimationListener {
        void onExpandPip();

        void onPipAnimationStarted();

        void onPipResourceDimensionsChanged(IPipAnimationListener.PipResources pipResources);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class PipImpl implements Pip {
        public PipImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addOnIsInPipStateChangedListener$2(Executor executor, Consumer consumer) {
            PipController.this.addOnIsInPipStateChangedListener(executor, consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addPipExclusionBoundsChangeListener$4(Executor executor, Consumer consumer) {
            PipController.this.mPipBoundsState.addPipExclusionBoundsChangeCallback(executor, consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$expandPip$0() {
            PipController.this.expandPip();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSystemUiStateChanged$1(boolean z, long j) {
            PipController.this.onSystemUiStateChanged(z, j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerPipTransitionCallback$7(PipTransitionController.PipTransitionCallback pipTransitionCallback, Executor executor) {
            PipController.this.mPipTransitionController.registerPipTransitionCallback(pipTransitionCallback, executor);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeOnIsInPipStateChangedListener$3(Consumer consumer) {
            PipController.this.removeOnIsInPipStateChangedListener(consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removePipExclusionBoundsChangeListener$5(Consumer consumer) {
            PipController.this.mPipBoundsState.removePipExclusionBoundsChangeCallback(consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$showPictureInPictureMenu$6() {
            PipController.this.showPictureInPictureMenu();
        }

        @Override // com.android.wm.shell.pip.Pip
        public void addOnIsInPipStateChangedListener(Executor executor, Consumer<Boolean> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda4 pipController$PipImpl$$ExternalSyntheticLambda4 = new PipController$PipImpl$$ExternalSyntheticLambda4(0);
            pipController$PipImpl$$ExternalSyntheticLambda4.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$1 = executor;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$2 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void addPipExclusionBoundsChangeListener(Executor executor, Consumer<Rect> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda4 pipController$PipImpl$$ExternalSyntheticLambda4 = new PipController$PipImpl$$ExternalSyntheticLambda4(1);
            pipController$PipImpl$$ExternalSyntheticLambda4.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$1 = executor;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$2 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void expandPip() {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$4$$ExternalSyntheticLambda0 pipController$4$$ExternalSyntheticLambda0 = new PipController$4$$ExternalSyntheticLambda0(1);
            pipController$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$4$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void onSystemUiStateChanged(boolean z, long j) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0();
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = z;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$2 = j;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void registerPipTransitionCallback(PipTransitionController.PipTransitionCallback pipTransitionCallback, Executor executor) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda4 pipController$PipImpl$$ExternalSyntheticLambda4 = new PipController$PipImpl$$ExternalSyntheticLambda4(2);
            pipController$PipImpl$$ExternalSyntheticLambda4.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$2 = pipTransitionCallback;
            pipController$PipImpl$$ExternalSyntheticLambda4.f$1 = executor;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda4);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void removeOnIsInPipStateChangedListener(Consumer<Boolean> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(2);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void removePipExclusionBoundsChangeListener(Consumer<Rect> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(1);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void showPictureInPictureMenu() {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$4$$ExternalSyntheticLambda0 pipController$4$$ExternalSyntheticLambda0 = new PipController$4$$ExternalSyntheticLambda0(2);
            pipController$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$4$$ExternalSyntheticLambda0);
        }
    }

    /* renamed from: -$$Nest$mabortSwipePipToHome, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7911$$Nest$mabortSwipePipToHome(int i, ComponentName componentName, PipController pipController) {
        pipController.abortSwipePipToHome(i, componentName);
    }

    /* renamed from: -$$Nest$msetLauncherAppIconSize, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7917$$Nest$msetLauncherAppIconSize(int i, PipController pipController) {
        pipController.setLauncherAppIconSize(i);
    }

    /* renamed from: -$$Nest$msetLauncherKeepClearAreaHeight, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7918$$Nest$msetLauncherKeepClearAreaHeight(boolean z, int i, PipController pipController) {
        pipController.setLauncherKeepClearAreaHeight(z, i);
    }

    /* renamed from: -$$Nest$msetShelfHeight, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7919$$Nest$msetShelfHeight(boolean z, int i, PipController pipController) {
        pipController.setShelfHeight(z, i);
    }

    /* renamed from: -$$Nest$mstopSwipePipToHome, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m7921$$Nest$mstopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3, PipController pipController) {
        pipController.stopSwipePipToHome(i, componentName, rect, surfaceControl, rect2, rect3);
    }

    public PipController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, PipAnimationController pipAnimationController, PipAppOpsListener pipAppOpsListener, PipBoundsAlgorithm pipBoundsAlgorithm, PipKeepClearAlgorithmInterface pipKeepClearAlgorithmInterface, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipMotionHelper pipMotionHelper, PipMediaController pipMediaController, PhonePipMenuController phonePipMenuController, PipTaskOrganizer pipTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipTransitionController pipTransitionController, WindowManagerShellWrapper windowManagerShellWrapper, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayInsetsController displayInsetsController, TabletopModeController tabletopModeController, Optional<OneHandedController> optional, ShellExecutor shellExecutor, @ShellMainThread Handler handler, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(1);
        pipController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMovePipInResponseToKeepClearAreasChangeCallback = pipController$$ExternalSyntheticLambda3;
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda32 = new PipController$$ExternalSyntheticLambda3(2);
        pipController$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mEnableTouchCallback = pipController$$ExternalSyntheticLambda32;
        this.mPinnedTaskListener = new PipControllerPinnedTaskListener(0, this);
        this.mOnIsInPipStateChangedListeners = new HashMap();
        PipController$$ExternalSyntheticLambda13 pipController$$ExternalSyntheticLambda13 = new PipController$$ExternalSyntheticLambda13();
        pipController$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRotationController = pipController$$ExternalSyntheticLambda13;
        this.mDisplaysChangedListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.pip.phone.PipController.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                if (i != PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                    return;
                }
                PipController pipController = PipController.this;
                pipController.onDisplayChanged(pipController.mDisplayController.getDisplayLayout(i), true);
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
                if (i != PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                    return;
                }
                PipController pipController = PipController.this;
                pipController.onDisplayChanged(pipController.mDisplayController.getDisplayLayout(i), true);
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onFixedRotationFinished(int i) {
                PipController.this.mIsInFixedRotation = false;
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onFixedRotationStarted(int i, int i2) {
                PipController.this.mIsInFixedRotation = true;
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onKeepClearAreasChanged(int i, Set<Rect> set, Set<Rect> set2) {
                if (PipController.this.mPipDisplayLayoutState.getDisplayId() == i) {
                    PipController.this.mPipBoundsState.setKeepClearAreas(set, set2);
                    PipController pipController = PipController.this;
                    pipController.mMainExecutor.removeCallbacks(pipController.mMovePipInResponseToKeepClearAreasChangeCallback);
                    PipController pipController2 = PipController.this;
                    pipController2.mMainExecutor.executeDelayed(pipController2.mMovePipInResponseToKeepClearAreasChangeCallback, PipController.PIP_KEEP_CLEAR_AREAS_DELAY);
                    if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                        ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5881928171608984360L, 0L, String.valueOf(set), String.valueOf(set2));
                    }
                }
            }
        };
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mHandler = handler;
        this.mImpl = new PipImpl();
        this.mWindowManagerShellWrapper = windowManagerShellWrapper;
        this.mDisplayController = displayController;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipKeepClearAlgorithm = pipKeepClearAlgorithmInterface;
        this.mPipBoundsState = pipBoundsState;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        this.mPipMotionHelper = pipMotionHelper;
        this.mPipTaskOrganizer = pipTaskOrganizer;
        this.mPipTransitionState = pipTransitionState;
        this.mMainExecutor = shellExecutor;
        this.mMediaController = pipMediaController;
        this.mMenuController = phonePipMenuController;
        this.mTouchHandler = pipTouchHandler;
        this.mPipAnimationController = pipAnimationController;
        this.mAppOpsListener = pipAppOpsListener;
        this.mOneHandedController = optional;
        this.mPipTransitionController = pipTransitionController;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mEnterAnimationDuration = this.mContext.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
        this.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        this.mDisplayInsetsController = displayInsetsController;
        this.mTabletopModeController = tabletopModeController;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        if (PipFlags.isPip2ExperimentEnabled()) {
            return;
        }
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda33 = new PipController$$ExternalSyntheticLambda3(3);
        pipController$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipController$$ExternalSyntheticLambda33, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void abortSwipePipToHome(int i, ComponentName componentName) {
        this.mPipTaskOrganizer.abortSwipePipToHome(i, componentName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOnIsInPipStateChangedListener(Executor executor, Consumer<Boolean> consumer) {
        if (consumer != null) {
            this.mOnIsInPipStateChangedListeners.put(consumer, executor);
            consumer.accept(Boolean.valueOf(this.mPipTransitionState.isInPip()));
        }
    }

    public static PipImpl create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, PipAnimationController pipAnimationController, PipAppOpsListener pipAppOpsListener, PipBoundsAlgorithm pipBoundsAlgorithm, PipKeepClearAlgorithmInterface pipKeepClearAlgorithmInterface, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipMotionHelper pipMotionHelper, PipMediaController pipMediaController, PhonePipMenuController phonePipMenuController, PipTaskOrganizer pipTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipTransitionController pipTransitionController, WindowManagerShellWrapper windowManagerShellWrapper, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayInsetsController displayInsetsController, TabletopModeController tabletopModeController, Optional<OneHandedController> optional, ShellExecutor shellExecutor, Handler handler, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        if (context.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return new PipController(context, shellInit, shellCommandHandler, shellController, displayController, pipAnimationController, pipAppOpsListener, pipBoundsAlgorithm, pipKeepClearAlgorithmInterface, pipBoundsState, pipDisplayLayoutState, pipMotionHelper, pipMediaController, phonePipMenuController, pipTaskOrganizer, pipTransitionState, pipTouchHandler, pipTransitionController, windowManagerShellWrapper, taskStackListenerImpl, pipParamsChangedForwarder, displayInsetsController, tabletopModeController, optional, shellExecutor, handler, pipSurfaceTransactionHelper).mImpl;
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            return null;
        }
        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -784520377779406630L, 0L, TAG);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IPipImpl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(TAG);
        this.mMenuController.dump(printWriter, "  ");
        this.mTouchHandler.dump(printWriter, "  ");
        this.mPipBoundsAlgorithm.dump(printWriter, "  ");
        this.mPipTaskOrganizer.dump(printWriter, "  ");
        this.mPipBoundsState.dump(printWriter, "  ");
        this.mPipInputConsumer.dump(printWriter, "  ");
        this.mPipDisplayLayoutState.dump(printWriter, "  ");
    }

    private String getTransitionTag(int i) {
        switch (i) {
            case 2:
                return "TRANSITION_TO_PIP";
            case 3:
                return "TRANSITION_LEAVE_PIP";
            case 4:
                return "TRANSITION_LEAVE_PIP_TO_SPLIT_SCREEN";
            case 5:
                return "TRANSITION_REMOVE_STACK";
            case 6:
                return "TRANSITION_SNAP_AFTER_RESIZE";
            case 7:
                return "TRANSITION_USER_RESIZE";
            case 8:
                return "TRANSITION_EXPAND_OR_UNEXPAND";
            default:
                return "TRANSITION_LEAVE_UNKNOWN";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mTouchHandler.setTouchEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i2 == i3 || this.mPipTransitionController.handleRotateDisplay(i2, i3, windowContainerTransaction)) {
            return;
        }
        if (this.mPipBoundsState.getDisplayLayout().rotation() == i3) {
            this.mPipBoundsState.updateBoundsScale();
            updateMovementBounds(null, false, false, false, windowContainerTransaction);
            return;
        }
        if (!this.mPipTaskOrganizer.isInPip() || this.mPipTaskOrganizer.isEntryScheduled()) {
            onDisplayRotationChangedNotInPip(this.mContext, i3);
            updateMovementBounds(this.mPipBoundsState.getNormalBounds(), true, false, false, windowContainerTransaction);
            this.mPipTaskOrganizer.onDisplayRotationSkipped();
            return;
        }
        Rect currentOrAnimatingBounds = this.mPipTaskOrganizer.getCurrentOrAnimatingBounds();
        Rect rect = new Rect();
        if (onDisplayRotationChanged(this.mContext, rect, currentOrAnimatingBounds, this.mTmpInsetBounds, i, i2, i3, windowContainerTransaction)) {
            this.mMenuController.hideMenu();
            this.mTouchHandler.adjustBoundsForRotation(rect, this.mPipBoundsState.getBounds(), this.mTmpInsetBounds);
            if (!this.mIsInFixedRotation) {
                this.mPipBoundsState.setShelfVisibility(false, 0, false);
                this.mPipBoundsState.setImeVisibility(false, 0);
                this.mTouchHandler.onShelfVisibilityChanged(false, 0);
                this.mTouchHandler.onImeVisibilityChanged(false, 0);
            }
            updateMovementBounds(rect, true, false, false, windowContainerTransaction);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisplayChangedUncheck$10(DisplayLayout displayLayout) {
        boolean z = this.mPipDisplayLayoutState.getDisplayLayout().rotation() != displayLayout.rotation();
        this.mPipDisplayLayoutState.setDisplayLayout(displayLayout);
        WindowContainerTransaction windowContainerTransaction = z ? new WindowContainerTransaction() : null;
        updateMovementBounds(null, z, false, false, windowContainerTransaction);
        if (windowContainerTransaction != null) {
            this.mPipTaskOrganizer.applyFinishBoundsResize(windowContainerTransaction, 1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$2(int i) {
        this.mPipDisplayLayoutState.setDisplayId(i);
        onDisplayChanged(this.mDisplayController.getDisplayLayout(i), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onInit$3(Consumer consumer, boolean z) {
        consumer.accept(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onInit$4(boolean z, Consumer consumer, Executor executor) {
        PipController$$ExternalSyntheticLambda16 pipController$$ExternalSyntheticLambda16 = new PipController$$ExternalSyntheticLambda16();
        pipController$$ExternalSyntheticLambda16.f$0 = consumer;
        pipController$$ExternalSyntheticLambda16.f$1 = z;
        VarHandle.storeStoreFence();
        executor.execute(pipController$$ExternalSyntheticLambda16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$5(int i, int i2) {
        boolean zIsInPip = PipTransitionState.isInPip(i);
        boolean zIsInPip2 = PipTransitionState.isInPip(i2);
        if (zIsInPip2 != zIsInPip) {
            Map<Consumer<Boolean>, Executor> map = this.mOnIsInPipStateChangedListeners;
            PipController$$ExternalSyntheticLambda15 pipController$$ExternalSyntheticLambda15 = new PipController$$ExternalSyntheticLambda15();
            pipController$$ExternalSyntheticLambda15.f$0 = zIsInPip2;
            VarHandle.storeStoreFence();
            map.forEach(pipController$$ExternalSyntheticLambda15);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$6() {
        updateMovementBounds(null, false, false, false, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$7(Boolean bool, Integer num, Boolean bool2) {
        this.mTouchHandler.onShelfVisibilityChanged(bool.booleanValue(), num.intValue());
        if (bool2.booleanValue()) {
            updateMovementBounds(this.mPipBoundsState.getBounds(), false, false, true, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$8(boolean z) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (!z) {
            pipBoundsState.setNamedUnrestrictedKeepClearArea(1, null);
            return;
        }
        Rect displayBounds = pipBoundsState.getDisplayBounds();
        int preferredHalfInTabletopMode = this.mTabletopModeController.getPreferredHalfInTabletopMode();
        PipBoundsState pipBoundsState2 = this.mPipBoundsState;
        if (preferredHalfInTabletopMode == 0) {
            pipBoundsState2.setNamedUnrestrictedKeepClearArea(1, new Rect(displayBounds.left, displayBounds.centerY(), displayBounds.right, displayBounds.bottom));
        } else {
            pipBoundsState2.setNamedUnrestrictedKeepClearArea(1, new Rect(displayBounds.left, displayBounds.top, displayBounds.right, displayBounds.centerY()));
        }
        if (this.mPipTransitionState.hasEnteredPip()) {
            Rect bounds = this.mPipBoundsState.getBounds();
            Point screenEdgeInsets = this.mPipDisplayLayoutState.getScreenEdgeInsets();
            if ((screenEdgeInsets.y * 2) + bounds.height() > displayBounds.height() / 2) {
                return;
            }
            this.mMainExecutor.removeCallbacks(this.mMovePipInResponseToKeepClearAreasChangeCallback);
            this.mMainExecutor.execute(this.mMovePipInResponseToKeepClearAreasChangeCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$9(OneHandedController oneHandedController) {
        oneHandedController.registerTransitionCallback(new OneHandedTransitionCallback() { // from class: com.android.wm.shell.pip.phone.PipController.5
            @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
            public void onStartFinished(Rect rect) {
                PipController.this.mTouchHandler.setOhmOffset(rect.top);
            }

            @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
            public void onStopFinished(Rect rect) {
                PipController.this.mTouchHandler.setOhmOffset(rect.top);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayChanged(DisplayLayout displayLayout, boolean z) {
        if (this.mPipDisplayLayoutState.getDisplayLayout().isSameGeometry(displayLayout)) {
            return;
        }
        PipAnimationController.PipTransitionAnimator currentAnimator = this.mPipAnimationController.getCurrentAnimator();
        if (currentAnimator != null && currentAnimator.isRunning()) {
            if ((currentAnimator.getTransitionDirection() != 2 || displayLayout.isLandscape()) && currentAnimator.getTransitionDirection() != 0) {
                LogUtil.d(TAG, "cancel when start running in pip");
                currentAnimator.cancel();
            } else {
                LogUtil.d(TAG, "end when start running in pip");
                currentAnimator.end();
            }
        }
        this.mMenuController.hideMenu();
        onDisplayChangedUncheck(displayLayout, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayChangedUncheck(DisplayLayout displayLayout, boolean z) {
        if (this.mPipTransitionState.getInSwipePipToHomeTransition()) {
            return;
        }
        PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(0);
        pipController$$ExternalSyntheticLambda10.f$0 = this;
        pipController$$ExternalSyntheticLambda10.f$1 = displayLayout;
        VarHandle.storeStoreFence();
        if (!this.mPipTransitionState.hasEnteredPip() || !z) {
            pipController$$ExternalSyntheticLambda10.run();
            return;
        }
        this.mMenuController.attachPipMenuView();
        PipSnapAlgorithm snapAlgorithm = this.mPipBoundsAlgorithm.getSnapAlgorithm();
        Rect rect = new Rect(this.mPipBoundsState.getBounds());
        float snapFraction = snapAlgorithm.getSnapFraction(rect, this.mPipBoundsAlgorithm.getMovementBounds(rect), this.mPipBoundsState.getStashedState());
        boolean z2 = (this.mPipDisplayLayoutState.getDisplayLayout().densityDpi() == 0 || this.mPipDisplayLayoutState.getDisplayLayout().densityDpi() == displayLayout.densityDpi()) ? false : true;
        pipController$$ExternalSyntheticLambda10.run();
        rect.set(0, 0, (int) (this.mPipBoundsState.getBoundsScale() * this.mPipBoundsState.getMaxSize().x), (int) (this.mPipBoundsState.getBoundsScale() * this.mPipBoundsState.getMaxSize().y));
        snapAlgorithm.applySnapFraction(rect, this.mPipBoundsAlgorithm.getMovementBounds(rect, false, this.mPipDisplayLayoutState.getDisplayLayout()), snapFraction, this.mPipBoundsState.getStashedState(), this.mPipBoundsState.getStashOffset(), this.mPipDisplayLayoutState.getDisplayBounds(), this.mPipDisplayLayoutState.getDisplayLayout().stableInsets());
        this.mPipBoundsState.setHasUserResizedPip(true);
        this.mTouchHandler.setUserResizeBounds(rect);
        if (z2) {
            this.mPipTaskOrganizer.scheduleAnimateResizePip(rect, this.mContext.getResources().getInteger(R.integer.config_pipEnterAnimationDuration), null);
        } else {
            this.mPipTaskOrganizer.scheduleFinishResizePip(rect);
        }
    }

    private boolean onDisplayRotationChanged(Context context, Rect rect, Rect rect2, Rect rect3, int i, int i2, int i3, WindowContainerTransaction windowContainerTransaction) {
        if (i == this.mPipDisplayLayoutState.getDisplayId() && i2 != i3) {
            try {
                ActivityTaskManager.RootTaskInfo rootTaskInfo = ActivityTaskManager.getService().getRootTaskInfo(2, 0);
                if (rootTaskInfo == null) {
                    return false;
                }
                PipSnapAlgorithm snapAlgorithm = this.mPipBoundsAlgorithm.getSnapAlgorithm();
                Rect rect4 = new Rect(rect2);
                float snapFraction = snapAlgorithm.getSnapFraction(rect4, this.mPipBoundsAlgorithm.getMovementBounds(rect4), this.mPipBoundsState.getStashedState());
                this.mPipDisplayLayoutState.rotateTo(i3);
                this.mTouchHandler.updateMinMaxSize(this.mPipBoundsState.getAspectRatio());
                rect4.set(0, 0, (int) (this.mPipBoundsState.getBoundsScale() * this.mPipBoundsState.getMaxSize().x), (int) (this.mPipBoundsState.getBoundsScale() * this.mPipBoundsState.getMaxSize().y));
                snapAlgorithm.applySnapFraction(rect4, this.mPipBoundsAlgorithm.getMovementBounds(rect4, false, this.mPipDisplayLayoutState.getDisplayLayout()), snapFraction, this.mPipBoundsState.getStashedState(), this.mPipBoundsState.getStashOffset(), this.mPipDisplayLayoutState.getDisplayBounds(), this.mPipDisplayLayoutState.getDisplayLayout().stableInsets());
                this.mPipBoundsAlgorithm.getInsetBounds(rect3);
                rect.set(rect4);
                windowContainerTransaction.setBounds(rootTaskInfo.token, rect);
                return true;
            } catch (RemoteException e) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1384159325629332473L, 0L, TAG, String.valueOf(e));
                }
            }
        }
        return false;
    }

    private void onDisplayRotationChangedNotInPip(Context context, int i) {
        this.mPipDisplayLayoutState.rotateTo(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onKeepClearAreasChangedCallback() {
        if (this.mIsKeyguardShowingOrAnimating || this.mPipBoundsState.isStashed()) {
            return;
        }
        if (!this.mPipAnimationController.isAnimating()) {
            updatePipPositionForKeepClearAreas();
        } else {
            this.mMainExecutor.removeCallbacks(this.mMovePipInResponseToKeepClearAreasChangeCallback);
            this.mMainExecutor.executeDelayed(this.mMovePipInResponseToKeepClearAreasChangeCallback, PIP_KEEP_CLEAR_AREAS_DELAY);
        }
    }

    private void onPipResourceDimensionsChanged() {
        PipAnimationListener pipAnimationListener = this.mPinnedStackAnimationRecentsCallback;
        if (pipAnimationListener != null) {
            pipAnimationListener.onPipResourceDimensionsChanged(this.mPipSurfaceTransactionHelper.getResources());
        }
    }

    private void onPipTransitionFinishedOrCanceled(int i) {
        InteractionJankMonitor.getInstance().end(35);
        this.mMainExecutor.executeDelayed(this.mEnableTouchCallback, 200L);
        this.mTouchHandler.onPinnedStackAnimationEnded(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSystemUiStateChanged(boolean z, long j) {
        this.mTouchHandler.onSystemUiStateChanged(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOnIsInPipStateChangedListener(Consumer<Boolean> consumer) {
        if (consumer != null) {
            this.mOnIsInPipStateChangedListeners.remove(consumer);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLauncherAppIconSize(int i) {
        this.mPipBoundsState.getLauncherState().setAppIconSizePx(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLauncherKeepClearAreaHeight(boolean z, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2945141395292145768L, 7L, Boolean.valueOf(z), Long.valueOf(i));
        }
        if (z) {
            new Rect(0, this.mPipBoundsState.getDisplayBounds().bottom - i, this.mPipBoundsState.getDisplayBounds().right, this.mPipBoundsState.getDisplayBounds().bottom);
            updatePipPositionForKeepClearAreas();
        } else {
            this.mPipBoundsState.setNamedUnrestrictedKeepClearArea(0, null);
            this.mMainExecutor.removeCallbacks(this.mMovePipInResponseToKeepClearAreasChangeCallback);
            this.mMainExecutor.executeDelayed(this.mMovePipInResponseToKeepClearAreasChangeCallback, PIP_KEEP_CLEAR_AREAS_DELAY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShelfHeight(boolean z, int i) {
        setLauncherKeepClearAreaHeight(z, i);
    }

    private void setShelfHeightLocked(boolean z, int i) {
        if (!z) {
            i = 0;
        }
        this.mPipBoundsState.setShelfVisibility(z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect startSwipePipToHome(ComponentName componentName, ActivityInfo activityInfo, PictureInPictureParams pictureInPictureParams, int i, Rect rect) {
        this.mPipBoundsState.setNamedUnrestrictedKeepClearArea(0, rect);
        onDisplayRotationChangedNotInPip(this.mContext, i);
        Point minSize = this.mPipBoundsState.getMinSize();
        Point maxSize = this.mPipBoundsState.getMaxSize();
        this.mPipBoundsState.updateMinMaxSize(pictureInPictureParams.hasSetAspectRatio() ? pictureInPictureParams.getAspectRatioFloat() : this.mPipBoundsAlgorithm.getDefaultAspectRatio());
        Rect rectStartSwipePipToHome = this.mPipTaskOrganizer.startSwipePipToHome(componentName, activityInfo, pictureInPictureParams);
        this.mPipBoundsState.setMinSize(minSize.x, minSize.y);
        this.mPipBoundsState.setMaxSize(maxSize.x, maxSize.y);
        this.mPipBoundsState.setNormalBounds(rectStartSwipePipToHome);
        LogUtil.d(TAG, "startSwipePipToHome, entryBounds: " + rectStartSwipePipToHome + ", return to launcher");
        return rectStartSwipePipToHome;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
        this.mPipTaskOrganizer.stopSwipePipToHome(i, componentName, rect, surfaceControl, rect2, rect3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMovementBounds(Rect rect, boolean z, boolean z2, boolean z3, WindowContainerTransaction windowContainerTransaction) {
        Rect rect2 = new Rect(rect);
        int iRotation = this.mPipDisplayLayoutState.getDisplayLayout().rotation();
        this.mPipBoundsAlgorithm.getInsetBounds(this.mTmpInsetBounds);
        this.mPipBoundsState.setNormalBounds(this.mPipBoundsAlgorithm.getNormalBounds());
        if (rect2.isEmpty()) {
            rect2.set(this.mPipBoundsAlgorithm.getDefaultBounds());
        }
        this.mPipTaskOrganizer.onMovementBoundsChanged(rect2, z, z2, z3, windowContainerTransaction);
        this.mPipTaskOrganizer.finishResizeForMenu(rect2);
        this.mTouchHandler.onMovementBoundsChanged(this.mTmpInsetBounds, this.mPipBoundsState.getNormalBounds(), rect2, z2, z3, iRotation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePipPositionForKeepClearAreas() {
        if (this.mIsKeyguardShowingOrAnimating || this.mPipTransitionState.shouldBlockResizeRequest()) {
            return;
        }
        Rect rectAdjust = this.mPipKeepClearAlgorithm.adjust(this.mPipBoundsState, this.mPipBoundsAlgorithm);
        if (rectAdjust.equals(this.mPipBoundsState.getBounds())) {
            return;
        }
        if (this.mPipTransitionState.hasEnteredPip()) {
            this.mPipTaskOrganizer.scheduleAnimateResizePip(rectAdjust, this.mEnterAnimationDuration, null);
        } else if (this.mPipTransitionState.isEnteringPip()) {
            this.mPipTaskOrganizer.updateAnimatorBounds(rectAdjust);
        }
    }

    public void expandPip() {
        this.mTouchHandler.getMotionHelper().expandLeavePip(false);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    @VisibleForTesting
    public boolean hasPinnedStackAnimationListener() {
        return this.mPinnedStackAnimationRecentsCallback != null;
    }

    public void hidePipMenu(Runnable runnable, Runnable runnable2) {
        this.mMenuController.hideMenu(runnable, runnable2);
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        this.mPipBoundsAlgorithm.onConfigurationChanged(this.mContext);
        this.mTouchHandler.onConfigurationChanged();
        this.mPipBoundsState.onConfigurationChanged();
        this.mPipDisplayLayoutState.onConfigurationChanged();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onDensityOrFontScaleChanged() {
        this.mPipTaskOrganizer.onDensityOrFontScaleChanged(this.mContext);
        onPipResourceDimensionsChanged();
    }

    @VisibleForTesting
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        PipController$$ExternalSyntheticLambda0 pipController$$ExternalSyntheticLambda0 = new PipController$$ExternalSyntheticLambda0();
        pipController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(pipController$$ExternalSyntheticLambda0, this);
        this.mPipInputConsumer = new PipInputConsumer(WindowManagerGlobal.getWindowManagerService(), "pip_input_consumer", this.mMainExecutor);
        this.mPipTransitionController.registerPipTransitionCallback(this, this.mMainExecutor);
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PipController$$ExternalSyntheticLambda1 pipController$$ExternalSyntheticLambda1 = new PipController$$ExternalSyntheticLambda1();
        pipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipTaskOrganizer.registerOnDisplayIdChangeCallback(pipController$$ExternalSyntheticLambda1);
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipController$$ExternalSyntheticLambda2 pipController$$ExternalSyntheticLambda2 = new PipController$$ExternalSyntheticLambda2();
        pipController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.addOnPipTransitionStateChangedListener(pipController$$ExternalSyntheticLambda2);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        int i = 0;
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(i);
        pipController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.setOnMinimalSizeChangeCallback(pipController$$ExternalSyntheticLambda3);
        PipBoundsState pipBoundsState2 = this.mPipBoundsState;
        PipController$$ExternalSyntheticLambda4 pipController$$ExternalSyntheticLambda4 = new PipController$$ExternalSyntheticLambda4();
        pipController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState2.setOnShelfVisibilityChangeCallback(pipController$$ExternalSyntheticLambda4);
        PipTouchHandler pipTouchHandler = this.mTouchHandler;
        if (pipTouchHandler != null) {
            PipInputConsumer pipInputConsumer = this.mPipInputConsumer;
            Objects.requireNonNull(pipTouchHandler);
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5();
            pipController$$ExternalSyntheticLambda5.f$0 = pipTouchHandler;
            VarHandle.storeStoreFence();
            pipInputConsumer.setInputListener(pipController$$ExternalSyntheticLambda5);
            PipInputConsumer pipInputConsumer2 = this.mPipInputConsumer;
            PipTouchHandler pipTouchHandler2 = this.mTouchHandler;
            Objects.requireNonNull(pipTouchHandler2);
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda52 = new PipController$$ExternalSyntheticLambda5();
            pipController$$ExternalSyntheticLambda52.f$0 = pipTouchHandler2;
            VarHandle.storeStoreFence();
            pipInputConsumer2.setRegistrationListener(pipController$$ExternalSyntheticLambda52);
        }
        this.mDisplayController.addDisplayChangingController(this.mRotationController);
        this.mDisplayController.addDisplayWindowListener(this.mDisplaysChangedListener);
        this.mPipDisplayLayoutState.setDisplayId(this.mContext.getDisplayId());
        Context context = this.mContext;
        this.mPipDisplayLayoutState.setDisplayLayout(new DisplayLayout(context, context.getDisplay()));
        try {
            this.mWindowManagerShellWrapper.addPinnedStackListener(this.mPinnedTaskListener);
        } catch (RemoteException e) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3110474237468854425L, 0L, TAG, String.valueOf(e));
            }
        }
        try {
            if (ActivityTaskManager.getService().getRootTaskInfo(2, 0) != null) {
                this.mPipInputConsumer.registerInputConsumer();
            }
        } catch (RemoteException | UnsupportedOperationException e2) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3110474237468854425L, 0L, TAG, String.valueOf(e2));
            }
            e2.printStackTrace();
        }
        this.mAppOpsListener.setCallback(this.mTouchHandler.getMotionHelper());
        this.mTaskStackListener.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.pip.phone.PipController.2
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityPinned(String str, int i2, int i3, int i4) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -26415654613861651L, 0L, String.valueOf(str));
                }
                PipController.this.mTouchHandler.onActivityPinned();
                PipController.this.mMediaController.onActivityPinned();
                PipController.this.mAppOpsListener.onActivityPinned(str);
                PipController.this.mPipInputConsumer.registerInputConsumer();
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2590835325021008847L, 12L, String.valueOf(runningTaskInfo.topActivity), Boolean.valueOf(z3));
                }
                if (runningTaskInfo.getWindowingMode() == 2 && z3) {
                    boolean zIsLaunchToSplit = PipController.this.mPipTaskOrganizer.isLaunchToSplit(runningTaskInfo);
                    PipController pipController = PipController.this;
                    if (zIsLaunchToSplit) {
                        pipController.mTouchHandler.getMotionHelper().expandIntoSplit();
                    } else {
                        pipController.mTouchHandler.getMotionHelper().expandLeavePip(z2);
                    }
                }
            }

            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityUnpinned() {
                ComponentName componentName = (ComponentName) PipUtils.getTopPipActivity(PipController.this.mContext).first;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6066697896891529186L, 0L, String.valueOf(componentName));
                }
                PipController.this.mTouchHandler.onActivityUnpinned(componentName);
                PipController.this.mAppOpsListener.onActivityUnpinned();
                PipController.this.mPipInputConsumer.unregisterInputConsumer();
            }
        });
        this.mPipParamsChangedForwarder.addListener(new PipParamsChangedForwarder.PipParamsChangedCallback() { // from class: com.android.wm.shell.pip.phone.PipController.3
            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onActionsChanged(List<RemoteAction> list, RemoteAction remoteAction) {
                PipController.this.mMenuController.setAppActions(list, remoteAction);
            }

            @Override // com.android.wm.shell.pip.PipParamsChangedForwarder.PipParamsChangedCallback
            public void onAspectRatioChanged(float f) {
                PipController.this.mPipBoundsState.setAspectRatio(f);
                Rect adjustedDestinationBounds = PipController.this.mPipBoundsAlgorithm.getAdjustedDestinationBounds(PipController.this.mPipBoundsState.getBounds(), PipController.this.mPipBoundsState.getAspectRatio());
                Objects.requireNonNull(adjustedDestinationBounds, "Missing destination bounds");
                boolean zEquals = adjustedDestinationBounds.equals(PipController.this.mPipBoundsState.getBounds());
                PipController pipController = PipController.this;
                if (zEquals) {
                    pipController.mTouchHandler.updateMinMaxSize(f);
                    return;
                }
                pipController.mPipTaskOrganizer.scheduleAnimateResizePip(adjustedDestinationBounds, pipController.mEnterAnimationDuration, null);
                PipController.this.mTouchHandler.onAspectRatioChanged();
                PipController.this.updateMovementBounds(null, false, false, false, null);
            }
        });
        this.mDisplayInsetsController.addInsetsChangedListener(this.mPipDisplayLayoutState.getDisplayId(), new AnonymousClass4());
        TabletopModeController tabletopModeController = this.mTabletopModeController;
        PipController$$ExternalSyntheticLambda7 pipController$$ExternalSyntheticLambda7 = new PipController$$ExternalSyntheticLambda7();
        pipController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        tabletopModeController.registerOnTabletopModeChangedListener(pipController$$ExternalSyntheticLambda7);
        Optional<OneHandedController> optional = this.mOneHandedController;
        PipController$$ExternalSyntheticLambda8 pipController$$ExternalSyntheticLambda8 = new PipController$$ExternalSyntheticLambda8(i);
        pipController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipController$$ExternalSyntheticLambda8);
        this.mShellController.addConfigurationChangeListener(this);
        this.mShellController.addKeyguardChangeListener(this);
        this.mShellController.addUserChangeListener(this);
        ShellController shellController = this.mShellController;
        PipController$$ExternalSyntheticLambda9 pipController$$ExternalSyntheticLambda9 = new PipController$$ExternalSyntheticLambda9();
        pipController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IPip.DESCRIPTOR, pipController$$ExternalSyntheticLambda9, this);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardDismissAnimationFinished() {
        this.mPipTaskOrganizer.setKeyguardShow(false);
        if (this.mPipTaskOrganizer.isInPip()) {
            this.mIsKeyguardShowingOrAnimating = false;
            this.mPipTaskOrganizer.setPipVisibility(true);
        }
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        if (this.mPipTransitionState.hasEnteredPip()) {
            this.mPipTaskOrganizer.setKeyguardShow(z);
            if (z) {
                this.mIsKeyguardShowingOrAnimating = true;
                hidePipMenu(null, null);
                this.mPipTaskOrganizer.setPipVisibility(false);
            } else {
                if (z3) {
                    return;
                }
                this.mIsKeyguardShowingOrAnimating = false;
                this.mPipTaskOrganizer.setPipVisibility(true);
            }
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionCanceled(int i) {
        onPipTransitionFinishedOrCanceled(i);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionFinished(int i) {
        onPipTransitionFinishedOrCanceled(i);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public void onPipTransitionStarted(int i, Rect rect) {
        InteractionJankMonitor.getInstance().begin(InteractionJankMonitor.Configuration.Builder.withSurface(35, this.mContext, this.mPipTaskOrganizer.getSurfaceControl(), this.mHandler).setTag(getTransitionTag(i)).setTimeout(2000L));
        if (PipAnimationController.isOutPipDirection(i)) {
            saveReentryState(rect);
        }
        this.mMainExecutor.removeCallbacks(this.mEnableTouchCallback);
        this.mTouchHandler.setTouchEnabled(false);
        PipAnimationListener pipAnimationListener = this.mPinnedStackAnimationRecentsCallback;
        if (pipAnimationListener != null) {
            pipAnimationListener.onPipAnimationStarted();
            if (i == 3) {
                this.mPinnedStackAnimationRecentsCallback.onExpandPip();
            }
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onThemeChanged() {
        this.mTouchHandler.onOverlayChanged();
        Context context = this.mContext;
        onDisplayChanged(new DisplayLayout(context, context.getDisplay()), false);
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public void onUserChanged(int i, Context context) {
        this.mMediaController.registerSessionListenerForCurrentUser();
    }

    public void saveReentryState(Rect rect) {
        this.mPipBoundsState.saveReentryState(this.mPipBoundsAlgorithm.getSnapFraction(rect));
    }

    @VisibleForTesting
    public void setPinnedStackAnimationListener(PipAnimationListener pipAnimationListener) {
        this.mPinnedStackAnimationRecentsCallback = pipAnimationListener;
        onPipResourceDimensionsChanged();
    }

    public void setTouchGesture(PipTouchGesture pipTouchGesture) {
        this.mTouchHandler.setTouchGesture(pipTouchGesture);
    }

    public void showPictureInPictureMenu() {
        this.mTouchHandler.showPictureInPictureMenu();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PipControllerPinnedTaskListener extends PinnedStackListenerForwarder.PinnedTaskListener {
        private PipControllerPinnedTaskListener() {
        }

        @Override // com.android.wm.shell.pip.PinnedStackListenerForwarder.PinnedTaskListener
        public void onImeVisibilityChanged(boolean z, int i) {
            PipController.this.mPipBoundsState.setImeVisibility(z, i);
            PipController.this.mTouchHandler.onImeVisibilityChanged(z, i);
            if (z) {
                PipController.this.updatePipPositionForKeepClearAreas();
            }
        }

        @Override // com.android.wm.shell.pip.PinnedStackListenerForwarder.PinnedTaskListener
        public void onMovementBoundsChanged(boolean z) {
            PipController.this.updateMovementBounds(null, false, z, false, null);
        }

        public /* synthetic */ PipControllerPinnedTaskListener(int i, PipController pipController) {
            this();
        }
    }
}
