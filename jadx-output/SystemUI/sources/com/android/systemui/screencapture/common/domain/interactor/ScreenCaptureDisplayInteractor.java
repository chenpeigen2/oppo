package com.android.systemui.screencapture.common.domain.interactor;

import com.android.systemui.display.data.repository.DisplayRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureDisplayInteractor {
    private final Flow displays;

    public ScreenCaptureDisplayInteractor(DisplayRepository displayRepository) {
        StateFlow displays = displayRepository.getDisplays();
        ScreenCaptureDisplayInteractor$special$$inlined$map$1 screenCaptureDisplayInteractor$special$$inlined$map$1 = new ScreenCaptureDisplayInteractor$special$$inlined$map$1();
        screenCaptureDisplayInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = displays;
        VarHandle.storeStoreFence();
        this.displays = screenCaptureDisplayInteractor$special$$inlined$map$1;
    }

    public final Flow getDisplays() {
        return this.displays;
    }
}
