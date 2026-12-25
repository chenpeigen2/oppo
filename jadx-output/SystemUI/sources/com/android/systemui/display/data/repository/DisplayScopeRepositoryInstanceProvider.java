package com.android.systemui.display.data.repository;

import com.android.app.displaylib.PerDisplayInstanceProvider;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayScopeRepositoryInstanceProvider implements PerDisplayInstanceProvider {
    private final CoroutineScope backgroundApplicationScope;
    private final PerDisplayRepository displayComponentRepository;

    public DisplayScopeRepositoryInstanceProvider(CoroutineScope coroutineScope, PerDisplayRepository perDisplayRepository) {
        this.backgroundApplicationScope = coroutineScope;
        this.displayComponentRepository = perDisplayRepository;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public CoroutineScope createInstance(int i) {
        if (i == 0) {
            return this.backgroundApplicationScope;
        }
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displayComponentRepository.get(i);
        if (systemUIDisplaySubcomponent != null) {
            return systemUIDisplaySubcomponent.getDisplayCoroutineScope();
        }
        return null;
    }
}
