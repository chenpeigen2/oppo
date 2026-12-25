package com.android.systemui.plugins.qs;

import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@ProvidesInterface(version = 2)
/* loaded from: classes3.dex */
public interface QSHostWrapper {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int VERSION = 2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int VERSION = 2;

        private Companion() {
        }
    }

    Flow getCurrentTiles();

    Flow getRemoveTiles();

    StateFlow getUserId();
}
