package com.android.systemui.tuner;

import android.os.Handler;
import androidx.preference.ListPreference;
import com.android.systemui.tuner.TunerService;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NavBarTuner$$ExternalSyntheticLambda0 implements TunerService.Tunable {
    public /* synthetic */ NavBarTuner f$0;
    public /* synthetic */ ListPreference f$1;

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        NavBarTuner navBarTuner = this.f$0;
        ListPreference listPreference = this.f$1;
        Handler handler = navBarTuner.mHandler;
        NavBarTuner$$ExternalSyntheticLambda6 navBarTuner$$ExternalSyntheticLambda6 = new NavBarTuner$$ExternalSyntheticLambda6();
        navBarTuner$$ExternalSyntheticLambda6.f$0 = str2;
        navBarTuner$$ExternalSyntheticLambda6.f$1 = listPreference;
        VarHandle.storeStoreFence();
        handler.post(navBarTuner$$ExternalSyntheticLambda6);
    }
}
