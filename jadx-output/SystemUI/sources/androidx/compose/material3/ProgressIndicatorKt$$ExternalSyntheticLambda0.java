package androidx.compose.material3;

import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.material3.tokens.MotionTokens;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ProgressIndicatorKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyframesSpec.KeyframesSpecConfig keyframesSpecConfig = (KeyframesSpec.KeyframesSpecConfig) obj;
        switch (this.$r8$classId) {
            case 0:
                return ProgressIndicatorKt.$r8$lambda$a7ky6Hk1fVHFGzpCGMM92QrLQnM(keyframesSpecConfig);
            case 1:
                return ProgressIndicatorKt.$r8$lambda$5ANLfr5VKnwdEUJCfoige3xxrPo(keyframesSpecConfig);
            case 2:
                return ProgressIndicatorKt.m1532$r8$lambda$3I760ZoQvlyH24FmRRObGQWAxQ(keyframesSpecConfig);
            case 3:
                keyframesSpecConfig.setDurationMillis(6000);
                Float fValueOf = Float.valueOf(90.0f);
                keyframesSpecConfig.using(keyframesSpecConfig.at((Object) fValueOf, 300), MotionTokens.INSTANCE.getEasingEmphasizedDecelerateCubicBezier());
                keyframesSpecConfig.at((Object) fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                keyframesSpecConfig.at((Object) fValueOf2, 1800);
                keyframesSpecConfig.at((Object) fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                keyframesSpecConfig.at((Object) fValueOf3, 3300);
                keyframesSpecConfig.at((Object) fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                keyframesSpecConfig.at((Object) fValueOf4, 4800);
                keyframesSpecConfig.at((Object) fValueOf4, 6000);
                return Unit.INSTANCE;
            case 4:
                return ProgressIndicatorKt.m1534$r8$lambda$uWXPys5y0RxDWfCuBQzeFf_wY8(keyframesSpecConfig);
            default:
                return ProgressIndicatorKt.m1533$r8$lambda$slIgVfFem5xCvFCWXZWTVyWy4(keyframesSpecConfig);
        }
    }
}
