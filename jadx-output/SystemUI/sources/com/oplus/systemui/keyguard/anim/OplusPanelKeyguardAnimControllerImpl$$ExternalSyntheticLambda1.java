package com.oplus.systemui.keyguard.anim;

import android.content.Context;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl f$0;

    public /* synthetic */ OplusPanelKeyguardAnimControllerImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        final OplusPanelKeyguardAnimControllerImpl oplusPanelKeyguardAnimControllerImpl = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(ScrimUtil.isLowGaussianLevel((Context) oplusPanelKeyguardAnimControllerImpl.context.get(), KeyguardUtils.Companion.getCLASSIC_ANIM_LEVEL_IS_VALID()));
            case 1:
                OplusPanelKeyguardAnimControllerImpl.Companion companion = OplusPanelKeyguardAnimControllerImpl.Companion;
                OplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1 oplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1 = new OplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1();
                oplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1.this$0 = oplusPanelKeyguardAnimControllerImpl;
                VarHandle.storeStoreFence();
                return oplusPanelKeyguardAnimControllerImpl$keyguardUpdateCallback$2$1;
            case 2:
                OplusPanelKeyguardAnimControllerImpl.Companion companion2 = OplusPanelKeyguardAnimControllerImpl.Companion;
                return new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.anim.OplusPanelKeyguardAnimControllerImpl$smoothTransitionCallback$2$1
                    @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
                    public void onUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                        OplusPanelKeyguardAnimControllerImpl.access$updateWorkshopNotificationVisibility(oplusPanelKeyguardAnimControllerImpl, smoothTransitionUiState);
                        switch (smoothTransitionUiState.ordinal()) {
                            case 1:
                                break;
                            case 2:
                                oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.KEYGUARD, true);
                                break;
                            case 3:
                                oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.WORKSHOP_AOD, true);
                                break;
                            case 4:
                                oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.NORMAL_AOD, true);
                                break;
                            case 5:
                                oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.PANORAMIC_AOD, true);
                                break;
                            case 6:
                                oplusPanelKeyguardAnimControllerImpl.sendUiState(OplusPanelKeyguardAnimControllerImpl.PanelUiState.AOD_OFF, true);
                                break;
                            default:
                                KgdLogUtil.w("OplusPanelKeyguardAnimControllerImpl", "not support state=" + smoothTransitionUiState);
                                break;
                        }
                        ((OplusKgdMaskInteractor) oplusPanelKeyguardAnimControllerImpl.oplusKgdMaskInteractor.get()).onUiStateChanged(smoothTransitionUiState, z);
                    }
                };
            case 3:
                OplusPanelKeyguardAnimControllerImpl.Companion companion3 = OplusPanelKeyguardAnimControllerImpl.Companion;
                OplusPanelKeyguardAnimControllerImpl$stateListener$2$1 oplusPanelKeyguardAnimControllerImpl$stateListener$2$1 = new OplusPanelKeyguardAnimControllerImpl$stateListener$2$1();
                oplusPanelKeyguardAnimControllerImpl$stateListener$2$1.this$0 = oplusPanelKeyguardAnimControllerImpl;
                VarHandle.storeStoreFence();
                return oplusPanelKeyguardAnimControllerImpl$stateListener$2$1;
            default:
                OplusPanelKeyguardAnimControllerImpl.Companion companion4 = OplusPanelKeyguardAnimControllerImpl.Companion;
                OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1 oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1 = new OplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1();
                oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1.this$0 = oplusPanelKeyguardAnimControllerImpl;
                VarHandle.storeStoreFence();
                return oplusPanelKeyguardAnimControllerImpl$configChangeCallback$2$1;
        }
    }
}
