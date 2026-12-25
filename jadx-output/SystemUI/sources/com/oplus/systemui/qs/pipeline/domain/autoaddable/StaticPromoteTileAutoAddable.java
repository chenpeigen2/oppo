package com.oplus.systemui.qs.pipeline.domain.autoaddable;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.qs.pipeline.data.model.RestoreData;
import com.android.systemui.qs.pipeline.data.repository.DefaultTilesRepository;
import com.android.systemui.qs.pipeline.data.repository.TilesSettingConverter;
import com.android.systemui.qs.pipeline.domain.model.AutoAddable;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StaticPromoteTileAutoAddable extends PromoteTileAutoAddable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "StaticPromoteTileAutoAddable";
    public final boolean isPromoteTile;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Set<AutoAddable> parsePromoteTileResource(Resources resources, Factory factory) {
            List<TileSpec> tilesList = TilesSettingConverter.INSTANCE.toTilesList(resources.getString(R.string.quick_settings_tiles_promotion));
            LogUtil.i$default(LogUtil.TAG_QS, StaticPromoteTileAutoAddable.TAG, "parsePromotionTileResource: promotionTiles=" + tilesList, null, 8);
            List<TileSpec> list = tilesList;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(factory.create((TileSpec) it.next()));
            }
            return CollectionsKt___CollectionsKt.toSet(arrayList);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        StaticPromoteTileAutoAddable create(TileSpec tileSpec);
    }

    public StaticPromoteTileAutoAddable(DefaultTilesRepository defaultTilesRepository, TileSpec tileSpec) {
        super(tileSpec);
        this.isPromoteTile = defaultTilesRepository.getDefaultTiles(false).contains(tileSpec);
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable, com.android.systemui.qs.pipeline.domain.model.AutoAddable
    public String getDescription() {
        return "StaticPromoteTileAutoAddable: " + getSpec() + " (" + getAutoAddTracking() + ")";
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable
    public final boolean isPromoteTile() {
        return this.isPromoteTile;
    }

    @Override // com.oplus.systemui.qs.pipeline.domain.autoaddable.PromoteTileAutoAddable, com.android.systemui.qs.pipeline.data.model.RestoreProcessor
    public /* bridge */ /* synthetic */ Object preProcessRestore(RestoreData restoreData, Continuation continuation) {
        return super.preProcessRestore(restoreData, continuation);
    }
}
