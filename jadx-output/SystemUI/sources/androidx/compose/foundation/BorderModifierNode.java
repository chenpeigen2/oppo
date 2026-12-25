package androidx.compose.foundation;

import androidx.compose.ui.draw.CacheDrawModifierNode;
import androidx.compose.ui.draw.CacheDrawModifierNodeImpl;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BorderModifierNode extends DelegatingNode implements SemanticsModifierNode {
    private BorderCache borderCache;
    private Brush brush;
    private final CacheDrawModifierNode drawWithCacheModifierNode;
    private Shape shape;
    public float width;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e7  */
    /* JADX WARN: Type inference failed for: r14v31, types: [T, androidx.compose.ui.graphics.AndroidImageBitmap] */
    /* renamed from: $r8$lambda$Q6fEZyEcIFdBkPJ-N7zOqV_U4Ys, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.compose.ui.draw.DrawResult m149$r8$lambda$Q6fEZyEcIFdBkPJN7zOqV_U4Ys(androidx.compose.foundation.BorderModifierNode r48, androidx.compose.ui.draw.CacheDrawScope r49) {
        /*
            Method dump skipped, instructions count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.BorderModifierNode.m149$r8$lambda$Q6fEZyEcIFdBkPJN7zOqV_U4Ys(androidx.compose.foundation.BorderModifierNode, androidx.compose.ui.draw.CacheDrawScope):androidx.compose.ui.draw.DrawResult");
    }

    public BorderModifierNode(float f, Brush brush, Shape shape) {
        this.width = f;
        this.brush = brush;
        this.shape = shape;
        BorderModifierNode$$ExternalSyntheticLambda0 borderModifierNode$$ExternalSyntheticLambda0 = new BorderModifierNode$$ExternalSyntheticLambda0();
        borderModifierNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.drawWithCacheModifierNode = (CacheDrawModifierNode) delegate(DrawModifierKt.CacheDrawModifierNode(borderModifierNode$$ExternalSyntheticLambda0));
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setShape(semanticsPropertyReceiver, this.shape);
    }

    public final Brush getBrush() {
        return this.brush;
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

    /* renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m150getWidthD9Ej5fM() {
        return this.width;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean isImportantForBounds() {
        return false;
    }

    public final void setBrush(Brush brush) {
        if (Intrinsics.areEqual(this.brush, brush)) {
            return;
        }
        this.brush = brush;
        ((CacheDrawModifierNodeImpl) this.drawWithCacheModifierNode).invalidateDrawCache();
    }

    public final void setShape(Shape shape) {
        if (Intrinsics.areEqual(this.shape, shape)) {
            return;
        }
        this.shape = shape;
        ((CacheDrawModifierNodeImpl) this.drawWithCacheModifierNode).invalidateDrawCache();
        SemanticsModifierNodeKt.invalidateSemantics(this);
    }

    /* renamed from: setWidth-0680j_4, reason: not valid java name */
    public final void m151setWidth0680j_4(float f) {
        if (Dp.m4515equalsimpl0(this.width, f)) {
            return;
        }
        this.width = f;
        ((CacheDrawModifierNodeImpl) this.drawWithCacheModifierNode).invalidateDrawCache();
    }
}
