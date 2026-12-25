package com.android.systemui.dagger;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.model.SysUIStateInstanceProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PerDisplayRepositoriesModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final PerDisplayRepository provideSysUiStateRepository(PerDisplayInstanceRepositoryImpl.Factory factory, SysUIStateInstanceProvider sysUIStateInstanceProvider) {
            return factory.create("SysUiStatePerDisplayRepo", sysUIStateInstanceProvider, null, (28 & 8) == 0, (28 & 16) == 0);
        }
    }
}
