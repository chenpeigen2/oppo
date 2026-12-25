package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusMobileIconsViewModelEx {
    public static final Companion Companion = new Companion();
    private static final StateFlow EMPTY_STACKED_IDS = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
    private static final StateFlow EMPTY_SIDECAR_IDS = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
    private static final StateFlow EMPTY_STACKED_VMS = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public void bind(StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3) {
    }

    public StateFlow getSidecarSubscriptionIds() {
        return EMPTY_SIDECAR_IDS;
    }

    public StateFlow getStackedMobileSubViewModels() {
        return EMPTY_STACKED_VMS;
    }

    public StateFlow getStackedSubscriptionIds() {
        return EMPTY_STACKED_IDS;
    }

    public Flow isStackedIconsEnable() {
        return FlowKt.flowOf(Boolean.FALSE);
    }
}
