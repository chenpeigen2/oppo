package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarImpl;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionControllerKt$makeDefaultSelectionModifier$mouseSelectionObserver$1 implements MouseSelectionObserver {
    public /* synthetic */ Function0 $layoutCoordinates;
    public /* synthetic */ long $selectableId;
    public /* synthetic */ SelectionRegistrar $this_makeDefaultSelectionModifier;
    public long lastPosition;

    public final long getLastPosition() {
        return this.lastPosition;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onDrag-3MmeM6k */
    public final boolean mo914onDrag3MmeM6k(long j, SelectionAdjustment selectionAdjustment) {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates == null) {
            return true;
        }
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        long j2 = this.$selectableId;
        if (!layoutCoordinates.isAttached$1() || !SelectionRegistrarKt.hasSelection(selectionRegistrar, j2)) {
            return false;
        }
        if (!((SelectionRegistrarImpl) selectionRegistrar).mo1003notifySelectionUpdatenjBpvok(layoutCoordinates, j, this.lastPosition, false, selectionAdjustment, false)) {
            return true;
        }
        this.lastPosition = j;
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    public final void onDragDone() {
        ((SelectionRegistrarImpl) this.$this_makeDefaultSelectionModifier).notifySelectionUpdateEnd();
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onExtend-k-4lQ0M */
    public final boolean mo915onExtendk4lQ0M(long j) {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates == null) {
            return false;
        }
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        long j2 = this.$selectableId;
        if (!layoutCoordinates.isAttached$1()) {
            return false;
        }
        SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) selectionRegistrar;
        if (selectionRegistrarImpl.mo1003notifySelectionUpdatenjBpvok(layoutCoordinates, j, this.lastPosition, false, SelectionAdjustment.Companion.getNone(), false)) {
            this.lastPosition = j;
        }
        return SelectionRegistrarKt.hasSelection(selectionRegistrarImpl, j2);
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onExtendDrag-k-4lQ0M */
    public final boolean mo916onExtendDragk4lQ0M(long j) {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates == null) {
            return true;
        }
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        long j2 = this.$selectableId;
        if (!layoutCoordinates.isAttached$1() || !SelectionRegistrarKt.hasSelection(selectionRegistrar, j2)) {
            return false;
        }
        if (!((SelectionRegistrarImpl) selectionRegistrar).mo1003notifySelectionUpdatenjBpvok(layoutCoordinates, j, this.lastPosition, false, SelectionAdjustment.Companion.getNone(), false)) {
            return true;
        }
        this.lastPosition = j;
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
    /* renamed from: onStart-9KIMszo */
    public final boolean mo917onStart9KIMszo(long j, SelectionAdjustment selectionAdjustment, int i) {
        LayoutCoordinates layoutCoordinates = (LayoutCoordinates) this.$layoutCoordinates.invoke();
        if (layoutCoordinates == null) {
            return false;
        }
        SelectionRegistrar selectionRegistrar = this.$this_makeDefaultSelectionModifier;
        long j2 = this.$selectableId;
        if (!layoutCoordinates.isAttached$1()) {
            return false;
        }
        SelectionRegistrarImpl selectionRegistrarImpl = (SelectionRegistrarImpl) selectionRegistrar;
        selectionRegistrarImpl.mo1004notifySelectionUpdateStartubNVwUQ(layoutCoordinates, j, selectionAdjustment, false);
        this.lastPosition = j;
        return SelectionRegistrarKt.hasSelection(selectionRegistrarImpl, j2);
    }

    public final void setLastPosition(long j) {
        this.lastPosition = j;
    }
}
