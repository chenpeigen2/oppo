package com.oplus.keyguard.settings;

import android.view.KeyEvent;
import android.widget.TextView;
import com.coui.appcompat.edittext.COUIInputView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SignatureActivity$autoShowKeyboard$1$1 implements TextView.OnEditorActionListener {
    public /* synthetic */ COUIInputView $view;
    public /* synthetic */ SignatureActivity this$0;

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6 || !SignatureActivity.access$confirmUiToSetOwnerInfo(this.this$0, this.$view)) {
            return true;
        }
        this.this$0.dismiss$1();
        return true;
    }
}
