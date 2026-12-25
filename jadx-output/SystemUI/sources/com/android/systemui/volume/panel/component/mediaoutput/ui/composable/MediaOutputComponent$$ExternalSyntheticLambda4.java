package com.android.systemui.volume.panel.component.mediaoutput.ui.composable;

import androidx.compose.animation.core.Transition;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MediaOutputComponent$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaOutputComponent$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Transition transition = (Transition) obj;
                return Boolean.valueOf(Intrinsics.areEqual(transition.getCurrentState(), transition.getTargetState()) && !transition.isRunning());
            default:
                ((MediaOutputComponent) obj).viewModel.onBarClick(null);
                return Boolean.TRUE;
        }
    }
}
