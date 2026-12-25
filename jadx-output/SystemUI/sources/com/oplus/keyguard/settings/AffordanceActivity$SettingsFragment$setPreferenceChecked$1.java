package com.oplus.keyguard.settings;

import androidx.preference.Preference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.oplus.keyguard.settings.AffordanceActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AffordanceActivity$SettingsFragment$setPreferenceChecked$1 implements Runnable {
    public /* synthetic */ String $selectedKey;
    public /* synthetic */ AffordanceActivity.SettingsFragment this$0;

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.this$0.mAffordanceKeys) {
            Preference preferenceFindPreference = this.this$0.findPreference(str);
            COUIMarkPreference cOUIMarkPreference = preferenceFindPreference instanceof COUIMarkPreference ? (COUIMarkPreference) preferenceFindPreference : null;
            if (cOUIMarkPreference != null) {
                cOUIMarkPreference.setChecked(Intrinsics.areEqual(str, this.$selectedKey));
            }
        }
    }
}
