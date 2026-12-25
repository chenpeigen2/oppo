package com.android.systemui.keyguard.ui.viewmodel;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class DreamingToGlanceableHubTransitionViewModel$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Float f = (Float) obj;
        switch (this.$r8$classId) {
            case 0:
                float fFloatValue = f.floatValue();
                int i = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                return Float.valueOf(1.0f - fFloatValue);
            case 1:
            case 2:
                f.floatValue();
                int i2 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                return f;
            default:
                float fFloatValue2 = f.floatValue();
                int i3 = DreamingToGlanceableHubTransitionViewModel.$r8$clinit;
                return Float.valueOf(1.0f - fFloatValue2);
        }
    }
}
