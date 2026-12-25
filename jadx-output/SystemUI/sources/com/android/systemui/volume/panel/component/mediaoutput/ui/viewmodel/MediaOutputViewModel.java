package com.android.systemui.volume.panel.component.mediaoutput.ui.viewmodel;

import android.content.Context;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.dialog.domain.interactor.ExpandedAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputActionsInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputComponentInteractor;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaOutputComponentModel;
import com.android.systemui.volume.panel.shared.model.Result;
import com.android.systemui.volume.panel.shared.model.ResultKt;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaOutputViewModel {
    private final MediaOutputActionsInteractor actionsInteractor;
    private final StateFlow connectedDeviceViewModel;
    private final Context context;
    private final CoroutineScope coroutineScope;
    private final StateFlow deviceIconViewModel;
    private final StateFlow enabled;
    private final ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor;
    private final MediaOutputComponentInteractor mediaOutputComponentInteractor;
    private final UiEventLogger uiEventLogger;

    public MediaOutputViewModel(Context context, CoroutineScope coroutineScope, MediaOutputActionsInteractor mediaOutputActionsInteractor, MediaOutputComponentInteractor mediaOutputComponentInteractor, UiEventLogger uiEventLogger, ExpandedAudioTileDetailsFeatureInteractor expandedAudioTileDetailsFeatureInteractor) {
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.actionsInteractor = mediaOutputActionsInteractor;
        this.mediaOutputComponentInteractor = mediaOutputComponentInteractor;
        this.uiEventLogger = uiEventLogger;
        this.expandedAudioTileDetailsFeatureInteractor = expandedAudioTileDetailsFeatureInteractor;
        Flow flowFilterData = ResultKt.filterData(mediaOutputComponentInteractor.getMediaOutputModel());
        MediaOutputViewModel$special$$inlined$map$1 mediaOutputViewModel$special$$inlined$map$1 = new MediaOutputViewModel$special$$inlined$map$1();
        mediaOutputViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFilterData;
        mediaOutputViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.connectedDeviceViewModel = FlowKt.stateIn(mediaOutputViewModel$special$$inlined$map$1, coroutineScope, companion.getEagerly(), null);
        Flow flowFilterData2 = ResultKt.filterData(mediaOutputComponentInteractor.getMediaOutputModel());
        MediaOutputViewModel$special$$inlined$map$2 mediaOutputViewModel$special$$inlined$map$2 = new MediaOutputViewModel$special$$inlined$map$2(0);
        mediaOutputViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowFilterData2;
        VarHandle.storeStoreFence();
        this.deviceIconViewModel = FlowKt.stateIn(mediaOutputViewModel$special$$inlined$map$2, coroutineScope, companion.getEagerly(), null);
        Flow flowFilterData3 = ResultKt.filterData(mediaOutputComponentInteractor.getMediaOutputModel());
        MediaOutputViewModel$special$$inlined$map$2 mediaOutputViewModel$special$$inlined$map$22 = new MediaOutputViewModel$special$$inlined$map$2(1);
        mediaOutputViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowFilterData3;
        VarHandle.storeStoreFence();
        this.enabled = FlowKt.stateIn(mediaOutputViewModel$special$$inlined$map$22, coroutineScope, companion.getEagerly(), Boolean.TRUE);
    }

    public final StateFlow getConnectedDeviceViewModel() {
        return this.connectedDeviceViewModel;
    }

    public final StateFlow getDeviceIconViewModel() {
        return this.deviceIconViewModel;
    }

    public final StateFlow getEnabled() {
        return this.enabled;
    }

    public final void onBarClick(Expandable expandable) {
        this.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_MEDIA_OUTPUT_CLICKED);
        Result result = (Result) this.mediaOutputComponentInteractor.getMediaOutputModel().getValue();
        MediaOutputActionsInteractor mediaOutputActionsInteractor = this.actionsInteractor;
        Result.Data data = result instanceof Result.Data ? (Result.Data) result : null;
        MediaOutputComponentModel mediaOutputComponentModel = data != null ? (MediaOutputComponentModel) data.getData() : null;
        this.expandedAudioTileDetailsFeatureInteractor.getClass();
        mediaOutputActionsInteractor.onBarClick(mediaOutputComponentModel, expandable, null);
    }
}
