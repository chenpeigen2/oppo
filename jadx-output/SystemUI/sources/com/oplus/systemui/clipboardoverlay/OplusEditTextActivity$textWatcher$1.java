package com.oplus.systemui.clipboardoverlay;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MenuItem;
import android.widget.EditText;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity$textWatcher$1 implements TextWatcher {
    public /* synthetic */ OplusEditTextActivity this$0;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        EditText editText = this.this$0.mEditText;
        if (editText == null) {
            editText = null;
        }
        if (editText.getText().length() > 0) {
            CharSequence charSequence = this.this$0.initialEditText;
            String string = charSequence != null ? charSequence.toString() : null;
            EditText editText2 = this.this$0.mEditText;
            if (editText2 == null) {
                editText2 = null;
            }
            if (!Intrinsics.areEqual(string, editText2.getText().toString())) {
                MenuItem menuItem = this.this$0.saveItem;
                if (menuItem != null) {
                    menuItem.setEnabled(true);
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                    Log.d("SystemUi--Common", "OplusEditTextActivity-->afterTextChanged, saveItem isEnable");
                }
            }
        }
        EditText editText3 = this.this$0.mEditText;
        if ((editText3 != null ? editText3 : null).getText().length() == 0) {
            MenuItem menuItem2 = this.this$0.saveItem;
            if (menuItem2 != null) {
                menuItem2.setEnabled(false);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusEditTextActivity-->afterTextChanged, saveItem is not Enable");
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
