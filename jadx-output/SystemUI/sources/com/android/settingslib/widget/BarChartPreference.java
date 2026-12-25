package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class BarChartPreference extends Preference {
    public BarChartPreference(Context context) throws Resources.NotFoundException {
        super(context);
        init$10();
    }

    public final void init$10() throws Resources.NotFoundException {
        setSelectable(false);
        setLayoutResource(R.layout.settings_bar_chart);
        getContext().getResources().getDimensionPixelSize(R.dimen.settings_bar_view_max_height);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(true);
        preferenceViewHolder.setDividerAllowedBelow(true);
        throw null;
    }

    public void setBarViewInfos(BarViewInfo[] barViewInfoArr) {
        if (barViewInfoArr != null && barViewInfoArr.length > 4) {
            throw new IllegalStateException("We only support up to four bar views");
        }
        throw null;
    }

    public BarChartPreference(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        init$10();
    }

    public BarChartPreference(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        init$10();
    }

    public BarChartPreference(Context context, AttributeSet attributeSet, int i, int i2) throws Resources.NotFoundException {
        super(context, attributeSet, i, i2);
        init$10();
    }
}
