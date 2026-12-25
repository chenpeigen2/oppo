package com.android.systemui.keyguard.domain.interactor;

import android.graphics.Point;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.power.data.repository.PowerRepository;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import dagger.Lazy;
import kotlinx.coroutines.flow.MutableStateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DozeInteractor {
    private final KeyguardRepository keyguardRepository;
    private final PowerRepository powerRepository;
    private final Lazy sceneInteractor;

    public DozeInteractor(KeyguardRepository keyguardRepository, PowerRepository powerRepository, Lazy lazy) {
        this.keyguardRepository = keyguardRepository;
        this.powerRepository = powerRepository;
        this.sceneInteractor = lazy;
    }

    public final void dozeTimeTick() {
        ((KeyguardRepositoryImpl) this.keyguardRepository).dozeTimeTick();
    }

    public final void setAodAvailable(boolean z) {
        this.keyguardRepository.setAodAvailable(z);
    }

    public final void setDozeScreenState(int i) {
        DozeScreenStateModel dozeScreenStateModel;
        MutableStateFlow dozeScreenState = this.powerRepository.getDozeScreenState();
        switch (i) {
            case 0:
                dozeScreenStateModel = DozeScreenStateModel.UNKNOWN;
                break;
            case 1:
                dozeScreenStateModel = DozeScreenStateModel.OFF;
                break;
            case 2:
                dozeScreenStateModel = DozeScreenStateModel.ON;
                break;
            case 3:
                dozeScreenStateModel = DozeScreenStateModel.DOZE;
                break;
            case 4:
                dozeScreenStateModel = DozeScreenStateModel.DOZE_SUSPEND;
                break;
            case 5:
                dozeScreenStateModel = DozeScreenStateModel.VR;
                break;
            case 6:
                dozeScreenStateModel = DozeScreenStateModel.ON_SUSPEND;
                break;
            default:
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid DozeScreenState: "));
                return;
        }
        dozeScreenState.setValue(dozeScreenStateModel);
    }

    public final void setIsDozing(boolean z) {
        this.keyguardRepository.setIsDozing(z);
    }

    public final void setLastTapToWakePosition(Point point) {
        this.keyguardRepository.setLastDozeTapToWakePosition(point);
    }
}
