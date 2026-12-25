package com.android.wm.shell.pip2.phone;

import android.annotation.NonNull;
import android.app.ActivityManager;
import android.app.PictureInPictureParams;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Debug;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.Preconditions;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.NavigationBarsListener;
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
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipKeepClearAlgorithmInterface;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.pip.util.LogUtil;
import com.oplus.pip2.OplusPipShellExt;
import com.oplus.transition.WCTExtInfoReflectionHelper;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class PipController implements ConfigurationChangeListener, PipTransitionState.PipTransitionStateChangedListener, DisplayController.OnDisplaysChangedListener, DisplayChangeController.OnDisplayChangingListener, RemoteCallable<PipController>, PipDisplayLayoutState.DisplayIdListener {
    private static final String DISPLAY_CHANGE_PIP_BOUNDS = "display_change_pip_bounds";
    private static final String JIOHOTSTAR = "in.startv.hotstar/com.hotstar.MainActivity";
    private static final String SWIPE_TO_PIP_APP_BOUNDS = "pip_app_bounds";
    private static final String SWIPE_TO_PIP_OVERLAY = "swipe_to_pip_overlay";
    private static final String TAG = "PipController";
    private Context mContext;
    private final DisplayController mDisplayController;
    private final DisplayInsetsController mDisplayInsetsController;
    private final PipImpl mImpl;
    private boolean mIsFixedRotationInTransit;
    private final ShellExecutor mMainExecutor;
    private final PipMediaController mMediaController;
    private final PipAppOpsListener mPipAppOpsListener;
    private final PipBoundsAlgorithm mPipBoundsAlgorithm;
    private final PipBoundsState mPipBoundsState;
    private final PipDesktopState mPipDesktopState;
    private final PipDisplayLayoutState mPipDisplayLayoutState;
    private final PipKeepClearAlgorithmInterface mPipKeepClearAlgorithm;
    private final PhonePipMenuController mPipMenuController;
    private PipAnimationListener mPipRecentsAnimationListener;
    private final PipScheduler mPipScheduler;
    private final PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    private final PipTouchHandler mPipTouchHandler;
    private final PipTransitionState mPipTransitionState;
    private final PipUiEventLogger mPipUiEventLogger;
    private final ShellCommandHandler mShellCommandHandler;
    private final ShellController mShellController;
    private final ShellTaskOrganizer mShellTaskOrganizer;
    private final PipSurfaceTransactionHelper.SurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    private final TabletopModeController mTabletopModeController;
    private final TaskStackListenerImpl mTaskStackListener;
    private boolean mWaitingToPlayDisplayChangeBoundsUpdate;
    private final Map<Consumer<Boolean>, Executor> mOnIsInPipStateChangedListeners = new HashMap();
    private int mFixedRotationDisplayId = -1;

    @VisibleForTesting
    final SparseArray<List<DisplayInsetsController.OnInsetsChangedListener>> mListenersPerDisplay = new SparseArray<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.pip2.phone.PipController$1, reason: invalid class name */
    class AnonymousClass1 implements DisplayInsetsController.OnInsetsChangedListener {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void lambda$insetsChanged$1(int i) {
            DisplayLayout displayLayout = PipController.this.mDisplayController.getDisplayLayout(i);
            if (displayLayout != null) {
                OplusPipShellExt oplusPipShellExt = OplusPipShellExt.getInstance();
                PipDisplayLayoutState pipDisplayLayoutState = PipController.this.mPipDisplayLayoutState;
                Rect swipePipToHomeDestinationBounds = PipController.this.mPipTransitionState.getSwipePipToHomeDestinationBounds();
                oplusPipShellExt.getClass();
                if (pipDisplayLayoutState != null && swipePipToHomeDestinationBounds != null && !swipePipToHomeDestinationBounds.isEmpty()) {
                    Rect displayBounds = pipDisplayLayoutState.getDisplayBounds();
                    z = ((displayBounds.width() > displayBounds.height()) == (displayLayout.width() > displayLayout.height()) && pipDisplayLayoutState.getRotation() == displayLayout.rotation()) ? false : true;
                    if (z) {
                        StringBuilder sb = new StringBuilder("insetsChanged skip setDisplayLayout pending=[");
                        sb.append(displayLayout.width());
                        sb.append(SurfaceAnimValueHolder.PROPERTY_X);
                        sb.append(displayLayout.height());
                        sb.append(" rot=");
                        sb.append(displayLayout.rotation());
                        sb.append("] cur=[");
                        sb.append(displayBounds.width());
                        sb.append(SurfaceAnimValueHolder.PROPERTY_X);
                        sb.append(displayBounds.height());
                        sb.append(" rot=");
                        sb.append(pipDisplayLayoutState.getRotation());
                        sb.append("] state=");
                        PipTransitionState pipTransitionState = oplusPipShellExt.mPipTransitionState;
                        sb.append(pipTransitionState != null ? pipTransitionState.getState() : -1);
                        sb.append(" swipeDest=");
                        sb.append(swipePipToHomeDestinationBounds);
                        LogUtil.logD("OplusPipShellExt", sb.toString());
                    }
                }
                if (z) {
                    return;
                }
                PipController.this.mPipDisplayLayoutState.setDisplayLayout(displayLayout);
            }
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(final int i, InsetsState insetsState) {
            boolean zContains = PipController.this.mListenersPerDisplay.contains(i);
            PipController pipController = PipController.this;
            if (zContains) {
                List<DisplayInsetsController.OnInsetsChangedListener> list = pipController.mListenersPerDisplay.get(i);
                PipController$1$$ExternalSyntheticLambda0 pipController$1$$ExternalSyntheticLambda0 = new PipController$1$$ExternalSyntheticLambda0(0);
                pipController$1$$ExternalSyntheticLambda0.f$0 = insetsState;
                VarHandle.storeStoreFence();
                list.forEach(pipController$1$$ExternalSyntheticLambda0);
            } else {
                ImeListener imeListener = new ImeListener(pipController.mDisplayController, i) { // from class: com.android.wm.shell.pip2.phone.PipController.1.1
                    @Override // com.android.wm.shell.common.ImeListener
                    public void onImeVisibilityChanged(boolean z, int i2) {
                        if (i == PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                            PipController.this.mPipTouchHandler.onImeVisibilityChanged(z, i2);
                        }
                    }
                };
                NavigationBarsListener navigationBarsListener = new NavigationBarsListener(PipController.this.mDisplayController, i) { // from class: com.android.wm.shell.pip2.phone.PipController.1.2
                    @Override // com.android.wm.shell.common.NavigationBarsListener
                    public void onNavigationBarsVisibilityChanged(@NonNull Insets insets) {
                        if (i == PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                            PipController.this.mPipDisplayLayoutState.setNavigationBarsInsets(insets);
                        }
                    }
                };
                PipController.this.mListenersPerDisplay.put(i, List.of(imeListener, navigationBarsListener));
                imeListener.insetsChanged(insetsState);
                navigationBarsListener.insetsChanged(insetsState);
            }
            if (i == PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                ShellExecutor shellExecutor = PipController.this.mMainExecutor;
                PipController$1$$ExternalSyntheticLambda1 pipController$1$$ExternalSyntheticLambda1 = new PipController$1$$ExternalSyntheticLambda1();
                pipController$1$$ExternalSyntheticLambda1.f$0 = this;
                pipController$1$$ExternalSyntheticLambda1.f$1 = i;
                VarHandle.storeStoreFence();
                shellExecutor.execute(pipController$1$$ExternalSyntheticLambda1);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class IPipImpl extends IPip.Stub implements ExternalInterfaceBinder {
        private PipController mController;
        private final SingleInstanceRemoteListener<PipController, IPipAnimationListener> mListener;
        private final PipAnimationListener mPipAnimationListener = new AnonymousClass1();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.pip2.phone.PipController$IPipImpl$1, reason: invalid class name */
        class AnonymousClass1 implements PipAnimationListener {
            public AnonymousClass1() {
            }

            @Override // com.android.wm.shell.pip2.phone.PipController.PipAnimationListener
            public void onExpandPip() {
                IPipImpl.this.mListener.call(new PipController$IPipImpl$1$$ExternalSyntheticLambda1(0));
            }

            @Override // com.android.wm.shell.pip2.phone.PipController.PipAnimationListener
            public void onPipAnimationStarted() {
                IPipImpl.this.mListener.call(new PipController$IPipImpl$1$$ExternalSyntheticLambda1(1));
            }

            @Override // com.android.wm.shell.pip2.phone.PipController.PipAnimationListener
            public void onPipResourceDimensionsChanged(IPipAnimationListener.PipResources pipResources) {
                SingleInstanceRemoteListener singleInstanceRemoteListener = IPipImpl.this.mListener;
                PipController$IPipImpl$1$$ExternalSyntheticLambda0 pipController$IPipImpl$1$$ExternalSyntheticLambda0 = new PipController$IPipImpl$1$$ExternalSyntheticLambda0();
                pipController$IPipImpl$1$$ExternalSyntheticLambda0.f$0 = pipResources;
                VarHandle.storeStoreFence();
                singleInstanceRemoteListener.call(pipController$IPipImpl$1$$ExternalSyntheticLambda0);
            }
        }

        public IPipImpl(PipController pipController) {
            this.mController = pipController;
            PipController$1$$ExternalSyntheticLambda0 pipController$1$$ExternalSyntheticLambda0 = new PipController$1$$ExternalSyntheticLambda0(1);
            pipController$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(pipController, pipController$1$$ExternalSyntheticLambda0, new PipController$IPipImpl$$ExternalSyntheticLambda6());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(PipController pipController) {
            pipController.setPipRecentsAnimationListener(this.mPipAnimationListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$setPipAnimationListener$6(IPipAnimationListener iPipAnimationListener, PipController pipController) {
            SingleInstanceRemoteListener<PipController, IPipAnimationListener> singleInstanceRemoteListener = this.mListener;
            if (iPipAnimationListener != null) {
                singleInstanceRemoteListener.register(iPipAnimationListener);
            } else {
                singleInstanceRemoteListener.unregister();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$startSwipePipToHome$2(Rect[] rectArr, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, PipController pipController) {
            rectArr[0] = pipController.getSwipePipToHomeBounds(runningTaskInfo.topActivity, runningTaskInfo.topActivityInfo, runningTaskInfo.displayId, runningTaskInfo.pictureInPictureParams, i, rect);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void abortSwipePipToHome(int i, ComponentName componentName) {
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherAppIconSize(int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda1 pipController$IPipImpl$$ExternalSyntheticLambda1 = new PipController$IPipImpl$$ExternalSyntheticLambda1();
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setLauncherAppIconSize", pipController$IPipImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setLauncherKeepClearAreaHeight(boolean z, int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda2 pipController$IPipImpl$$ExternalSyntheticLambda2 = new PipController$IPipImpl$$ExternalSyntheticLambda2();
            pipController$IPipImpl$$ExternalSyntheticLambda2.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setLauncherKeepClearAreaHeight", pipController$IPipImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationListener(IPipAnimationListener iPipAnimationListener) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda3 pipController$IPipImpl$$ExternalSyntheticLambda3 = new PipController$IPipImpl$$ExternalSyntheticLambda3();
            pipController$IPipImpl$$ExternalSyntheticLambda3.f$0 = this;
            pipController$IPipImpl$$ExternalSyntheticLambda3.f$1 = iPipAnimationListener;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "setPipAnimationListener", pipController$IPipImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setPipAnimationTypeToAlpha() {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void setShelfHeight(boolean z, int i) {
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
            Rect[] rectArr = new Rect[1];
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda4 pipController$IPipImpl$$ExternalSyntheticLambda4 = new PipController$IPipImpl$$ExternalSyntheticLambda4();
            pipController$IPipImpl$$ExternalSyntheticLambda4.f$0 = rectArr;
            pipController$IPipImpl$$ExternalSyntheticLambda4.f$1 = runningTaskInfo;
            pipController$IPipImpl$$ExternalSyntheticLambda4.f$2 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda4.f$3 = rect;
            VarHandle.storeStoreFence();
            executeRemoteCallWithTaskPermission(pipController, "startSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda4, true);
            return rectArr[0];
        }

        @Override // com.android.wm.shell.common.pip.IPip
        public void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
            if (surfaceControl != null) {
                surfaceControl.setUnreleasedWarningCallSite("PipController.stopSwipePipToHome");
            }
            Log.d(PipController.TAG, "stopSwipePipToHome componentName=" + componentName);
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
    /* loaded from: classes4.dex */
    interface PipAnimationListener {
        void onExpandPip();

        void onPipAnimationStarted();

        void onPipResourceDimensionsChanged(IPipAnimationListener.PipResources pipResources);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public class PipImpl implements Pip {
        public PipImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addOnIsInPipStateChangedListener$0(Executor executor, Consumer consumer) {
            PipController.this.addOnIsInPipStateChangedListener(executor, consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addPipExclusionBoundsChangeListener$2(Consumer consumer, Executor executor) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2959126245708513312L, 0L, String.valueOf(consumer));
            }
            PipController.this.mPipBoundsState.addPipExclusionBoundsChangeCallback(executor, consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeOnIsInPipStateChangedListener$1(Consumer consumer) {
            PipController.this.removeOnIsInPipStateChangedListener(consumer);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removePipExclusionBoundsChangeListener$3(Consumer consumer) {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3007956570924988161L, 0L, String.valueOf(consumer));
            }
            PipController.this.mPipBoundsState.removePipExclusionBoundsChangeCallback(consumer);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void addOnIsInPipStateChangedListener(@NonNull Executor executor, @NonNull Consumer<Boolean> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda1 pipController$PipImpl$$ExternalSyntheticLambda1 = new PipController$PipImpl$$ExternalSyntheticLambda1(1);
            pipController$PipImpl$$ExternalSyntheticLambda1.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda1.f$2 = executor;
            pipController$PipImpl$$ExternalSyntheticLambda1.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void addPipExclusionBoundsChangeListener(Executor executor, Consumer<Rect> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda1 pipController$PipImpl$$ExternalSyntheticLambda1 = new PipController$PipImpl$$ExternalSyntheticLambda1(0);
            pipController$PipImpl$$ExternalSyntheticLambda1.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda1.f$1 = consumer;
            pipController$PipImpl$$ExternalSyntheticLambda1.f$2 = executor;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$PipImpl$$ExternalSyntheticLambda1);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void expandPip() {
        }

        @Override // com.android.wm.shell.pip.Pip
        public void onSystemUiStateChanged(boolean z, long j) {
        }

        @Override // com.android.wm.shell.pip.Pip
        public void removeOnIsInPipStateChangedListener(@NonNull Consumer<Boolean> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5(2);
            pipController$$ExternalSyntheticLambda5.f$0 = this;
            pipController$$ExternalSyntheticLambda5.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void removePipExclusionBoundsChangeListener(Consumer<Rect> consumer) {
            ShellExecutor shellExecutor = PipController.this.mMainExecutor;
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5(1);
            pipController$$ExternalSyntheticLambda5.f$0 = this;
            pipController$$ExternalSyntheticLambda5.f$1 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(pipController$$ExternalSyntheticLambda5);
        }

        @Override // com.android.wm.shell.pip.Pip
        public void showPictureInPictureMenu() {
        }
    }

    /* renamed from: -$$Nest$monSwipePipToHomeAnimationStart, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8084$$Nest$monSwipePipToHomeAnimationStart(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3, PipController pipController) {
        pipController.onSwipePipToHomeAnimationStart(i, componentName, rect, surfaceControl, rect2, rect3);
    }

    /* renamed from: -$$Nest$msetLauncherAppIconSize, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8086$$Nest$msetLauncherAppIconSize(int i, PipController pipController) {
        pipController.setLauncherAppIconSize(i);
    }

    /* renamed from: -$$Nest$msetLauncherKeepClearAreaHeight, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8087$$Nest$msetLauncherKeepClearAreaHeight(boolean z, int i, PipController pipController) {
        pipController.setLauncherKeepClearAreaHeight(z, i);
    }

    /* renamed from: -$$Nest$msetPipRecentsAnimationListener, reason: not valid java name */
    public static /* bridge */ /* synthetic */ void m8088$$Nest$msetPipRecentsAnimationListener(PipController pipController, PipAnimationListener pipAnimationListener) {
        pipController.setPipRecentsAnimationListener(pipAnimationListener);
    }

    private PipController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PipScheduler pipScheduler, TaskStackListenerImpl taskStackListenerImpl, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipAppOpsListener pipAppOpsListener, PhonePipMenuController phonePipMenuController, PipUiEventLogger pipUiEventLogger, PipMediaController pipMediaController, TabletopModeController tabletopModeController, PipKeepClearAlgorithmInterface pipKeepClearAlgorithmInterface, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, ShellExecutor shellExecutor) {
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mPipBoundsState = pipBoundsState;
        this.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        this.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(this);
        this.mPipScheduler = pipScheduler;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mShellTaskOrganizer = shellTaskOrganizer;
        this.mPipTransitionState = pipTransitionState;
        pipTransitionState.addPipTransitionStateChangedListener(this);
        this.mPipTouchHandler = pipTouchHandler;
        this.mPipAppOpsListener = pipAppOpsListener;
        this.mPipMenuController = phonePipMenuController;
        this.mPipUiEventLogger = pipUiEventLogger;
        this.mMediaController = pipMediaController;
        this.mTabletopModeController = tabletopModeController;
        this.mPipKeepClearAlgorithm = pipKeepClearAlgorithmInterface;
        this.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        this.mPipDesktopState = pipDesktopState;
        this.mMainExecutor = shellExecutor;
        this.mImpl = new PipImpl();
        this.mSurfaceControlTransactionFactory = new PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory();
        if (PipFlags.isPip2ExperimentEnabled()) {
            PipController$$ExternalSyntheticLambda4 pipController$$ExternalSyntheticLambda4 = new PipController$$ExternalSyntheticLambda4(0);
            pipController$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(pipController$$ExternalSyntheticLambda4, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOnIsInPipStateChangedListener(@NonNull Executor executor, @NonNull Consumer<Boolean> consumer) {
        if (consumer != null) {
            this.mOnIsInPipStateChangedListeners.put(consumer, executor);
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5(0);
            pipController$$ExternalSyntheticLambda5.f$0 = this;
            pipController$$ExternalSyntheticLambda5.f$1 = consumer;
            VarHandle.storeStoreFence();
            executor.execute(pipController$$ExternalSyntheticLambda5);
        }
    }

    private void clearFixedRotationInTransit(int i) {
        if (this.mIsFixedRotationInTransit && this.mFixedRotationDisplayId == i) {
            this.mIsFixedRotationInTransit = false;
            this.mFixedRotationDisplayId = -1;
        }
    }

    public static PipController create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, DisplayInsetsController displayInsetsController, PipBoundsState pipBoundsState, PipBoundsAlgorithm pipBoundsAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PipScheduler pipScheduler, TaskStackListenerImpl taskStackListenerImpl, ShellTaskOrganizer shellTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipAppOpsListener pipAppOpsListener, PhonePipMenuController phonePipMenuController, PipUiEventLogger pipUiEventLogger, PipMediaController pipMediaController, TabletopModeController tabletopModeController, PipKeepClearAlgorithmInterface pipKeepClearAlgorithmInterface, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, PipDesktopState pipDesktopState, ShellExecutor shellExecutor) {
        if (context.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return new PipController(context, shellInit, shellCommandHandler, shellController, displayController, displayInsetsController, pipBoundsState, pipBoundsAlgorithm, pipDisplayLayoutState, pipScheduler, taskStackListenerImpl, shellTaskOrganizer, pipTransitionState, pipTouchHandler, pipAppOpsListener, phonePipMenuController, pipUiEventLogger, pipMediaController, tabletopModeController, pipKeepClearAlgorithmInterface, pipSurfaceTransactionHelper, pipDesktopState, shellExecutor);
        }
        if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
            return null;
        }
        ProtoLogImpl_938057023.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -1604738762234449471L, 0L, String.valueOf(TAG));
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ExternalInterfaceBinder createExternalInterface() {
        return new IPipImpl(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dump(PrintWriter printWriter, String str) {
        printWriter.println(TAG);
        PipUtils.dump(printWriter, "  ");
        this.mPipBoundsAlgorithm.dump(printWriter, "  ");
        this.mPipBoundsState.dump(printWriter, "  ");
        this.mPipDisplayLayoutState.dump(printWriter, "  ");
        this.mPipTransitionState.dump(printWriter, "  ");
        this.mPipMenuController.dump(printWriter, "  ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getSwipePipToHomeBounds(ComponentName componentName, ActivityInfo activityInfo, int i, PictureInPictureParams pictureInPictureParams, int i2, Rect rect) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8767559398966243625L, 0L, String.valueOf(componentName));
        }
        if (this.mPipTransitionState.isInPip() || this.mPipTransitionState.isEnterPipScheduled()) {
            if (!ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                return null;
            }
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -4865884633968264689L, 0L, null);
            return null;
        }
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        if (displayLayout != null) {
            this.mPipDisplayLayoutState.setDisplayId(i);
            this.mPipDisplayLayoutState.setDisplayLayout(displayLayout);
        }
        this.mPipBoundsState.setNamedUnrestrictedKeepClearArea(0, rect);
        this.mPipDisplayLayoutState.rotateTo(i2);
        this.mPipBoundsState.setBoundsStateForEntry(componentName, activityInfo, pictureInPictureParams, this.mPipBoundsAlgorithm);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
        Rect entryDestinationBounds = this.mPipBoundsAlgorithm.getEntryDestinationBounds();
        this.mPipTransitionState.setSwipePipToHomeDestinationBounds(entryDestinationBounds);
        return entryDestinationBounds;
    }

    private void handleJumpcutBoundsUpdate(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect) {
        SurfaceControl pinnedTaskLeash = this.mPipTransitionState.getPinnedTaskLeash();
        transaction.merge(transaction2);
        transaction.setPosition(pinnedTaskLeash, rect.left, rect.top);
        this.mPipSurfaceTransactionHelper.round(transaction, pinnedTaskLeash, true).shadow(transaction, pinnedTaskLeash, true);
        this.mPipSurfaceTransactionHelper.round(transaction2, pinnedTaskLeash, true).shadow(transaction2, pinnedTaskLeash, true);
        transaction.apply();
        this.mPipScheduler.scheduleFinishPipBoundsChange(rect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addOnIsInPipStateChangedListener$9(Consumer consumer) {
        consumer.accept(Boolean.valueOf(this.mPipTransitionState.isInPip()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisplayChange$2(Rect rect) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(DISPLAY_CHANGE_PIP_BOUNDS, rect);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisplayRemoved$1(Rect rect) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(DISPLAY_CHANGE_PIP_BOUNDS, rect);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onInit$0(boolean z) {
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
        if (this.mPipTransitionState.isInPip()) {
            Rect bounds = this.mPipBoundsState.getBounds();
            Point screenEdgeInsets = this.mPipDisplayLayoutState.getScreenEdgeInsets();
            if ((screenEdgeInsets.y * 2) + bounds.height() > displayBounds.height() / 2) {
                return;
            }
            Rect rectAdjust = this.mPipKeepClearAlgorithm.adjust(this.mPipBoundsState, this.mPipBoundsAlgorithm);
            if (rectAdjust.equals(this.mPipBoundsState.getBounds())) {
                return;
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -9189681249412891228L, 0L, String.valueOf(this.mPipBoundsState.getBounds()), String.valueOf(rectAdjust));
            }
            this.mPipTouchHandler.getMotionHelper().moveToBounds(rectAdjust);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPipTransitionStateChanged$5(Consumer consumer) {
        consumer.accept(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPipTransitionStateChanged$6(Consumer consumer, Executor executor) {
        PipController$$ExternalSyntheticLambda4 pipController$$ExternalSyntheticLambda4 = new PipController$$ExternalSyntheticLambda4(1);
        pipController$$ExternalSyntheticLambda4.f$0 = consumer;
        VarHandle.storeStoreFence();
        executor.execute(pipController$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPipTransitionStateChanged$7(Consumer consumer) {
        consumer.accept(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onPipTransitionStateChanged$8(Consumer consumer, Executor executor) {
        PipController$$ExternalSyntheticLambda4 pipController$$ExternalSyntheticLambda4 = new PipController$$ExternalSyntheticLambda4(2);
        pipController$$ExternalSyntheticLambda4.f$0 = consumer;
        VarHandle.storeStoreFence();
        executor.execute(pipController$$ExternalSyntheticLambda4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshPipBoundsAfterDisplayRotated$3(Rect rect) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(DISPLAY_CHANGE_PIP_BOUNDS, rect);
        this.mPipTransitionState.lambda$postState$0(5, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLauncherKeepClearAreaHeight$4(boolean z, int i) {
        if (z) {
            this.mPipBoundsState.setNamedUnrestrictedKeepClearArea(0, new Rect(0, this.mPipDisplayLayoutState.getDisplayBounds().bottom - i, this.mPipDisplayLayoutState.getDisplayBounds().right, this.mPipDisplayLayoutState.getDisplayBounds().bottom));
        } else {
            this.mPipBoundsState.setNamedUnrestrictedKeepClearArea(0, null);
        }
        this.mPipTouchHandler.onShelfVisibilityChanged(z, i);
    }

    private void onPipResourceDimensionsChanged() {
        PipAnimationListener pipAnimationListener = this.mPipRecentsAnimationListener;
        if (pipAnimationListener != null) {
            pipAnimationListener.onPipResourceDimensionsChanged(this.mPipSurfaceTransactionHelper.getPipResources());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSwipePipToHomeAnimationStart(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -394357184756239568L, 0L, String.valueOf(componentName));
        }
        int state = this.mPipTransitionState.getState();
        if (this.mPipTransitionState.isInPip() || state == 3) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("ignore late stopSwipePipToHome while already in/entering pip, component=");
            sb.append(componentName);
            sb.append(" state=");
            sb.append(this.mPipTransitionState);
            sb.append(" overlayNull=");
            sb.append(surfaceControl == null);
            sb.append(" callers=");
            sb.append(Debug.getCallers(5));
            LogUtil.logD(str, sb.toString());
            if (surfaceControl != null) {
                surfaceControl.release();
            }
            this.mPipTransitionState.resetSwipePipToHomeState();
            return;
        }
        if (state != 2) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(SWIPE_TO_PIP_OVERLAY, surfaceControl);
            bundle.putParcelable(SWIPE_TO_PIP_APP_BOUNDS, rect2);
            this.mPipTransitionState.lambda$postState$0(1, bundle);
        } else {
            if (rect2 == null || rect2.isEmpty()) {
                String str2 = TAG;
                StringBuilder sb2 = new StringBuilder("invalid appBounds stopSwipePipToHome swipe handoff while scheduled enter pip, component=");
                sb2.append(componentName);
                sb2.append(" state=");
                sb2.append(this.mPipTransitionState);
                sb2.append(" overlayNull=");
                sb2.append(surfaceControl == null);
                LogUtil.logD(str2, sb2.toString());
                if (surfaceControl != null) {
                    surfaceControl.release();
                    return;
                }
                return;
            }
            String str3 = TAG;
            StringBuilder sb3 = new StringBuilder("accept late stopSwipePipToHome swipe handoff while scheduled enter pip, component=");
            sb3.append(componentName);
            sb3.append(" state=");
            sb3.append(this.mPipTransitionState);
            sb3.append(" overlayNull=");
            sb3.append(surfaceControl == null);
            LogUtil.logD(str3, sb3.toString());
            this.mPipTransitionState.setSwipePipToHomeState(surfaceControl, rect2);
        }
        if (surfaceControl != null) {
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            this.mShellTaskOrganizer.reparentChildSurfaceToTask(i, surfaceControl, transaction);
            transaction.setLayer(surfaceControl, Integer.MAX_VALUE);
            transaction.apply();
        }
        PipAnimationListener pipAnimationListener = this.mPipRecentsAnimationListener;
        if (pipAnimationListener != null) {
            pipAnimationListener.onPipAnimationStarted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOnIsInPipStateChangedListener(@NonNull Consumer<Boolean> consumer) {
        if (consumer != null) {
            this.mOnIsInPipStateChangedListeners.remove(consumer);
        }
    }

    private void setDisplayLayout(DisplayLayout displayLayout) {
        this.mPipDisplayLayoutState.setDisplayLayout(displayLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLauncherAppIconSize(int i) {
        this.mPipBoundsState.getLauncherState().setAppIconSizePx(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLauncherKeepClearAreaHeight(boolean z, int i) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3459105394737332524L, 7L, Boolean.valueOf(z), Long.valueOf(i));
        }
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipController$$ExternalSyntheticLambda9 pipController$$ExternalSyntheticLambda9 = new PipController$$ExternalSyntheticLambda9();
        pipController$$ExternalSyntheticLambda9.f$0 = this;
        pipController$$ExternalSyntheticLambda9.f$1 = z;
        pipController$$ExternalSyntheticLambda9.f$2 = i;
        VarHandle.storeStoreFence();
        pipTransitionState.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPipRecentsAnimationListener(PipAnimationListener pipAnimationListener) {
        this.mPipRecentsAnimationListener = pipAnimationListener;
        onPipResourceDimensionsChanged();
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    public PipImpl getPipImpl() {
        return this.mImpl;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public boolean isFixedRotationInTransit(int i) {
        return this.mIsFixedRotationInTransit && this.mFixedRotationDisplayId == i;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        this.mPipDisplayLayoutState.onConfigurationChanged();
        this.mPipTouchHandler.onConfigurationChanged();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onDensityOrFontScaleChanged() {
        onPipResourceDimensionsChanged();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayAdded(int i) {
        if (i != this.mPipDisplayLayoutState.getDisplayId()) {
            return;
        }
        setDisplayLayout(this.mDisplayController.getDisplayLayout(i));
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        if (i != this.mPipDisplayLayoutState.getDisplayId()) {
            String str = TAG;
            StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "onDisplayChange early return for diff display. displayId: ", " ,mPipDisplayLayoutState displayId: ");
            sbM.append(this.mPipDisplayLayoutState.getDisplayId());
            LogUtil.logD(str, sbM.toString());
            return;
        }
        float snapFraction = this.mPipBoundsAlgorithm.getSnapAlgorithm().getSnapFraction(this.mPipBoundsState.getBounds(), this.mPipBoundsAlgorithm.getMovementBounds(this.mPipBoundsState.getBounds()), this.mPipBoundsState.getStashedState());
        setDisplayLayout(this.mDisplayController.getDisplayLayout(i));
        if (i3 != -1) {
            this.mPipDisplayLayoutState.rotateTo(i3);
        }
        String str2 = TAG;
        LogUtil.logD(str2, "onDisplayChange displayBounds=" + this.mPipDisplayLayoutState.getDisplayBounds() + " ,rotation=" + this.mPipDisplayLayoutState.getRotation());
        int i4 = 0;
        if (!this.mPipTransitionState.isInPip() && !this.mPipTransitionState.isEnterPipScheduled()) {
            if (this.mPipTransitionState.isInFixedRotation()) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                    ProtoLogImpl_938057023.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 7857351895349474115L, 0L, null);
                }
                this.mPipTransitionState.setInFixedRotation(false);
                return;
            }
            return;
        }
        this.mPipMenuController.hideMenu();
        if (this.mPipTransitionState.isInFixedRotation()) {
            this.mPipTouchHandler.updateMovementBounds();
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_TRANSITIONS_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 8077115645199005448L, 0L, null);
            }
            this.mPipTransitionState.setInFixedRotation(false);
        } else {
            updateBoundsOnDisplayChange(snapFraction);
        }
        WindowContainerToken pipTaskToken = this.mPipTransitionState.getPipTaskToken();
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTaskToken == null) {
            Log.d(str2, "PipController.onDisplayChange no PiP task token state=" + pipTransitionState.getState());
            Rect bounds = this.mPipBoundsState.getBounds();
            PipTransitionState pipTransitionState2 = this.mPipTransitionState;
            PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(i4);
            pipController$$ExternalSyntheticLambda3.f$0 = this;
            pipController$$ExternalSyntheticLambda3.f$1 = bounds;
            VarHandle.storeStoreFence();
            pipTransitionState2.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda3);
        } else {
            pipTransitionState.setIsDisplayChangeScheduled(true);
            windowContainerTransaction.setBounds(this.mPipTransitionState.getPipTaskToken(), this.mPipBoundsState.getBounds());
            OplusPipShellExt.getInstance().getClass();
            WCTExtInfoReflectionHelper.setPipBoundsChange(windowContainerTransaction, true);
        }
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public void onDisplayIdChanged(@NonNull Context context) {
        this.mContext = context;
        onPipResourceDimensionsChanged();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onDisplayRemoved(int i) {
        if (this.mPipTransitionState.isInPip()) {
            if (i == this.mPipDisplayLayoutState.getDisplayId()) {
                this.mPipTransitionState.setState(8);
                this.mPipTransitionState.setState(9);
                this.mPipDisplayLayoutState.setDisplayId(0);
                this.mPipDisplayLayoutState.setDisplayLayout(this.mDisplayController.getDisplayLayout(0));
            } else if (!this.mPipDesktopState.isFreeFloatingPipEnabled()) {
                Rect bounds = this.mPipBoundsState.getBounds();
                updateBoundsOnDisplayChange(this.mPipBoundsAlgorithm.getSnapAlgorithm().getSnapFraction(bounds, this.mPipBoundsAlgorithm.getMovementBounds(bounds), this.mPipBoundsState.getStashedState()));
                Rect bounds2 = this.mPipBoundsState.getBounds();
                if (!bounds.equals(bounds2)) {
                    PipTransitionState pipTransitionState = this.mPipTransitionState;
                    PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(2);
                    pipController$$ExternalSyntheticLambda3.f$0 = this;
                    pipController$$ExternalSyntheticLambda3.f$1 = bounds2;
                    VarHandle.storeStoreFence();
                    pipTransitionState.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda3);
                }
            }
        }
        this.mListenersPerDisplay.remove(i);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onFixedRotationFinished(int i) {
        clearFixedRotationInTransit(i);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public void onFixedRotationStarted(int i, int i2) {
        this.mIsFixedRotationInTransit = true;
        this.mFixedRotationDisplayId = i;
    }

    @VisibleForTesting
    public void onInit() {
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        PipController$$ExternalSyntheticLambda0 pipController$$ExternalSyntheticLambda0 = new PipController$$ExternalSyntheticLambda0();
        pipController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(pipController$$ExternalSyntheticLambda0, this);
        this.mPipDisplayLayoutState.setDisplayId(this.mContext.getDisplayId());
        Context context = this.mContext;
        this.mPipDisplayLayoutState.setDisplayLayout(new DisplayLayout(context, context.getDisplay()));
        this.mDisplayController.addDisplayChangingController(this);
        this.mDisplayController.addDisplayWindowListener(this);
        this.mDisplayInsetsController.addGlobalInsetsChangedListener(new AnonymousClass1());
        ShellController shellController = this.mShellController;
        PipController$$ExternalSyntheticLambda1 pipController$$ExternalSyntheticLambda1 = new PipController$$ExternalSyntheticLambda1();
        pipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface(IPip.DESCRIPTOR, pipController$$ExternalSyntheticLambda1, this);
        this.mShellController.addConfigurationChangeListener(this);
        OplusPipShellExt.getInstance().setPipController(this);
        this.mTaskStackListener.addListener(new TaskStackListenerCallback() { // from class: com.android.wm.shell.pip2.phone.PipController.2
            @Override // com.android.wm.shell.common.TaskStackListenerCallback
            public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
                ComponentName componentName;
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2599283735439031462L, 92L, String.valueOf(runningTaskInfo.topActivity), Boolean.valueOf(z3), Long.valueOf(runningTaskInfo.displayId), Long.valueOf(PipController.this.mPipDisplayLayoutState.getDisplayId()));
                }
                if (runningTaskInfo.getWindowingMode() == 2 && runningTaskInfo.displayId == PipController.this.mPipDisplayLayoutState.getDisplayId()) {
                    if (z3 || (componentName = runningTaskInfo.topActivity) == null || !PipController.JIOHOTSTAR.equals(componentName.flattenToShortString())) {
                        PipController.this.mPipScheduler.scheduleExitPipViaExpand(z3, PipController.this.mPipDisplayLayoutState.getDisplayId());
                        return;
                    }
                    LogUtil.logD(PipController.TAG, "onActivityRestartAttempt, not exit pip from lockscreen for task: " + runningTaskInfo);
                }
            }
        });
        TabletopModeController tabletopModeController = this.mTabletopModeController;
        PipController$$ExternalSyntheticLambda2 pipController$$ExternalSyntheticLambda2 = new PipController$$ExternalSyntheticLambda2();
        pipController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        tabletopModeController.registerOnTabletopModeChangedListener(pipController$$ExternalSyntheticLambda2);
        this.mPipAppOpsListener.setCallback(this.mPipTouchHandler.getMotionHelper());
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        ComponentName componentName;
        final int i3 = 1;
        if (i2 == 1) {
            Preconditions.checkState(bundle != null, "No extra bundle for " + this.mPipTransitionState);
            SurfaceControl surfaceControl = (SurfaceControl) bundle.getParcelable(SWIPE_TO_PIP_OVERLAY, SurfaceControl.class);
            Rect rect = (Rect) bundle.getParcelable(SWIPE_TO_PIP_APP_BOUNDS, Rect.class);
            Preconditions.checkState(rect != null, "App bounds can't be null for " + this.mPipTransitionState);
            this.mPipTransitionState.setSwipePipToHomeState(surfaceControl, rect);
            return;
        }
        if (i2 == 9) {
            this.mPipAppOpsListener.onActivityUnpinned();
            this.mPipUiEventLogger.setTaskInfo(null);
            this.mOnIsInPipStateChangedListeners.forEach(new BiConsumer() { // from class: com.android.wm.shell.pip2.phone.PipController$$ExternalSyntheticLambda6
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    Consumer consumer = (Consumer) obj;
                    Executor executor = (Executor) obj2;
                    switch (i3) {
                        case 0:
                            PipController.lambda$onPipTransitionStateChanged$6(consumer, executor);
                            break;
                        default:
                            PipController.lambda$onPipTransitionStateChanged$8(consumer, executor);
                            break;
                    }
                }
            });
            clearFixedRotationInTransit(this.mPipDisplayLayoutState.getDisplayId());
            return;
        }
        if (i2 != 4) {
            if (i2 != 5) {
                if (i2 == 6 && this.mWaitingToPlayDisplayChangeBoundsUpdate) {
                    this.mWaitingToPlayDisplayChangeBoundsUpdate = false;
                    handleJumpcutBoundsUpdate((SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class), (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class), (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class));
                    return;
                }
                return;
            }
            Rect rect2 = (Rect) bundle.getParcelable(DISPLAY_CHANGE_PIP_BOUNDS, Rect.class);
            boolean z = rect2 != null;
            this.mWaitingToPlayDisplayChangeBoundsUpdate = z;
            if (z) {
                this.mPipScheduler.scheduleAnimateResizePip(rect2);
                return;
            }
            return;
        }
        TaskInfo pipTaskInfo = this.mPipTransitionState.getPipTaskInfo();
        if (pipTaskInfo != null && (componentName = pipTaskInfo.topActivity) != null) {
            this.mPipAppOpsListener.onActivityPinned(componentName.getPackageName());
            this.mPipUiEventLogger.setTaskInfo(pipTaskInfo);
            this.mMediaController.onActivityPinned();
        }
        if (this.mPipTransitionState.isInSwipePipToHomeTransition()) {
            this.mPipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_AUTO_ENTER);
            this.mPipTransitionState.resetSwipePipToHomeState();
        } else {
            boolean zIsContentPip = PipUtils.isContentPip(pipTaskInfo);
            PipUiEventLogger pipUiEventLogger = this.mPipUiEventLogger;
            if (zIsContentPip) {
                pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER_CONTENT_PIP);
            } else {
                pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER);
            }
        }
        Map<Consumer<Boolean>, Executor> map = this.mOnIsInPipStateChangedListeners;
        final int i4 = z ? 1 : 0;
        map.forEach(new BiConsumer() { // from class: com.android.wm.shell.pip2.phone.PipController$$ExternalSyntheticLambda6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                Consumer consumer = (Consumer) obj;
                Executor executor = (Executor) obj2;
                switch (i4) {
                    case 0:
                        PipController.lambda$onPipTransitionStateChanged$6(consumer, executor);
                        break;
                    default:
                        PipController.lambda$onPipTransitionStateChanged$8(consumer, executor);
                        break;
                }
            }
        });
        clearFixedRotationInTransit(this.mPipDisplayLayoutState.getDisplayId());
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onThemeChanged() {
        Context context = this.mContext;
        setDisplayLayout(new DisplayLayout(context, context.getDisplay()));
    }

    public void refreshPipBoundsAfterDisplayRotated() {
        int displayId;
        DisplayLayout displayLayout;
        if (this.mPipTransitionState.isInPip() && (displayLayout = this.mDisplayController.getDisplayLayout((displayId = this.mPipDisplayLayoutState.getDisplayId()))) != null) {
            this.mPipTransitionState.setInFixedRotation(false);
            onDisplayChange(displayId, -1, displayLayout.rotation(), null, new WindowContainerTransaction());
            this.mPipTransitionState.setIsDisplayChangeScheduled(false);
            Rect rect = new Rect(this.mPipBoundsState.getBounds());
            PipTransitionState pipTransitionState = this.mPipTransitionState;
            PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(1);
            pipController$$ExternalSyntheticLambda3.f$0 = this;
            pipController$$ExternalSyntheticLambda3.f$1 = rect;
            VarHandle.storeStoreFence();
            pipTransitionState.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda3);
        }
    }

    @VisibleForTesting
    public void updateBoundsOnDisplayChange(float f) {
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.getAspectRatio());
        float boundsScale = this.mPipBoundsState.getBoundsScale();
        Rect rect = new Rect(0, 0, (int) Math.ceil(this.mPipBoundsState.getMaxSize().x * boundsScale), (int) Math.ceil(this.mPipBoundsState.getMaxSize().y * boundsScale));
        if (rect.width() < this.mPipBoundsState.getMinSize().x) {
            rect.set(0, 0, this.mPipBoundsState.getMinSize().x, this.mPipBoundsState.getMinSize().y);
        }
        if (this.mPipBoundsState.isStashed()) {
            DisplayCutout displayCutout = this.mPipBoundsState.getDisplayLayout().getDisplayCutout();
            if ((this.mPipBoundsState.getStashedState() == 1 && displayCutout != null && !displayCutout.getBoundingRectLeft().isEmpty()) || (this.mPipBoundsState.getStashedState() == 2 && displayCutout != null && !displayCutout.getBoundingRectRight().isEmpty())) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3400345465192987430L, 0L, null);
                }
                this.mPipBoundsState.setStashed(0);
            }
        }
        this.mPipBoundsAlgorithm.getSnapAlgorithm().applySnapFraction(rect, this.mPipBoundsAlgorithm.getMovementBounds(rect), f, this.mPipBoundsState.getStashedState(), this.mPipBoundsState.getStashOffset(), this.mPipDisplayLayoutState.getDisplayBounds(), this.mPipDisplayLayoutState.getDisplayLayout().stableInsets());
        this.mPipBoundsState.setBounds(rect);
        this.mPipTouchHandler.updateMovementBounds();
        this.mPipTouchHandler.setUserResizeBounds(rect);
    }
}
