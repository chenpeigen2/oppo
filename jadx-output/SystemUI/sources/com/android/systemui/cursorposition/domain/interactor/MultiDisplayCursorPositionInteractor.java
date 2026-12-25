package com.android.systemui.cursorposition.domain.interactor;

import com.android.systemui.cursorposition.data.repository.MultiDisplayCursorPositionRepository;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MultiDisplayCursorPositionInteractor {
    private final Flow cursorPositions;
    private final MultiDisplayCursorPositionRepository repo;

    public MultiDisplayCursorPositionInteractor(MultiDisplayCursorPositionRepository multiDisplayCursorPositionRepository) {
        this.repo = multiDisplayCursorPositionRepository;
        this.cursorPositions = multiDisplayCursorPositionRepository.getCursorPositions();
    }

    public final Flow getCursorPositions() {
        return this.cursorPositions;
    }
}
