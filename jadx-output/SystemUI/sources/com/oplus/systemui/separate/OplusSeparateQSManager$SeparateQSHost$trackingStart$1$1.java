package com.oplus.systemui.separate;

import android.os.Trace;
import android.view.View;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSeparateQSManager$SeparateQSHost$trackingStart$1$1 implements Runnable {
    public /* synthetic */ View $this_run;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.separate.OplusSeparateQSManager$SeparateQSHost$trackingStart$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            Trace.traceBegin(8L, "onTrackingStarted composeShade");
            KeyguardRapidUnlockUtils.Companion.getInstance().composeKeyguard(true, "separate qs onTrackingStarted");
            Trace.traceEnd(8L);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.$this_run.postOnAnimation(AnonymousClass1.INSTANCE);
    }
}
