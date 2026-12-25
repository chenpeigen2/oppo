package androidx.compose.ui.draw;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.ScaleFactorKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PainterNode extends Modifier.Node implements LayoutModifierNode, DrawModifierNode {
    private Alignment alignment;
    public float alpha;
    private ColorFilter colorFilter;
    private ContentScale contentScale;
    private Painter painter;
    public boolean sizeToIntrinsics;

    public PainterNode(Painter painter, boolean z, Alignment alignment, ContentScale contentScale, float f, ColorFilter colorFilter) {
        this.painter = painter;
        this.sizeToIntrinsics = z;
        this.alignment = alignment;
        this.contentScale = contentScale;
        this.alpha = f;
        this.colorFilter = colorFilter;
    }

    private final boolean getUseIntrinsicSize() {
        return this.sizeToIntrinsics && this.painter.mo3297getIntrinsicSizeNHjbRc() != 9205357640488583168L;
    }

    /* renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    public static boolean m2746hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        return !Size.m2872equalsimpl0(j, Size.Companion.m2878getUnspecifiedNHjbRc()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    /* renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    public static boolean m2747hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        return !Size.m2872equalsimpl0(j, Size.Companion.m2878getUnspecifiedNHjbRc()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        long jMo3297getIntrinsicSizeNHjbRc = this.painter.mo3297getIntrinsicSizeNHjbRc();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(m2747hasSpecifiedAndFiniteWidthuvyYCjk(jMo3297getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo3297getIntrinsicSizeNHjbRc >> 32)) : Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(m2746hasSpecifiedAndFiniteHeightuvyYCjk(jMo3297getIntrinsicSizeNHjbRc) ? Float.intBitsToFloat((int) (jMo3297getIntrinsicSizeNHjbRc & 4294967295L)) : Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L);
        long jM2879getZeroNHjbRc = (Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32)) == 0.0f || Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L)) == 0.0f) ? Size.Companion.m2879getZeroNHjbRc() : ScaleFactorKt.m3886timesUQTWf7w(jFloatToRawIntBits, this.contentScale.mo3823computeScaleFactorH7hwNQA(jFloatToRawIntBits, contentDrawScope.mo3230getSizeNHjbRc()));
        long jMo2714alignKFBX0sM = this.alignment.mo2714alignKFBX0sM((Math.round(Float.intBitsToFloat((int) (jM2879getZeroNHjbRc >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (jM2879getZeroNHjbRc & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (contentDrawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L), contentDrawScope.getLayoutDirection());
        float f = (int) (jMo2714alignKFBX0sM >> 32);
        float f2 = (int) (jMo2714alignKFBX0sM & 4294967295L);
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(f, f2);
        try {
            this.painter.m3302drawx_KDEd0(contentDrawScope, jM2879getZeroNHjbRc, this.alpha, this.colorFilter);
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-f, -f2);
            ((LayoutNodeDrawScope) contentDrawScope).drawContent();
        } catch (Throwable th) {
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) contentDrawScope.getDrawContext()).getTransform()).translate(-f, -f2);
            throw th;
        }
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final ColorFilter getColorFilter() {
        return this.colorFilter;
    }

    public final ContentScale getContentScale() {
        return this.contentScale;
    }

    public final Painter getPainter() {
        return this.painter;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getSizeToIntrinsics() {
        return this.sizeToIntrinsics;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicHeight(i);
        }
        long jM2748modifyConstraintsZezNO4M = m2748modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        return Math.max(Constraints.m4499getMinHeightimpl(jM2748modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.maxIntrinsicWidth(i);
        }
        long jM2748modifyConstraintsZezNO4M = m2748modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        return Math.max(Constraints.m4500getMinWidthimpl(jM2748modifyConstraintsZezNO4M), intrinsicMeasurable.maxIntrinsicWidth(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        final Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(m2748modifyConstraintsZezNO4M(j));
        return MeasureScope.layout$default(measureScope, placeableMo3825measureBRTryo0.getWidth(), placeableMo3825measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.compose.ui.draw.PainterNode$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeableMo3825measureBRTryo0, 0, 0, 0.0f, 4, null);
                return Unit.INSTANCE;
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicHeight(i);
        }
        long jM2748modifyConstraintsZezNO4M = m2748modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, i, 0, 0, 13));
        return Math.max(Constraints.m4499getMinHeightimpl(jM2748modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicHeight(i));
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (!getUseIntrinsicSize()) {
            return intrinsicMeasurable.minIntrinsicWidth(i);
        }
        long jM2748modifyConstraintsZezNO4M = m2748modifyConstraintsZezNO4M(ConstraintsKt.Constraints$default(0, 0, 0, i, 7));
        return Math.max(Constraints.m4500getMinWidthimpl(jM2748modifyConstraintsZezNO4M), intrinsicMeasurable.minIntrinsicWidth(i));
    }

    /* renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    public final long m2748modifyConstraintsZezNO4M(long j) {
        boolean z = false;
        boolean z2 = Constraints.m4494getHasBoundedWidthimpl(j) && Constraints.m4493getHasBoundedHeightimpl(j);
        if (Constraints.m4496getHasFixedWidthimpl(j) && Constraints.m4495getHasFixedHeightimpl(j)) {
            z = true;
        }
        if ((!getUseIntrinsicSize() && z2) || z) {
            return Constraints.m4491copyZbe2FdA$default(j, Constraints.m4498getMaxWidthimpl(j), 0, Constraints.m4497getMaxHeightimpl(j), 0, 10, null);
        }
        long jMo3297getIntrinsicSizeNHjbRc = this.painter.mo3297getIntrinsicSizeNHjbRc();
        int iRound = m2747hasSpecifiedAndFiniteWidthuvyYCjk(jMo3297getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo3297getIntrinsicSizeNHjbRc >> 32))) : Constraints.m4500getMinWidthimpl(j);
        int iRound2 = m2746hasSpecifiedAndFiniteHeightuvyYCjk(jMo3297getIntrinsicSizeNHjbRc) ? Math.round(Float.intBitsToFloat((int) (jMo3297getIntrinsicSizeNHjbRc & 4294967295L))) : Constraints.m4499getMinHeightimpl(j);
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(iRound, j);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(ConstraintsKt.m4508constrainHeightK40F9xA(iRound2, j)) & 4294967295L) | (Float.floatToRawIntBits(iM4509constrainWidthK40F9xA) << 32);
        if (getUseIntrinsicSize()) {
            long jFloatToRawIntBits2 = (Float.floatToRawIntBits(!m2747hasSpecifiedAndFiniteWidthuvyYCjk(this.painter.mo3297getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.painter.mo3297getIntrinsicSizeNHjbRc() >> 32))) << 32) | (Float.floatToRawIntBits(!m2746hasSpecifiedAndFiniteHeightuvyYCjk(this.painter.mo3297getIntrinsicSizeNHjbRc()) ? Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.painter.mo3297getIntrinsicSizeNHjbRc() & 4294967295L))) & 4294967295L);
            jFloatToRawIntBits = (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) == 0.0f) ? Size.Companion.m2879getZeroNHjbRc() : ScaleFactorKt.m3886timesUQTWf7w(jFloatToRawIntBits2, this.contentScale.mo3823computeScaleFactorH7hwNQA(jFloatToRawIntBits2, jFloatToRawIntBits));
        }
        return Constraints.m4491copyZbe2FdA$default(j, ConstraintsKt.m4509constrainWidthK40F9xA(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))), j), 0, ConstraintsKt.m4508constrainHeightK40F9xA(Math.round(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))), j), 0, 10, null);
    }

    public final void setAlignment(Alignment alignment) {
        this.alignment = alignment;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
    }

    public final void setContentScale(ContentScale contentScale) {
        this.contentScale = contentScale;
    }

    public final void setPainter(Painter painter) {
        this.painter = painter;
    }

    public final void setSizeToIntrinsics(boolean z) {
        this.sizeToIntrinsics = z;
    }

    public String toString() {
        return "PainterModifier(painter=" + this.painter + ", sizeToIntrinsics=" + this.sizeToIntrinsics + ", alignment=" + this.alignment + ", alpha=" + this.alpha + ", colorFilter=" + this.colorFilter + ')';
    }
}
