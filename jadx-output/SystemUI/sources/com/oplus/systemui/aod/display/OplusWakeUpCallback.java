package com.oplus.systemui.aod.display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OplusWakeUpCallback {
    public abstract void onHide();

    public void onOriChanged(boolean z) {
    }

    public abstract void onProx(boolean z);

    public abstract void onWakeUp(int i);
}
