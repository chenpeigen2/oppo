package com.android.systemui.tuner;

import android.os.Bundle;
import android.os.Handler;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragment;
import androidx.preference.SwitchPreference;
import com.android.systemui.Dependency;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class LockscreenFragment extends PreferenceFragment {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ArrayList mTunables = new ArrayList();
    public TunerService mTunerService;

    @Override // androidx.preference.PreferenceFragment
    public final void onCreatePreferences(Bundle bundle, String str) {
        this.mTunerService = (TunerService) Dependency.sDependency.getDependencyInner(TunerService.class);
        new Handler();
        addPreferencesFromResource(R.xml.lockscreen_settings);
        setupGroup("sysui_keyguard_left", "sysui_keyguard_left_unlock");
        setupGroup("sysui_keyguard_right", "sysui_keyguard_right_unlock");
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ArrayList arrayList = this.mTunables;
        LockscreenFragment$$ExternalSyntheticLambda1 lockscreenFragment$$ExternalSyntheticLambda1 = new LockscreenFragment$$ExternalSyntheticLambda1();
        lockscreenFragment$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        arrayList.forEach(lockscreenFragment$$ExternalSyntheticLambda1);
    }

    public final void setupGroup(String str, String str2) {
        Preference preferenceFindPreference = findPreference(str);
        SwitchPreference switchPreference = (SwitchPreference) findPreference(str2);
        LockscreenFragment$$ExternalSyntheticLambda0 lockscreenFragment$$ExternalSyntheticLambda0 = new LockscreenFragment$$ExternalSyntheticLambda0();
        lockscreenFragment$$ExternalSyntheticLambda0.f$0 = this;
        lockscreenFragment$$ExternalSyntheticLambda0.f$1 = switchPreference;
        lockscreenFragment$$ExternalSyntheticLambda0.f$2 = preferenceFindPreference;
        VarHandle.storeStoreFence();
        this.mTunables.add(lockscreenFragment$$ExternalSyntheticLambda0);
        this.mTunerService.addTunable(lockscreenFragment$$ExternalSyntheticLambda0, str);
    }
}
