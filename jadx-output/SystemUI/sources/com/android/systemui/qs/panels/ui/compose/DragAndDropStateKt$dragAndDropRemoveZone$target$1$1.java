package com.android.systemui.qs.panels.ui.compose;

import android.view.DragEvent;
import androidx.compose.ui.draganddrop.DragAndDropEvent;
import androidx.compose.ui.draganddrop.DragAndDropTarget;
import androidx.compose.ui.draganddrop.DragAndDrop_androidKt;
import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DragAndDropStateKt$dragAndDropRemoveZone$target$1$1 implements DragAndDropTarget {
    public /* synthetic */ DragAndDropState $dragAndDropState;
    public /* synthetic */ Function2 $onDrop;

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
        EditTileListState editTileListState = (EditTileListState) dragAndDropState;
        this.$onDrop.invoke(((EditTileViewModel) draggedCell.getTile()).getTileSpec(), Boolean.valueOf(editTileListState.isDraggedCellRemovable()));
        editTileListState.onDrop();
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onEnded(DragAndDropEvent dragAndDropEvent) {
        super.onEnded(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onEntered(DragAndDropEvent dragAndDropEvent) {
        super.onEntered(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onExited(DragAndDropEvent dragAndDropEvent) {
        super.onExited(dragAndDropEvent);
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public final void onMoved(DragAndDropEvent dragAndDropEvent) {
        DragAndDropState dragAndDropState = this.$dragAndDropState;
        DragEvent androidDragEvent = DragAndDrop_androidKt.toAndroidDragEvent(dragAndDropEvent);
        float x = androidDragEvent.getX();
        float y = androidDragEvent.getY();
        ((EditTileListState) dragAndDropState).m6439onMovedk4lQ0M((Float.floatToRawIntBits(x) << 32) | (Float.floatToRawIntBits(y) & 4294967295L));
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropTarget
    public /* bridge */ /* synthetic */ void onStarted(DragAndDropEvent dragAndDropEvent) {
        super.onStarted(dragAndDropEvent);
    }
}
