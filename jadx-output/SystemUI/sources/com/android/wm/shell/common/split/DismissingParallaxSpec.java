package com.android.wm.shell.common.split;

import com.android.wm.shell.shared.animation.Interpolators;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DismissingParallaxSpec implements ParallaxSpec {
    private float calculateParallaxDismissingFraction(float f, int i) {
        float interpolation = Interpolators.SLOWDOWN_INTERPOLATOR.getInterpolation(f) / 3.5f;
        return i == 2 ? interpolation / 2.0f : interpolation;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    @Override // com.android.wm.shell.common.split.ParallaxSpec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getParallax(android.graphics.Point r1, android.graphics.Point r2, int r3, com.android.wm.shell.common.split.DividerSnapAlgorithm r4, boolean r5, android.graphics.Rect r6, android.graphics.Rect r7, android.graphics.Rect r8, android.graphics.Rect r9, android.graphics.Rect r10, int r11, boolean r12, com.android.wm.shell.common.split.SplitState r13) {
        /*
            r0 = this;
            r2 = -1
            if (r11 != r2) goto L4
            return
        L4:
            float r2 = r4.calculateDismissingFraction(r3)
            r6 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r2, r6)
            r6 = 0
            float r2 = java.lang.Math.max(r6, r2)
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r6 = r4.getFirstSplitTarget()
            int r6 = r6.getPosition()
            if (r3 >= r6) goto L2f
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r3 = r4.getDismissStartTarget()
            int r3 = r3.getPosition()
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r4.getFirstSplitTarget()
            int r4 = r4.getPosition()
        L2d:
            int r3 = r3 - r4
            goto L4b
        L2f:
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r6 = r4.getLastSplitTarget()
            int r6 = r6.getPosition()
            if (r3 <= r6) goto L4a
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r3 = r4.getLastSplitTarget()
            int r3 = r3.getPosition()
            com.android.wm.shell.common.split.DividerSnapAlgorithm$SnapTarget r4 = r4.getDismissEndTarget()
            int r4 = r4.getPosition()
            goto L2d
        L4a:
            r3 = 0
        L4b:
            float r0 = r0.calculateParallaxDismissingFraction(r2, r11)
            if (r5 == 0) goto L57
            float r2 = (float) r3
            float r0 = r0 * r2
            int r0 = (int) r0
            r1.x = r0
            return
        L57:
            float r2 = (float) r3
            float r0 = r0 * r2
            int r0 = (int) r0
            r1.y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.common.split.DismissingParallaxSpec.getParallax(android.graphics.Point, android.graphics.Point, int, com.android.wm.shell.common.split.DividerSnapAlgorithm, boolean, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, int, boolean, com.android.wm.shell.common.split.SplitState):void");
    }
}
