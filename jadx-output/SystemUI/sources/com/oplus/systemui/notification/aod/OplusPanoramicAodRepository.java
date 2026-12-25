package com.oplus.systemui.notification.aod;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusPanoramicAodRepository {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface PanoramicAodProgressChangeListener {
        void onPanoramicAodStateChanged(boolean z, boolean z2);

        void onProgressChanged(float f);
    }

    void addCallback(PanoramicAodProgressChangeListener panoramicAodProgressChangeListener);

    float getPanoramicAodProgress();

    boolean getShouldUpdateUi();

    boolean getSwitchAodEnable();

    void removeCallback(PanoramicAodProgressChangeListener panoramicAodProgressChangeListener);
}
