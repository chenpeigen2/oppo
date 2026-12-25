package com.oplus.systemui.subdisplay.security;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusSubDisplayKeyguardPatternViewController this$0;

    public /* synthetic */ OplusSubDisplayKeyguardPatternViewController$cancelPatternRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SubCOUILockPatternView colorLockPatternView = this.this$0.getColorLockPatternView();
                if (colorLockPatternView != null) {
                    colorLockPatternView.clearPattern();
                    break;
                }
                break;
            default:
                SubCOUILockPatternView colorLockPatternView2 = this.this$0.getColorLockPatternView();
                if (colorLockPatternView2 != null) {
                    colorLockPatternView2.mInputEnabled = true;
                    break;
                }
                break;
        }
    }
}
