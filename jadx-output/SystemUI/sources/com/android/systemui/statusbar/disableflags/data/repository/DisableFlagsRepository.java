package com.android.systemui.statusbar.disableflags.data.repository;

import com.android.systemui.statusbar.disableflags.shared.model.DisableFlagsModel;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DisableFlagsRepository {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final DisableFlagsModel DISABLE_FLAGS_DEFAULT = new DisableFlagsModel(0, 0, false);

        public final DisableFlagsModel getDISABLE_FLAGS_DEFAULT() {
            return DISABLE_FLAGS_DEFAULT;
        }
    }

    StateFlow getDisableFlags();
}
