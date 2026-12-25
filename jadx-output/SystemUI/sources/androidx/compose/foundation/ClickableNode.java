package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.IndirectPointerInputDragCycleDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.indirect.AndroidIndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.input.indirect.IndirectPointerInputChange;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.Role;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class ClickableNode extends AbstractClickableNode {
    private PointerInputChange downEvent;
    private IndirectPointerInputChange indirectDownEvent;

    public final void cancelInput(boolean z) {
        if (z) {
            this.indirectDownEvent = null;
        } else {
            this.downEvent = null;
        }
        handlePressInteractionCancel(z);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(IndirectPointerInputChange indirectPointerInputChange) {
        return super.isInterested(indirectPointerInputChange);
    }

    @Override // androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public final void onCancelIndirectPointerInput() {
        cancelInput(true);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onCancelPointerInput() {
        super.onCancelPointerInput();
        cancelInput(false);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* renamed from: onClickKeyDownEvent-ZmokQxo */
    public final boolean mo116onClickKeyDownEventZmokQxo(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    /* renamed from: onClickKeyUpEvent-ZmokQxo */
    public final boolean mo117onClickKeyUpEventZmokQxo(KeyEvent keyEvent) {
        getOnClick().invoke();
        return true;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.input.indirect.IndirectPointerInputModifierNode
    public void onIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent, PointerEventPass pointerEventPass) {
        super.onIndirectPointerEvent(indirectPointerEvent, pointerEventPass);
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.indirectDownEvent == null) {
                return;
            }
            List<IndirectPointerInputChange> changes = ((AndroidIndirectPointerEvent) indirectPointerEvent).getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                IndirectPointerInputChange indirectPointerInputChange = changes.get(i);
                if (indirectPointerInputChange.isConsumed && indirectPointerInputChange != this.indirectDownEvent) {
                    cancelInput(true);
                    return;
                }
            }
            return;
        }
        if (this.indirectDownEvent == null) {
            AndroidIndirectPointerEvent androidIndirectPointerEvent = (AndroidIndirectPointerEvent) indirectPointerEvent;
            List<IndirectPointerInputChange> changes2 = androidIndirectPointerEvent.getChanges();
            int size2 = changes2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                if (IndirectPointerInputDragCycleDetectorKt.changedToDownIgnoreConsumed(changes2.get(i2))) {
                    IndirectPointerInputChange indirectPointerInputChange2 = androidIndirectPointerEvent.getChanges().get(0);
                    indirectPointerInputChange2.isConsumed = true;
                    this.indirectDownEvent = indirectPointerInputChange2;
                    if (getEnabled()) {
                        handlePressInteractionStart(indirectPointerInputChange2);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        AndroidIndirectPointerEvent androidIndirectPointerEvent2 = (AndroidIndirectPointerEvent) indirectPointerEvent;
        List<IndirectPointerInputChange> changes3 = androidIndirectPointerEvent2.getChanges();
        int size3 = changes3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            IndirectPointerInputChange indirectPointerInputChange3 = changes3.get(i3);
            if (indirectPointerInputChange3.isConsumed || !indirectPointerInputChange3.getPreviousPressed() || indirectPointerInputChange3.getPressed()) {
                float touchSlop = ((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(this, CompositionLocalsKt.getLocalViewConfiguration())).getTouchSlop();
                List<IndirectPointerInputChange> changes4 = androidIndirectPointerEvent2.getChanges();
                int size4 = changes4.size();
                for (int i4 = 0; i4 < size4; i4++) {
                    IndirectPointerInputChange indirectPointerInputChange4 = changes4.get(i4);
                    long jM3397getPositionF1C5BW0 = indirectPointerInputChange4.m3397getPositionF1C5BW0();
                    IndirectPointerInputChange indirectPointerInputChange5 = this.indirectDownEvent;
                    indirectPointerInputChange5.getClass();
                    boolean z = Math.abs(Offset.m2832getDistanceimpl(Offset.m2834minusMKHz9U(jM3397getPositionF1C5BW0, indirectPointerInputChange5.m3397getPositionF1C5BW0()))) > touchSlop;
                    if (indirectPointerInputChange4.isConsumed || z) {
                        cancelInput(true);
                        return;
                    }
                }
                return;
            }
        }
        androidIndirectPointerEvent2.getChanges().get(0).isConsumed = true;
        if (getEnabled()) {
            IndirectPointerInputChange indirectPointerInputChange6 = this.indirectDownEvent;
            indirectPointerInputChange6.getClass();
            m115handlePressInteractionRelease3MmeM6k(indirectPointerInputChange6.m3397getPositionF1C5BW0(), true);
            getOnClick().invoke();
        }
        this.indirectDownEvent = null;
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo119onPointerEventH0pRuoY(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        super.mo119onPointerEventH0pRuoY(pointerEvent, pointerEventPass, j);
        if (pointerEventPass != PointerEventPass.Main) {
            if (pointerEventPass != PointerEventPass.Final || this.downEvent == null) {
                return;
            }
            List<PointerInputChange> changes = pointerEvent.getChanges();
            int size = changes.size();
            for (int i = 0; i < size; i++) {
                PointerInputChange pointerInputChange = changes.get(i);
                if (pointerInputChange.isConsumed() && pointerInputChange != this.downEvent) {
                    cancelInput(false);
                    return;
                }
            }
            return;
        }
        if (this.downEvent == null) {
            if (TapGestureDetectorKt.isChangedToDown(pointerEvent, true, false)) {
                PointerInputChange pointerInputChange2 = pointerEvent.getChanges().get(0);
                pointerInputChange2.consume();
                this.downEvent = pointerInputChange2;
                if (getEnabled()) {
                    handlePressInteractionStart(pointerInputChange2);
                    return;
                }
                return;
            }
            return;
        }
        List<PointerInputChange> changes2 = pointerEvent.getChanges();
        int size2 = changes2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            if (!PointerEventKt.changedToUp(changes2.get(i2))) {
                long jM113getExtendedTouchPaddinghWWAJMo = m113getExtendedTouchPaddinghWWAJMo(j);
                List<PointerInputChange> changes3 = pointerEvent.getChanges();
                int size3 = changes3.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    PointerInputChange pointerInputChange3 = changes3.get(i3);
                    if (pointerInputChange3.isConsumed() || PointerEventKt.m3748isOutOfBoundsjwHxaWs(pointerInputChange3, j, jM113getExtendedTouchPaddinghWWAJMo)) {
                        cancelInput(false);
                        return;
                    }
                }
                return;
            }
        }
        pointerEvent.getChanges().get(0).consume();
        if (getEnabled()) {
            PointerInputChange pointerInputChange4 = this.downEvent;
            pointerInputChange4.getClass();
            m115handlePressInteractionRelease3MmeM6k(pointerInputChange4.m3776getPositionF1C5BW0(), false);
            getOnClick().invoke();
        }
        this.downEvent = null;
    }

    /* renamed from: update-O2vRcR0, reason: not valid java name */
    public final void m167updateO2vRcR0(MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z, boolean z2, String str, Role role, Function0 function0) {
        m121updateCommonO2vRcR0(mutableInteractionSource, indicationNodeFactory, z, z2, str, role, function0);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode, androidx.compose.foundation.GestureConnection
    public /* bridge */ /* synthetic */ boolean isInterested(PointerInputChange pointerInputChange) {
        return super.isInterested(pointerInputChange);
    }
}
