package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.content.Context;
import android.os.IBinder;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.IHomeTransitionListener;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class HomeTransitionObserver implements Transitions.TransitionObserver, RemoteCallable<HomeTransitionObserver> {

    @NonNull
    private final Context mContext;
    private final Optional<DesksOrganizer> mDesksOrganizer;

    @NonNull
    private final DisplayInsetsController mDisplayInsetsController;
    private SingleInstanceRemoteListener<HomeTransitionObserver, IHomeTransitionListener> mListener;

    @NonNull
    private final ShellExecutor mMainExecutor;
    private IBinder mPendingStartDragTransition;

    @NonNull
    private final ShellController mShellController;
    private final boolean mTrackDesktopVisibility;
    private int mListenerUserId = -10000;
    private final Map<Integer, UpdateParameters> mHomeUpdateForUser = new HashMap();
    private final Map<Integer, Boolean> mDesktopVisibilityForUser = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.transition.HomeTransitionObserver$1, reason: invalid class name */
    class AnonymousClass1 implements DisplayInsetsController.OnInsetsChangedListener {
        public AnonymousClass1() {
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public void insetsChanged(InsetsState insetsState) {
            if (HomeTransitionObserver.this.mListener == null) {
                return;
            }
            SingleInstanceRemoteListener singleInstanceRemoteListener = HomeTransitionObserver.this.mListener;
            HomeTransitionObserver$1$$ExternalSyntheticLambda0 homeTransitionObserver$1$$ExternalSyntheticLambda0 = new HomeTransitionObserver$1$$ExternalSyntheticLambda0();
            homeTransitionObserver$1$$ExternalSyntheticLambda0.f$0 = insetsState;
            VarHandle.storeStoreFence();
            singleInstanceRemoteListener.call(homeTransitionObserver$1$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class UpdateParameters {
        boolean mIsVisible;
        boolean mKeyguardGoingAway;
        boolean mWaking;

        public UpdateParameters(boolean z, boolean z2, boolean z3) {
            this.mIsVisible = z;
            this.mKeyguardGoingAway = z2;
            this.mWaking = z3;
        }
    }

    public HomeTransitionObserver(@NonNull Context context, @NonNull ShellExecutor shellExecutor, @NonNull DisplayInsetsController displayInsetsController, @NonNull ShellController shellController, @NonNull ShellInit shellInit, @NonNull DesktopState desktopState, Optional<DesksOrganizer> optional) {
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mDisplayInsetsController = displayInsetsController;
        this.mShellController = shellController;
        this.mDesksOrganizer = optional;
        this.mTrackDesktopVisibility = desktopState.getShouldShowHomeBehindDesktop();
        HomeTransitionObserver$$ExternalSyntheticLambda0 homeTransitionObserver$$ExternalSyntheticLambda0 = new HomeTransitionObserver$$ExternalSyntheticLambda0();
        homeTransitionObserver$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(homeTransitionObserver$$ExternalSyntheticLambda0, this);
    }

    private Boolean getDeskVisibilityUpdateForChange(TransitionInfo.Change change) {
        if (this.mDesksOrganizer.isEmpty() || !this.mDesksOrganizer.get().isDeskChange(change)) {
            return null;
        }
        int mode = change.getMode();
        if (TransitionUtil.isClosingMode(mode)) {
            return Boolean.FALSE;
        }
        if (TransitionUtil.isOpeningMode(mode) || change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE)) {
            return Boolean.TRUE;
        }
        return null;
    }

    private Boolean getHomeVisibilityUpdateForChange(TransitionInfo transitionInfo, TransitionInfo.Change change, ActivityManager.RunningTaskInfo runningTaskInfo) {
        int mode = change.getMode();
        boolean zHasFlags = change.hasFlags(131072);
        if (runningTaskInfo.getActivityType() != 2) {
            return null;
        }
        boolean z = zHasFlags && TransitionUtil.isClosingType(transitionInfo.getType());
        if (z || TransitionUtil.isClosingMode(mode) || (!zHasFlags && TransitionUtil.isOpeningMode(mode))) {
            return Boolean.valueOf(z || TransitionUtil.isOpeningType(mode));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyHomeVisibilityChanged$2(boolean z, boolean z2, boolean z3, boolean z4, IHomeTransitionListener iHomeTransitionListener) {
        iHomeTransitionListener.onHomeVisibilityChanged(z, z2 || z3, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHomeTransitionListener$0(Transitions transitions, HomeTransitionObserver homeTransitionObserver) {
        transitions.registerObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setHomeTransitionListener$1(Transitions transitions, HomeTransitionObserver homeTransitionObserver) {
        transitions.unregisterObserver(this);
    }

    private void notifyHomeVisibilityChangedForUpdates(@Nullable UpdateParameters updateParameters, @Nullable Boolean bool) {
        if (updateParameters == null && bool == null) {
            return;
        }
        boolean z = updateParameters == null || updateParameters.mIsVisible;
        notifyHomeVisibilityChanged(z, updateParameters != null && updateParameters.mKeyguardGoingAway, updateParameters != null && updateParameters.mWaking, z && bool != null && bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInit() {
        this.mDisplayInsetsController.addInsetsChangedListener(0, new AnonymousClass1());
    }

    private void storePendingStartDragTransition(IBinder iBinder) {
        this.mPendingStartDragTransition = iBinder;
    }

    private Boolean updateDesktopVisibilityForUser(TransitionInfo transitionInfo) {
        Boolean deskVisibilityUpdateForChange;
        Boolean bool = null;
        if (!this.mTrackDesktopVisibility) {
            return null;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.displayId == 0 && taskInfo.taskId != -1 && (deskVisibilityUpdateForChange = getDeskVisibilityUpdateForChange(change)) != null) {
                int currentUserId = this.mShellController.getCurrentUserId();
                this.mDesktopVisibilityForUser.put(Integer.valueOf(currentUserId), deskVisibilityUpdateForChange);
                if (currentUserId == this.mListenerUserId) {
                    bool = deskVisibilityUpdateForChange;
                }
            }
        }
        return bool;
    }

    private UpdateParameters updateHomeVisibilityForUser(TransitionInfo transitionInfo) {
        Boolean homeVisibilityUpdateForChange;
        UpdateParameters updateParameters = null;
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && taskInfo.displayId == 0 && taskInfo.taskId != -1 && taskInfo.isRunning && (homeVisibilityUpdateForChange = getHomeVisibilityUpdateForChange(transitionInfo, change, taskInfo)) != null) {
                UpdateParameters updateParameters2 = new UpdateParameters(homeVisibilityUpdateForChange.booleanValue(), (transitionInfo.getFlags() & 256) != 0, transitionInfo.getType() == 11);
                this.mHomeUpdateForUser.put(Integer.valueOf(taskInfo.userId), updateParameters2);
                if (taskInfo.userId == this.mListenerUserId) {
                    updateParameters = updateParameters2;
                }
            }
        }
        return updateParameters;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public void invalidate(Transitions transitions) {
        transitions.unregisterObserver(this);
        SingleInstanceRemoteListener<HomeTransitionObserver, IHomeTransitionListener> singleInstanceRemoteListener = this.mListener;
        if (singleInstanceRemoteListener != null) {
            singleInstanceRemoteListener.unregister();
        }
    }

    public void notifyHomeVisibilityChanged(boolean z, boolean z2, boolean z3, boolean z4) {
        SingleInstanceRemoteListener<HomeTransitionObserver, IHomeTransitionListener> singleInstanceRemoteListener = this.mListener;
        if (singleInstanceRemoteListener != null) {
            HomeTransitionObserver$$ExternalSyntheticLambda3 homeTransitionObserver$$ExternalSyntheticLambda3 = new HomeTransitionObserver$$ExternalSyntheticLambda3();
            homeTransitionObserver$$ExternalSyntheticLambda3.f$0 = z;
            homeTransitionObserver$$ExternalSyntheticLambda3.f$1 = z2;
            homeTransitionObserver$$ExternalSyntheticLambda3.f$2 = z3;
            homeTransitionObserver$$ExternalSyntheticLambda3.f$3 = z4;
            VarHandle.storeStoreFence();
            singleInstanceRemoteListener.call(homeTransitionObserver$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(@NonNull IBinder iBinder, boolean z) {
        IBinder iBinder2 = this.mPendingStartDragTransition;
        if (iBinder2 == null || iBinder2 != iBinder) {
            return;
        }
        this.mPendingStartDragTransition = null;
        notifyHomeVisibilityChangedForUpdates(this.mHomeUpdateForUser.get(Integer.valueOf(this.mListenerUserId)), this.mTrackDesktopVisibility ? this.mDesktopVisibilityForUser.get(Integer.valueOf(this.mListenerUserId)) : null);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(@NonNull IBinder iBinder, @NonNull IBinder iBinder2) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(@NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo, @NonNull SurfaceControl.Transaction transaction, @NonNull SurfaceControl.Transaction transaction2) {
        Boolean boolUpdateDesktopVisibilityForUser = updateDesktopVisibilityForUser(transitionInfo);
        UpdateParameters updateParametersUpdateHomeVisibilityForUser = updateHomeVisibilityForUser(transitionInfo);
        boolean z = false;
        boolean z2 = updateParametersUpdateHomeVisibilityForUser != null;
        if (updateParametersUpdateHomeVisibilityForUser == null) {
            updateParametersUpdateHomeVisibilityForUser = this.mHomeUpdateForUser.get(Integer.valueOf(this.mListenerUserId));
        }
        boolean z3 = (updateParametersUpdateHomeVisibilityForUser == null || updateParametersUpdateHomeVisibilityForUser.mIsVisible) ? false : true;
        if (boolUpdateDesktopVisibilityForUser != null && !z3) {
            z = true;
        }
        if ((BubbleFlagHelper.enableBubbleToFullscreen() && transitionInfo.getType() == 1024 && this.mPendingStartDragTransition != null) || z || z2) {
            if (transitionInfo.getType() == 1109) {
                storePendingStartDragTransition(iBinder);
                return;
            }
            if (this.mTrackDesktopVisibility && boolUpdateDesktopVisibilityForUser == null) {
                boolUpdateDesktopVisibilityForUser = this.mDesktopVisibilityForUser.get(Integer.valueOf(this.mListenerUserId));
            }
            this.mPendingStartDragTransition = null;
            notifyHomeVisibilityChangedForUpdates(updateParametersUpdateHomeVisibilityForUser, boolUpdateDesktopVisibilityForUser);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionStarting(@NonNull IBinder iBinder) {
    }

    public void setHomeTransitionListener(Transitions transitions, IHomeTransitionListener iHomeTransitionListener, int i) {
        if (this.mListener == null) {
            HomeTransitionObserver$$ExternalSyntheticLambda1 homeTransitionObserver$$ExternalSyntheticLambda1 = new HomeTransitionObserver$$ExternalSyntheticLambda1(0);
            homeTransitionObserver$$ExternalSyntheticLambda1.f$0 = this;
            homeTransitionObserver$$ExternalSyntheticLambda1.f$1 = transitions;
            VarHandle.storeStoreFence();
            HomeTransitionObserver$$ExternalSyntheticLambda1 homeTransitionObserver$$ExternalSyntheticLambda12 = new HomeTransitionObserver$$ExternalSyntheticLambda1(1);
            homeTransitionObserver$$ExternalSyntheticLambda12.f$0 = this;
            homeTransitionObserver$$ExternalSyntheticLambda12.f$1 = transitions;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener<>(this, homeTransitionObserver$$ExternalSyntheticLambda1, homeTransitionObserver$$ExternalSyntheticLambda12);
        }
        if (iHomeTransitionListener == null) {
            this.mListener.unregister();
            this.mListenerUserId = -10000;
        } else {
            this.mListenerUserId = i;
            this.mListener.register(iHomeTransitionListener);
            notifyHomeVisibilityChangedForUpdates(this.mHomeUpdateForUser.get(Integer.valueOf(i)), this.mTrackDesktopVisibility ? this.mDesktopVisibilityForUser.get(Integer.valueOf(i)) : null);
        }
    }
}
