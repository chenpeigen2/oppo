package com.android.settingslib;

import android.content.Context;
import androidx.preference.DropDownPreference;
import androidx.preference.PreferenceViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class RestrictedDropDownPreference extends DropDownPreference implements RestrictedPreferenceHelperProvider {
    public final RestrictedPreferenceHelper mHelper;

    public RestrictedDropDownPreference(Context context) {
        super(context);
        this.mHelper = new RestrictedPreferenceHelper(context, this, null, 0);
    }

    @Override // com.android.settingslib.RestrictedPreferenceHelperProvider
    public RestrictedPreferenceHelper getRestrictedPreferenceHelper() {
        return this.mHelper;
    }

    @Override // androidx.preference.DropDownPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.mHelper.onBindViewHolder(preferenceViewHolder);
    }

    @Override // androidx.preference.Preference
    public final void performClick() {
        if (this.mHelper.performClick()) {
            return;
        }
        super.performClick();
    }

    @Override // androidx.preference.Preference
    public void setEnabled(boolean z) {
        if (z) {
            RestrictedPreferenceHelper restrictedPreferenceHelper = this.mHelper;
            if (restrictedPreferenceHelper.mDisabledByEcm) {
                restrictedPreferenceHelper.setDisabledByEcm(null);
                return;
            }
        }
        super.setEnabled(z);
    }
}
