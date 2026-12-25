package com.oplus.drs.statistics.record;

import com.oplus.drs.statistics.storage.PreferenceHandler;
import java.util.UUID;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StatIdManager {
    public String mAppSessionId;
    public long mExitAppTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Holder {
        public static final StatIdManager INSTANCE;

        static {
            StatIdManager statIdManager = new StatIdManager();
            statIdManager.mAppSessionId = null;
            statIdManager.mExitAppTime = 0L;
            INSTANCE = statIdManager;
        }
    }

    public static StatIdManager getInstance() {
        return Holder.INSTANCE;
    }

    public final void refreshAppSessionIdIfNeed() {
        if (this.mExitAppTime == 0) {
            this.mExitAppTime = PreferenceHandler.sMemoryPref.getLong("AppExitTime", 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mExitAppTime;
        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < 30000) {
            this.mAppSessionId = PreferenceHandler.sMemoryPref.getString("AppSessionId", "");
            return;
        }
        String string = UUID.randomUUID().toString();
        this.mAppSessionId = string;
        PreferenceHandler.sMemoryPref.setString("AppSessionId", string);
    }
}
