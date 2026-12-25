package com.oplus.flashback.settings;

import android.os.Bundle;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.FragmentManager;
import com.android.systemui.R;
import com.oplus.flashback.settings.base.BaseSettingActivity;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class GuideSettingsActivity extends BaseSettingActivity {
    public boolean fromPanel = false;
    public GuideSettingsFragment mGuideSettingsFragment;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        LogUtils.d("GuideSettingsActivity", "onBackPressed");
        finish();
    }

    @Override // com.oplus.flashback.settings.base.BaseSettingActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fb_activity_original_settings);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            LogUtils.v("GuideSettingsActivity", "INDEX = " + extras.getInt(SeedlingMediaDataHandleUtils.PARAM_INDEX));
        }
        this.fromPanel = getIntent().getBooleanExtra("fromPanel", false);
        if (this.mGuideSettingsFragment == null) {
            GuideSettingsFragment guideSettingsFragment = new GuideSettingsFragment();
            this.mGuideSettingsFragment = guideSettingsFragment;
            guideSettingsFragment.setArguments(extras);
        }
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.replace(R.id.fragment_container, this.mGuideSettingsFragment, "GuideSettingsActivity");
            backStackRecord.commit();
        } catch (Exception e) {
            LogUtils.e("GuideSettingsActivity", "replace: " + e);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.fromPanel) {
            LogUtils.d("GuideSettingsActivity", "onStop(), finish activity started from panel");
            finish();
        }
    }
}
