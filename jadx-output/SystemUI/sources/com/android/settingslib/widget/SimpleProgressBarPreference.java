package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SimpleProgressBarPreference extends Preference {
    public int progress;

    public /* synthetic */ SimpleProgressBarPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_progress);
        ProgressBar progressBar = viewFindViewById instanceof ProgressBar ? (ProgressBar) viewFindViewById : null;
        if (progressBar != null) {
            progressBar.setProgress(this.progress);
        }
    }

    public final void setProgress(int i) {
        this.progress = i;
    }

    public SimpleProgressBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public SimpleProgressBarPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public SimpleProgressBarPreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public SimpleProgressBarPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.settingslib_expressive_simple_progress_bar);
    }
}
