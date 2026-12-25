package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.cursorposition.data.repository.MultiDisplayCursorPositionRepository;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenCaptureTargetDisplayInteractor {
    private final MultiDisplayCursorPositionRepository cursorPositionRepository;
    private final DisplayRepository displayRepository;
    private final FocusedDisplayRepository focusedDisplayRepository;
    private final Flow targetDisplay;

    public ScreenCaptureTargetDisplayInteractor(MultiDisplayCursorPositionRepository multiDisplayCursorPositionRepository, FocusedDisplayRepository focusedDisplayRepository, DisplayRepository displayRepository) {
        this.cursorPositionRepository = multiDisplayCursorPositionRepository;
        this.focusedDisplayRepository = focusedDisplayRepository;
        this.displayRepository = displayRepository;
        Flow cursorPositions = multiDisplayCursorPositionRepository.getCursorPositions();
        ScreenCaptureTargetDisplayInteractor$special$$inlined$map$1 screenCaptureTargetDisplayInteractor$special$$inlined$map$1 = new ScreenCaptureTargetDisplayInteractor$special$$inlined$map$1();
        screenCaptureTargetDisplayInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = cursorPositions;
        VarHandle.storeStoreFence();
        this.targetDisplay = FlowKt.distinctUntilChanged(FlowKt.filterNotNull(FlowKt.combine(FlowKt.distinctUntilChanged(screenCaptureTargetDisplayInteractor$special$$inlined$map$1), focusedDisplayRepository.getFocusedDisplayId(), displayRepository.getDisplays(), new ScreenCaptureTargetDisplayInteractor$targetDisplay$2(this, null))));
    }

    public final Flow getTargetDisplay() {
        return this.targetDisplay;
    }
}
