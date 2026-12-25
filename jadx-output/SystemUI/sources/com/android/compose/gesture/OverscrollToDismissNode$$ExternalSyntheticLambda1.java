package com.android.compose.gesture;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OverscrollToDismissNode$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OverscrollToDismissNode f$0;

    public /* synthetic */ OverscrollToDismissNode$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OverscrollToDismissNode overscrollToDismissNode = this.f$0;
        switch (i) {
            case 0:
                return OverscrollToDismissNode.$r8$lambda$sOkQa_KAMSCyw9cfpPvCf0CfgqY(overscrollToDismissNode);
            case 1:
                return Float.valueOf(overscrollToDismissNode.gestureContext.getDragOffset());
            default:
                return OverscrollToDismissNode.$r8$lambda$FHiMgjFIh9wO5wyGoUiyCr3m7OU(overscrollToDismissNode);
        }
    }
}
