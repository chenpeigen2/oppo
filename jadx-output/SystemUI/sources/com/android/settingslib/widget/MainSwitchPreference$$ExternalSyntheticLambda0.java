package com.android.settingslib.widget;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MainSwitchPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ MainSwitchPreference f$0;
    public /* synthetic */ MainSwitchBar f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MainSwitchPreference mainSwitchPreference = this.f$0;
        MainSwitchBar mainSwitchBar = this.f$1;
        boolean z = mainSwitchPreference.mChecked;
        boolean z2 = !z;
        if (mainSwitchPreference.callChangeListener(Boolean.valueOf(z2))) {
            mainSwitchPreference.setChecked(z2);
        } else {
            mainSwitchBar.setChecked(z);
        }
    }
}
