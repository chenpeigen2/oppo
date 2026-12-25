package com.android.systemui.statusbar.chips.casttootherdevice.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediarouter.data.repository.MediaRouterRepository;
import com.android.systemui.statusbar.chips.StatusBarChipLogTags;
import com.android.systemui.statusbar.chips.casttootherdevice.domain.model.MediaRouterCastModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.interactor.MediaProjectionChipInteractor;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.ProjectionChipModel;
import com.android.systemui.statusbar.policy.CastDevice;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaRouterChipInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = StatusBarChipLogTags.INSTANCE.pad("MediaRouter");
    private final StateFlow activeCastDevice;
    private final LogBuffer logger;
    private final MediaProjectionChipInteractor mediaProjectionChipInteractor;
    private final StateFlow mediaRouterCastingState;
    private final MediaRouterRepository mediaRouterRepository;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public MediaRouterChipInteractor(CoroutineScope coroutineScope, MediaRouterRepository mediaRouterRepository, MediaProjectionChipInteractor mediaProjectionChipInteractor, LogBuffer logBuffer) {
        this.scope = coroutineScope;
        this.mediaRouterRepository = mediaRouterRepository;
        this.mediaProjectionChipInteractor = mediaProjectionChipInteractor;
        this.logger = logBuffer;
        Flow flowCombine = FlowKt.combine(mediaRouterRepository.getCastDevices(), mediaRouterRepository.isOplusSystemCastTv(), new MediaRouterChipInteractor$activeCastDevice$1(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowCombine, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.activeCastDevice = stateFlowStateIn;
        MediaRouterChipInteractor$special$$inlined$map$1 mediaRouterChipInteractor$special$$inlined$map$1 = new MediaRouterChipInteractor$special$$inlined$map$1();
        mediaRouterChipInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = stateFlowStateIn;
        mediaRouterChipInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mediaRouterCastingState = FlowKt.stateIn(mediaRouterChipInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MediaRouterCastModel.DoingNothing.INSTANCE);
    }

    public final StateFlow getMediaRouterCastingState() {
        return this.mediaRouterCastingState;
    }

    public final String resolveCastPackageName(String str) {
        if (str != null && str.length() != 0) {
            return str;
        }
        ProjectionChipModel projectionChipModel = (ProjectionChipModel) this.mediaProjectionChipInteractor.getProjection().getValue();
        if (!(projectionChipModel instanceof ProjectionChipModel.Projecting)) {
            return null;
        }
        ProjectionChipModel.Projecting projecting = (ProjectionChipModel.Projecting) projectionChipModel;
        if (projecting.getReceiver() == ProjectionChipModel.Receiver.CastToOtherDevice) {
            return projecting.getProjectionState().getHostPackage();
        }
        return null;
    }

    public final void stopCasting(String str) {
        CastDevice castDevice = (CastDevice) this.activeCastDevice.getValue();
        if (castDevice != null) {
            this.mediaRouterRepository.stopCasting(castDevice, resolveCastPackageName(str), 4);
        }
    }
}
