package com.oplus.keyguard.security.view;

import com.coui.appcompat.lockview.COUILockPatternView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPatternViewController$cancelPatternRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKeyguardPatternViewController this$0;

    public /* synthetic */ OplusKeyguardPatternViewController$cancelPatternRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                COUILockPatternView colorLockPatternView = this.this$0.getColorLockPatternView();
                if (colorLockPatternView != null) {
                    colorLockPatternView.clearPattern();
                    break;
                }
                break;
            default:
                COUILockPatternView colorLockPatternView2 = this.this$0.getColorLockPatternView();
                if (colorLockPatternView2 != null) {
                    colorLockPatternView2.enableInput();
                    break;
                }
                break;
        }
    }
}
