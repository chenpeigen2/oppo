package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.os.PersistableBundle;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTextActivity$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ EditTextActivity f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        EditTextActivity editTextActivity = this.f$0;
        int i = EditTextActivity.$r8$clinit;
        ((InputMethodManager) editTextActivity.getSystemService(InputMethodManager.class)).hideSoftInputFromWindow(editTextActivity.mEditText.getWindowToken(), 0);
        Editable text = editTextActivity.mEditText.getText();
        text.clearSpans();
        ClipData clipDataNewPlainText = ClipData.newPlainText("text", text);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putBoolean("android.content.extra.IS_SENSITIVE", editTextActivity.mSensitive);
        clipDataNewPlainText.getDescription().setExtras(persistableBundle);
        editTextActivity.mClipboardManager.setPrimaryClip(clipDataNewPlainText);
        editTextActivity.finish();
    }
}
