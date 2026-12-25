package com.oplus.systemui.aod;

import android.content.Context;
import android.view.View;
import com.android.systemui.aod.OplusAodControllerEx;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.keyguard.OplusKeyguardUnlockCounter;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OplusAodControllerExImpl extends OplusAodControllerEx {
    private final Lazy centralSurfaces;
    private final Context context;
    private final Lazy keyguardTransitionRepository;
    private final LogBuffer logBuffer;
    private final Lazy powerInteractor;

    public OplusAodControllerExImpl(Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, LogBuffer logBuffer) {
        this.context = context;
        this.centralSurfaces = lazy;
        this.powerInteractor = lazy2;
        this.keyguardTransitionRepository = lazy3;
        this.logBuffer = logBuffer;
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public Flow getKeyguardTransitionRepositoryTransition() {
        return ((KeyguardTransitionRepository) this.keyguardTransitionRepository.get()).getTransitions();
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public View getNotificationShadeWindowView() {
        return ((CentralSurfaces) this.centralSurfaces.get()).getNotificationShadeWindowView();
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public final boolean isAodOn() {
        return AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodSwitchEnable();
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public final boolean isAodTypePanoramic() {
        return AodData.getInstance(this.context).isPanoramicAod();
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public final boolean isScreenTurningOnOrTurnedOn() {
        ScreenPowerState screenPowerState = (ScreenPowerState) ((PowerInteractor) this.powerInteractor.get()).getScreenPowerState().getValue();
        return screenPowerState == ScreenPowerState.SCREEN_TURNING_ON || screenPowerState == ScreenPowerState.SCREEN_ON;
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public void logAodEvent(String str) {
        this.logBuffer.log(LogUtil.TAG_AOD, LogLevel.DEBUG, str, (Throwable) null);
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public void notifyShutdown(Context context) {
        OplusKeyguardUnlockCounter.getInstance(context).onShuttingDown();
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public void setAodOn(boolean z) {
    }

    @Override // com.android.systemui.aod.OplusAodControllerEx
    public void setAodTypePanoramic(boolean z) {
    }
}
