package com.android.systemui.statusbar.domain.interactor;

import com.android.app.displaylib.PerDisplayInstanceProvider;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StatusBarIconRefreshPerDisplayInstanceProvider implements PerDisplayInstanceProvider {
    private final PerDisplayRepository displayComponent;

    public StatusBarIconRefreshPerDisplayInstanceProvider(PerDisplayRepository perDisplayRepository) {
        this.displayComponent = perDisplayRepository;
    }

    @Override // com.android.app.displaylib.PerDisplayInstanceProvider
    public StatusBarIconRefreshInteractor createInstance(int i) {
        SystemUIDisplaySubcomponent systemUIDisplaySubcomponent = (SystemUIDisplaySubcomponent) this.displayComponent.get(i);
        if (systemUIDisplaySubcomponent != null) {
            return systemUIDisplaySubcomponent.getStatusBarIconRefreshInteractor();
        }
        return null;
    }
}
