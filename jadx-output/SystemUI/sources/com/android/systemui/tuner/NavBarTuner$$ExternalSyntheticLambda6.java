package com.android.systemui.tuner;

import androidx.preference.ListPreference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ String f$0;
    public /* synthetic */ ListPreference f$1;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f$0;
        ListPreference listPreference = this.f$1;
        int[][] iArr = NavBarTuner.ICONS;
        if (str == null) {
            str = "default";
        }
        listPreference.setValue(str);
    }
}
