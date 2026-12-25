package com.oplus.systemui.clipboardoverlay;

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity$initToolbar$1 implements View.OnClickListener {
    public /* synthetic */ OplusEditTextActivity this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CharSequence charSequence = this.this$0.initialEditText;
        String string = charSequence != null ? charSequence.toString() : null;
        EditText editText = this.this$0.mEditText;
        if (editText == null) {
            editText = null;
        }
        if (Intrinsics.areEqual(string, editText.getText().toString())) {
            EditText editText2 = this.this$0.mEditText;
            if (!TextUtils.isEmpty((editText2 != null ? editText2 : null).getText())) {
                OplusEditTextActivity.access$unSaveToClipboard(this.this$0);
                return;
            }
        }
        OplusEditTextActivity.access$showQuitEditDialog(this.this$0);
    }
}
