package com.oplus.systemui.media.seedling.livealert;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MediaLiveAlertController$scheduleMediaSeedingEndRunnable$1 implements Runnable {
    public static final MediaLiveAlertController$scheduleMediaSeedingEndRunnable$1 INSTANCE = new MediaLiveAlertController$scheduleMediaSeedingEndRunnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().schedForSeedlingEventTriggered(false, "scheduleForMediaSeeding");
    }
}
