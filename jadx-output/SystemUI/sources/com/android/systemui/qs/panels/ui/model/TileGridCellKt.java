package com.android.systemui.qs.panels.ui.model;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.TileRowKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileGridCellKt {
    public static final List<GridCell> toGridCells(List<? extends SizedTile> list, int i, int i2) {
        Sequence sequenceSplitInRowsSequence = TileRowKt.splitInRowsSequence(list, i);
        TileGridCellKt$$ExternalSyntheticLambda0 tileGridCellKt$$ExternalSyntheticLambda0 = new TileGridCellKt$$ExternalSyntheticLambda0();
        tileGridCellKt$$ExternalSyntheticLambda0.f$0 = i2;
        tileGridCellKt$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.flatMapIndexedIterable(sequenceSplitInRowsSequence, tileGridCellKt$$ExternalSyntheticLambda0));
    }
}
