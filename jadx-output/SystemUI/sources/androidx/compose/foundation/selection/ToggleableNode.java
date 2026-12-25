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
import androidx.compose.ui.state.ToggleableStateKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToggleableNode extends ClickableNode {
    private final Function0 _onClick;
    private Function1 onValueChange;
    public boolean value;

    /* renamed from: $r8$lambda$0IjPdE90RQ3-WGAeWUKEqa-WyE0, reason: not valid java name */
    public static Unit m629$r8$lambda$0IjPdE90RQ3WGAeWUKEqaWyE0(ToggleableNode toggleableNode) {
        toggleableNode.onValueChange.invoke(Boolean.valueOf(!toggleableNode.value));
        return Unit.INSTANCE;
    }

    public ToggleableNode(boolean z, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z2, boolean z3, Role role, Function1 function1) {
        ToggleableNode$$ExternalSyntheticLambda1 toggleableNode$$ExternalSyntheticLambda1 = new ToggleableNode$$ExternalSyntheticLambda1();
        toggleableNode$$ExternalSyntheticLambda1.f$0 = function1;
        toggleableNode$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        super(mutableInteractionSource, indicationNodeFactory, z2, z3, null, role, toggleableNode$$ExternalSyntheticLambda1);
        this.value = z;
        this.onValueChange = function1;
        ToggleableNode$$ExternalSyntheticLambda2 toggleableNode$$ExternalSyntheticLambda2 = new ToggleableNode$$ExternalSyntheticLambda2();
        toggleableNode$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this._onClick = toggleableNode$$ExternalSyntheticLambda2;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, ToggleableStateKt.ToggleableState(this.value));
        SemanticsPropertiesKt.setContentDataType(semanticsPropertyReceiver, ContentDataType.Companion.getToggle());
        FillableData fillableDataCreateFromBoolean = FillableData_androidKt.createFromBoolean(FillableData.Companion, this.value);
        if (fillableDataCreateFromBoolean != null) {
            SemanticsPropertiesKt.setFillableData(semanticsPropertyReceiver, fillableDataCreateFromBoolean);
        }
        ToggleableNode$$ExternalSyntheticLambda0 toggleableNode$$ExternalSyntheticLambda0 = new ToggleableNode$$ExternalSyntheticLambda0();
        toggleableNode$$ExternalSyntheticLambda0.f$0 = semanticsPropertyReceiver;
        VarHandle.storeStoreFence();
        SemanticsPropertiesKt.onFillData(semanticsPropertyReceiver, null, toggleableNode$$ExternalSyntheticLambda0);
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

    public final Function0 get_onClick() {
        return this._onClick;
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return super.isInterested(indirectPointerInputChange);
    }

    /* renamed from: update-O2vRcR0, reason: not valid java name */
    public final void m630updateO2vRcR0(boolean z, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z2, boolean z3, Role role, Function1 function1) {
        if (this.value != z) {
            this.value = z;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        this.onValueChange = function1;
        m167updateO2vRcR0(mutableInteractionSource, indicationNodeFactory, z2, z3, (String) null, role, this._onClick);
    }

    @Override // androidx.compose.foundation.ClickableNode, androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }
}
