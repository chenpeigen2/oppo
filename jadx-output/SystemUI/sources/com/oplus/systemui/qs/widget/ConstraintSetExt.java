package com.oplus.systemui.qs.widget;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ConstraintSetExt {
    public static final ConstraintSetExt INSTANCE = new ConstraintSetExt();

    public static final boolean updateConstrainHeight(ConstraintSet constraintSet, int i, int i2) {
        if (constraintSet.getHeight(i) == i2) {
            return false;
        }
        constraintSet.constrainHeight(i, i2);
        return true;
    }

    public static final boolean updateConstrainWidth(ConstraintSet constraintSet, int i, int i2) {
        if (constraintSet.getWidth(i) == i2) {
            return false;
        }
        constraintSet.constrainWidth(i, i2);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean updateEndSideConnect(androidx.constraintlayout.widget.ConstraintSet r9, int r10, int r11, int r12, java.lang.Integer r13) {
        /*
            androidx.constraintlayout.widget.ConstraintSet$Constraint r0 = r9.getConstraint(r10)
            r1 = 7
            r2 = 1
            if (r0 != 0) goto L9
            goto L34
        L9:
            if (r13 == 0) goto L16
            androidx.constraintlayout.widget.ConstraintSet$Layout r3 = r0.layout
            int r3 = r3.endMargin
            int r4 = r13.intValue()
            if (r3 == r4) goto L16
            goto L34
        L16:
            r3 = -1
            r4 = 0
            if (r12 != r1) goto L27
            androidx.constraintlayout.widget.ConstraintSet$Layout r0 = r0.layout
            int r5 = r0.endToEnd
            if (r5 != r11) goto L34
            int r0 = r0.endToStart
            if (r0 == r3) goto L25
            goto L34
        L25:
            r2 = r4
            goto L34
        L27:
            r5 = 6
            if (r12 != r5) goto L25
            androidx.constraintlayout.widget.ConstraintSet$Layout r0 = r0.layout
            int r5 = r0.endToStart
            if (r5 != r11) goto L34
            int r0 = r0.endToEnd
            if (r0 == r3) goto L25
        L34:
            if (r2 == 0) goto L4c
            if (r13 == 0) goto L45
            r5 = 7
            int r8 = r13.intValue()
            r3 = r9
            r4 = r10
            r6 = r11
            r7 = r12
            r3.connect(r4, r5, r6, r7, r8)
            return r2
        L45:
            r3 = r9
            r4 = r10
            r6 = r11
            r7 = r12
            r3.connect(r4, r1, r6, r7)
        L4c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.widget.ConstraintSetExt.updateEndSideConnect(androidx.constraintlayout.widget.ConstraintSet, int, int, int, java.lang.Integer):boolean");
    }

    public static final boolean updateScaleX(ConstraintSet constraintSet, int i, float f) {
        ConstraintSet.Transform transform;
        ConstraintSet.Constraint constraint = constraintSet.getConstraint(i);
        if (Intrinsics.areEqual((constraint == null || (transform = constraint.transform) == null) ? null : Float.valueOf(transform.scaleX), f)) {
            return false;
        }
        constraintSet.setScaleX(i, f);
        return false;
    }

    public static final boolean updateScaleY(ConstraintSet constraintSet, int i, float f) {
        ConstraintSet.Transform transform;
        ConstraintSet.Constraint constraint = constraintSet.getConstraint(i);
        if (Intrinsics.areEqual((constraint == null || (transform = constraint.transform) == null) ? null : Float.valueOf(transform.scaleY), f)) {
            return false;
        }
        constraintSet.setScaleY(i, f);
        return false;
    }

    public static final boolean updateTranslationX(ConstraintSet constraintSet, int i, float f) {
        ConstraintSet.Transform transform;
        ConstraintSet.Constraint constraint = constraintSet.getConstraint(i);
        if (Intrinsics.areEqual((constraint == null || (transform = constraint.transform) == null) ? null : Float.valueOf(transform.translationX), f)) {
            return false;
        }
        constraintSet.setTranslationX(i, f);
        return true;
    }

    public static final boolean updateTranslationY(ConstraintSet constraintSet, int i, float f) {
        ConstraintSet.Transform transform;
        ConstraintSet.Constraint constraint = constraintSet.getConstraint(i);
        if (Intrinsics.areEqual((constraint == null || (transform = constraint.transform) == null) ? null : Float.valueOf(transform.translationY), f)) {
            return false;
        }
        constraintSet.setTranslationY(i, f);
        return true;
    }

    public static final boolean updateVisibility(ConstraintSet constraintSet, int i, int i2) {
        if (constraintSet.getVisibility(i) == i2) {
            return false;
        }
        constraintSet.setVisibility(i, i2);
        return true;
    }

    public static final boolean updateEndSideConnect(ConstraintSet constraintSet, int i, int i2, int i3) {
        return updateEndSideConnect(constraintSet, i, i2, i3, null);
    }
}
