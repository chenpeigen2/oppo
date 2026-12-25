package com.oplus.synergynotificationsdk.dbs;

import android.os.SystemClock;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DataBusMessageWrapper {
    public String mDbsMessage;
    public long mMsgTime;
    public String mNotificationKey;

    public String getDbsMessage() {
        return this.mDbsMessage;
    }

    public String getNotificationKey() {
        return this.mNotificationKey;
    }

    public boolean getValidMsg() {
        return SystemClock.elapsedRealtime() - this.mMsgTime <= 10000;
    }
}
