package com.android.systemui.statusbar.notification.headsup;

import android.os.SystemClock;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.util.time.SystemClockImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$HeadsUpEntry$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HeadsUpManagerImpl.HeadsUpEntry f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;

    @Override // java.lang.Runnable
    public final void run() {
        HeadsUpManagerImpl.HeadsUpEntry headsUpEntry = this.f$0;
        boolean z = this.f$1;
        String str = this.f$2;
        boolean z2 = this.f$3;
        headsUpEntry.this$0.mLogger.logUpdateEntry(headsUpEntry.mEntry, z, str);
        ((SystemClockImpl) headsUpEntry.this$0.mSystemClock).getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (z2) {
            Object value = headsUpEntry.mPinnedStatus.getValue();
            PinnedStatus pinnedStatus = PinnedStatus.PinnedByUser;
            HeadsUpManagerImpl headsUpManagerImpl = headsUpEntry.this$0;
            if (value == pinnedStatus) {
                headsUpEntry.mEarliestRemovalTime = headsUpManagerImpl.mMinimumDisplayTimeForUserInitiated + jElapsedRealtime;
            } else {
                headsUpEntry.mEarliestRemovalTime = headsUpManagerImpl.mMinimumDisplayTimeDefault + jElapsedRealtime;
            }
        }
        if (z) {
            headsUpEntry.mPostTime = Math.max(headsUpEntry.mPostTime, jElapsedRealtime);
        }
    }
}
