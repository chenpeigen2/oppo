package com.android.systemui.util.wakelock;

import android.content.Context;
import android.os.PowerManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface WakeLock {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public final Context mContext;
        public final WakeLockLogger mLogger;
        public String mTag;
        public int mLevelsAndFlags = 1;
        public long mMaxTimeout = 20000;

        public Builder(Context context, WakeLockLogger wakeLockLogger) {
            this.mContext = context;
            this.mLogger = wakeLockLogger;
        }

        public final WakeLock build() {
            Context context = this.mContext;
            String str = this.mTag;
            int i = this.mLevelsAndFlags;
            return WakeLock.wrap(WakeLock.createWakeLockInner(context, str, i), this.mLogger, this.mMaxTimeout);
        }

        public Builder setLevelsAndFlags(int i) {
            this.mLevelsAndFlags = i;
            return this;
        }

        public Builder setMaxTimeout(long j) {
            this.mMaxTimeout = j;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }
    }

    static PowerManager.WakeLock createWakeLockInner(Context context, String str, int i) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).newWakeLock(i, str);
    }

    static WakeLock wrap(PowerManager.WakeLock wakeLock, WakeLockLogger wakeLockLogger, long j) {
        return new ClientTrackingWakeLock(wakeLock, wakeLockLogger, j);
    }

    void acquire(String str);

    void release(String str);

    Runnable wrap(Runnable runnable);
}
