package com.android.systemui.animation;

import android.view.IRemoteAnimationFinishedCallback;
import android.view.RemoteAnimationTarget;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivityTransitionAnimator$Runner$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ IRemoteAnimationFinishedCallback f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ActivityTransitionAnimator f$2;
    public /* synthetic */ ActivityTransitionAnimator.Runner f$3;
    public /* synthetic */ RemoteAnimationTarget[] f$4;
    public /* synthetic */ RemoteAnimationTarget[] f$5;
    public /* synthetic */ RemoteAnimationTarget[] f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ActivityTransitionAnimator.Runner.onAnimationStart$lambda$1(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (ActivityTransitionAnimator.LegacyAnimationDelegate) obj);
    }
}
