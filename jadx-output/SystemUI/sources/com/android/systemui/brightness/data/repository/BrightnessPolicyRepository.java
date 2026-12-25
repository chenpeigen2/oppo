package com.android.systemui.brightness.data.repository;

import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface BrightnessPolicyRepository {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String RESTRICTION = "no_config_brightness";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String RESTRICTION = "no_config_brightness";
    }

    Flow getRestrictionPolicy();
}
