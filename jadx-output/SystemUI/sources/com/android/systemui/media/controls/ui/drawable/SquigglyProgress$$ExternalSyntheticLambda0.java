package com.android.systemui.media.controls.ui.drawable;

import android.util.MathUtils;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SquigglyProgress$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ SquigglyProgress f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        float f;
        float fLerpInvSat;
        SquigglyProgress squigglyProgress = this.f$0;
        float f2 = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        float fFloatValue2 = ((Float) obj2).floatValue();
        if (squigglyProgress.transitionEnabled) {
            float f3 = (squigglyProgress.transitionPeriods * squigglyProgress.waveLength) / 2.0f;
            fLerpInvSat = MathUtils.lerpInvSat(f2 + f3, f2 - f3, fFloatValue);
            f = fFloatValue2 * squigglyProgress.heightFraction * squigglyProgress.lineAmplitude;
        } else {
            f = fFloatValue2 * squigglyProgress.heightFraction;
            fLerpInvSat = squigglyProgress.lineAmplitude;
        }
        return Float.valueOf(f * fLerpInvSat);
    }
}
