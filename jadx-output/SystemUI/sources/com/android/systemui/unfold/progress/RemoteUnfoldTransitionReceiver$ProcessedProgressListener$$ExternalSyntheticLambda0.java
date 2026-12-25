package com.android.systemui.unfold.progress;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteUnfoldTransitionReceiver$ProcessedProgressListener$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return "onTransitionProgress";
            case 1:
                return "onTransitionFinished";
            default:
                return "onTransitionStarted";
        }
    }
}
