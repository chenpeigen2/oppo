package com.android.systemui.actioncorner.data.repository;

import android.view.WindowMetrics;
import com.android.systemui.actioncorner.data.model.ActionCornerRegion;
import com.android.systemui.actioncorner.data.model.ActionCornerState;
import com.android.systemui.cursorposition.data.model.CursorPosition;
import com.android.systemui.cursorposition.data.repository.MultiDisplayCursorPositionRepository;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepository;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import java.lang.invoke.VarHandle;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionCornerRepositoryImpl implements ActionCornerRepository {
    public static final Companion Companion = new Companion();
    public static final long DEBOUNCE_DELAY;
    private final StateFlow actionCornerState;
    private final CoroutineScope backgroundScope;
    private final DisplayWindowPropertiesRepository displayWindowPropertiesRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEBOUNCE_DELAY = DurationKt.toDuration(50, DurationUnit.MILLISECONDS);
    }

    public ActionCornerRepositoryImpl(MultiDisplayCursorPositionRepository multiDisplayCursorPositionRepository, DisplayWindowPropertiesRepository displayWindowPropertiesRepository, CoroutineScope coroutineScope) {
        this.displayWindowPropertiesRepository = displayWindowPropertiesRepository;
        this.backgroundScope = coroutineScope;
        Flow cursorPositions = multiDisplayCursorPositionRepository.getCursorPositions();
        ActionCornerRepositoryImpl$special$$inlined$map$1 actionCornerRepositoryImpl$special$$inlined$map$1 = new ActionCornerRepositoryImpl$special$$inlined$map$1();
        actionCornerRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = cursorPositions;
        actionCornerRepositoryImpl$special$$inlined$map$1.receiver$inlined = this;
        VarHandle.storeStoreFence();
        this.actionCornerState = FlowKt.stateIn(FlowKt.debounceDuration(FlowKt.distinctUntilChanged(actionCornerRepositoryImpl$special$$inlined$map$1), new ActionCornerRepositoryImpl$$ExternalSyntheticLambda0()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), ActionCornerState.InactiveActionCorner.INSTANCE);
    }

    public static final ActionCornerState access$mapToActionCornerState(ActionCornerRepositoryImpl actionCornerRepositoryImpl, CursorPosition cursorPosition) {
        DisplayWindowProperties displayWindowProperties;
        if (cursorPosition != null && (displayWindowProperties = actionCornerRepositoryImpl.displayWindowPropertiesRepository.get(cursorPosition.getDisplayId(), 1)) != null) {
            WindowMetrics currentWindowMetrics = displayWindowProperties.getWindowManager().getCurrentWindowMetrics();
            float density = currentWindowMetrics.getDensity() * 8.0f;
            return (cursorPosition.getX() > density || cursorPosition.getY() > density) ? (cursorPosition.getX() < ((float) currentWindowMetrics.getBounds().width()) - density || cursorPosition.getY() > density) ? (cursorPosition.getX() > density || cursorPosition.getY() < ((float) currentWindowMetrics.getBounds().height()) - density) ? (cursorPosition.getX() < ((float) currentWindowMetrics.getBounds().width()) - density || cursorPosition.getY() < ((float) currentWindowMetrics.getBounds().height()) - density) ? ActionCornerState.InactiveActionCorner.INSTANCE : new ActionCornerState.ActiveActionCorner(ActionCornerRegion.BOTTOM_RIGHT, cursorPosition.getDisplayId()) : new ActionCornerState.ActiveActionCorner(ActionCornerRegion.BOTTOM_LEFT, cursorPosition.getDisplayId()) : new ActionCornerState.ActiveActionCorner(ActionCornerRegion.TOP_RIGHT, cursorPosition.getDisplayId()) : new ActionCornerState.ActiveActionCorner(ActionCornerRegion.TOP_LEFT, cursorPosition.getDisplayId());
        }
        return ActionCornerState.InactiveActionCorner.INSTANCE;
    }

    @Override // com.android.systemui.actioncorner.data.repository.ActionCornerRepository
    public StateFlow getActionCornerState() {
        return this.actionCornerState;
    }
}
