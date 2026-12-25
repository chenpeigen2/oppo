package com.android.settingslib;

import android.app.admin.EnforcingAdmin;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.annotation.Keep;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.widget.SettingsThemeHelper;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PrimarySwitchPreference extends RestrictedPreference {
    public boolean mChecked;
    public boolean mCheckedSet;
    public boolean mEnableSwitch;
    public CompoundButton mSwitch;

    public PrimarySwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mEnableSwitch = true;
    }

    @Keep
    public Boolean getCheckedState() {
        if (this.mCheckedSet) {
            return Boolean.valueOf(this.mChecked);
        }
        return null;
    }

    @Override // com.android.settingslib.widget.TwoTargetPreference
    public int getSecondTargetResId() {
        return SettingsThemeHelper.isExpressiveTheme(getContext()) ? R.layout.settingslib_expressive_preference_switch : R.layout.preference_widget_switch_compat;
    }

    public CompoundButton getSwitch() {
        return this.mSwitch;
    }

    public boolean isSwitchEnabled() {
        return this.mEnableSwitch;
    }

    @Override // com.android.settingslib.RestrictedPreference, com.android.settingslib.widget.TwoTargetPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.widget_frame);
        if (viewFindViewById instanceof LinearLayout) {
            ((LinearLayout) viewFindViewById).setGravity(8388629);
        }
        CompoundButton compoundButton = (CompoundButton) preferenceViewHolder.findViewById(R.id.switchWidget);
        this.mSwitch = compoundButton;
        if (compoundButton != null) {
            PrimarySwitchPreference$$ExternalSyntheticLambda0 primarySwitchPreference$$ExternalSyntheticLambda0 = new PrimarySwitchPreference$$ExternalSyntheticLambda0();
            primarySwitchPreference$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            compoundButton.setOnClickListener(primarySwitchPreference$$ExternalSyntheticLambda0);
            this.mSwitch.setOnTouchListener(new PrimarySwitchPreference$$ExternalSyntheticLambda1());
            this.mSwitch.setContentDescription(getTitle());
            this.mSwitch.setChecked(this.mChecked);
            this.mSwitch.setEnabled(this.mEnableSwitch);
            this.mSwitch.setFocusable(this.mEnableSwitch);
        }
    }

    public void setChecked(boolean z) {
        if (this.mChecked == z && this.mCheckedSet) {
            return;
        }
        this.mChecked = z;
        this.mCheckedSet = true;
        CompoundButton compoundButton = this.mSwitch;
        if (compoundButton != null) {
            compoundButton.setChecked(z);
        }
    }

    @Override // com.android.settingslib.RestrictedPreference
    @Deprecated
    public void setDisabledByAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        super.setDisabledByAdmin(enforcedAdmin);
        setSwitchEnabled(enforcedAdmin == null);
    }

    public void setSwitchEnabled(boolean z) {
        this.mEnableSwitch = z;
        CompoundButton compoundButton = this.mSwitch;
        if (compoundButton != null) {
            compoundButton.setEnabled(z);
        }
    }

    @Override // com.android.settingslib.widget.TwoTargetPreference
    public final boolean shouldHideSecondTarget() {
        return getSecondTargetResId() == 0;
    }

    public PrimarySwitchPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mEnableSwitch = true;
    }

    public PrimarySwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mEnableSwitch = true;
    }

    public PrimarySwitchPreference(Context context) {
        super(context);
        this.mEnableSwitch = true;
    }

    @Override // com.android.settingslib.RestrictedPreference
    public void setDisabledByAdmin(EnforcingAdmin enforcingAdmin) {
        super.setDisabledByAdmin(enforcingAdmin);
        setSwitchEnabled(enforcingAdmin == null);
    }
}
