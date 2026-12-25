package androidx.compose.foundation.selection;

import androidx.compose.foundation.ClickableNode;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectableNode extends ClickableNode {
    public boolean selected;

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setSelected(semanticsPropertyReceiver, this.selected);
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return super.isInterested(indirectPointerInputChange);
    }

    /* renamed from: update-O2vRcR0, reason: not valid java name */
    public final void m624updateO2vRcR0(boolean z, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z2, boolean z3, Role role, Function0 function0) {
        if (this.selected != z) {
            this.selected = z;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        m167updateO2vRcR0(mutableInteractionSource, indicationNodeFactory, z2, z3, (String) null, role, function0);
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }
}
