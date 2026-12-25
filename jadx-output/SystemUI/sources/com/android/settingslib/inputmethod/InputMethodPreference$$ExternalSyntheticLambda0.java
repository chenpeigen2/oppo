package com.android.settingslib.inputmethod;

import android.content.DialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda0 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InputMethodPreference f$0;

    public /* synthetic */ InputMethodPreference$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.$r8$classId;
        InputMethodPreference inputMethodPreference = this.f$0;
        switch (i2) {
            case 0:
                inputMethodPreference.setCheckedInternal(true);
                break;
            case 1:
                inputMethodPreference.setCheckedInternal(false);
                break;
            case 2:
                InputMethodPreference.m5360$r8$lambda$DDaM3KmbqduEbt6gX03jI_gY8U(inputMethodPreference);
                break;
            default:
                inputMethodPreference.setCheckedInternal(false);
                break;
        }
    }
}
