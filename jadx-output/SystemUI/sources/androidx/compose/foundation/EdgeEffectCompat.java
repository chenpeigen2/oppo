package androidx.compose.foundation;

import android.content.Context;
import android.widget.EdgeEffect;
import androidx.compose.ui.unit.Density;
import defpackage.COUISpringForce$$ExternalSyntheticOutline0;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EdgeEffectCompat {
    public static final EdgeEffectCompat INSTANCE = new EdgeEffectCompat();

    public final float absorbToRelaxIfNeeded(EdgeEffect edgeEffect, float f, float f2, Density density) {
        float f3 = EdgeEffectCompat_androidKt.PlatformFlingScrollFriction;
        double density2 = density.getDensity() * 386.0878f * 160.0f * 0.84f;
        double d = EdgeEffectCompat_androidKt.PlatformFlingScrollFriction * density2;
        if (((float) COUISpringForce$$ExternalSyntheticOutline0.m(EdgeEffectCompat_androidKt.DecelerationRate / EdgeEffectCompat_androidKt.DecelMinusOne, Math.log((Math.abs(f) * 0.35f) / d), d)) > getDistanceCompat(edgeEffect) * f2) {
            return 0.0f;
        }
        onAbsorbCompat(edgeEffect, MathKt.roundToInt(f));
        return f;
    }

    public final EdgeEffect create(Context context) {
        return Api31Impl.INSTANCE.create(context, null);
    }

    public final float getDistanceCompat(EdgeEffect edgeEffect) {
        return Api31Impl.INSTANCE.getDistance(edgeEffect);
    }

    public final void onAbsorbCompat(EdgeEffect edgeEffect, int i) {
        edgeEffect.onAbsorb(i);
    }

    public final float onPullDistanceCompat(EdgeEffect edgeEffect, float f, float f2) {
        return Api31Impl.INSTANCE.onPullDistance(edgeEffect, f, f2);
    }

    public final void onReleaseWithOppositeDelta(EdgeEffect edgeEffect, float f) {
        if (!(edgeEffect instanceof GlowEdgeEffectCompat)) {
            edgeEffect.onRelease();
            return;
        }
        GlowEdgeEffectCompat glowEdgeEffectCompat = (GlowEdgeEffectCompat) edgeEffect;
        float f2 = glowEdgeEffectCompat.oppositeReleaseDelta + f;
        glowEdgeEffectCompat.oppositeReleaseDelta = f2;
        if (Math.abs(f2) > glowEdgeEffectCompat.oppositeReleaseDeltaThreshold) {
            glowEdgeEffectCompat.onRelease();
        }
    }
}
