package com.oplus.systemui.aod.bitmoji.triggers.base;

import android.os.SystemClock;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DelayTrigger$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ DelayTrigger f$0;

    @Override // java.lang.Runnable
    public final void run() {
        DelayTrigger delayTrigger = this.f$0;
        boolean zIsActiveInner = delayTrigger.isActiveInner();
        boolean z = false;
        if (delayTrigger.mInActiveTime != -1 && SystemClock.elapsedRealtime() - delayTrigger.mInActiveTime < DelayTrigger.SYS_DELAY_TIME) {
            z = true;
        }
        if ((zIsActiveInner || z) && !delayTrigger.mIsDelayed) {
            Log.d(delayTrigger.mTag, "shouldResetAndShowAfterScreenOff: isActiveInner= " + zIsActiveInner + ", hasTimeToDelayShow= " + z);
            delayTrigger.mIsDelayed = true;
            delayTrigger.onTriggerChanged(delayTrigger.getTriggerId(), true);
        }
    }
}
