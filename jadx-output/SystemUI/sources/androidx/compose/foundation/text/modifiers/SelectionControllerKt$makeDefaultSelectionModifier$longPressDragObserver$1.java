package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionControllerKt$makeDefaultSelectionModifier$longPressDragObserver$1 implements TextDragObserver {
    public /* synthetic */ Function0 $layoutCoordinates;
    public /* synthetic */ long $selectableId;
    public /* synthetic */ SelectionRegistrar $this_makeDefaultSelectionModifier;
    public long dragTotalDistance;
    public long lastPosition;
    public SelectionAdjustment selectionAdjustmentMode;

    public final long getDragTotalDistance() {
        return this.dragTotalDistance;
    }

    public final long getLastPosition() {
        return this.lastPosition;
    }

    public final SelectionAdjustment getSelectionAdjustmentMode() {
        return this.selectionAdjustmentMode;
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onCancel() {
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        if (SelectionRegistrarKt.hasSelection(selectionRegistrar, this.$selectableId)) {
            ((SelectionRegistrarImpl) selectionRegistrar).notifySelectionUpdateEnd();
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDown-k-4lQ0M */
    public final void mo761onDownk4lQ0M() {
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onDrag-k-4lQ0M */
    public final void mo762onDragk4lQ0M(long j) {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates != null) {
            SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
            long j2 = this.$selectableId;
            if (layoutCoordinates.isAttached$1() && SelectionRegistrarKt.hasSelection(selectionRegistrar, j2)) {
                long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(this.dragTotalDistance, j);
                this.dragTotalDistance = jM2835plusMKHz9U;
                long jM2835plusMKHz9U2 = Offset.m2835plusMKHz9U(this.lastPosition, jM2835plusMKHz9U);
                if (((SelectionRegistrarImpl) selectionRegistrar).mo1003notifySelectionUpdatenjBpvok(layoutCoordinates, jM2835plusMKHz9U2, this.lastPosition, false, this.selectionAdjustmentMode, true)) {
                    this.lastPosition = jM2835plusMKHz9U2;
                    this.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
                }
            }
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    /* renamed from: onStart-3MmeM6k */
    public final void mo763onStart3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        this.selectionAdjustmentMode = selectionAdjustment;
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates != null) {
            if (!layoutCoordinates.isAttached$1()) {
                return;
            }
            ((SelectionRegistrarImpl) selectionRegistrar).mo1004notifySelectionUpdateStartubNVwUQ(layoutCoordinates, j, this.selectionAdjustmentMode, true);
            this.lastPosition = j;
        }
        if (SelectionRegistrarKt.hasSelection(selectionRegistrar, this.$selectableId)) {
            this.dragTotalDistance = Offset.Companion.m2843getZeroF1C5BW0();
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onStop() {
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        if (SelectionRegistrarKt.hasSelection(selectionRegistrar, this.$selectableId)) {
            ((SelectionRegistrarImpl) selectionRegistrar).notifySelectionUpdateEnd();
        }
    }

    @Override // androidx.compose.foundation.text.TextDragObserver
    public final void onUp() {
    }

    public final void setDragTotalDistance(long j) {
        this.dragTotalDistance = j;
    }

    public final void setLastPosition(long j) {
        this.lastPosition = j;
    }

    public final void setSelectionAdjustmentMode(SelectionAdjustment selectionAdjustment) {
        this.selectionAdjustmentMode = selectionAdjustment;
    }
}
