package com.android.systemui.tuner;

import androidx.preference.ListPreference;
import androidx.preference.Preference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ ListPreference f$2;
    public /* synthetic */ Preference f$3;
    public /* synthetic */ ListPreference f$4;

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        NavBarTuner navBarTuner = this.f$0;
        String str = this.f$1;
        ListPreference listPreference = this.f$2;
        Preference preference = this.f$3;
        ListPreference listPreference2 = this.f$4;
        NavBarTuner.setValue(str, listPreference, preference, listPreference2);
        navBarTuner.updateSummary(listPreference2);
    }
}
