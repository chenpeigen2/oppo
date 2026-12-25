package com.vfxvulkan.chargingeffects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IChargingView {
    VFXPTSChargeRenderer getRender();

    void pause();

    void resume();

    void runExitAnimation();

    void runInLoopStatus(boolean z);

    void setBindCoreId(int i);

    void setChargingType(int i);

    void setTouchEnable(boolean z);

    void setUiFirstFlag(int i);
}
