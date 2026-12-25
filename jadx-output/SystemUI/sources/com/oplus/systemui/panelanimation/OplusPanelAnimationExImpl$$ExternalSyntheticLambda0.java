package com.oplus.systemui.panelanimation;

import com.android.systemui.DependencyEx;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.oplus.systemui.panelanimation.OplusPanelAnimationExImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusPanelAnimationExImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ OplusPanelAnimationExImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return (LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class);
            case 1:
                return new OplusPanelAnimationExImpl.ElementShowState();
            case 2:
                return Float.valueOf(OplusPanelAnimationExImplKt.responseToStiffness(0.2f));
            default:
                return Float.valueOf(OplusPanelAnimationExImplKt.responseToStiffness(0.35f));
        }
    }
}
