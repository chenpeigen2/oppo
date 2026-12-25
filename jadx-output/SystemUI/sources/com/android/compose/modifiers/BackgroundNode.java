package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Size;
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
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BackgroundNode extends Modifier.Node implements DrawModifierNode, ObserverModifierNode {
    private Function0 alpha;
    private Function0 color;
    private LayoutDirection lastLayoutDirection;
    private Outline lastOutline;
    private Shape lastShape;
    public long lastSize = Size.Companion.m2878getUnspecifiedNHjbRc();
    private Shape shape;
    private Outline tmpOutline;

    public static Unit $r8$lambda$wlJHtkLislvInEv93Kg4t4r8uA4(BackgroundNode backgroundNode, ContentDrawScope contentDrawScope) {
        backgroundNode.tmpOutline = backgroundNode.shape.mo170createOutlinePq9zytI(contentDrawScope.mo3230getSizeNHjbRc(), contentDrawScope.getLayoutDirection(), contentDrawScope);
        return Unit.INSTANCE;
    }

    public BackgroundNode(Function0 function0, Function0 function02, Shape shape) {
        this.color = function0;
        this.alpha = function02;
        this.shape = shape;
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        Outline outline;
        if (this.shape == RectangleShapeKt.getRectangleShape()) {
            DrawScope.m3253drawRectnJ9OG0$default(contentDrawScope, ((Color) this.color.invoke()).value, 0L, 0L, ((Number) this.alpha.invoke()).floatValue(), null, null, 0, 118);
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
            OutlineKt.m3110drawOutlinewDX37Ww$default(contentDrawScope, outline, ((Color) this.color.invoke()).value, ((Number) this.alpha.invoke()).floatValue(), 56);
        }
        ((LayoutNodeDrawScope) contentDrawScope).drawContent();
    }

    public final Function0 getAlpha() {
        return this.alpha;
    }

    public final Function0 getColor() {
        return this.color;
    }

    public final Shape getShape() {
        return this.shape;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        this.lastSize = Size.Companion.m2878getUnspecifiedNHjbRc();
        this.lastLayoutDirection = null;
        this.lastOutline = null;
        this.lastShape = null;
        DrawModifierNodeKt.invalidateDraw(this);
    }

    public final void setAlpha(Function0 function0) {
        this.alpha = function0;
    }

    public final void setColor(Function0 function0) {
        this.color = function0;
    }

    public final void setShape(Shape shape) {
        this.shape = shape;
    }
}
