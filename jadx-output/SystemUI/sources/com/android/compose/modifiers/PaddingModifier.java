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
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PaddingModifier extends InspectorValueInfo implements LayoutModifier {
    private final Function1 bottom;
    private final Function1 end;
    public final boolean rtlAware;
    private final Function1 start;
    private final Function1 top;

    public PaddingModifier(Function1 function1, Function1 function12, Function1 function13, Function1 function14, boolean z, Function1 function15) {
        super(function15);
        this.start = function1;
        this.top = function12;
        this.end = function13;
        this.bottom = function14;
        this.rtlAware = z;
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
        PaddingModifier paddingModifier = obj instanceof PaddingModifier ? (PaddingModifier) obj : null;
        return paddingModifier != null && Intrinsics.areEqual(this.start, paddingModifier.start) && Intrinsics.areEqual(this.top, paddingModifier.top) && Intrinsics.areEqual(this.end, paddingModifier.end) && Intrinsics.areEqual(this.bottom, paddingModifier.bottom) && this.rtlAware == paddingModifier.rtlAware;
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldIn(Object obj, Function2 function2) {
        return super.foldIn(obj, function2);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Object foldOut(Object obj, Function2 function2) {
        return super.foldOut(obj, function2);
    }

    public final Function1 getBottom() {
        return this.bottom;
    }

    public final Function1 getEnd() {
        return this.end;
    }

    public final boolean getRtlAware() {
        return this.rtlAware;
    }

    public final Function1 getStart() {
        return this.start;
    }

    public final Function1 getTop() {
        return this.top;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.rtlAware) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.start.hashCode() * 31, 31, this.top), 31, this.end), 31, this.bottom);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo695measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iIntValue = ((Number) this.start.invoke(measureScope)).intValue();
        int iIntValue2 = ((Number) this.top.invoke(measureScope)).intValue();
        int iIntValue3 = ((Number) this.end.invoke(measureScope)).intValue() + iIntValue;
        int iIntValue4 = ((Number) this.bottom.invoke(measureScope)).intValue() + iIntValue2;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-iIntValue3, -iIntValue4, j));
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth() + iIntValue3, j);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(placeableMo3825measureBRTryo0.getHeight() + iIntValue4, j);
        PaddingModifier$$ExternalSyntheticLambda0 paddingModifier$$ExternalSyntheticLambda0 = new PaddingModifier$$ExternalSyntheticLambda0();
        paddingModifier$$ExternalSyntheticLambda0.f$0 = this;
        paddingModifier$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
        paddingModifier$$ExternalSyntheticLambda0.f$2 = iIntValue;
        paddingModifier$$ExternalSyntheticLambda0.f$3 = iIntValue2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, paddingModifier$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.Modifier.Element, androidx.compose.ui.Modifier
    public /* bridge */ /* synthetic */ Modifier then(Modifier modifier) {
        return super.then(modifier);
    }
}
