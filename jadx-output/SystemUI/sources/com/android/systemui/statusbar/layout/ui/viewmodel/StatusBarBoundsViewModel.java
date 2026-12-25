package com.android.systemui.statusbar.layout.ui.viewmodel;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.State;
import com.android.systemui.flags.RefactorFlagUtils;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.policy.Clock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarBoundsViewModel extends HydratedActivatable {
    private final Flow _clockBounds;
    private final MutableStateFlow _composeClockBounds;
    private final MutableStateFlow _dateBounds;
    private final Flow _startSideContainerBounds;
    private final State clockBounds$delegate;
    private final Clock clockView;
    private final State dateBounds$delegate;
    private final State startSideContainerBounds$delegate;
    private final View startSideContainerView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        StatusBarBoundsViewModel create(View view, Clock clock);
    }

    public StatusBarBoundsViewModel(View view, Clock clock) {
        super(3, null, false);
        this.startSideContainerView = view;
        this.clockView = clock;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new StatusBarBoundsViewModel$_startSideContainerBounds$1(this, null));
        this._startSideContainerBounds = flowConflatedCallbackFlow;
        this.startSideContainerBounds$delegate = hydratedStateOf(flowConflatedCallbackFlow, "StatusBar.startSideContainerBounds", new Rect());
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(new Rect());
        this._dateBounds = MutableStateFlow;
        this.dateBounds$delegate = hydratedStateOf(MutableStateFlow, "StatusBar.dateBounds", new Rect());
        this._composeClockBounds = StateFlowKt.MutableStateFlow(new Rect());
        Flow flowConflatedCallbackFlow2 = FlowConflatedKt.conflatedCallbackFlow(new StatusBarBoundsViewModel$_clockBounds$1(this, null));
        this._clockBounds = flowConflatedCallbackFlow2;
        this.clockBounds$delegate = hydratedStateOf(flowConflatedCallbackFlow2, "StatusBar.clockBounds", new Rect());
    }

    public final Rect getClockBounds() {
        return (Rect) this.clockBounds$delegate.getValue();
    }

    public final Rect getDateBounds() {
        return (Rect) this.dateBounds$delegate.getValue();
    }

    public final Rect getStartSideContainerBounds() {
        return (Rect) this.startSideContainerBounds$delegate.getValue();
    }

    public final void updateComposeClockBounds(Rect rect) {
        RefactorFlagUtils.INSTANCE.assertOnEngBuild("New code path expects com.android.systemui.clock_modernization to be enabled.");
        this._composeClockBounds.setValue(rect);
    }

    public final void updateDateBounds(Rect rect) {
        this._dateBounds.setValue(rect);
    }
}
