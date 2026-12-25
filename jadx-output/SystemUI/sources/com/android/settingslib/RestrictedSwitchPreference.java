package com.android.settingslib;

import android.app.AppOpsManager;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.app.admin.EnforcingAdmin;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.SwitchPreferenceCompat;
import com.android.settingslib.RestrictedLockUtils;
import com.android.settingslib.widget.SettingsThemeHelper;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class RestrictedSwitchPreference extends SwitchPreferenceCompat implements RestrictedPreferenceHelperProvider {
    public final RestrictedPreferenceHelper mHelper;
    public int mIconSize;
    public final CharSequence mRestrictedSwitchSummary;
    public final boolean mUseAdditionalSummary;

    public RestrictedSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mUseAdditionalSummary = false;
        RestrictedPreferenceHelper restrictedPreferenceHelper = new RestrictedPreferenceHelper(context, this, attributeSet, 0);
        this.mHelper = restrictedPreferenceHelper;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RestrictedSwitchPreference);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
            if (typedValuePeekValue != null) {
                this.mUseAdditionalSummary = typedValuePeekValue.type == 18 && typedValuePeekValue.data != 0;
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(0);
            typedArrayObtainStyledAttributes.recycle();
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 3) {
                int i3 = typedValuePeekValue2.resourceId;
                if (i3 != 0) {
                    this.mRestrictedSwitchSummary = context.getText(i3);
                } else {
                    this.mRestrictedSwitchSummary = typedValuePeekValue2.string;
                }
            }
        }
        if (this.mUseAdditionalSummary) {
            setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.restricted_switch_preference_expressive : R.layout.restricted_switch_preference);
            restrictedPreferenceHelper.mDisabledSummary = false;
        }
    }

    private String getRestrictedSwitchSummary() {
        if (this.mHelper.isRestrictionEnforcedByAdvancedProtection()) {
            return null;
        }
        if (this.mChecked) {
            Context context = getContext();
            DevicePolicyResourcesManager resources = ((DevicePolicyManager) context.getSystemService(DevicePolicyManager.class)).getResources();
            RestrictedSwitchPreference$$ExternalSyntheticLambda0 restrictedSwitchPreference$$ExternalSyntheticLambda0 = new RestrictedSwitchPreference$$ExternalSyntheticLambda0();
            restrictedSwitchPreference$$ExternalSyntheticLambda0.f$0 = context;
            restrictedSwitchPreference$$ExternalSyntheticLambda0.f$1 = R.string.enabled_by_admin;
            VarHandle.storeStoreFence();
            return resources.getString("Settings.ENABLED_BY_ADMIN_SWITCH_SUMMARY", restrictedSwitchPreference$$ExternalSyntheticLambda0);
        }
        Context context2 = getContext();
        DevicePolicyResourcesManager resources2 = ((DevicePolicyManager) context2.getSystemService(DevicePolicyManager.class)).getResources();
        RestrictedSwitchPreference$$ExternalSyntheticLambda0 restrictedSwitchPreference$$ExternalSyntheticLambda02 = new RestrictedSwitchPreference$$ExternalSyntheticLambda0();
        restrictedSwitchPreference$$ExternalSyntheticLambda02.f$0 = context2;
        restrictedSwitchPreference$$ExternalSyntheticLambda02.f$1 = R.string.disabled_by_admin;
        VarHandle.storeStoreFence();
        return resources2.getString("Settings.DISABLED_BY_ADMIN_SWITCH_SUMMARY", restrictedSwitchPreference$$ExternalSyntheticLambda02);
    }

    @Deprecated
    private void setDisabledByAppOps(boolean z) {
        if (this.mHelper.setDisabledByAppOps(z)) {
            notifyChanged();
        }
    }

    @Deprecated
    public String getPackageName() {
        return null;
    }

    @Override // com.android.settingslib.RestrictedPreferenceHelperProvider
    public RestrictedPreferenceHelper getRestrictedPreferenceHelper() {
        return this.mHelper;
    }

    @Deprecated
    public int getUid() {
        RestrictedPreferenceHelper restrictedPreferenceHelper = this.mHelper;
        if (restrictedPreferenceHelper != null) {
            return restrictedPreferenceHelper.uid;
        }
        return -1;
    }

    @Override // androidx.preference.Preference
    public final void onAttachedToHierarchy(PreferenceManager preferenceManager) {
        this.mHelper.onAttachedToHierarchy();
        super.onAttachedToHierarchy(preferenceManager);
    }

    @Override // androidx.preference.SwitchPreferenceCompat, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.switchWidget);
        if (viewFindViewById != null) {
            viewFindViewById.getRootView().setFilterTouchesWhenObscured(true);
        }
        this.mHelper.onBindViewHolder(preferenceViewHolder);
        CharSequence restrictedSwitchSummary = this.mRestrictedSwitchSummary;
        if (restrictedSwitchSummary == null) {
            restrictedSwitchSummary = getRestrictedSwitchSummary();
        }
        ImageView imageView = (ImageView) preferenceViewHolder.itemView.findViewById(android.R.id.icon);
        if (this.mIconSize > 0) {
            int i = this.mIconSize;
            imageView.setLayoutParams(new LinearLayout.LayoutParams(i, i));
        }
        if (!this.mUseAdditionalSummary) {
            TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.summary);
            if (textView == null || !this.mHelper.mDisabledByAdmin || restrictedSwitchSummary == null) {
                return;
            }
            textView.setText(restrictedSwitchSummary);
            textView.setVisibility(0);
            return;
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.additional_summary);
        if (textView2 != null) {
            if (!this.mHelper.mDisabledByAdmin || restrictedSwitchSummary == null) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(restrictedSwitchSummary);
                textView2.setVisibility(0);
            }
        }
    }

    @Override // androidx.preference.Preference
    public final void performClick() {
        if (this.mHelper.performClick()) {
            return;
        }
        super.performClick();
    }

    public void setAppOps(AppOpsManager appOpsManager) {
    }

    @Deprecated
    public void setDisabledByAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        if (this.mHelper.setDisabledByAdmin(enforcedAdmin)) {
            notifyChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000f  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setEnabled(boolean r6) {
        /*
            r5 = this;
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Lf
            com.android.settingslib.RestrictedPreferenceHelper r2 = r5.mHelper
            boolean r3 = r2.mDisabledByAdmin
            if (r3 == 0) goto Lf
            r2.setDisabledByEnforcingAdmin(r1)
            r2 = r0
            goto L10
        Lf:
            r2 = 0
        L10:
            if (r6 == 0) goto L1c
            com.android.settingslib.RestrictedPreferenceHelper r3 = r5.mHelper
            boolean r4 = r3.mDisabledByEcm
            if (r4 == 0) goto L1c
            r3.setDisabledByEcm(r1)
            goto L1d
        L1c:
            r0 = r2
        L1d:
            if (r0 != 0) goto L22
            super.setEnabled(r6)
        L22:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.RestrictedSwitchPreference.setEnabled(boolean):void");
    }

    public void setIconSize(int i) {
        this.mIconSize = i;
    }

    @Override // androidx.preference.TwoStatePreference
    public final void syncSummaryView(View view) {
        RestrictedPreferenceHelper restrictedPreferenceHelper = this.mHelper;
        if (restrictedPreferenceHelper.mDisabledByAdmin || restrictedPreferenceHelper.mDisabledByEcm) {
            return;
        }
        super.syncSummaryView(view);
    }

    public void setDisabledByAdmin(EnforcingAdmin enforcingAdmin) {
        if (this.mHelper.setDisabledByEnforcingAdmin(enforcingAdmin)) {
            notifyChanged();
        }
    }

    public RestrictedSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public RestrictedSwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.switchPreferenceCompatStyle);
    }

    public RestrictedSwitchPreference(Context context) {
        this(context, null);
    }
}
