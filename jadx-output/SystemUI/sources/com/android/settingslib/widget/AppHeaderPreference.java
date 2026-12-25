package com.android.settingslib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AppHeaderPreference extends Preference {
    public boolean mIsInstantApp;
    public CharSequence mSecondSummary;

    public AppHeaderPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.app_header_preference);
        setSelectable(false);
        setIsInstantApp(false);
    }

    public boolean getIsInstantApp() {
        return this.mIsInstantApp;
    }

    public CharSequence getSecondSummary() {
        return this.mSecondSummary;
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.install_type);
        if (textView != null) {
            if (this.mIsInstantApp) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.second_summary);
        if (textView2 != null) {
            if (TextUtils.isEmpty(this.mSecondSummary)) {
                textView2.setVisibility(8);
            } else {
                textView2.setText(this.mSecondSummary);
                textView2.setVisibility(0);
            }
        }
    }

    public void setIsInstantApp(boolean z) {
        if (this.mIsInstantApp != z) {
            this.mIsInstantApp = z;
            notifyChanged();
        }
    }

    public void setSecondSummary(CharSequence charSequence) {
        if (TextUtils.equals(this.mSecondSummary, charSequence)) {
            return;
        }
        this.mSecondSummary = charSequence;
        notifyChanged();
    }

    public void setSecondSummary(int i) {
        setSecondSummary(getContext().getString(i));
    }

    public AppHeaderPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setLayoutResource(R.layout.app_header_preference);
        setSelectable(false);
        setIsInstantApp(false);
    }

    public AppHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutResource(R.layout.app_header_preference);
        setSelectable(false);
        setIsInstantApp(false);
    }

    public AppHeaderPreference(Context context) {
        super(context);
        setLayoutResource(R.layout.app_header_preference);
        setSelectable(false);
        setIsInstantApp(false);
    }
}
