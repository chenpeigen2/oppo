package com.android.systemui.animation;

import android.util.ArrayMap;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.TransitionInfo;
import com.android.systemui.animation.RemoteAnimationRunnerCompat;
import com.android.wm.shell.shared.CounterRotator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class RemoteAnimationRunnerCompat$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ CounterRotator f$0;
    public /* synthetic */ CounterRotator f$1;
    public /* synthetic */ TransitionInfo f$2;
    public /* synthetic */ ArrayMap f$3;
    public /* synthetic */ IRemoteTransitionFinishedCallback f$4;

    @Override // java.lang.Runnable
    public final void run() {
        RemoteAnimationRunnerCompat.AnonymousClass1.lambda$startAnimation$0(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
