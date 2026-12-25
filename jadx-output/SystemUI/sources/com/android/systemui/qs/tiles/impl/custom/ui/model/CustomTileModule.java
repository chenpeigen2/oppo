package com.android.systemui.qs.tiles.impl.custom.ui.model;

import com.android.systemui.qs.tiles.base.shared.model.QSTileCoroutineScopeFactory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface CustomTileModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CoroutineScope provideCustomTileCoroutineScope(QSTileCoroutineScopeFactory qSTileCoroutineScopeFactory) {
            return qSTileCoroutineScopeFactory.create();
        }
    }
}
