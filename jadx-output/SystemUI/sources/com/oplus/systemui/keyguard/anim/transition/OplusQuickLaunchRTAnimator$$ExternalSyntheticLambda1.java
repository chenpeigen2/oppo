package com.oplus.systemui.keyguard.anim.transition;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQuickLaunchRTAnimator$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQuickLaunchRTAnimator f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        OplusQuickLaunchRTAnimator oplusQuickLaunchRTAnimator = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        Boolean bool = (Boolean) obj2;
        switch (i) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                if (0.0f < oplusQuickLaunchRTAnimator.rtProgress && oplusQuickLaunchRTAnimator.rtProgress < 0.85f && fFloatValue == oplusQuickLaunchRTAnimator.rtCurrentCenterX) {
                    break;
                } else {
                    oplusQuickLaunchRTAnimator.rtCurrentCenterX = fFloatValue;
                    oplusQuickLaunchRTAnimator.markRtUpdateAndMaybeApply(1, zBooleanValue);
                    break;
                }
            case 1:
                boolean zBooleanValue2 = bool.booleanValue();
                if (0.0f < oplusQuickLaunchRTAnimator.rtProgress && oplusQuickLaunchRTAnimator.rtProgress < 0.85f && fFloatValue == oplusQuickLaunchRTAnimator.rtCurrentCenterY) {
                    break;
                } else {
                    oplusQuickLaunchRTAnimator.rtCurrentCenterY = fFloatValue;
                    oplusQuickLaunchRTAnimator.markRtUpdateAndMaybeApply(2, zBooleanValue2);
                    break;
                }
                break;
            case 2:
                boolean zBooleanValue3 = bool.booleanValue();
                if (0.0f < oplusQuickLaunchRTAnimator.rtProgress && oplusQuickLaunchRTAnimator.rtProgress < 0.85f && fFloatValue == oplusQuickLaunchRTAnimator.rtCurrentScale) {
                    break;
                } else {
                    oplusQuickLaunchRTAnimator.rtCurrentScale = fFloatValue;
                    float f = oplusQuickLaunchRTAnimator.rtStartScale;
                    float f2 = oplusQuickLaunchRTAnimator.rtEndScale - f;
                    oplusQuickLaunchRTAnimator.rtProgress = Math.abs(f2) >= 1.0E-4f ? RangesKt___RangesKt.coerceIn((fFloatValue - f) / f2, 0.0f, 1.0f) : 1.0f;
                    oplusQuickLaunchRTAnimator.markRtUpdateAndMaybeApply(3, zBooleanValue3);
                    break;
                }
                break;
            default:
                bool.getClass();
                oplusQuickLaunchRTAnimator.rtCurrentAlpha = fFloatValue;
                break;
        }
        return Unit.INSTANCE;
    }
}
