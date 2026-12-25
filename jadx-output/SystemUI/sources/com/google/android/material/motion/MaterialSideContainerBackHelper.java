package com.google.android.material.motion;

import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.google.android.material.animation.AnimationUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MaterialSideContainerBackHelper extends MaterialBackAnimationHelper {
    public float maxScaleXDistanceGrow;
    public float maxScaleXDistanceShrink;
    public float maxScaleYDistance;

    public void updateBackProgress(float f, boolean z, int i) {
        float interpolation = ((PathInterpolator) this.progressInterpolator).getInterpolation(f);
        boolean z2 = (Gravity.getAbsoluteGravity(i, this.view.getLayoutDirection()) & 3) == 3;
        boolean z3 = z == z2;
        int width = this.view.getWidth();
        int height = this.view.getHeight();
        float f2 = width;
        if (f2 > 0.0f) {
            float f3 = height;
            if (f3 <= 0.0f) {
                return;
            }
            float f4 = this.maxScaleXDistanceShrink / f2;
            float f5 = this.maxScaleXDistanceGrow / f2;
            float f6 = this.maxScaleYDistance / f3;
            View view = this.view;
            if (z2) {
                f2 = 0.0f;
            }
            view.setPivotX(f2);
            if (!z3) {
                f5 = -f4;
            }
            float fLerp = AnimationUtils.lerp(0.0f, f5, interpolation);
            float f7 = fLerp + 1.0f;
            float fLerp2 = 1.0f - AnimationUtils.lerp(0.0f, f6, interpolation);
            if (Float.isNaN(f7) || Float.isNaN(fLerp2)) {
                return;
            }
            this.view.setScaleX(f7);
            this.view.setScaleY(fLerp2);
            View view2 = this.view;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    View childAt = viewGroup.getChildAt(i2);
                    childAt.setPivotX(z2 ? childAt.getWidth() + (width - childAt.getRight()) : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f8 = z3 ? 1.0f - fLerp : 1.0f;
                    float f9 = fLerp2 != 0.0f ? (f7 / fLerp2) * f8 : 1.0f;
                    if (!Float.isNaN(f8) && !Float.isNaN(f9)) {
                        childAt.setScaleX(f8);
                        childAt.setScaleY(f9);
                    }
                }
            }
        }
    }
}
