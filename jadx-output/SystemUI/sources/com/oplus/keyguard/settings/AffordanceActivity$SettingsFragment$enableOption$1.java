package com.oplus.keyguard.settings;

import android.util.Log;
import android.widget.ImageView;
import androidx.preference.Preference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.oplus.keyguard.settings.AffordanceActivity;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$enableOption$1 implements Runnable {
    public /* synthetic */ boolean $enable;
    public /* synthetic */ String $key;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AffordanceActivity.SettingsFragment this$0;

    public /* synthetic */ AffordanceActivity$SettingsFragment$enableOption$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                String str = this.$key;
                boolean z = this.$enable;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("disable option ", str, " enable ", z, "AffordanceActivity-->"));
                }
                Preference preferenceFindPreference = this.this$0.findPreference(this.$key);
                COUIMarkPreference cOUIMarkPreference = preferenceFindPreference instanceof COUIMarkPreference ? (COUIMarkPreference) preferenceFindPreference : null;
                if (cOUIMarkPreference != null) {
                    cOUIMarkPreference.setEnabled(this.$enable);
                }
                if (!this.$enable && this.this$0.mLeftKey.equals(this.$key)) {
                    this.this$0.setLeftSettingValue(PersonalityData.NONE_LIVE_CLOCK);
                    AffordanceActivity.SettingsFragment settingsFragment = this.this$0;
                    String str2 = settingsFragment.mLeftKey;
                    ImageView imageView = this.this$0.mLeftIcon;
                    settingsFragment.updateView(imageView != null ? imageView : null, str2);
                    break;
                }
                break;
            default:
                String str3 = this.$key;
                boolean z2 = this.$enable;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", KeyguardSettingProvider$$ExternalSyntheticOutline0.m("remove option ", str3, " visible ", z2, "AffordanceActivity-->"));
                }
                Preference preferenceFindPreference2 = this.this$0.findPreference(this.$key);
                COUIMarkPreference cOUIMarkPreference2 = preferenceFindPreference2 instanceof COUIMarkPreference ? (COUIMarkPreference) preferenceFindPreference2 : null;
                if (cOUIMarkPreference2 != null) {
                    cOUIMarkPreference2.setVisible(this.$enable);
                }
                if (!this.$enable && this.this$0.mLeftKey.equals(this.$key)) {
                    this.this$0.setLeftSettingValue(PersonalityData.NONE_LIVE_CLOCK);
                    AffordanceActivity.SettingsFragment settingsFragment2 = this.this$0;
                    String str4 = settingsFragment2.mLeftKey;
                    ImageView imageView2 = this.this$0.mLeftIcon;
                    settingsFragment2.updateView(imageView2 != null ? imageView2 : null, str4);
                    break;
                }
                break;
        }
    }
}
