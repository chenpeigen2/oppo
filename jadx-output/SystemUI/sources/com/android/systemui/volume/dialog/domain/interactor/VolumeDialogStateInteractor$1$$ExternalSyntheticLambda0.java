package com.android.systemui.volume.dialog.domain.interactor;

import android.util.SparseArray;
import androidx.core.util.SparseArrayKt;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import com.heytap.accessory.constant.FastPairConstants;
import java.util.LinkedHashMap;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogStateInteractor f$0;
    public /* synthetic */ VolumeDialogEventModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogStateInteractor volumeDialogStateInteractor = this.f$0;
        VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) obj;
        VolumeDialogController.State state = ((VolumeDialogEventModel.StateChanged) this.f$1).getState();
        volumeDialogStateInteractor.getClass();
        SparseArray<VolumeDialogController.StreamState> sparseArray = state.states;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IntIterator intIteratorKeyIterator = SparseArrayKt.keyIterator(sparseArray);
        while (intIteratorKeyIterator.hasNext()) {
            int iNextInt = intIteratorKeyIterator.nextInt();
            VolumeDialogController.StreamState streamState = sparseArray.get(iNextInt);
            streamState.getClass();
            linkedHashMap.put(Integer.valueOf(iNextInt), new VolumeDialogStreamModel(iNextInt, iNextInt == state.activeStream, streamState));
        }
        return volumeDialogStateModel.copy((32759 & 1) != 0 ? volumeDialogStateModel.shouldShowA11ySlider : false, (32759 & 2) != 0 ? volumeDialogStateModel.isShowingSafetyWarning : null, (32759 & 4) != 0 ? volumeDialogStateModel.isShowingCsdWarning : null, (32759 & 8) != 0 ? volumeDialogStateModel.isHovering : false, (32759 & 16) != 0 ? volumeDialogStateModel.streamModels : linkedHashMap, (32759 & 32) != 0 ? volumeDialogStateModel.ringerModeInternal : state.ringerModeInternal, (32759 & 64) != 0 ? volumeDialogStateModel.ringerModeExternal : state.ringerModeExternal, (32759 & 128) != 0 ? volumeDialogStateModel.zenMode : state.zenMode, (32759 & 256) != 0 ? volumeDialogStateModel.effectsSuppressor : state.effectsSuppressor, (32759 & 512) != 0 ? volumeDialogStateModel.effectsSuppressorName : state.effectsSuppressorName, (32759 & 1024) != 0 ? volumeDialogStateModel.activeStream : state.activeStream, (32759 & 2048) != 0 ? volumeDialogStateModel.disallowAlarms : state.disallowAlarms, (32759 & 4096) != 0 ? volumeDialogStateModel.disallowMedia : state.disallowMedia, (32759 & 8192) != 0 ? volumeDialogStateModel.disallowSystem : state.disallowSystem, (32759 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? volumeDialogStateModel.disallowRinger : state.disallowRinger);
    }
}
