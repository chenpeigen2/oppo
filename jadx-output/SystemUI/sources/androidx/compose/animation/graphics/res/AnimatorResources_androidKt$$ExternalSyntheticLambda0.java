package androidx.compose.animation.graphics.res;

import android.animation.TimeInterpolator;
import androidx.compose.animation.core.Easing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AnimatorResources_androidKt$$ExternalSyntheticLambda0 implements Easing {
    public /* synthetic */ TimeInterpolator f$0;

    @Override // androidx.compose.animation.core.Easing
    public final float transform(float f) {
        return this.f$0.getInterpolation(f);
    }
}
