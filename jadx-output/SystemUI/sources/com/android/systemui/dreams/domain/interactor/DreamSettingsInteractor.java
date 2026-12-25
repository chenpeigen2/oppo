package com.android.systemui.dreams.domain.interactor;

import com.android.systemui.dreams.data.repository.DreamSettingsRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamSettingsInteractor {
    private final Flow dreamingEnabled;
    private final Flow whenToDream;

    public DreamSettingsInteractor(DreamSettingsRepository dreamSettingsRepository) {
        Flow whenToDreamState = dreamSettingsRepository.getWhenToDreamState();
        this.whenToDream = whenToDreamState;
        DreamSettingsInteractor$special$$inlined$map$1 dreamSettingsInteractor$special$$inlined$map$1 = new DreamSettingsInteractor$special$$inlined$map$1();
        dreamSettingsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = whenToDreamState;
        VarHandle.storeStoreFence();
        this.dreamingEnabled = dreamSettingsInteractor$special$$inlined$map$1;
    }

    public final Flow getDreamingEnabled() {
        return this.dreamingEnabled;
    }

    public final Flow getWhenToDream() {
        return this.whenToDream;
    }
}
