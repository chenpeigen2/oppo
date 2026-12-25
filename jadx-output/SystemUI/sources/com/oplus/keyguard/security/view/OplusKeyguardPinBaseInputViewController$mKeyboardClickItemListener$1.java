package com.oplus.keyguard.security.view;

import com.coui.appcompat.lockview.COUINumericKeyboard;
import com.oplus.keyguard.security.widget.EditInputWidget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardPinBaseInputViewController$mKeyboardClickItemListener$1 implements COUINumericKeyboard.OnClickItemListener {
    public /* synthetic */ OplusKeyguardPinBaseInputViewController this$0;

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickLeft() {
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickNumber(int i) {
        OplusKeyguardPinBaseInputViewController oplusKeyguardPinBaseInputViewController = this.this$0;
        if (i < 0 || i >= 10) {
            return;
        }
        EditInputWidget editInputWidget = oplusKeyguardPinBaseInputViewController.getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.sendNumKeyEvent(i);
        }
        oplusKeyguardPinBaseInputViewController.onNumberClick(i);
    }

    @Override // com.coui.appcompat.lockview.COUINumericKeyboard.OnClickItemListener
    public final void onClickRight() {
        OplusKeyguardPinBaseInputViewController oplusKeyguardPinBaseInputViewController = this.this$0;
        EditInputWidget editInputWidget = oplusKeyguardPinBaseInputViewController.getEditInputWidget();
        if (editInputWidget != null) {
            editInputWidget.sendKeyEvent(67);
        }
        oplusKeyguardPinBaseInputViewController.onDeleteClick();
    }
}
