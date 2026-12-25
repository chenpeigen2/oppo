package com.oplus.flashback.settings.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.coui.appcompat.preference.COUIJumpPreference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SettingJumpPreference extends COUIJumpPreference {
    public boolean mShowNormalColor;
    public TextView mSummaryView;
    public int mTintIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CustomBindViewHolder {
    }

    public SettingJumpPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mShowNormalColor = true;
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public int getClickStyle() {
        return super.getClickStyle();
    }

    public String getHostActivityName() {
        return null;
    }

    @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        setTextColor(preferenceViewHolder);
        int i = this.mTintIcon;
        if (i == 2 || i == 1) {
        }
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setClickStyle(int i) {
        super.setClickStyle(i);
    }

    public void setCustomBindViewHolder(CustomBindViewHolder customBindViewHolder) {
        notifyChanged();
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setJump(Drawable drawable) {
        super.setJump(drawable);
    }

    public void setShowColorTintIcon(int i) {
        this.mTintIcon = i;
    }

    public void setShowNormalColor(boolean z) {
        TextView textView;
        this.mShowNormalColor = z;
        if (z || (textView = this.mSummaryView) == null) {
            return;
        }
        textView.setForceDarkAllowed(false);
        this.mSummaryView.setTextColor(getContext().getColor(!isEnabled() ? R.color.coui_preference_secondary_text_color_disabled : this.mShowNormalColor ? R.color.coui_preference_assignment_text_color : R.attr.couiColorSecondNeutral));
    }

    @Override // com.coui.appcompat.preference.COUIPreference
    public void setStatusText1(CharSequence charSequence) {
        super.setSummary(charSequence);
    }

    @Override // androidx.preference.Preference
    public void setSummary(int i) {
        throw null;
    }

    public void setTextColor(PreferenceViewHolder preferenceViewHolder) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(android.R.id.summary);
        this.mSummaryView = textView;
        if (textView != null) {
            textView.setForceDarkAllowed(false);
            this.mSummaryView.setTextColor(getContext().getColor(!isEnabled() ? R.color.coui_preference_secondary_text_color_disabled : this.mShowNormalColor ? R.color.coui_preference_assignment_text_color : R.attr.couiColorSecondNeutral));
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(android.R.id.title);
        if (textView2 != null) {
            textView2.setTextColor(getContext().getColor(isEnabled() ? R.color.coui_preference_title_color : R.color.coui_preference_title_color_disabled));
        }
    }

    public SettingJumpPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShowNormalColor = true;
    }

    public SettingJumpPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mShowNormalColor = true;
    }

    public SettingJumpPreference(Context context) {
        super(context);
        this.mShowNormalColor = true;
    }
}
