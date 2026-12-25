package com.oplus.systemui.aon;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IAonController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EventCallback {
        void onAONEvent(int i);

        void onClearDelay();

        void onStarting();

        void onStop();

        void onTryStart();

        void onTryStop();
    }

    void startAon(EventCallback eventCallback, long j, String str);

    void startAon(EventCallback eventCallback, String str);

    void stopAon(EventCallback eventCallback, String str);
}
