package com.android.systemui.keyguard;

import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.IRemoteTransition;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor;
import com.android.systemui.keyguard.ui.viewmodel.DreamingToLockscreenTransitionViewModel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerOcclusionManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WindowManagerOcclusion";
    private final ActivityTransitionAnimator activityTransitionAnimator;
    private final CoroutineScope applicationScope;
    private final Context context;
    private final DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel;
    private final InteractionJankMonitor interactionJankMonitor;
    private final KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    private final Lazy keyguardViewController;
    private final ActivityTransitionAnimator.Controller occludeAnimationController;
    private IRemoteAnimationFinishedCallback occludeAnimationFinishedCallback;
    private final IRemoteAnimationRunner occludeByDreamAnimationRunner;
    private IRemoteTransitionFinishedCallback occludeTransitionFinishedCallback;
    public final int powerButtonY;
    private final PowerInteractor powerInteractor;
    private IRemoteAnimationFinishedCallback unoccludeAnimationFinishedCallback;
    private final IRemoteAnimationRunner unoccludeAnimationRunner;
    public final float windowCornerRadius;
    private final IRemoteTransition occludeTransition = new RemoteTransitionStub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeTransition$1
        private IRemoteTransition delegate;

        public final IRemoteTransition getDelegate() {
            return this.delegate;
        }

        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeTransition#mergeAnimation");
            IRemoteTransition iRemoteTransition = this.delegate;
            if (iRemoteTransition != null) {
                iRemoteTransition.mergeAnimation(iBinder, transitionInfo, transaction, iBinder2, iRemoteTransitionFinishedCallback);
            }
        }

        public void onTransitionConsumed(IBinder iBinder, boolean z) {
            Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeTransition#onTransitionConsumed");
            IRemoteTransition iRemoteTransition = this.delegate;
            if (iRemoteTransition != null) {
                iRemoteTransition.onTransitionConsumed(iBinder, z);
            }
        }

        public final void setDelegate(IRemoteTransition iRemoteTransition) {
            this.delegate = iRemoteTransition;
        }

        public void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            List changes;
            Object next;
            Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeTransition#startAnimation");
            WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
            final WindowManagerOcclusionManager windowManagerOcclusionManager2 = this.this$0;
            windowManagerOcclusionManager.setOccludeTransitionFinishedCallback(new IRemoteTransitionFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeTransition$1$startAnimation$1
                public void onTransitionFinished(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction2) {
                    IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback2 = iRemoteTransitionFinishedCallback;
                    if (iRemoteTransitionFinishedCallback2 != null) {
                        iRemoteTransitionFinishedCallback2.onTransitionFinished(windowContainerTransaction, transaction2);
                    }
                    windowManagerOcclusionManager2.setOccludeTransitionFinishedCallback(null);
                }
            });
            KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.getKeyguardOcclusionInteractor();
            ActivityManager.RunningTaskInfo taskInfo = null;
            if (transitionInfo != null && (changes = transitionInfo.getChanges()) != null) {
                Iterator it = changes.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((TransitionInfo.Change) next).getMode() == 1) {
                            break;
                        }
                    }
                }
                TransitionInfo.Change change = (TransitionInfo.Change) next;
                if (change != null) {
                    taskInfo = change.getTaskInfo();
                }
            }
            keyguardOcclusionInteractor.setOccludedFromRemoteAnimation(true, taskInfo);
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0.getActivityTransitionAnimator();
            ActivityTransitionAnimator.Controller occludeAnimationController = this.this$0.getOccludeAnimationController();
            CoroutineScope applicationScope = this.this$0.getApplicationScope();
            KeyguardTransitionHelper keyguardTransitionHelper = new KeyguardTransitionHelper();
            ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
            IRemoteTransition iRemoteTransitionCreateOriginTransition = activityTransitionAnimator.createOriginTransition(occludeAnimationController, applicationScope, false, false, keyguardTransitionHelper);
            this.delegate = iRemoteTransitionCreateOriginTransition;
            if (iRemoteTransitionCreateOriginTransition != null) {
                iRemoteTransitionCreateOriginTransition.startAnimation(iBinder, transitionInfo, transaction, iRemoteTransitionFinishedCallback);
            }
        }
    };
    private final IRemoteAnimationRunner occludeAnimationRunner = new IRemoteAnimationRunner.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeAnimationRunner$1
        public void onAnimationCancelled() {
            Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeAnimationRunner#onAnimationCancelled");
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            Log.d(WindowManagerOcclusionManager.Companion.getTAG(), "occludeAnimationRunner#onAnimationStart");
            WindowManagerOcclusionManager windowManagerOcclusionManager = this.this$0;
            final WindowManagerOcclusionManager windowManagerOcclusionManager2 = this.this$0;
            windowManagerOcclusionManager.setOccludeAnimationFinishedCallback(new IRemoteAnimationFinishedCallback.Stub() { // from class: com.android.systemui.keyguard.WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1
                public void onAnimationFinished() {
                    IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = iRemoteAnimationFinishedCallback;
                    if (iRemoteAnimationFinishedCallback2 != null) {
                        iRemoteAnimationFinishedCallback2.onAnimationFinished();
                    }
                    windowManagerOcclusionManager2.setOccludeAnimationFinishedCallback(null);
                }
            });
            KeyguardOcclusionInteractor keyguardOcclusionInteractor = this.this$0.getKeyguardOcclusionInteractor();
            RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) ArraysKt___ArraysKt.firstOrNull(remoteAnimationTargetArr);
            keyguardOcclusionInteractor.setOccludedFromRemoteAnimation(true, remoteAnimationTarget != null ? remoteAnimationTarget.taskInfo : null);
            ActivityTransitionAnimator activityTransitionAnimator = this.this$0.getActivityTransitionAnimator();
            ActivityTransitionAnimator.Controller occludeAnimationController = this.this$0.getOccludeAnimationController();
            ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
            activityTransitionAnimator.createEphemeralRunner(occludeAnimationController, false).onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, this.this$0.getOccludeAnimationFinishedCallback());
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final String getTAG() {
            return WindowManagerOcclusionManager.TAG;
        }
    }

    public WindowManagerOcclusionManager(KeyguardOcclusionInteractor keyguardOcclusionInteractor, ActivityTransitionAnimator activityTransitionAnimator, Lazy lazy, PowerInteractor powerInteractor, Context context, InteractionJankMonitor interactionJankMonitor, Executor executor, CoroutineScope coroutineScope, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel) {
        this.keyguardOcclusionInteractor = keyguardOcclusionInteractor;
        this.activityTransitionAnimator = activityTransitionAnimator;
        this.keyguardViewController = lazy;
        this.powerInteractor = powerInteractor;
        this.context = context;
        this.interactionJankMonitor = interactionJankMonitor;
        this.applicationScope = coroutineScope;
        this.dreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.powerButtonY = context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
        this.windowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.unoccludeAnimationRunner = new WindowManagerOcclusionManager$unoccludeAnimationRunner$1(this, executor);
        this.occludeByDreamAnimationRunner = new WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1(this, executor);
        WindowManagerOcclusionManager$occludeAnimationController$1 windowManagerOcclusionManager$occludeAnimationController$1 = new WindowManagerOcclusionManager$occludeAnimationController$1();
        windowManagerOcclusionManager$occludeAnimationController$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.occludeAnimationController = windowManagerOcclusionManager$occludeAnimationController$1;
    }

    public static /* synthetic */ void getOccludeAnimationController$annotations() {
    }

    public final ActivityTransitionAnimator getActivityTransitionAnimator() {
        return this.activityTransitionAnimator;
    }

    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    public final Context getContext() {
        return this.context;
    }

    public final DreamingToLockscreenTransitionViewModel getDreamingToLockscreenTransitionViewModel() {
        return this.dreamingToLockscreenTransitionViewModel;
    }

    public final InteractionJankMonitor getInteractionJankMonitor() {
        return this.interactionJankMonitor;
    }

    public final KeyguardOcclusionInteractor getKeyguardOcclusionInteractor() {
        return this.keyguardOcclusionInteractor;
    }

    public final Lazy getKeyguardViewController() {
        return this.keyguardViewController;
    }

    public final ActivityTransitionAnimator.Controller getOccludeAnimationController() {
        return this.occludeAnimationController;
    }

    public final IRemoteAnimationFinishedCallback getOccludeAnimationFinishedCallback() {
        return this.occludeAnimationFinishedCallback;
    }

    public final IRemoteAnimationRunner getOccludeAnimationRunner() {
        return this.occludeAnimationRunner;
    }

    public final IRemoteAnimationRunner getOccludeByDreamAnimationRunner() {
        return this.occludeByDreamAnimationRunner;
    }

    public final IRemoteTransition getOccludeTransition() {
        return this.occludeTransition;
    }

    public final IRemoteTransitionFinishedCallback getOccludeTransitionFinishedCallback() {
        return this.occludeTransitionFinishedCallback;
    }

    public final int getPowerButtonY() {
        return this.powerButtonY;
    }

    public final PowerInteractor getPowerInteractor() {
        return this.powerInteractor;
    }

    public final IRemoteAnimationFinishedCallback getUnoccludeAnimationFinishedCallback() {
        return this.unoccludeAnimationFinishedCallback;
    }

    public final IRemoteAnimationRunner getUnoccludeAnimationRunner() {
        return this.unoccludeAnimationRunner;
    }

    public final float getWindowCornerRadius() {
        return this.windowCornerRadius;
    }

    public final void setOccludeAnimationFinishedCallback(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        this.occludeAnimationFinishedCallback = iRemoteAnimationFinishedCallback;
    }

    public final void setOccludeTransitionFinishedCallback(IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
        this.occludeTransitionFinishedCallback = iRemoteTransitionFinishedCallback;
    }

    public final void setUnoccludeAnimationFinishedCallback(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        this.unoccludeAnimationFinishedCallback = iRemoteAnimationFinishedCallback;
    }
}
