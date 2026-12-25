package com.android.systemui.volume.dialog.ringer.domain;

import com.android.settingslib.volume.data.repository.AudioSystemRepository;
import com.android.settingslib.volume.data.repository.AudioSystemRepositoryImpl;
import com.android.settingslib.volume.shared.model.RingerMode;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogStateInteractor;
import com.android.systemui.volume.dialog.ringer.data.repository.VolumeDialogRingerFeedbackRepository;
import com.android.systemui.volume.dialog.ringer.shared.model.VolumeDialogRingerModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogRingerInteractor {
    private final AudioSystemRepository audioSystemRepository;
    private final VolumeDialogController controller;
    private final CoroutineScope coroutineScope;
    private final VolumeDialogRingerFeedbackRepository ringerFeedbackRepository;
    private final Flow ringerModel;

    public VolumeDialogRingerInteractor(CoroutineScope coroutineScope, VolumeDialogStateInteractor volumeDialogStateInteractor, VolumeDialogController volumeDialogController, AudioSystemRepository audioSystemRepository, VolumeDialogRingerFeedbackRepository volumeDialogRingerFeedbackRepository) {
        this.coroutineScope = coroutineScope;
        this.controller = volumeDialogController;
        this.audioSystemRepository = audioSystemRepository;
        this.ringerFeedbackRepository = volumeDialogRingerFeedbackRepository;
        Flow volumeDialogState = volumeDialogStateInteractor.getVolumeDialogState();
        VolumeDialogRingerInteractor$special$$inlined$mapNotNull$1 volumeDialogRingerInteractor$special$$inlined$mapNotNull$1 = new VolumeDialogRingerInteractor$special$$inlined$mapNotNull$1();
        volumeDialogRingerInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = volumeDialogState;
        volumeDialogRingerInteractor$special$$inlined$mapNotNull$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.ringerModel = FlowKt.filterNotNull(FlowKt.stateIn(volumeDialogRingerInteractor$special$$inlined$mapNotNull$1, coroutineScope, SharingStarted.Companion.getEagerly(), null));
    }

    public static final VolumeDialogRingerModel access$toRingerModel(VolumeDialogRingerInteractor volumeDialogRingerInteractor, VolumeDialogStateModel volumeDialogStateModel) {
        VolumeDialogStreamModel volumeDialogStreamModel = volumeDialogStateModel.getStreamModels().get(2);
        if (volumeDialogStreamModel == null) {
            return null;
        }
        RingerMode.m5400constructorimpl(2);
        RingerMode ringerModeM5399boximpl = RingerMode.m5399boximpl(2);
        RingerMode.m5400constructorimpl(0);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(ringerModeM5399boximpl, RingerMode.m5399boximpl(0));
        if (volumeDialogRingerInteractor.controller.hasVibrator() || volumeDialogStateModel.getRingerModeInternal() == 1) {
            RingerMode.m5400constructorimpl(1);
            listMutableListOf.add(RingerMode.m5399boximpl(1));
        }
        int ringerModeInternal = volumeDialogStateModel.getRingerModeInternal();
        RingerMode.m5400constructorimpl(ringerModeInternal);
        return new VolumeDialogRingerModel(listMutableListOf, ringerModeInternal, volumeDialogStreamModel.getLevel() == 0 || volumeDialogStreamModel.getMuted(), volumeDialogStreamModel.getLevel(), volumeDialogStreamModel.getLevelMax(), ((AudioSystemRepositoryImpl) volumeDialogRingerInteractor.audioSystemRepository).isSingleVolume());
    }

    public final Flow getRingerModel() {
        return this.ringerModel;
    }

    public final Object getToastCount(Continuation continuation) {
        return this.ringerFeedbackRepository.getToastCount(continuation);
    }

    public final void scheduleTouchFeedback() {
        this.controller.scheduleTouchFeedback();
    }

    /* renamed from: setRingerMode-yMlYaZY, reason: not valid java name */
    public final void m6904setRingerModeyMlYaZY(int i) {
        this.controller.setRingerMode(i, false);
    }

    public final Object updateToastCount(int i, Continuation continuation) {
        Object objUpdateToastCount = this.ringerFeedbackRepository.updateToastCount(i, continuation);
        return objUpdateToastCount == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateToastCount : Unit.INSTANCE;
    }
}
