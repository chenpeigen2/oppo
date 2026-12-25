package com.android.systemui.keyguard;

import android.app.IActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.domain.interactor.KeyguardDismissTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardShowWhileAwakeInteractor;
import com.android.systemui.keyguard.ui.binder.KeyguardSurfaceBehindParamsApplier;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import com.android.wm.shell.shared.compat.AnimatedSurface;
import com.android.wm.shell.shared.compat.SurfaceTransition;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowManagerLockscreenVisibilityManager {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WindowManagerLsVis";
    private final IActivityTaskManager activityTaskManagerService;
    private final Lazy deviceEntryInteractor;
    private final Executor executor;
    private SurfaceTransition.Params goingAwayRemoteAnimationParams;
    public boolean isAodVisible;
    public boolean isKeyguardGoingAway;
    private Boolean isLockscreenShowing;
    private final KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor;
    private Integer keyguardGoingAwayRequestedForUserId;
    private final KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindAnimator;
    private final KeyguardTransitions keyguardTransitions;
    private final LockPatternUtils lockPatternUtils;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Executor uiBgExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.WindowManagerLockscreenVisibilityManager$setSurfaceBehindVisibility$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ WindowManagerLockscreenVisibilityManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d(WindowManagerLockscreenVisibilityManager.TAG, "ATMS#keyguardGoingAway()");
                    try {
                        this.this$0.activityTaskManagerService.keyguardGoingAway(0);
                        break;
                    } catch (RemoteException e) {
                        this.this$0.setKeyguardGoingAway(false);
                        Log.e(WindowManagerLockscreenVisibilityManager.TAG, "Remote exception", e);
                        return;
                    }
                default:
                    Log.d(WindowManagerLockscreenVisibilityManager.TAG, "Finishing remote animation.");
                    SurfaceTransition.Params params = this.this$0.goingAwayRemoteAnimationParams;
                    if (params != null) {
                        params.invokeCallback();
                    }
                    this.this$0.goingAwayRemoteAnimationParams = null;
                    this.this$0.setKeyguardGoingAway(false);
                    this.this$0.keyguardSurfaceBehindAnimator.notifySurfaceReleased();
                    break;
            }
        }
    }

    public static Unit $r8$lambda$t2DuOb68ATQI7mPeSAbPSYxH9KA(SurfaceTransition.Params params, WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager) {
        Log.d(TAG, "onKeyguardGoingAwayRemoteAnimationStart: Dismiss transition was not started; we're already GONE. Ending remote animation.");
        params.invokeCallback(params.getStartTransaction());
        windowManagerLockscreenVisibilityManager.setKeyguardGoingAway(false);
        return Unit.INSTANCE;
    }

    public WindowManagerLockscreenVisibilityManager(Executor executor, Executor executor2, IActivityTaskManager iActivityTaskManager, KeyguardStateController keyguardStateController, KeyguardSurfaceBehindParamsApplier keyguardSurfaceBehindParamsApplier, KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, KeyguardTransitions keyguardTransitions, SelectedUserInteractor selectedUserInteractor, LockPatternUtils lockPatternUtils, KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor, Lazy lazy) {
        this.executor = executor;
        this.uiBgExecutor = executor2;
        this.activityTaskManagerService = iActivityTaskManager;
        this.keyguardStateController = keyguardStateController;
        this.keyguardSurfaceBehindAnimator = keyguardSurfaceBehindParamsApplier;
        this.keyguardDismissTransitionInteractor = keyguardDismissTransitionInteractor;
        this.keyguardTransitions = keyguardTransitions;
        this.selectedUserInteractor = selectedUserInteractor;
        this.lockPatternUtils = lockPatternUtils;
        this.keyguardShowWhileAwakeInteractor = keyguardShowWhileAwakeInteractor;
        this.deviceEntryInteractor = lazy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setKeyguardGoingAway(boolean z) {
        ((KeyguardStateControllerImpl) this.keyguardStateController).notifyKeyguardGoingAway(z);
        if (z) {
            this.keyguardGoingAwayRequestedForUserId = Integer.valueOf(this.selectedUserInteractor.getSelectedUserId());
        }
        this.isKeyguardGoingAway = z;
    }

    public static void setWmLockscreenState$default(WindowManagerLockscreenVisibilityManager windowManagerLockscreenVisibilityManager, Boolean bool, boolean z, String str, boolean z2, int i) {
        if ((i & 1) != 0) {
            bool = windowManagerLockscreenVisibilityManager.isLockscreenShowing;
        }
        if ((i & 2) != 0) {
            z = windowManagerLockscreenVisibilityManager.isAodVisible;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if (bool == null) {
            Log.d(TAG, "isAodVisible=" + z + ", but lockscreenShowing=null. Waiting fornon-null lockscreenShowing before calling ATMS#setLockScreenShown, whichwill happen once KeyguardTransitionBootInteractor starts the boot transition.");
            windowManagerLockscreenVisibilityManager.isAodVisible = z;
            return;
        }
        if (z2 && Intrinsics.areEqual(windowManagerLockscreenVisibilityManager.isLockscreenShowing, Boolean.TRUE) && bool.booleanValue()) {
            Log.d(TAG, "#setWmLockscreenState: lockscreenShowing=true; explicitly re-showing");
        } else if (Intrinsics.areEqual(windowManagerLockscreenVisibilityManager.isLockscreenShowing, bool) && windowManagerLockscreenVisibilityManager.isAodVisible == z && !windowManagerLockscreenVisibilityManager.isKeyguardGoingAway) {
            Log.d(TAG, "#setWmLockscreenState: lockscreenShowing=" + bool + " and isAodVisible=" + z + " were both unchanged and we're not going away, not forwarding to ATMS.");
            return;
        }
        windowManagerLockscreenVisibilityManager.isLockscreenShowing = bool;
        windowManagerLockscreenVisibilityManager.isAodVisible = z;
        Log.d(TAG, "Enqueuing ATMS#setLockScreenShown(" + bool + ", " + z + ") on uiBgExecutor");
        Executor executor = windowManagerLockscreenVisibilityManager.uiBgExecutor;
        WindowManagerLockscreenVisibilityManager$setWmLockscreenState$1 windowManagerLockscreenVisibilityManager$setWmLockscreenState$1 = new WindowManagerLockscreenVisibilityManager$setWmLockscreenState$1();
        windowManagerLockscreenVisibilityManager$setWmLockscreenState$1.$lockscreenShowing = bool;
        windowManagerLockscreenVisibilityManager$setWmLockscreenState$1.$aodVisible = z;
        windowManagerLockscreenVisibilityManager$setWmLockscreenState$1.$reason = str;
        windowManagerLockscreenVisibilityManager$setWmLockscreenState$1.this$0 = windowManagerLockscreenVisibilityManager;
        VarHandle.storeStoreFence();
        executor.execute(windowManagerLockscreenVisibilityManager$setWmLockscreenState$1);
    }

    public final void endKeyguardGoingAwayAnimation() {
        if (!this.isKeyguardGoingAway) {
            Log.d(TAG, "#endKeyguardGoingAwayAnimation() called when isKeyguardGoingAway=false. Short-circuiting.");
            return;
        }
        Executor executor = this.executor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final boolean onKeyguardGoingAwayRemoteAnimationStart(SurfaceTransition.Params params) {
        this.goingAwayRemoteAnimationParams = params;
        int selectedUserId = this.selectedUserInteractor.getSelectedUserId();
        Integer num = this.keyguardGoingAwayRequestedForUserId;
        if (num == null || num.intValue() != selectedUserId) {
            if (this.lockPatternUtils.isSecure(selectedUserId)) {
                this.keyguardShowWhileAwakeInteractor.onSwitchedToSecureUserWhileKeyguardGoingAway();
            } else {
                KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor = this.keyguardDismissTransitionInteractor;
                KeyguardDismissTransitionInteractor.Companion companion = KeyguardDismissTransitionInteractor.Companion;
                keyguardDismissTransitionInteractor.startDismissKeyguardTransition("User switch during keyguard going away, and new user is insecure", null);
            }
            Log.d(TAG, "User switched during keyguard going away - ending remote animation.");
            endKeyguardGoingAwayAnimation();
            return false;
        }
        if (!this.isKeyguardGoingAway) {
            WindowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0 windowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0 = new WindowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0();
            windowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0.f$0 = params;
            windowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0.f$1 = this;
            VarHandle.storeStoreFence();
            this.keyguardDismissTransitionInteractor.startDismissKeyguardTransition("Going away remote animation started", windowManagerLockscreenVisibilityManager$$ExternalSyntheticLambda0);
            setKeyguardGoingAway(true);
        }
        AnimatedSurface[] apps = params.getApps();
        if (apps != null) {
            if (!(apps.length == 0)) {
                this.keyguardSurfaceBehindAnimator.applyParamsToSurface(apps[0]);
                return true;
            }
        }
        params.invokeCallback(params.getStartTransaction());
        return true;
    }

    public final void setAodVisible(boolean z) {
        setWmLockscreenState$default(this, null, z, OplusLockIconView$$ExternalSyntheticOutline0.m("setAodVisible(", ")", z), false, 9);
    }

    public final void setLockscreenShowing(boolean z, String str, boolean z2) {
        setWmLockscreenState$default(this, Boolean.valueOf(z), false, str, z2, 2);
    }

    public final void setSurfaceBehindVisibility(boolean z) {
        if (this.isKeyguardGoingAway && z) {
            Log.d(TAG, "#setSurfaceBehindVisibility: already visible, ignoring");
            return;
        }
        if (z && !Intrinsics.areEqual(this.isLockscreenShowing, Boolean.TRUE)) {
            Log.d(TAG, "#setSurfaceBehindVisibility: ignoring since the lockscreen isn't showing");
            return;
        }
        if (!z) {
            if (Intrinsics.areEqual(this.isLockscreenShowing, Boolean.TRUE)) {
                Log.d(TAG, "setLockscreenShowing(true) because we're setting the surface invisible and lockscreen is already showing.");
                setLockscreenShowing(true, "requested surface invisible w/ lockscreen showing", true);
                return;
            }
            return;
        }
        setKeyguardGoingAway(true);
        Log.d(TAG, "Enqueuing ATMS#keyguardGoingAway() on uiBgExecutor");
        Executor executor = this.uiBgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final void setUsingGoingAwayRemoteAnimation(boolean z) {
        if (z) {
            return;
        }
        endKeyguardGoingAwayAnimation();
    }
}
