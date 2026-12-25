package com.android.systemui.qs.ui.compose;

import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BorderOnFocusNode extends Modifier.Node implements FocusEventModifierNode, DrawModifierNode {
    public long color;
    private CornerSize cornerSize;
    private final MutableState focused$delegate = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
    public float paddingHorizontal;
    public float paddingVertical;
    public float strokeWidth;

    public BorderOnFocusNode(long j, CornerSize cornerSize, float f, float f2, float f3) {
        this.color = j;
        this.cornerSize = cornerSize;
        this.strokeWidth = f;
        this.paddingHorizontal = f2;
        this.paddingVertical = f3;
    }

    private final boolean getFocused() {
        return ((Boolean) this.focused$delegate.getValue()).booleanValue();
    }

    private final void setFocused(boolean z) {
        this.focused$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(ContentDrawScope contentDrawScope) {
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) contentDrawScope;
        layoutNodeDrawScope.drawContent();
        Rect rect = new Rect(-layoutNodeDrawScope.mo239toPx0680j_4(this.paddingHorizontal), -layoutNodeDrawScope.mo239toPx0680j_4(this.paddingVertical), layoutNodeDrawScope.mo239toPx0680j_4(this.paddingHorizontal) + Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)), layoutNodeDrawScope.mo239toPx0680j_4(this.paddingVertical) + Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L)));
        if (getFocused()) {
            DrawScope.m3255drawRoundRectuAw5IA$default(layoutNodeDrawScope, this.color, rect.m2856getTopLeftF1C5BW0(), rect.m2854getSizeNHjbRc(), (4294967295L & Float.floatToRawIntBits(r2)) | (Float.floatToRawIntBits(this.cornerSize.mo633toPxTmRCtEA(rect.m2854getSizeNHjbRc(), layoutNodeDrawScope)) << 32), new Stroke(layoutNodeDrawScope.mo239toPx0680j_4(this.strokeWidth), 0.0f, 0, 0, null, 30), 0.0f, 0, 224);
        }
    }

    /* renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m6559getColor0d7_KjU() {
        return this.color;
    }

    public final CornerSize getCornerSize() {
        return this.cornerSize;
    }

    /* renamed from: getPaddingHorizontal-D9Ej5fM, reason: not valid java name */
    public final float m6560getPaddingHorizontalD9Ej5fM() {
        return this.paddingHorizontal;
    }

    /* renamed from: getPaddingVertical-D9Ej5fM, reason: not valid java name */
    public final float m6561getPaddingVerticalD9Ej5fM() {
        return this.paddingVertical;
    }

    /* renamed from: getStrokeWidth-D9Ej5fM, reason: not valid java name */
    public final float m6562getStrokeWidthD9Ej5fM() {
        return this.strokeWidth;
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(FocusState focusState) {
        setFocused(((FocusStateImpl) focusState).isFocused());
    }

    /* renamed from: setColor-8_81llA, reason: not valid java name */
    public final void m6563setColor8_81llA(long j) {
        this.color = j;
    }

    public final void setCornerSize(CornerSize cornerSize) {
        this.cornerSize = cornerSize;
    }

    /* renamed from: setPaddingHorizontal-0680j_4, reason: not valid java name */
    public final void m6564setPaddingHorizontal0680j_4(float f) {
        this.paddingHorizontal = f;
    }

    /* renamed from: setPaddingVertical-0680j_4, reason: not valid java name */
    public final void m6565setPaddingVertical0680j_4(float f) {
        this.paddingVertical = f;
    }

    /* renamed from: setStrokeWidth-0680j_4, reason: not valid java name */
    public final void m6566setStrokeWidth0680j_4(float f) {
        this.strokeWidth = f;
    }
}
