package com.android.settingslib.inputmethod;

import android.view.View;
import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InputMethodPreference$$ExternalSyntheticLambda5 implements View.OnClickListener {
    public /* synthetic */ InputMethodPreference f$0;
    public /* synthetic */ CompoundButton f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InputMethodPreference inputMethodPreference = this.f$0;
        CompoundButton compoundButton = this.f$1;
        int i = InputMethodPreference.$r8$clinit;
        if (compoundButton.isEnabled()) {
            CompoundButton compoundButton2 = inputMethodPreference.mSwitch;
            boolean z = false;
            boolean z2 = !(compoundButton2 != null && inputMethodPreference.mChecked);
            if (compoundButton2 != null && inputMethodPreference.mChecked) {
                z = true;
            }
            compoundButton.setChecked(z);
            inputMethodPreference.callChangeListener(Boolean.valueOf(z2));
        }
    }
}
