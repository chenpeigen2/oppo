package com.android.compose.modifiers;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutModifier;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.InspectorValueInfo;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SizeModifier extends InspectorValueInfo implements LayoutModifier {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final boolean enforceIncoming;
    private final Function1 maxHeight;
    private final Function1 maxWidth;
    private final Function1 minHeight;
    private final Function1 minWidth;

    public /* synthetic */ SizeModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i) {
        this((i & 1) != 0 ? SizeKt.SizeUnspecified : function1, (i & 2) != 0 ? SizeKt.SizeUnspecified : function12, (i & 4) != 0 ? SizeKt.SizeUnspecified : function13, (i & 8) != 0 ? SizeKt.SizeUnspecified : function14, true, function15);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean all(Function1 function1) {
        return super.all(function1);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ boolean any(Function1 function1) {
        return super.any(function1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SizeModifier)) {
            return false;
        }
        SizeModifier sizeModifier = (SizeModifier) obj;
        return Intrinsics.areEqual(this.minWidth, sizeModifier.minWidth) && Intrinsics.areEqual(this.minHeight, sizeModifier.minHeight) && Intrinsics.areEqual(this.maxWidth, sizeModifier.maxWidth) && Intrinsics.areEqual(this.maxHeight, sizeModifier.maxHeight) && this.enforceIncoming == sizeModifier.enforceIncoming;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* renamed from: getTargetConstraints-OenEA2s, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m4974getTargetConstraintsOenEA2s(androidx.compose.ui.layout.IntrinsicMeasureScope r8) {
        /*
            r7 = this;
            kotlin.jvm.functions.Function1 r0 = r7.maxWidth
            kotlin.jvm.functions.Function1 r1 = com.android.compose.modifiers.SizeKt.access$getSizeUnspecified$p()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L20
            kotlin.jvm.functions.Function1 r0 = r7.maxWidth
            java.lang.Object r0 = r0.invoke(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 >= 0) goto L21
            r0 = r2
            goto L21
        L20:
            r0 = r1
        L21:
            kotlin.jvm.functions.Function1 r3 = r7.maxHeight
            kotlin.jvm.functions.Function1 r4 = com.android.compose.modifiers.SizeKt.access$getSizeUnspecified$p()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r3 != 0) goto L3d
            kotlin.jvm.functions.Function1 r3 = r7.maxHeight
            java.lang.Object r3 = r3.invoke(r8)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 >= 0) goto L3e
            r3 = r2
            goto L3e
        L3d:
            r3 = r1
        L3e:
            kotlin.jvm.functions.Function1 r4 = r7.minWidth
            kotlin.jvm.functions.Function1 r5 = com.android.compose.modifiers.SizeKt.access$getSizeUnspecified$p()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 != 0) goto L5f
            kotlin.jvm.functions.Function1 r4 = r7.minWidth
            java.lang.Object r4 = r4.invoke(r8)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 <= r0) goto L59
            r4 = r0
        L59:
            if (r4 >= 0) goto L5c
            r4 = r2
        L5c:
            if (r4 == r1) goto L5f
            goto L60
        L5f:
            r4 = r2
        L60:
            kotlin.jvm.functions.Function1 r5 = r7.minHeight
            kotlin.jvm.functions.Function1 r6 = com.android.compose.modifiers.SizeKt.access$getSizeUnspecified$p()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 != 0) goto L81
            kotlin.jvm.functions.Function1 r7 = r7.minHeight
            java.lang.Object r7 = r7.invoke(r8)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 <= r3) goto L7b
            r7 = r3
        L7b:
            if (r7 >= 0) goto L7e
            r7 = r2
        L7e:
            if (r7 == r1) goto L81
            r2 = r7
        L81:
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r2, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.modifiers.SizeModifier.m4974getTargetConstraintsOenEA2s(androidx.compose.ui.layout.IntrinsicMeasureScope):long");
    }

    public final int hashCode() {
        return ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.minWidth.hashCode() * 31, 31, this.minHeight), 31, this.maxWidth), 31, this.maxHeight);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM4974getTargetConstraintsOenEA2s = m4974getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4495getHasFixedHeightimpl(jM4974getTargetConstraintsOenEA2s) ? Constraints.m4497getMaxHeightimpl(jM4974getTargetConstraintsOenEA2s) : ConstraintsKt.m4508constrainHeightK40F9xA(intrinsicMeasurable.maxIntrinsicHeight(i), jM4974getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM4974getTargetConstraintsOenEA2s = m4974getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4496getHasFixedWidthimpl(jM4974getTargetConstraintsOenEA2s) ? Constraints.m4498getMaxWidthimpl(jM4974getTargetConstraintsOenEA2s) : ConstraintsKt.m4509constrainWidthK40F9xA(intrinsicMeasurable.maxIntrinsicWidth(i), jM4974getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo695measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM4500getMinWidthimpl;
        int iM4498getMaxWidthimpl;
        int iM4499getMinHeightimpl;
        int iM4497getMaxHeightimpl;
        long jConstraints;
        long jM4974getTargetConstraintsOenEA2s = m4974getTargetConstraintsOenEA2s(measureScope);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m4507constrainN9IONVI(j, jM4974getTargetConstraintsOenEA2s);
        } else {
            if (Intrinsics.areEqual(this.minWidth, SizeKt.SizeUnspecified)) {
                iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
                int iM4498getMaxWidthimpl2 = Constraints.m4498getMaxWidthimpl(jM4974getTargetConstraintsOenEA2s);
                if (iM4500getMinWidthimpl > iM4498getMaxWidthimpl2) {
                    iM4500getMinWidthimpl = iM4498getMaxWidthimpl2;
                }
            } else {
                iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(jM4974getTargetConstraintsOenEA2s);
            }
            if (Intrinsics.areEqual(this.maxWidth, SizeKt.SizeUnspecified)) {
                iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                int iM4500getMinWidthimpl2 = Constraints.m4500getMinWidthimpl(jM4974getTargetConstraintsOenEA2s);
                if (iM4498getMaxWidthimpl < iM4500getMinWidthimpl2) {
                    iM4498getMaxWidthimpl = iM4500getMinWidthimpl2;
                }
            } else {
                iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(jM4974getTargetConstraintsOenEA2s);
            }
            if (Intrinsics.areEqual(this.minHeight, SizeKt.SizeUnspecified)) {
                iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
                int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(jM4974getTargetConstraintsOenEA2s);
                if (iM4499getMinHeightimpl > iM4497getMaxHeightimpl2) {
                    iM4499getMinHeightimpl = iM4497getMaxHeightimpl2;
                }
            } else {
                iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(jM4974getTargetConstraintsOenEA2s);
            }
            if (Intrinsics.areEqual(this.maxHeight, SizeKt.SizeUnspecified)) {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
                int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(jM4974getTargetConstraintsOenEA2s);
                if (iM4497getMaxHeightimpl < iM4499getMinHeightimpl2) {
                    iM4497getMaxHeightimpl = iM4499getMinHeightimpl2;
                }
            } else {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(jM4974getTargetConstraintsOenEA2s);
            }
            jConstraints = ConstraintsKt.Constraints(iM4500getMinWidthimpl, iM4498getMaxWidthimpl, iM4499getMinHeightimpl, iM4497getMaxHeightimpl);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jConstraints);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        SizeModifier$$ExternalSyntheticLambda0 sizeModifier$$ExternalSyntheticLambda0 = new SizeModifier$$ExternalSyntheticLambda0();
        sizeModifier$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, sizeModifier$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM4974getTargetConstraintsOenEA2s = m4974getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4495getHasFixedHeightimpl(jM4974getTargetConstraintsOenEA2s) ? Constraints.m4497getMaxHeightimpl(jM4974getTargetConstraintsOenEA2s) : ConstraintsKt.m4508constrainHeightK40F9xA(intrinsicMeasurable.minIntrinsicHeight(i), jM4974getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM4974getTargetConstraintsOenEA2s = m4974getTargetConstraintsOenEA2s(intrinsicMeasureScope);
        return Constraints.m4496getHasFixedWidthimpl(jM4974getTargetConstraintsOenEA2s) ? Constraints.m4498getMaxWidthimpl(jM4974getTargetConstraintsOenEA2s) : ConstraintsKt.m4509constrainWidthK40F9xA(intrinsicMeasurable.minIntrinsicWidth(i), jM4974getTargetConstraintsOenEA2s);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }

    public SizeModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14, boolean z, Function1 function15) {
        super(function15);
        this.minWidth = function1;
        this.minHeight = function12;
        this.maxWidth = function13;
        this.maxHeight = function14;
        this.enforceIncoming = z;
    }
}
