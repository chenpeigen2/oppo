package com.android.systemui.qs.panels.ui.compose.selection;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizingState$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ResizingState f$0;

    public /* synthetic */ ResizingState$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ResizingState resizingState = this.f$0;
        switch (i) {
            case 0:
                return ResizingState.m6471$r8$lambda$bPfg5xCnpuMuPfK5oAZJyEpfxM(resizingState);
            default:
                float fProgress = resizingState.progress();
                return Boolean.valueOf(fProgress == 0.0f || fProgress == 1.0f);
        }
    }
}
