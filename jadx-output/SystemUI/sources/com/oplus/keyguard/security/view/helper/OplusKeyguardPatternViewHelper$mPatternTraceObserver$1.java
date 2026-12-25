package com.oplus.keyguard.security.view.helper;

import android.content.Context;
import android.database.ContentObserver;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.keyguard.security.view.OplusKeyguardInputViewController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardPatternViewHelper$mPatternTraceObserver$1 extends ContentObserver {
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        KgdLogUtil.i(OplusKeyguardInputViewController.TAG, "patternTraceEnableChange");
        Context context = OplusKeyguardPatternViewHelper.mContext;
        if (context != null) {
            int secureIntValue = MultiUserContentHelper.Companion.getSecureIntValue(context, "keyguard_show_pattern_trace", 1);
            OplusLockIconView$$ExternalSyntheticOutline0.m(secureIntValue, "mPatternTraceObserver onChange, traceEnable=", "OplusKeyguardPatternViewHelper");
            boolean z2 = secureIntValue != 1;
            if (z2 != OplusKeyguardPatternViewHelper.mKeyguardPatternStealMode.getAndSet(z2)) {
                OplusKeyguardPatternViewHelper.access$dispatchPatternViewModeChanged(OplusKeyguardPatternViewHelper.INSTANCE, z2);
            }
        }
    }
}
