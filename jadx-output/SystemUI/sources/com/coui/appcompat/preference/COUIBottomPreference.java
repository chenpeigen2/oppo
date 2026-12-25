package com.coui.appcompat.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.support.preference.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIBottomPreference extends Preference {
    public int mPlaceholderHeight;

    public COUIBottomPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutResource(R.layout.coui_preference_bottom);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.COUIBottomPreference, 0, 0);
        this.mPlaceholderHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, getContext().getResources().getDimensionPixelSize(R.dimen.support_preference_foot_preference_padding_bottom));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ViewGroup.LayoutParams layoutParams = preferenceViewHolder.itemView.getLayoutParams();
        int i = layoutParams.height;
        int i2 = this.mPlaceholderHeight;
        if (i != i2) {
            layoutParams.height = i2;
            preferenceViewHolder.itemView.setLayoutParams(layoutParams);
        }
    }

    public void setPlaceholderHeight(int i) {
        if (this.mPlaceholderHeight != i) {
            this.mPlaceholderHeight = i;
            notifyChanged();
        }
    }
}
