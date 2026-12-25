package com.oplus.systemui.qs.pipeline.dagger;

import com.oplus.systemui.qs.pipeline.domain.operate.QSCustomTileFilterProvider;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSCustomTileFilterModule {
    public static final String CUSTOM_TILE_FILTER = "QSCustomTileFilter";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String CUSTOM_TILE_FILTER = "QSCustomTileFilter";

        public final Map<String, Provider> providerTileFilters(QSCustomTileFilterProvider qSCustomTileFilterProvider) {
            return qSCustomTileFilterProvider.getTileFilters();
        }
    }
}
