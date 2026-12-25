package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.qs.panels.shared.model.SizedTile;
import com.android.systemui.qs.panels.shared.model.TileRow;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface PaginatableViewModel {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final List<List<SizedTile>> splitInRows(List<? extends SizedTile> list, int i) {
            TileRow tileRow = new TileRow(i);
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            for (SizedTile sizedTile : list) {
                if (sizedTile.getWidth() > i) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
                    return null;
                }
                if (!tileRow.maybeAddTile(sizedTile)) {
                    listCreateListBuilder.add(tileRow.getTiles());
                    tileRow.clear();
                    tileRow.maybeAddTile(sizedTile);
                }
            }
            if (!tileRow.getTiles().isEmpty()) {
                listCreateListBuilder.add(tileRow.getTiles());
            }
            return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PaginatableViewModel create();
    }

    Object[] getPageKeys();

    List<List<TileViewModel>> splitIntoPages(List<TileViewModel> list, int i);
}
