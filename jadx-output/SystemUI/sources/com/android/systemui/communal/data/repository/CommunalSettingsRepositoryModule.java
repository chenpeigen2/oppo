package com.android.systemui.communal.data.repository;

import com.android.systemui.communal.shared.model.CommunalBackgroundType;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalSettingsRepositoryModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String DEFAULT_BACKGROUND_TYPE = "default_background_type";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String DEFAULT_BACKGROUND_TYPE = "default_background_type";

        public final CommunalBackgroundType providesDefaultBackgroundType() {
            return CommunalBackgroundType.BLUR;
        }
    }
}
