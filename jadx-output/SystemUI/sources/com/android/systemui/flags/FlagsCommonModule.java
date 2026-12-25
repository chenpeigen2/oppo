package com.android.systemui.flags;

import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface FlagsCommonModule {
    public static final String ALL_FLAGS = "all_flags";
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ALL_FLAGS = "all_flags";

        public final Map<String, Flag> providesAllFlags() {
            return FlagsFactory.INSTANCE.getKnownFlags();
        }
    }

    static Map<String, Flag> providesAllFlags() {
        return Companion.providesAllFlags();
    }
}
