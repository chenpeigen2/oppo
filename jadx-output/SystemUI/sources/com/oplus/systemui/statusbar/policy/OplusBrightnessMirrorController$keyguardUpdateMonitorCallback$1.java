package com.oplus.systemui.statusbar.policy;

import android.os.Looper;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusBrightnessMirrorController$keyguardUpdateMonitorCallback$1 extends KeyguardUpdateMonitorCallback {
    public /* synthetic */ OplusBrightnessMirrorController this$0;

    @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
    public final void onKeyguardVisibilityChanged(boolean z) {
        OplusBrightnessMirrorController oplusBrightnessMirrorController = this.this$0;
        KeyguardUpdateMonitor keyguardUpdateMonitor = oplusBrightnessMirrorController.keyguardUpdateMonitor;
        boolean z2 = keyguardUpdateMonitor.mKeyguardShowing;
        boolean z3 = keyguardUpdateMonitor.mKeyguardOccluded;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "OplusBrightnessMirrorController", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onKeyguardVisibilityChanged: isKeyguardShowing = ", ", isKeyguardOccluded = ", z2, z3), null, 8);
        if (z2 && z3) {
            if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                oplusBrightnessMirrorController.handleMirrorInvisible();
            }
            oplusBrightnessMirrorController.hideMirror();
        }
    }
}
