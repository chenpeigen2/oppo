package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class TwoTargetPreference extends Preference {
    public int mIconSize;
    public int mMediumIconSize;
    public int mSmallIconSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoTargetPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        applyExpressivePreferenceThemeOverlay(context);
        init$10(context);
    }

    public static void applyExpressivePreferenceThemeOverlay(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{R.attr.expressiveTwoTargetPreferenceTheme});
        if (typedArrayObtainStyledAttributes.getResourceId(0, 0) == 0) {
            context.getTheme().applyStyle(R.style.ThemeOverlay_ExpressiveTwoTargetPreference, false);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public int getSecondTargetResId() {
        return 0;
    }

    public final void init$10(Context context) {
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_preference_two_target : R.layout.preference_two_target);
        this.mSmallIconSize = context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_small_icon_size);
        this.mMediumIconSize = context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_medium_icon_size);
        int secondTargetResId = getSecondTargetResId();
        if (secondTargetResId != 0) {
            setWidgetLayoutResource(secondTargetResId);
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        ImageView imageView = (ImageView) preferenceViewHolder.itemView.findViewById(android.R.id.icon);
        int i = this.mIconSize;
        if (i == 1) {
            int i2 = this.mMediumIconSize;
            imageView.setLayoutParams(new LinearLayout.LayoutParams(i2, i2));
        } else if (i == 2) {
            int i3 = this.mSmallIconSize;
            imageView.setLayoutParams(new LinearLayout.LayoutParams(i3, i3));
        }
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.two_target_divider);
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.widget_frame);
        boolean zShouldHideSecondTarget = shouldHideSecondTarget();
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(zShouldHideSecondTarget ? 8 : 0);
        }
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(zShouldHideSecondTarget ? 8 : 0);
        }
    }

    public void setIconSize(int i) {
        this.mIconSize = i;
    }

    public boolean shouldHideSecondTarget() {
        return getSecondTargetResId() == 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoTargetPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        applyExpressivePreferenceThemeOverlay(context);
        init$10(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoTargetPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        applyExpressivePreferenceThemeOverlay(context);
        init$10(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoTargetPreference(Context context) {
        super(context);
        applyExpressivePreferenceThemeOverlay(context);
        init$10(context);
    }
}
