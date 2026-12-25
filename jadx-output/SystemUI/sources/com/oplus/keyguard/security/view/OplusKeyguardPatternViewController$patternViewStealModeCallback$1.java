package com.oplus.keyguard.security.view;

import com.coui.appcompat.lockview.COUILockPatternView;
import com.oplus.keyguard.security.view.helper.OplusKeyguardPatternViewHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardPatternViewController$patternViewStealModeCallback$1 implements OplusKeyguardPatternViewHelper.IPatternViewStealModeCallback {
    public /* synthetic */ OplusKeyguardPatternViewController this$0;

    public final void onPatternStealModeChanged(boolean z) {
        OplusKeyguardPatternViewController oplusKeyguardPatternViewController = this.this$0;
        oplusKeyguardPatternViewController.mIsStealMode = z;
        KgdLogUtil.i("OplusKeyguardPatternViewController", "onPatternStealModeChanged, isStealMode" + z);
        COUILockPatternView colorLockPatternView = oplusKeyguardPatternViewController.getColorLockPatternView();
        if (colorLockPatternView != null) {
            OplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1 oplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1 = new OplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1();
            oplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1.this$0 = oplusKeyguardPatternViewController;
            oplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1.$isStealMode = z;
            VarHandle.storeStoreFence();
            colorLockPatternView.post(oplusKeyguardPatternViewController$patternViewStealModeCallback$1$onPatternStealModeChanged$1);
        }
    }
}
