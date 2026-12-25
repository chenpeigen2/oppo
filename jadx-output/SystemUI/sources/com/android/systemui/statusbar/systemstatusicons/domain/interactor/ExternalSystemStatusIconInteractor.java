package com.android.systemui.statusbar.systemstatusicons.domain.interactor;

import com.android.systemui.statusbar.systemstatusicons.data.repository.ExternalSystemStatusIconRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ExternalSystemStatusIconInteractor {
    private final Flow icons;

    public ExternalSystemStatusIconInteractor(ExternalSystemStatusIconRepository externalSystemStatusIconRepository) {
        StateFlow icons = externalSystemStatusIconRepository.getIcons();
        ExternalSystemStatusIconInteractor$special$$inlined$map$1 externalSystemStatusIconInteractor$special$$inlined$map$1 = new ExternalSystemStatusIconInteractor$special$$inlined$map$1();
        externalSystemStatusIconInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        this.icons = externalSystemStatusIconInteractor$special$$inlined$map$1;
    }

    public final Flow getIcons() {
        return this.icons;
    }
}
