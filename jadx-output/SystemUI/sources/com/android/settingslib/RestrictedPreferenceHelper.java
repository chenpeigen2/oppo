package com.android.settingslib;

import android.app.admin.DevicePolicyIdentifiers;
import android.app.admin.DevicePolicyManager;
import android.app.admin.DevicePolicyResourcesManager;
import android.app.admin.EnforcingAdmin;
import android.app.admin.SystemAuthority;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.RestrictedLockUtils;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class RestrictedPreferenceHelper {
    public final Context mContext;
    public boolean mDisabledByAdmin;
    public boolean mDisabledByEcm;
    public boolean mDisabledSummary;
    RestrictedLockUtils.EnforcedAdmin mEnforcedAdmin;
    public EnforcingAdmin mEnforcingAdmin;
    public final Preference mPreference;
    public Restriction mRestriction;
    public Intent mDisabledByEcmIntent = null;
    public final int uid = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Restriction {
        public final boolean mIsUserRestriction;
        public final String mRestriction;

        public Restriction(String str, boolean z) {
            this.mRestriction = str;
            this.mIsUserRestriction = z;
        }

        public String getDevicePolicyIdentifier() {
            boolean z = this.mIsUserRestriction;
            String str = this.mRestriction;
            return z ? DevicePolicyIdentifiers.getIdentifierForUserRestriction(str) : str;
        }

        public String getRestriction() {
            return this.mRestriction;
        }
    }

    public RestrictedPreferenceHelper(Context context, Preference preference, AttributeSet attributeSet, int i) {
        CharSequence text = null;
        this.mRestriction = null;
        boolean z = false;
        this.mDisabledSummary = false;
        this.mContext = context;
        this.mPreference = preference;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RestrictedPreference);
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
            if (typedValuePeekValue != null && typedValuePeekValue.type == 3) {
                int i2 = typedValuePeekValue.resourceId;
                text = i2 != 0 ? context.getText(i2) : typedValuePeekValue.string;
            }
            if (text == null) {
                return;
            }
            if (!RestrictedLockUtilsInternal.hasBaseUserRestriction(context, text.toString(), UserHandle.myUserId())) {
                this.mRestriction = new Restriction(text.toString(), true);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(0);
            if (typedValuePeekValue2 != null) {
                if (typedValuePeekValue2.type == 18 && typedValuePeekValue2.data != 0) {
                    z = true;
                }
                this.mDisabledSummary = z;
            }
        }
    }

    private String getDisabledByAdminSummaryString() {
        if (isRestrictionEnforcedByAdvancedProtection()) {
            return null;
        }
        DevicePolicyResourcesManager resources = ((DevicePolicyManager) this.mContext.getSystemService(DevicePolicyManager.class)).getResources();
        RestrictedPreferenceHelper$$ExternalSyntheticLambda0 restrictedPreferenceHelper$$ExternalSyntheticLambda0 = new RestrictedPreferenceHelper$$ExternalSyntheticLambda0();
        restrictedPreferenceHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return resources.getString("Settings.CONTROLLED_BY_ADMIN_SUMMARY", restrictedPreferenceHelper$$ExternalSyntheticLambda0);
    }

    private int getEcmTextResId() {
        Intent intent = this.mDisabledByEcmIntent;
        return (intent == null || !"phone_state".equals(intent.getStringExtra("android.intent.extra.REASON"))) ? R.string.disabled_by_app_ops_text : R.string.disabled_in_phone_call_text;
    }

    public final boolean isRestrictionEnforcedByAdvancedProtection() {
        EnforcingAdmin enforcingAdmin;
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin = this.mEnforcedAdmin;
        if (enforcedAdmin == null) {
            return false;
        }
        Context context = this.mContext;
        String str = enforcedAdmin.enforcedRestriction;
        int iMyUserId = UserHandle.myUserId();
        boolean z = RestrictedLockUtilsInternal.DEBUG;
        if (str == null || (enforcingAdmin = ((DevicePolicyManager) context.getSystemService(DevicePolicyManager.class)).getEnforcingAdmin(iMyUserId, str)) == null) {
            return false;
        }
        SystemAuthority authority = enforcingAdmin.getAuthority();
        return (authority instanceof SystemAuthority) && "android.security.advancedprotection".equals(authority.getSystemEntity());
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public final void onAttachedToHierarchy() {
        Restriction restriction = this.mRestriction;
        if (restriction == null || !restriction.mIsUserRestriction) {
            return;
        }
        String restriction2 = restriction.getRestriction();
        int iMyUserId = UserHandle.myUserId();
        Objects.requireNonNull(restriction2);
        setDisabledByAdmin(RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.mContext, restriction2, iMyUserId));
    }

    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        TextView textView;
        if (this.mDisabledByAdmin || this.mDisabledByEcm) {
            preferenceViewHolder.itemView.setEnabled(true);
        }
        if (!this.mDisabledSummary || (textView = (TextView) preferenceViewHolder.findViewById(android.R.id.summary)) == null) {
            return;
        }
        String disabledByAdminSummaryString = getDisabledByAdminSummaryString();
        if (this.mDisabledByAdmin && disabledByAdminSummaryString != null) {
            textView.setText(disabledByAdminSummaryString);
        } else if (this.mDisabledByEcm) {
            textView.setText(getEcmTextResId());
        } else if (TextUtils.equals(disabledByAdminSummaryString, textView.getText())) {
            textView.setText((CharSequence) null);
        }
    }

    public final boolean performClick() {
        if (this.mDisabledByAdmin) {
            RestrictedLockUtils.sendShowAdminSupportDetailsIntent(this.mContext, this.mEnforcedAdmin);
            return true;
        }
        if (!this.mDisabledByEcm) {
            return false;
        }
        this.mContext.startActivity(this.mDisabledByEcmIntent);
        return true;
    }

    public void setAdminPolicyRestriction(String str) {
        Objects.requireNonNull(str);
        Restriction restriction = new Restriction(str, false);
        this.mRestriction = restriction;
        setDisabledByAdmin(RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.mContext, restriction.getRestriction(), UserHandle.myUserId()));
    }

    @Deprecated
    public boolean setDisabledByAdmin(RestrictedLockUtils.EnforcedAdmin enforcedAdmin) {
        boolean z;
        RestrictedLockUtils.EnforcedAdmin enforcedAdmin2 = this.mEnforcedAdmin;
        this.mEnforcedAdmin = null;
        boolean z2 = true;
        if (enforcedAdmin != null) {
            RestrictedLockUtils.EnforcedAdmin enforcedAdmin3 = new RestrictedLockUtils.EnforcedAdmin();
            enforcedAdmin3.component = null;
            enforcedAdmin3.enforcedRestriction = null;
            enforcedAdmin3.user = null;
            enforcedAdmin3.component = enforcedAdmin.component;
            enforcedAdmin3.enforcedRestriction = enforcedAdmin.enforcedRestriction;
            enforcedAdmin3.user = enforcedAdmin.user;
            this.mEnforcedAdmin = enforcedAdmin3;
            z = enforcedAdmin2 == null || !enforcedAdmin2.equals(enforcedAdmin);
            z = true;
        } else {
            z = false;
        }
        if (this.mDisabledByAdmin != z) {
            this.mDisabledByAdmin = z;
        } else {
            z2 = z;
        }
        if (z2) {
            updateDisabledState();
        }
        return z2;
    }

    @Deprecated
    public boolean setDisabledByAppOps(boolean z) {
        if (this.mDisabledByEcm == z) {
            return false;
        }
        this.mDisabledByEcm = z;
        updateDisabledState();
        return true;
    }

    public boolean setDisabledByEcm(Intent intent) {
        boolean z = intent != null;
        if (this.mDisabledByEcm == z) {
            return false;
        }
        this.mDisabledByEcmIntent = intent;
        this.mDisabledByEcm = z;
        updateDisabledState();
        return true;
    }

    public boolean setDisabledByEnforcingAdmin(EnforcingAdmin enforcingAdmin) {
        boolean z = enforcingAdmin != null;
        boolean zEquals = Objects.equals(this.mEnforcingAdmin, enforcingAdmin);
        boolean z2 = this.mDisabledByAdmin != z;
        this.mEnforcingAdmin = enforcingAdmin;
        this.mDisabledByAdmin = z;
        boolean z3 = !zEquals || z2;
        if (z3) {
            updateDisabledState();
        }
        return z3;
    }

    public void setUserRestriction(String str) {
        Restriction restriction = (str == null || RestrictedLockUtilsInternal.hasBaseUserRestriction(this.mContext, str, UserHandle.myUserId())) ? null : new Restriction(str, true);
        this.mRestriction = restriction;
        setDisabledByAdmin(restriction != null ? RestrictedLockUtilsInternal.checkIfRestrictionEnforced(this.mContext, restriction.getRestriction(), UserHandle.myUserId()) : null);
    }

    public final void updateDisabledState() {
        boolean z = (this.mDisabledByAdmin || this.mDisabledByEcm) ? false : true;
        Preference preference = this.mPreference;
        if (!(preference instanceof RestrictedTopLevelPreference)) {
            preference.setEnabled(z);
        }
        if (preference instanceof PrimarySwitchPreference) {
            ((PrimarySwitchPreference) preference).setSwitchEnabled(z);
        }
        if (!this.mDisabledByAdmin) {
            if (this.mDisabledByEcm) {
                preference.setSummary(getEcmTextResId());
            }
        } else {
            String disabledByAdminSummaryString = getDisabledByAdminSummaryString();
            if (disabledByAdminSummaryString != null) {
                preference.setSummary(disabledByAdminSummaryString);
            }
        }
    }
}
