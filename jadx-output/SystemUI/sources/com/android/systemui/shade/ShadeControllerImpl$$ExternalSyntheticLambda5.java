package com.android.systemui.shade;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ShadeControllerImpl$$ExternalSyntheticLambda5 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.getInstance().trimMemory("notificationshade gone");
    }
}
