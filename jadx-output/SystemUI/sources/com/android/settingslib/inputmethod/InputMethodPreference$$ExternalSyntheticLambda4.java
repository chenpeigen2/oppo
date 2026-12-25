package com.android.settingslib.inputmethod;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda4 implements DialogInterface.OnCancelListener {
    public /* synthetic */ InputMethodPreference f$0;

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f$0.setCheckedInternal(false);
    }
}
