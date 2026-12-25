package com.android.systemui.keyguard;

import android.view.IRemoteAnimationFinishedCallback;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1$onAnimationStart$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WindowManagerOcclusionManager$occludeByDreamAnimationRunner$1 f$0;
    public /* synthetic */ IRemoteAnimationFinishedCallback f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.finishAnimation(this.f$1, 64);
        return Unit.INSTANCE;
    }
}
