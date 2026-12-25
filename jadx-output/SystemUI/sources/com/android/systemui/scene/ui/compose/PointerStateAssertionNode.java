package com.android.systemui.scene.ui.compose;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.PointerInputModifierNode;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PointerStateAssertionNode extends Modifier.Node implements PointerInputModifierNode {
    private Function1 onError;
    private final Set<Long> pointersDown = new LinkedHashSet();
    public boolean sharePointers;

    public PointerStateAssertionNode(boolean z, Function1 function1) {
        this.sharePointers = z;
        this.onError = function1;
    }

    public final Function1 getOnError() {
        return this.onError;
    }

    public final boolean getSharePointers() {
        return this.sharePointers;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        this.pointersDown.clear();
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        if (pointerEventPass != PointerEventPass.Initial) {
            return;
        }
        List<PointerInputChange> changes = pointerEvent.getChanges();
        int size = changes.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            PointerInputChange pointerInputChange = changes.get(i2);
            if (pointerInputChange.getPressed()) {
                i++;
            }
            if (PointerEventKt.changedToDownIgnoreConsumed(pointerInputChange)) {
                if (!this.pointersDown.add(Long.valueOf(pointerInputChange.m3773getIdJ3iCeTQ()))) {
                    this.onError.invoke("cannot add " + PointerId.m3766toStringimpl(pointerInputChange.m3773getIdJ3iCeTQ()) + ": already in pointersDown: " + this.pointersDown);
                }
            } else if (PointerEventKt.changedToUpIgnoreConsumed(pointerInputChange) && !this.pointersDown.remove(Long.valueOf(pointerInputChange.m3773getIdJ3iCeTQ()))) {
                this.onError.invoke("cannot remove " + PointerId.m3766toStringimpl(pointerInputChange.m3773getIdJ3iCeTQ()) + ": not in pointersDown: " + this.pointersDown);
            }
        }
        int size2 = this.pointersDown.size();
        if (size2 != i) {
            Function1 function1 = this.onError;
            Set<Long> set = this.pointersDown;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("desyncs ", size2, i, " != ", " pointersDown: ");
            sbM.append(set);
            function1.invoke(sbM.toString());
        }
    }

    public final void setOnError(Function1 function1) {
        this.onError = function1;
    }

    public final void setSharePointers(boolean z) {
        this.sharePointers = z;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final boolean sharePointerInputWithSiblings() {
        return this.sharePointers;
    }
}
