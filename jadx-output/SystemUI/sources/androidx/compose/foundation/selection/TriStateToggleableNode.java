package androidx.compose.foundation.selection;

import androidx.compose.foundation.ClickableNode;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.FillableData;
import androidx.compose.ui.autofill.FillableData_androidKt;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TriStateToggleableNode extends ClickableNode {
    private ToggleableState state;

    public TriStateToggleableNode(ToggleableState toggleableState, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, Role role, Function0 function0) {
        super(mutableInteractionSource, indicationNodeFactory, z, z2, null, role, function0);
        this.state = toggleableState;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, this.state);
        SemanticsPropertiesKt.setContentDataType(semanticsPropertyReceiver, ContentDataType.Companion.getToggle());
        FillableData fillableDataCreateFromBoolean = FillableData_androidKt.createFromBoolean(FillableData.Companion, this.state != ToggleableState.Indeterminate);
        if (fillableDataCreateFromBoolean != null) {
            SemanticsPropertiesKt.setFillableData(semanticsPropertyReceiver, fillableDataCreateFromBoolean);
        }
        TriStateToggleableNode$$ExternalSyntheticLambda0 triStateToggleableNode$$ExternalSyntheticLambda0 = new TriStateToggleableNode$$ExternalSyntheticLambda0();
        triStateToggleableNode$$ExternalSyntheticLambda0.f$0 = semanticsPropertyReceiver;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onFillData(semanticsPropertyReceiver, null, triStateToggleableNode$$ExternalSyntheticLambda0);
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
    public final void m631updateO2vRcR0(ToggleableState toggleableState, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, Role role, Function0 function0) {
        if (this.state != toggleableState) {
            this.state = toggleableState;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        m167updateO2vRcR0(mutableInteractionSource, indicationNodeFactory, z, z2, (String) null, role, function0);
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }
}
