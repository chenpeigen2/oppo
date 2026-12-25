package com.oplus.keyguard.security.view;

import com.coui.appcompat.lockview.COUILockPatternView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1 implements Runnable {
    public /* synthetic */ boolean $isStealMode;
    public /* synthetic */ OplusKeyguardPatternViewController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        COUILockPatternView colorLockPatternView = this.this$0.getColorLockPatternView();
        if (colorLockPatternView != null) {
            colorLockPatternView.setInStealthMode(this.$isStealMode);
        }
    }
}
