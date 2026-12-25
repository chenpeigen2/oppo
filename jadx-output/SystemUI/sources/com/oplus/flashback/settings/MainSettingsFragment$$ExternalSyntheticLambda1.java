package com.oplus.flashback.settings;

import android.content.Intent;
import android.os.Bundle;
import androidx.preference.Preference;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MainSettingsFragment$$ExternalSyntheticLambda1 implements Preference.OnPreferenceClickListener {
    public /* synthetic */ MainSettingsFragment f$0;
    public /* synthetic */ int f$1;

    @Override // androidx.preference.Preference.OnPreferenceClickListener
    public final void onPreferenceClick(Preference preference) {
        MainSettingsFragment mainSettingsFragment = this.f$0;
        int i = this.f$1;
        Intent intent = new Intent(mainSettingsFragment.getContext(), (Class<?>) GuideSettingsActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(SeedlingMediaDataHandleUtils.PARAM_INDEX, i);
        intent.putExtras(bundle);
        LogUtils.d("MainSettingsFragment", "startGuideActivity, page index = " + i);
        mainSettingsFragment.startActivity(intent);
    }
}
