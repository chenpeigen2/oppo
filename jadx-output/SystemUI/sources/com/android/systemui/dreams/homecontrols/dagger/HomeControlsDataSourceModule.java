package com.android.systemui.dreams.homecontrols.dagger;

import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface HomeControlsDataSourceModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final HomeControlsDataSource providesHomeControlsDataSource(Lazy lazy, Lazy lazy2) {
            Object obj = lazy2.get();
            obj.getClass();
            return (HomeControlsDataSource) obj;
        }
    }
}
