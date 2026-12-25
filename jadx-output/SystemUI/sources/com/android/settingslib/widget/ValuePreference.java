package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.value.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ValuePreference extends Preference {
    public static final Companion Companion = new Companion();
    private String firstContentDescription;
    private OnValueClickListener onValueClickListener;
    public boolean secondaryContainerVisibility;
    private String secondaryContentDescription;
    private String secondarySummary;
    private String secondaryTitle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnValueClickListener {
    }

    public /* synthetic */ ValuePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public final String getFirstContentDescription() {
        return this.firstContentDescription;
    }

    public final OnValueClickListener getOnValueClickListener() {
        return null;
    }

    public final boolean getSecondaryContainerVisibility() {
        return this.secondaryContainerVisibility;
    }

    public final String getSecondaryContentDescription() {
        return this.secondaryContentDescription;
    }

    public final String getSecondarySummary() {
        return this.secondarySummary;
    }

    public final String getSecondaryTitle() {
        return this.secondaryTitle;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.itemView.setClickable(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.value_container_1);
        if (viewFindViewById != null) {
            viewFindViewById.setContentDescription(this.firstContentDescription);
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.value_container_2);
        if (viewFindViewById2 != null) {
            if (this.secondaryContainerVisibility) {
                viewFindViewById2.setVisibility(0);
                viewFindViewById2.setContentDescription(this.secondaryContentDescription);
            } else {
                viewFindViewById2.setVisibility(8);
            }
        }
        if (this.secondaryContainerVisibility) {
            View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.title2);
            TextView textView = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
            if (textView != null) {
                textView.setText(this.secondaryTitle);
            }
            View viewFindViewById4 = preferenceViewHolder.findViewById(R.id.summary2);
            TextView textView2 = viewFindViewById4 instanceof TextView ? (TextView) viewFindViewById4 : null;
            if (textView2 != null) {
                textView2.setText(this.secondarySummary);
            }
        }
    }

    public final void setFirstContentDescription(String str) {
        if (Intrinsics.areEqual(this.firstContentDescription, str)) {
            return;
        }
        this.firstContentDescription = str;
        notifyChanged();
    }

    public final void setOnValueClickListener(OnValueClickListener onValueClickListener) {
        if (Intrinsics.areEqual((Object) null, onValueClickListener)) {
            return;
        }
        notifyChanged();
    }

    public final void setSecondaryContainerVisibility(boolean z) {
        if (this.secondaryContainerVisibility != z) {
            this.secondaryContainerVisibility = z;
            notifyChanged();
        }
    }

    public final void setSecondaryContentDescription(String str) {
        if (Intrinsics.areEqual(this.secondaryContentDescription, str)) {
            return;
        }
        this.secondaryContentDescription = str;
        notifyChanged();
    }

    public final void setSecondarySummary(String str) {
        if (Intrinsics.areEqual(this.secondarySummary, str)) {
            return;
        }
        this.secondarySummary = str;
        notifyChanged();
    }

    public final void setSecondaryTitle(String str) {
        if (Intrinsics.areEqual(this.secondaryTitle, str)) {
            return;
        }
        this.secondaryTitle = str;
        notifyChanged();
    }

    public ValuePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public ValuePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public ValuePreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public ValuePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(R.layout.settingslib_expressive_value_preference);
    }
}
