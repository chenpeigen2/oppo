package com.oplus.systemui.media.output.data;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.bluetooth.OplusA2dpSharingManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OutputAudioSharingRepository$registerStateCallback$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ OutputAudioSharingRepository$registerStateCallback$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zRegisterStateCallback = false;
        switch (this.$r8$classId) {
            case 0:
                OplusA2dpSharingManager oplusA2dpSharingManager = ((OutputAudioSharingRepository) this.this$0).getOplusA2dpSharingManager();
                if (oplusA2dpSharingManager != null) {
                    OutputAudioSharingRepository outputAudioSharingRepository = (OutputAudioSharingRepository) this.this$0;
                    outputAudioSharingRepository._audioSharingState.setValue(Boolean.valueOf(oplusA2dpSharingManager.inSharingMode()));
                    oplusA2dpSharingManager.unregisterStateCallback(outputAudioSharingRepository.stateCallback);
                    zRegisterStateCallback = oplusA2dpSharingManager.registerStateCallback(outputAudioSharingRepository.mainExecutor, outputAudioSharingRepository.stateCallback);
                }
                ((OutputAudioSharingRepository) this.this$0).isStateCallbackRegistered = zRegisterStateCallback;
                LogUtil.i$default(LogUtil.TAG_QS, "OutputAudioSharingRepository", KeyguardLogger$$ExternalSyntheticOutline0.m("registerStateCallback: register = ", zRegisterStateCallback), null, 8);
                break;
            case 1:
                MutableStateFlow mutableStateFlow = ((OutputAudioSharingRepository) this.this$0)._audioSharingAvailable;
                if (((OutputAudioSharingRepository) this.this$0).isAudioSharingSupport()) {
                    OutputAudioSharingRepository outputAudioSharingRepository2 = (OutputAudioSharingRepository) this.this$0;
                    if (outputAudioSharingRepository2.isBluetoothConnected && !((Boolean) outputAudioSharingRepository2.getAudioSharingState().getValue()).booleanValue()) {
                        OplusA2dpSharingManager oplusA2dpSharingManager2 = ((OutputAudioSharingRepository) this.this$0).getOplusA2dpSharingManager();
                        if (oplusA2dpSharingManager2 != null ? oplusA2dpSharingManager2.isA2dpSharingAvailable() : false) {
                            OutputAudioSharingRepository outputAudioSharingRepository3 = (OutputAudioSharingRepository) this.this$0;
                            if (outputAudioSharingRepository3.phoneMode != 3 && 2 != outputAudioSharingRepository3.phoneMode && 1 != outputAudioSharingRepository3.phoneMode) {
                                zRegisterStateCallback = true;
                            }
                        }
                    }
                }
                mutableStateFlow.setValue(Boolean.valueOf(zRegisterStateCallback));
                break;
            case 2:
                OutputAudioSharingRepository.access$onSharingCallback((OutputAudioSharingRepository) this.this$0, false);
                break;
            case 3:
                OplusA2dpSharingManager oplusA2dpSharingManager3 = ((OutputAudioSharingRepository) this.this$0).getOplusA2dpSharingManager();
                if (oplusA2dpSharingManager3 != null) {
                    oplusA2dpSharingManager3.unregisterStateCallback(((OutputAudioSharingRepository) this.this$0).stateCallback);
                }
                ((OutputAudioSharingRepository) this.this$0)._audioSharingState.setValue(Boolean.FALSE);
                ((OutputAudioSharingRepository) this.this$0).isStateCallbackRegistered = false;
                LogUtil.i$default(LogUtil.TAG_QS, "OutputAudioSharingRepository", "unregisterStateCallback: ", null, 8);
                break;
            default:
                ((Function0) this.this$0).invoke();
                break;
        }
    }
}
