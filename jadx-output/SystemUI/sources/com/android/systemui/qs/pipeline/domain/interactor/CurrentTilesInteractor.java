package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.ProtoDumpable;
import com.android.systemui.dump.nano.SystemUIProtoDump;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface CurrentTilesInteractor extends ProtoDumpable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final int getPOSITION_AT_END() {
            return -1;
        }
    }

    void addTile(TileSpec tileSpec, int i);

    QSTile createTileSync(TileSpec tileSpec);

    @Override // com.android.systemui.ProtoDumpable
    /* synthetic */ void dumpProto(SystemUIProtoDump systemUIProtoDump, String[] strArr);

    default List<QSTile> getCurrentQSTiles() {
        Iterable iterable = (Iterable) getCurrentTiles().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).getTile());
        }
        return arrayList;
    }

    StateFlow getCurrentTiles();

    default List<TileSpec> getCurrentTilesSpecs() {
        Iterable iterable = (Iterable) getCurrentTiles().getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileModel) it.next()).getSpec());
        }
        return arrayList;
    }

    Flow getUserAndTiles();

    StateFlow getUserContext();

    StateFlow getUserId();

    StateFlow isCurrentUserHeadlessSystemUser();

    void removeTiles(Collection<? extends TileSpec> collection);

    void setTiles(List<? extends TileSpec> list);
}
