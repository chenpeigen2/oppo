package com.android.systemui.communal.data.repository;

import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelperImpl;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalWidgetRepositoryModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CommunalWidgetRepository provideCommunalWidgetRepository(Lazy lazy, Lazy lazy2, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
            return (glanceableHubMultiUserHelper.getGlanceableHubHsumFlagEnabled() && ((GlanceableHubMultiUserHelperImpl) glanceableHubMultiUserHelper).isInHeadlessSystemUser()) ? (CommunalWidgetRepository) lazy2.get() : (CommunalWidgetRepository) lazy.get();
        }
    }
}
