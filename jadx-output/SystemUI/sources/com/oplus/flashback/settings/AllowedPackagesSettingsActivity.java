package com.oplus.flashback.settings;

import android.os.Bundle;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.oplus.flashback.settings.base.BaseSettingActivity;
import com.oplus.flashback.utils.LogUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class AllowedPackagesSettingsActivity extends BaseSettingActivity {
    public AllowedPackageSettingsFragment mAllowedPackageSettingsFragment;

    @Override // com.oplus.flashback.settings.base.BaseSettingActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fb_activity_original_support_apps_settings);
        if (this.mAllowedPackageSettingsFragment == null) {
            this.mAllowedPackageSettingsFragment = new AllowedPackageSettingsFragment();
        }
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.replace(R.id.fragment_container_for_support_app, this.mAllowedPackageSettingsFragment, "AllowedPackageSettingsActivity");
            backStackRecord.commit();
        } catch (Exception e) {
            LogUtils.e("AllowedPackageSettingsActivity", "replace: " + e);
        }
    }
}
