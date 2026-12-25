package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PasswordToggleEndIconDelegate$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PasswordToggleEndIconDelegate f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PasswordToggleEndIconDelegate passwordToggleEndIconDelegate = this.f$0;
        EditText editText = passwordToggleEndIconDelegate.editText;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        EditText editText2 = passwordToggleEndIconDelegate.editText;
        boolean z = editText2 != null && (editText2.getTransformationMethod() instanceof PasswordTransformationMethod);
        EditText editText3 = passwordToggleEndIconDelegate.editText;
        if (z) {
            editText3.setTransformationMethod(null);
        } else {
            editText3.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            passwordToggleEndIconDelegate.editText.setSelection(selectionEnd);
        }
        passwordToggleEndIconDelegate.refreshIconState();
    }
}
