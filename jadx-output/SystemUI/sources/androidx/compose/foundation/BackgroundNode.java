package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.DrawModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode, SemanticsModifierNode {
    public float alpha;
    private Brush brush;
    public long color;
    private LayoutDirection lastLayoutDirection;
    private Outline lastOutline;
    private Shape lastShape;
    public long lastSize = Size.Companion.m2878getUnspecifiedNHjbRc();
    private Shape shape;
    private Outline tmpOutline;

    public static Unit $r8$lambda$9ieNp7ss3L675hIAtMmn2QrC4s8(BackgroundNode backgroundNode, ContentDrawScope contentDrawScope) {
        backgroundNode.tmpOutline = backgroundNode.shape.mo170createOutlinePq9zytI(contentDrawScope.mo3230getSizeNHjbRc(), contentDrawScope.getLayoutDirection(), contentDrawScope);
        return Unit.INSTANCE;
    }

    public BackgroundNode(long j, Brush brush, float f, Shape shape) {
        this.color = j;
        this.brush = brush;
        this.alpha = f;
        this.shape = shape;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setShape(semanticsPropertyReceiver, this.shape);
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        Outline outline;
        if (this.shape == RectangleShapeKt.getRectangleShape()) {
            if (!ULong.m10838equalsimpl0(this.color, Color.Companion.m3028getUnspecified0d7_KjU())) {
                DrawScope.m3253drawRectnJ9OG0$default(contentDrawScope, this.color, 0L, 0L, 0.0f, null, null, 0, 126);
            }
            Brush brush = this.brush;
            if (brush != null) {
                DrawScope.m3252drawRectAsUm42w$default(contentDrawScope, brush, 0L, 0L, this.alpha, null, null, 0, 118);
            }
        } else {
            if (Size.m2872equalsimpl0(contentDrawScope.mo3230getSizeNHjbRc(), this.lastSize) && contentDrawScope.getLayoutDirection() == this.lastLayoutDirection && Intrinsics.areEqual(this.lastShape, this.shape)) {
                outline = this.lastOutline;
                outline.getClass();
            } else {
                BackgroundNode$$ExternalSyntheticLambda0 backgroundNode$$ExternalSyntheticLambda0 = new BackgroundNode$$ExternalSyntheticLambda0();
                backgroundNode$$ExternalSyntheticLambda0.f$0 = this;
                backgroundNode$$ExternalSyntheticLambda0.f$1 = contentDrawScope;
                VarHandle.storeStoreFence();
                ObserverModifierNodeKt.observeReads(this, backgroundNode$$ExternalSyntheticLambda0);
                outline = this.tmpOutline;
                this.tmpOutline = null;
            }
            this.lastOutline = outline;
            this.lastSize = contentDrawScope.mo3230getSizeNHjbRc();
            this.lastLayoutDirection = contentDrawScope.getLayoutDirection();
            this.lastShape = this.shape;
            outline.getClass();
            if (!ULong.m10838equalsimpl0(this.color, Color.Companion.m3028getUnspecified0d7_KjU())) {
                OutlineKt.m3110drawOutlinewDX37Ww$default(contentDrawScope, outline, this.color, 0.0f, 60);
            }
            Brush brush2 = this.brush;
            if (brush2 != null) {
                OutlineKt.m3108drawOutlinehn5TExg$default(contentDrawScope, outline, brush2, this.alpha, 56);
            }
        }
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m140getColor0d7_KjU() {
        return this.color;
    }

    public final Shape getShape() {
        return this.shape;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldMergeDescendantSemantics() {
        return super.getShouldMergeDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean isImportantForBounds() {
        return false;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        this.lastSize = Size.Companion.m2878getUnspecifiedNHjbRc();
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setBrush(Brush brush) {
        this.brush = brush;
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m141setColor8_81llA(long j) {
        this.color = j;
    }

    public final void setShape(Shape shape) {
        this.shape = shape;
    }
}
