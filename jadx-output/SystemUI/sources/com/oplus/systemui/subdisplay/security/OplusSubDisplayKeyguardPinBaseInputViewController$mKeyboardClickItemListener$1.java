package com.oplus.systemui.subdisplay.security;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.systemui.subdisplay.SubDisplayUiController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusSubDisplayKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 implements COUINumericKeyboard.OnClickItemListener {
    public /* synthetic */ OplusSubDisplayKeyguardPinBaseInputViewController this$0;

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
        SubDisplayUiController.showOrHideBouncer$default(this.this$0.subDisplayUiController, false);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i) {
        if (i < 0 || i >= 10) {
            return;
        }
        this.this$0.onNumberClick(i);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        this.this$0.onDeleteClick();
    }
}
