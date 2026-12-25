package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TileSpecKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditModeViewModel$calculateDiffsAndEmitUiEvents$1 implements ListUpdateCallback {
    public /* synthetic */ List $currentTiles;
    public /* synthetic */ List $newTiles;
    public /* synthetic */ EditModeViewModel this$0;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt___CollectionsKt.getOrNull(this.$newTiles, i);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.logWithPosition(QSEditEvent.QS_EDIT_ADD, 0, TileSpecKt.getMetricSpec(tileSpec), i);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt___CollectionsKt.getOrNull(this.$currentTiles, i);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.logWithPosition(QSEditEvent.QS_EDIT_MOVE, 0, TileSpecKt.getMetricSpec(tileSpec), i2);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        TileSpec tileSpec = (TileSpec) CollectionsKt___CollectionsKt.getOrNull(this.$currentTiles, i);
        if (tileSpec != null) {
            this.this$0.uiEventLogger.log(QSEditEvent.QS_EDIT_REMOVE, 0, TileSpecKt.getMetricSpec(tileSpec));
        }
    }
}
