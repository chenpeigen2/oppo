package com.android.systemui.keyguard.anim.transition;

import android.os.Bundle;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusRemoteAnimationFinishedCallbackWrapper extends IRemoteAnimationFinishedCallback.Stub {
    public static final int $stable = 8;
    public static final int ANIM_TYPE_NORMAL = 0;
    public static final int ANIM_TYPE_SPRUCE = 1;
    public static final Companion Companion = new Companion();
    public static final String KEY_ANIM_START_POSITION = "start_pos";
    public static final String KEY_ANIM_TYPE = "anim_type";
    private final Bundle bundle = new Bundle();
    private int infoFlags = -1;
    private final IRemoteAnimationFinishedCallback originRunner;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public OplusRemoteAnimationFinishedCallbackWrapper(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        this.originRunner = iRemoteAnimationFinishedCallback;
    }

    public final int[] getAnimStartPosition() {
        return this.bundle.getIntArray(KEY_ANIM_START_POSITION);
    }

    public final int getAnimType() {
        return this.bundle.getInt(KEY_ANIM_TYPE, 0);
    }

    public final Bundle getBundle() {
        return this.bundle;
    }

    public final int getInfoFlags() {
        return this.infoFlags;
    }

    public IRemoteAnimationFinishedCallback getOriginRunner() {
        return this.originRunner;
    }

    public final boolean isKeyguardGoingAwayTransition() {
        return (this.infoFlags & 256) != 0;
    }

    public boolean isKeyguardToFrontTransitionInWorkshopDimming() {
        return false;
    }

    public abstract void onAnimationEnd();

    public void onAnimationFinished() {
        onAnimationEnd();
        getOriginRunner().onAnimationFinished();
    }

    public abstract void onAnimationStartForNewTransition(TransitionInfo transitionInfo, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3);

    public final void setInfoFlags(int i) {
        this.infoFlags = i;
    }
}
