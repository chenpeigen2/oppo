package com.android.settingslib.widget;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class UsageProgressBarPreference extends Preference {
    public CharSequence mBottomSummary;
    public CharSequence mBottomSummaryContentDescription;
    public ImageView mCustomImageView;
    public final Pattern mNumberPattern;
    public final int mPercent;
    public CharSequence mTotalSummary;
    public CharSequence mUsageSummary;

    public UsageProgressBarPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mNumberPattern = Pattern.compile("[\\d]*[\\٫.,]?[\\d]+");
        this.mPercent = -1;
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.preference_usage_progress_bar_expressive : R.layout.preference_usage_progress_bar);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.usage_summary);
        CharSequence charSequence = this.mUsageSummary;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = "";
        } else {
            Matcher matcher = this.mNumberPattern.matcher(charSequence);
            if (matcher.find()) {
                SpannableString spannableString = new SpannableString(charSequence);
                spannableString.setSpan(new TextAppearanceSpan(getContext(), R.style.TextAppearance_SettingsLib_DisplayLarge_Emphasized), matcher.start(), matcher.end(), 33);
                charSequence = spannableString;
            }
        }
        textView.setText(charSequence);
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.total_summary);
        CharSequence charSequence2 = this.mTotalSummary;
        if (charSequence2 != null) {
            textView2.setText(charSequence2);
        }
        TextView textView3 = (TextView) preferenceViewHolder.findViewById(R.id.bottom_summary);
        if (TextUtils.isEmpty(this.mBottomSummary)) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView3.setMovementMethod(LinkMovementMethod.getInstance());
            textView3.setText(this.mBottomSummary);
            if (!TextUtils.isEmpty(this.mBottomSummaryContentDescription)) {
                textView3.setContentDescription(this.mBottomSummaryContentDescription);
            }
        }
        ProgressBar progressBar = (ProgressBar) preferenceViewHolder.findViewById(android.R.id.progress);
        if (this.mPercent < 0) {
            progressBar.setIndeterminate(true);
        } else {
            progressBar.setIndeterminate(false);
            progressBar.setProgress(this.mPercent);
        }
        FrameLayout frameLayout = (FrameLayout) preferenceViewHolder.findViewById(R.id.custom_content);
        if (this.mCustomImageView == null) {
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
        } else {
            frameLayout.removeAllViews();
            frameLayout.addView(this.mCustomImageView);
            frameLayout.setVisibility(0);
        }
    }

    public void setBottomSummary(CharSequence charSequence) {
        if (TextUtils.equals(this.mBottomSummary, charSequence)) {
            return;
        }
        this.mBottomSummary = charSequence;
        notifyChanged();
    }

    public void setBottomSummaryContentDescription(CharSequence charSequence) {
        if (TextUtils.equals(this.mBottomSummaryContentDescription, charSequence)) {
            return;
        }
        this.mBottomSummaryContentDescription = charSequence;
        notifyChanged();
    }

    public <T extends ImageView> void setCustomContent(T t) {
        if (t == this.mCustomImageView) {
            return;
        }
        this.mCustomImageView = t;
        notifyChanged();
    }

    public void setTotalSummary(CharSequence charSequence) {
        if (TextUtils.equals(this.mTotalSummary, charSequence)) {
            return;
        }
        this.mTotalSummary = charSequence;
        notifyChanged();
    }

    public void setUsageSummary(CharSequence charSequence) {
        if (TextUtils.equals(this.mUsageSummary, charSequence)) {
            return;
        }
        this.mUsageSummary = charSequence;
        notifyChanged();
    }

    public UsageProgressBarPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNumberPattern = Pattern.compile("[\\d]*[\\٫.,]?[\\d]+");
        this.mPercent = -1;
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.preference_usage_progress_bar_expressive : R.layout.preference_usage_progress_bar);
    }

    public UsageProgressBarPreference(Context context) {
        this(context, null);
    }
}
