package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.app.displaylib.PerDisplayRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PerDisplayCoroutineScopeRepositoryModule {
    public static final PerDisplayCoroutineScopeRepositoryModule INSTANCE = new PerDisplayCoroutineScopeRepositoryModule();

    public final PerDisplayRepository provideDisplayCoroutineScopeRepository(PerDisplayInstanceRepositoryImpl.Factory factory, DisplayScopeRepositoryInstanceProvider displayScopeRepositoryInstanceProvider) {
        return factory.create("CoroutineScopePerDisplayRepo", displayScopeRepositoryInstanceProvider, null, (28 & 8) == 0, (28 & 16) == 0);
    }
}
