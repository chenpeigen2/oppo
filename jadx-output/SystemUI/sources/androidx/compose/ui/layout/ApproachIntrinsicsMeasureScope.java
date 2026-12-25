package androidx.compose.ui.layout;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ApproachIntrinsicsMeasureScope implements ApproachMeasureScope, ApproachIntrinsicMeasureScope {
    public final /* synthetic */ ApproachIntrinsicMeasureScope $$delegate_0;
    private final LayoutDirection layoutDirection;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.ui.layout.ApproachIntrinsicsMeasureScope$layout$1, reason: invalid class name */
    public final class AnonymousClass1 implements MeasureResult {
        public /* synthetic */ Map $alignmentLines;
        public /* synthetic */ int $h;
        public /* synthetic */ Function1 $rulers;
        public /* synthetic */ int $w;

        @Override // androidx.compose.ui.layout.MeasureResult
        public Map<AlignmentLine, Integer> getAlignmentLines() {
            return this.$alignmentLines;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getHeight() {
            return this.$h;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public Function1 getRulers() {
            return this.$rulers;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public int getWidth() {
            return this.$w;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void placeChildren() {
        }
    }

    public ApproachIntrinsicsMeasureScope(ApproachIntrinsicMeasureScope approachIntrinsicMeasureScope, LayoutDirection layoutDirection) {
        this.$$delegate_0 = approachIntrinsicMeasureScope;
        this.layoutDirection = layoutDirection;
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        return this.$$delegate_0.getDensity();
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        return this.$$delegate_0.getFontScale();
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope
    public LayoutDirection getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope
    /* renamed from: getLookaheadConstraints-msEJaDk */
    public long mo3813getLookaheadConstraintsmsEJaDk() {
        return this.$$delegate_0.mo3813getLookaheadConstraintsmsEJaDk();
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope
    /* renamed from: getLookaheadSize-YbymL2g */
    public long mo3814getLookaheadSizeYbymL2g() {
        return this.$$delegate_0.mo3814getLookaheadSizeYbymL2g();
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public final boolean isLookingAhead() {
        return this.$$delegate_0.isLookingAhead();
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.MeasureScope
    public MeasureResult layout(int i, int i2, Map<AlignmentLine, Integer> map, Function1 function1, Function1 function12) {
        boolean z = false;
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            z = true;
        }
        if (!z) {
            InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$w = i;
        anonymousClass1.$h = i2;
        anonymousClass1.$alignmentLines = map;
        anonymousClass1.$rulers = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public final int mo232roundToPxR2X_6o(long j) {
        return this.$$delegate_0.mo232roundToPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public final int mo233roundToPx0680j_4(float f) {
        return this.$$delegate_0.mo233roundToPx0680j_4(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public final float mo234toDpGaN1DYA(long j) {
        return this.$$delegate_0.mo234toDpGaN1DYA(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo235toDpu2uoSUM(float f) {
        return this.$$delegate_0.mo235toDpu2uoSUM(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public final long mo237toDpSizekrfVVM(long j) {
        return this.$$delegate_0.mo237toDpSizekrfVVM(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public final float mo238toPxR2X_6o(long j) {
        return this.$$delegate_0.mo238toPxR2X_6o(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public final float mo239toPx0680j_4(float f) {
        return this.$$delegate_0.mo239toPx0680j_4(f);
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.ApproachIntrinsicMeasureScope, androidx.compose.ui.layout.IntrinsicMeasureScope, androidx.compose.ui.unit.Density
    public Rect toRect(DpRect dpRect) {
        return this.$$delegate_0.toRect(dpRect);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public final long mo240toSizeXkaWNTQ(long j) {
        return this.$$delegate_0.mo240toSizeXkaWNTQ(j);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public final long mo241toSp0xMU5do(float f) {
        return this.$$delegate_0.mo241toSp0xMU5do(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public final long mo242toSpkPz2Gy4(float f) {
        return this.$$delegate_0.mo242toSpkPz2Gy4(f);
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public final float mo236toDpu2uoSUM(int i) {
        return this.$$delegate_0.mo236toDpu2uoSUM(i);
    }

    @Override // androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.MeasureScope
    public /* bridge */ /* synthetic */ MeasureResult layout(int i, int i2, Map map, Function1 function1) {
        return super.layout(i, i2, map, function1);
    }
}
