package com.oplus.systemui.subdisplay.biometrics.ui.binder;

import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubCredentialPatternViewBinder$bind$cancelPatternRunnable$1 implements Runnable {
    public /* synthetic */ SubCOUILockPatternView $lockPatternView;

    @Override // java.lang.Runnable
    public final void run() {
        OplusSubCredentialPatternViewBinder oplusSubCredentialPatternViewBinder = OplusSubCredentialPatternViewBinder.INSTANCE;
        SubCOUILockPatternView subCOUILockPatternView = this.$lockPatternView;
        oplusSubCredentialPatternViewBinder.getClass();
        if (subCOUILockPatternView != null) {
            subCOUILockPatternView.clearPattern();
        }
    }
}
