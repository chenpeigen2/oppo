package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.heytap.accessory.constant.FastPairConstants;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogStateInteractor$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) obj;
                return volumeDialogStateModel.copy((32759 & 1) != 0 ? volumeDialogStateModel.shouldShowA11ySlider : false, (32759 & 2) != 0 ? volumeDialogStateModel.isShowingSafetyWarning : (VolumeDialogSafetyWarningModel) obj2, (32759 & 4) != 0 ? volumeDialogStateModel.isShowingCsdWarning : null, (32759 & 8) != 0 ? volumeDialogStateModel.isHovering : false, (32759 & 16) != 0 ? volumeDialogStateModel.streamModels : null, (32759 & 32) != 0 ? volumeDialogStateModel.ringerModeInternal : 0, (32759 & 64) != 0 ? volumeDialogStateModel.ringerModeExternal : 0, (32759 & 128) != 0 ? volumeDialogStateModel.zenMode : 0, (32759 & 256) != 0 ? volumeDialogStateModel.effectsSuppressor : null, (32759 & 512) != 0 ? volumeDialogStateModel.effectsSuppressorName : null, (32759 & 1024) != 0 ? volumeDialogStateModel.activeStream : 0, (32759 & 2048) != 0 ? volumeDialogStateModel.disallowAlarms : false, (32759 & 4096) != 0 ? volumeDialogStateModel.disallowMedia : false, (32759 & 8192) != 0 ? volumeDialogStateModel.disallowSystem : false, (32759 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? volumeDialogStateModel.disallowRinger : false);
            case 1:
                VolumeDialogStateModel volumeDialogStateModel2 = (VolumeDialogStateModel) obj;
                return volumeDialogStateModel2.copy((32759 & 1) != 0 ? volumeDialogStateModel2.shouldShowA11ySlider : false, (32759 & 2) != 0 ? volumeDialogStateModel2.isShowingSafetyWarning : null, (32759 & 4) != 0 ? volumeDialogStateModel2.isShowingCsdWarning : (VolumeDialogCsdWarningModel) obj2, (32759 & 8) != 0 ? volumeDialogStateModel2.isHovering : false, (32759 & 16) != 0 ? volumeDialogStateModel2.streamModels : null, (32759 & 32) != 0 ? volumeDialogStateModel2.ringerModeInternal : 0, (32759 & 64) != 0 ? volumeDialogStateModel2.ringerModeExternal : 0, (32759 & 128) != 0 ? volumeDialogStateModel2.zenMode : 0, (32759 & 256) != 0 ? volumeDialogStateModel2.effectsSuppressor : null, (32759 & 512) != 0 ? volumeDialogStateModel2.effectsSuppressorName : null, (32759 & 1024) != 0 ? volumeDialogStateModel2.activeStream : 0, (32759 & 2048) != 0 ? volumeDialogStateModel2.disallowAlarms : false, (32759 & 4096) != 0 ? volumeDialogStateModel2.disallowMedia : false, (32759 & 8192) != 0 ? volumeDialogStateModel2.disallowSystem : false, (32759 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? volumeDialogStateModel2.disallowRinger : false);
            default:
                VolumeDialogStateModel volumeDialogStateModel3 = (VolumeDialogStateModel) obj;
                return volumeDialogStateModel3.copy((32759 & 1) != 0 ? volumeDialogStateModel3.shouldShowA11ySlider : ((VolumeDialogEventModel.AccessibilityModeChanged) ((VolumeDialogEventModel) obj2)).getShowA11yStream(), (32759 & 2) != 0 ? volumeDialogStateModel3.isShowingSafetyWarning : null, (32759 & 4) != 0 ? volumeDialogStateModel3.isShowingCsdWarning : null, (32759 & 8) != 0 ? volumeDialogStateModel3.isHovering : false, (32759 & 16) != 0 ? volumeDialogStateModel3.streamModels : null, (32759 & 32) != 0 ? volumeDialogStateModel3.ringerModeInternal : 0, (32759 & 64) != 0 ? volumeDialogStateModel3.ringerModeExternal : 0, (32759 & 128) != 0 ? volumeDialogStateModel3.zenMode : 0, (32759 & 256) != 0 ? volumeDialogStateModel3.effectsSuppressor : null, (32759 & 512) != 0 ? volumeDialogStateModel3.effectsSuppressorName : null, (32759 & 1024) != 0 ? volumeDialogStateModel3.activeStream : 0, (32759 & 2048) != 0 ? volumeDialogStateModel3.disallowAlarms : false, (32759 & 4096) != 0 ? volumeDialogStateModel3.disallowMedia : false, (32759 & 8192) != 0 ? volumeDialogStateModel3.disallowSystem : false, (32759 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? volumeDialogStateModel3.disallowRinger : false);
        }
    }
}
