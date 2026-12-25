package com.android.systemui.qs;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQsColorManagerEx {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface QsColorStateObserver {
        void onQsColorStateChanged(int i);
    }

    public void addQsColorStateObserver(QsColorStateObserver qsColorStateObserver) {
    }

    public int getQsColorState() {
        return 1;
    }

    public void removeQsColorStateObserver(QsColorStateObserver qsColorStateObserver) {
    }

    public void setQsColorState(Integer num) {
    }
}
