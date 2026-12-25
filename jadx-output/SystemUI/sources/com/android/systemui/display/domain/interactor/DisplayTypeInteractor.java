package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DisplayTypeRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayTypeInteractor {
    private final Flow isInternalDisplay;

    public DisplayTypeInteractor(DisplayTypeRepository displayTypeRepository) {
        StateFlow displayType = displayTypeRepository.getDisplayType();
        DisplayTypeInteractor$special$$inlined$map$1 displayTypeInteractor$special$$inlined$map$1 = new DisplayTypeInteractor$special$$inlined$map$1();
        displayTypeInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = displayType;
        VarHandle.storeStoreFence();
        this.isInternalDisplay = FlowKt.distinctUntilChanged(displayTypeInteractor$special$$inlined$map$1);
    }

    public final Flow isInternalDisplay() {
        return this.isInternalDisplay;
    }
}
