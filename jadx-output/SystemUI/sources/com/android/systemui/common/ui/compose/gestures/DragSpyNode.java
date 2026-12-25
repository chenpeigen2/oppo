package com.android.systemui.common.ui.compose.gestures;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.PointerInputModifierNode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DragSpyNode extends Modifier.Node implements PointerInputModifierNode {
    private PointerId currentPointerId;
    public long initialPosition = Offset.Companion.m2843getZeroF1C5BW0();
    public boolean isDragging;
    private Function0 onDragEnd;
    private Function0 onDragStart;

    public DragSpyNode(Function0 function0, Function0 function02) {
        this.onDragStart = function0;
        this.onDragEnd = function02;
    }

    public final Function0 getOnDragEnd() {
        return this.onDragEnd;
    }

    public final Function0 getOnDragStart() {
        return this.onDragStart;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        if (this.isDragging) {
            this.onDragEnd.invoke();
        }
        this.currentPointerId = null;
        this.isDragging = false;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass == PointerEventPass.Final) {
            for (PointerInputChange pointerInputChange : pointerEvent.getChanges()) {
                if (!pointerInputChange.getPressed() || pointerInputChange.getPreviousPressed()) {
                    if (PointerId.m3764equalsimpl(pointerInputChange.m3773getIdJ3iCeTQ(), this.currentPointerId) && pointerInputChange.getPressed()) {
                        if (Offset.m2833getDistanceSquaredimpl(Offset.m2834minusMKHz9U(pointerInputChange.m3776getPositionF1C5BW0(), this.initialPosition)) > 0.0f && !this.isDragging) {
                            this.onDragStart.invoke();
                            this.isDragging = true;
                        }
                    } else if (PointerId.m3764equalsimpl(pointerInputChange.m3773getIdJ3iCeTQ(), this.currentPointerId) && !pointerInputChange.getPressed()) {
                        if (this.isDragging) {
                            this.onDragEnd.invoke();
                        }
                        this.currentPointerId = null;
                        this.isDragging = false;
                    }
                } else if (this.currentPointerId == null) {
                    this.currentPointerId = PointerId.m3763boximpl(pointerInputChange.m3773getIdJ3iCeTQ());
                    this.initialPosition = pointerInputChange.m3776getPositionF1C5BW0();
                    this.isDragging = false;
                }
            }
        }
    }

    public final void setOnDragEnd(Function0 function0) {
        this.onDragEnd = function0;
    }

    public final void setOnDragStart(Function0 function0) {
        this.onDragStart = function0;
    }
}
