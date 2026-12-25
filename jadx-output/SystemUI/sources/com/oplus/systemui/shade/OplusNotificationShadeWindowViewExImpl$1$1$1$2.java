package com.oplus.systemui.shade;

import android.os.Process;
import android.util.Log;
import com.oplus.systemui.aod.utils.NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusNotificationShadeWindowViewExImpl$1$1$1$2 implements Runnable {
    public static final OplusNotificationShadeWindowViewExImpl$1$1$1$2 INSTANCE = new OplusNotificationShadeWindowViewExImpl$1$1$1$2();

    @Override // java.lang.Runnable
    public final void run() {
        long pss = Process.getPss(Process.myPid()) / 1048576;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", NoneLocalHbmAodRusManager$$ExternalSyntheticOutline0.m(pss, "After GC, new Pss: ", "M", "OplusNotificationShadeWindowViewEx-->"));
        }
    }
}
