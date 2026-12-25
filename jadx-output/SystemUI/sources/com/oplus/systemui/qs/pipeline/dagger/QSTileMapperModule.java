package com.oplus.systemui.qs.pipeline.dagger;

import com.oplus.systemui.qs.pipeline.domain.operate.QSTileMapperProvider;
import java.util.Map;
import javax.inject.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface QSTileMapperModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String TILE_MAPPER = "QSTileMapper";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String TILE_MAPPER = "QSTileMapper";

        public final Map<String, Provider> providerTileMappers(QSTileMapperProvider qSTileMapperProvider) {
            return qSTileMapperProvider.getTileMappers();
        }
    }
}
