package androidx.compose.animation.graphics.res;

import androidx.compose.animation.core.Easing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimatorResources_androidKt$$ExternalSyntheticLambda1 implements Easing {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        double dPow;
        int i = this.$r8$classId;
        float f2 = this.f$0;
        switch (i) {
            case 0:
                return (((1.0f + f2) * f) - f2) * f * f;
            case 1:
                dPow = Math.pow(f, f2 * 2.0f);
                break;
            case 2:
                float f3 = f - 1.0f;
                return ((((f2 + 1.0f) * f3) + f2) * f3 * f3) + 1.0f;
            case 3:
                dPow = Math.sin(2.0f * f2 * 3.141592653589793d * f);
                break;
            default:
                return 1.0f - ((float) Math.pow(1.0f - f, 2.0f * f2));
        }
        return (float) dPow;
    }
}
