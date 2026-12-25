package com.android.systemui.qs.panels.ui.compose;

import android.view.DragEvent;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntRectKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DragAndDropStateKt$dragAndDropTileList$target$1$1 implements DragAndDropTarget {
    public /* synthetic */ Function0 $contentOffset;
    public /* synthetic */ DragAndDropState $dragAndDropState;
    public /* synthetic */ LazyGridState $gridState;
    public /* synthetic */ Function1 $onDrop;

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onChanged(DragAndDropEvent dragAndDropEvent) {
        super.onChanged(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final boolean onDrop(DragAndDropEvent dragAndDropEvent) {
        DragAndDropState dragAndDropState = this.$dragAndDropState;
        SizedTile draggedCell = dragAndDropState.getDraggedCell();
        if (draggedCell == null) {
            return false;
        }
        this.$onDrop.invoke(((EditTileViewModel) draggedCell.getTile()).getTileSpec());
        ((EditTileListState) dragAndDropState).onDrop();
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onEnded(DragAndDropEvent dragAndDropEvent) {
        DragAndDropState dragAndDropState = this.$dragAndDropState;
        SizedTile draggedCell = dragAndDropState.getDraggedCell();
        if (draggedCell != null) {
            this.$onDrop.invoke(((EditTileViewModel) draggedCell.getTile()).getTileSpec());
            ((EditTileListState) dragAndDropState).onDrop();
        }
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onEntered(DragAndDropEvent dragAndDropEvent) {
        super.onEntered(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onExited(DragAndDropEvent dragAndDropEvent) {
        EditTileListState editTileListState = (EditTileListState) this.$dragAndDropState;
        if (editTileListState.isDraggedCellRemovable()) {
            editTileListState.movedOutOfBounds();
        }
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        Object next;
        DragEvent androidDragEvent = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent);
        long jFloatToRawIntBits = (Float.floatToRawIntBits(androidDragEvent.getX()) << 32) | (Float.floatToRawIntBits(androidDragEvent.getY()) & 4294967295L);
        EditTileListState editTileListState = (EditTileListState) this.$dragAndDropState;
        editTileListState.m6439onMovedk4lQ0M(jFloatToRawIntBits);
        long jM2834minusMKHz9U = Offset.m2834minusMKHz9U(jFloatToRawIntBits, ((Offset) this.$contentOffset.invoke()).packedValue);
        Iterator<T> it = this.$gridState.getLayoutInfo().getVisibleItemsInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            LazyGridMeasuredItem lazyGridMeasuredItem = (LazyGridMeasuredItem) ((LazyGridItemInfo) next);
            if (IntRectKt.toRect(IntRectKt.m4571IntRectVbeCjmY(lazyGridMeasuredItem.mo560getOffsetnOccac(), lazyGridMeasuredItem.mo561getSizeYbymL2g())).m2847containsk4lQ0M(jM2834minusMKHz9U)) {
                break;
            }
        }
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) next;
        if (lazyGridItemInfo != null) {
            LazyGridMeasuredItem lazyGridMeasuredItem2 = (LazyGridMeasuredItem) lazyGridItemInfo;
            editTileListState.onTargeting(lazyGridMeasuredItem2.getIndex(), lazyGridMeasuredItem2.getSpan() != 1 && ((double) Float.intBitsToFloat((int) (jM2834minusMKHz9U >> 32))) > (((double) ((int) (lazyGridMeasuredItem2.mo561getSizeYbymL2g() >> 32))) * 0.5d) + ((double) ((int) (lazyGridMeasuredItem2.mo560getOffsetnOccac() >> 32))));
        }
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onStarted(DragAndDropEvent dragAndDropEvent) {
        super.onStarted(dragAndDropEvent);
    }
}
