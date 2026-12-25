package com.android.settingslib;

import android.view.View;
import android.widget.CompoundButton;
import com.android.settingslib.core.instrumentation.SettingsJankMonitor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PrimarySwitchPreference$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public /* synthetic */ PrimarySwitchPreference f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PrimarySwitchPreference primarySwitchPreference = this.f$0;
        CompoundButton compoundButton = primarySwitchPreference.mSwitch;
        if (compoundButton == null || compoundButton.isEnabled()) {
            boolean z = !primarySwitchPreference.mChecked;
            if (primarySwitchPreference.callChangeListener(Boolean.valueOf(z))) {
                SettingsJankMonitor.detectToggleJank(primarySwitchPreference.getKey(), primarySwitchPreference.mSwitch);
                primarySwitchPreference.setChecked(z);
                primarySwitchPreference.persistBoolean(z);
            }
        }
    }
}
