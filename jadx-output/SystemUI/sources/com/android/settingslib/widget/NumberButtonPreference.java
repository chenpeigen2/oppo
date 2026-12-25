package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class NumberButtonPreference extends Preference {
    public int btnContentDescription;
    private View.OnClickListener clickListener;
    public int count;

    public NumberButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setPersistent(false);
        setOrder(Integer.MAX_VALUE);
        setLayoutResource(R.layout.settingslib_number_button);
    }

    public final int getBtnContentDescription() {
        return this.btnContentDescription;
    }

    public final View.OnClickListener getClickListener() {
        return this.clickListener;
    }

    public final int getCount() {
        return this.count;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.itemView.setClickable(false);
        preferenceViewHolder.itemView.setFocusable(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_number_button);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this.clickListener);
            if (this.btnContentDescription != 0) {
                viewFindViewById.setContentDescription(viewFindViewById.getContext().getString(this.btnContentDescription, Integer.valueOf(this.count)));
            }
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.settingslib_number_title);
        TextView textView = viewFindViewById2 instanceof TextView ? (TextView) viewFindViewById2 : null;
        if (textView != null) {
            textView.setText(getTitle());
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.settingslib_number_count);
        TextView textView2 = viewFindViewById3 instanceof TextView ? (TextView) viewFindViewById3 : null;
        if (textView2 != null) {
            textView2.setText(String.valueOf(this.count));
        }
    }

    public final void setBtnContentDescription(int i) {
        this.btnContentDescription = i;
        notifyChanged();
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.clickListener = onClickListener;
    }

    public final void setCount(int i) {
        this.count = i;
        notifyChanged();
    }

    public NumberButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public NumberButtonPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ NumberButtonPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public NumberButtonPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
