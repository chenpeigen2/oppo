package com.oplusos.systemui.notification.logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GaussMotionRecord {
    public static volatile GaussMotionRecord sInstance;
    public String mReason;

    public static GaussMotionRecord getsInstance() {
        if (sInstance == null) {
            synchronized (GaussMotionRecord.class) {
                try {
                    if (sInstance == null) {
                        GaussMotionRecord gaussMotionRecord = new GaussMotionRecord();
                        gaussMotionRecord.mReason = "";
                        sInstance = gaussMotionRecord;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public String getReason() {
        return this.mReason;
    }

    public void setReason(String str) {
        this.mReason = str;
    }

    public void setmIsCancel(boolean z) {
    }
}
