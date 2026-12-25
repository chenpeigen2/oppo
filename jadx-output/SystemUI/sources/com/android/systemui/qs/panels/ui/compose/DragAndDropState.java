package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.pipeline.shared.TileSpec;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface DragAndDropState {
    boolean getDragInProgress();

    DragType getDragType();

    SizedTile getDraggedCell();

    /* renamed from: getDraggedPosition-F1C5BW0, reason: not valid java name */
    long mo6437getDraggedPositionF1C5BW0();

    boolean isMoving(TileSpec tileSpec);

    void onStarted(SizedTile sizedTile, DragType dragType);
}
