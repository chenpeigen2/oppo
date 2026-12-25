package androidx.compose.ui.draw;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.shadow.DropShadowPainter;
import androidx.compose.ui.graphics.shadow.Shadow;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import kotlin.ULong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BlockDropShadowNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode, DropShadowScope {
    private Function1 block;
    public boolean blockRead;
    private Brush brush;
    private Density densityObject;
    public float radius;
    private DropShadowPainter shadowPainter;
    private Shape shape;
    public float spread;
    private Shadow targetShadow;
    public long offset = Offset.Companion.m2843getZeroF1C5BW0();
    public long color = Color.Companion.m3018getBlack0d7_KjU();
    public float alpha = 1.0f;
    public int blendMode = BlendMode.Companion.m2966getSrcOver0nO6VwU();

    public BlockDropShadowNode(Shape shape, Function1 function1) {
        this.shape = shape;
        this.block = function1;
    }

    private final void setBlock(Function1 function1) {
        if (this.block != function1) {
            this.block = function1;
            this.blockRead = false;
            DrawModifierNodeKt.invalidateDraw(this);
        }
    }

    private final void setShape(Shape shape) {
        if (Intrinsics.areEqual(this.shape, shape)) {
            return;
        }
        this.shape = shape;
        invalidateShadow();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    @Override // androidx.compose.ui.node.DrawModifierNode
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r15) {
        /*
            r14 = this;
            boolean r0 = r14.blockRead
            if (r0 != 0) goto L12
            r0 = 1
            r14.blockRead = r0
            androidx.compose.ui.draw.ShadowKt.access$resetShadow(r14)
            androidx.compose.ui.draw.BlockDropShadowNode$obtainPainter$1 r0 = new androidx.compose.ui.draw.BlockDropShadowNode$obtainPainter$1
            r0.<init>()
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r14, r0)
        L12:
            androidx.compose.ui.graphics.shadow.Shadow r0 = r14.targetShadow
            androidx.compose.ui.graphics.shadow.DropShadowPainter r1 = r14.shadowPainter
            androidx.compose.ui.graphics.Brush r4 = r14.getBrush()
            float r2 = r14.getRadius()
            float r3 = r14.mo235toDpu2uoSUM(r2)
            float r2 = r14.getSpread()
            float r5 = r14.mo235toDpu2uoSUM(r2)
            long r6 = r14.mo2731getOffsetF1C5BW0()
            r2 = 32
            long r6 = r6 >> r2
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r14.mo235toDpu2uoSUM(r6)
            long r7 = r14.mo2731getOffsetF1C5BW0()
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r14.mo235toDpu2uoSUM(r7)
            int r6 = java.lang.Float.floatToRawIntBits(r6)
            long r11 = (long) r6
            int r6 = java.lang.Float.floatToRawIntBits(r7)
            long r6 = (long) r6
            long r11 = r11 << r2
            long r6 = r6 & r9
            long r6 = r6 | r11
            if (r1 == 0) goto Lab
            if (r0 == 0) goto Lab
            float r2 = r0.m3316getRadiusD9Ej5fM()
            boolean r2 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r2, r3)
            if (r2 == 0) goto Lab
            float r2 = r0.m3317getSpreadD9Ej5fM()
            boolean r2 = androidx.compose.ui.unit.Dp.m4515equalsimpl0(r2, r5)
            if (r2 == 0) goto Lab
            long r8 = r0.m3314getColor0d7_KjU()
            long r10 = r14.mo2730getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            boolean r2 = kotlin.ULong.m10838equalsimpl0(r8, r10)
            if (r2 == 0) goto Lab
            androidx.compose.ui.graphics.Brush r2 = r0.getBrush()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto Lab
            float r2 = r0.getAlpha()
            float r8 = r14.getAlpha()
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto Lab
            int r2 = r0.m3313getBlendMode0nO6VwU()
            int r8 = r14.mo2729getBlendMode0nO6VwU()
            if (r2 != r8) goto Lab
            long r8 = r0.m3315getOffsetRKDOV3M()
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto Lab
            goto Le3
        Lab:
            if (r4 == 0) goto Lbb
            androidx.compose.ui.graphics.shadow.Shadow r2 = new androidx.compose.ui.graphics.shadow.Shadow
            float r8 = r14.getAlpha()
            int r9 = r14.mo2729getBlendMode0nO6VwU()
            r2.<init>(r3, r4, r5, r6, r8, r9)
            goto Ld1
        Lbb:
            androidx.compose.ui.graphics.shadow.Shadow r0 = new androidx.compose.ui.graphics.shadow.Shadow
            r10 = r6
            long r7 = r14.mo2730getColor0d7_KjU()
            float r12 = r14.getAlpha()
            int r13 = r14.mo2729getBlendMode0nO6VwU()
            r6 = r3
            r9 = r5
            r5 = r0
            r5.<init>(r6, r7, r9, r10, r12, r13)
            r2 = r5
        Ld1:
            r14.targetShadow = r2
            androidx.compose.ui.graphics.GraphicsContext r0 = androidx.compose.ui.node.DelegatableNodeKt.requireGraphicsContext(r14)
            androidx.compose.ui.graphics.shadow.ShadowContext r0 = r0.getShadowContext()
            androidx.compose.ui.graphics.Shape r1 = r14.shape
            androidx.compose.ui.graphics.shadow.DropShadowPainter r1 = r0.createDropShadowPainter(r1, r2)
            r14.shadowPainter = r1
        Le3:
            long r2 = r15.mo3230getSizeNHjbRc()
            androidx.compose.ui.graphics.painter.Painter.m3301drawx_KDEd0$default(r1, r15, r2)
            androidx.compose.ui.node.LayoutNodeDrawScope r15 = (androidx.compose.ui.node.LayoutNodeDrawScope) r15
            r15.drawContent()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.draw.BlockDropShadowNode.draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope):void");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof BlockDropShadowNode)) {
            BlockDropShadowNode blockDropShadowNode = (BlockDropShadowNode) obj;
            if (getAlpha() != blockDropShadowNode.getAlpha() || !Intrinsics.areEqual(this.shape, blockDropShadowNode.shape) || this.block != blockDropShadowNode.block || getRadius() != blockDropShadowNode.getRadius() || getSpread() != blockDropShadowNode.getSpread() || !Offset.m2831equalsimpl0(mo2731getOffsetF1C5BW0(), blockDropShadowNode.mo2731getOffsetF1C5BW0())) {
                return false;
            }
            long jMo2730getColor0d7_KjU = mo2730getColor0d7_KjU();
            long jMo2730getColor0d7_KjU2 = blockDropShadowNode.mo2730getColor0d7_KjU();
            Color.Companion companion = Color.Companion;
            if (ULong.m10838equalsimpl0(jMo2730getColor0d7_KjU, jMo2730getColor0d7_KjU2) && Intrinsics.areEqual(getBrush(), blockDropShadowNode.getBrush()) && mo2729getBlendMode0nO6VwU() == blockDropShadowNode.mo2729getBlendMode0nO6VwU()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public float getAlpha() {
        return this.alpha;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: getBlendMode-0nO6VwU, reason: not valid java name */
    public int mo2729getBlendMode0nO6VwU() {
        return this.blendMode;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public Brush getBrush() {
        return this.brush;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public long mo2730getColor0d7_KjU() {
        return this.color;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density
    public float getDensity() {
        Density density = this.densityObject;
        if (density != null) {
            return density.getDensity();
        }
        return 1.0f;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
        Density density = this.densityObject;
        if (density != null) {
            return density.getFontScale();
        }
        return 1.0f;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: getOffset-F1C5BW0, reason: not valid java name */
    public long mo2731getOffsetF1C5BW0() {
        return this.offset;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public float getRadius() {
        return this.radius;
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public float getSpread() {
        return this.spread;
    }

    public final int hashCode() {
        int iHashCode = (Long.hashCode(mo2731getOffsetF1C5BW0()) + ((Float.hashCode(getSpread()) + ((Float.hashCode(getRadius()) + ChangeSize$$ExternalSyntheticOutline0.m((this.shape.hashCode() + (Float.hashCode(getAlpha()) * 31)) * 31, 31, this.block)) * 31)) * 31)) * 31;
        long jMo2730getColor0d7_KjU = mo2730getColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, jMo2730getColor0d7_KjU);
        Brush brush = getBrush();
        return Integer.hashCode(mo2729getBlendMode0nO6VwU()) + ((iM + (brush != null ? brush.hashCode() : 0)) * 31);
    }

    public final void invalidateShadow() {
        this.targetShadow = null;
        this.shadowPainter = null;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
        if (Intrinsics.areEqual(this.densityObject, densityRequireDensity)) {
            return;
        }
        this.densityObject = densityRequireDensity;
        this.blockRead = false;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        if (this.isAttached) {
            Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
            if (Intrinsics.areEqual(this.densityObject, densityRequireDensity)) {
                return;
            }
            this.densityObject = densityRequireDensity;
            this.blockRead = false;
            invalidateShadow();
        }
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        this.blockRead = false;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public void setAlpha(float f) {
        if (this.alpha == f) {
            return;
        }
        this.alpha = f;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: setBlendMode-s9anfk8, reason: not valid java name */
    public void mo2732setBlendModes9anfk8(int i) {
        if (this.blendMode == i) {
            return;
        }
        this.blendMode = i;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public void setBrush(Brush brush) {
        if (Intrinsics.areEqual(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public void mo2733setColor8_81llA(long j) {
        if (j == 16) {
            j = Color.Companion.m3018getBlack0d7_KjU();
        }
        long j2 = this.color;
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j2, j)) {
            return;
        }
        this.color = j;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    /* renamed from: setOffset-k-4lQ0M, reason: not valid java name */
    public void mo2734setOffsetk4lQ0M(long j) {
        if (Offset.m2831equalsimpl0(this.offset, j)) {
            return;
        }
        this.offset = j;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public void setRadius(float f) {
        if (this.radius == f) {
            return;
        }
        this.radius = f;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope
    public void setSpread(float f) {
        if (this.spread == f) {
            return;
        }
        this.spread = f;
        invalidateShadow();
    }

    @Override // androidx.compose.ui.draw.DropShadowScope, androidx.compose.ui.draw.ShadowScope, androidx.compose.ui.unit.Density
    public /* bridge */ /* synthetic */ Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    public final void update(Shape shape, Function1 function1) {
        setShape(shape);
        setBlock(function1);
    }
}
