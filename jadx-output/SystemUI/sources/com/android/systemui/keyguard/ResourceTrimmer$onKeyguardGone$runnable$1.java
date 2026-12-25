package com.android.systemui.keyguard;

import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ResourceTrimmer$onKeyguardGone$runnable$1 implements Runnable {
    public static final ResourceTrimmer$onKeyguardGone$runnable$1 INSTANCE = new ResourceTrimmer$onKeyguardGone$runnable$1();

    @Override // java.lang.Runnable
    public final void run() {
        OplusSysUiSchedMgr.Companion.getInstance().trimMemory("keyguard gone");
    }
}
