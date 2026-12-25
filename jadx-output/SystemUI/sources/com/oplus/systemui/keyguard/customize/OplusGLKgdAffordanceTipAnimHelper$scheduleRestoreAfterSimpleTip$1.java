package com.oplus.systemui.keyguard.customize;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdAffordanceTipAnimHelper$scheduleRestoreAfterSimpleTip$1 implements Runnable {
    public /* synthetic */ Function0 $onRestorePermanent;
    public /* synthetic */ OplusGLKgdAffordanceTipAnimHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.restoreRunnable = null;
        OplusGLKgdAffordanceTipAnimHelper oplusGLKgdAffordanceTipAnimHelper = this.this$0;
        oplusGLKgdAffordanceTipAnimHelper.isSimpleTipAnimating = false;
        if (oplusGLKgdAffordanceTipAnimHelper.affordanceTipsView.isAttachedToWindow()) {
            this.$onRestorePermanent.invoke();
        }
    }
}
