package com.android.settingslib.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ZeroStatePreference extends Preference {
    public final int iconTint;
    public int layoutHeight;
    private Drawable tintedIcon;

    public ZeroStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        int color = context.getColor(R.color.settingslib_materialColorOnSurface);
        this.iconTint = color;
        this.layoutHeight = -2;
        setSelectable(false);
        setLayoutResource(com.android.settingslib.widget.preference.zerostate.R.layout.settingslib_expressive_preference_zerostate);
        Drawable icon = getIcon();
        if (icon != null) {
            Drawable drawableMutate = icon.mutate();
            drawableMutate.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            this.tintedIcon = drawableMutate;
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.itemView.setFocusable(false);
        preferenceViewHolder.itemView.setClickable(false);
        preferenceViewHolder.itemView.getLayoutParams().height = this.layoutHeight;
        View viewFindViewById = preferenceViewHolder.findViewById(android.R.id.icon);
        ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
        if (imageView != null) {
            Drawable icon = this.tintedIcon;
            if (icon == null) {
                icon = getIcon();
            }
            imageView.setImageDrawable(icon);
        }
    }

    @Override // androidx.preference.Preference
    public void setIcon(int i) {
        super.setIcon(i);
        Drawable icon = getIcon();
        if (icon != null) {
            Drawable drawableMutate = icon.mutate();
            drawableMutate.setColorFilter(new PorterDuffColorFilter(this.iconTint, PorterDuff.Mode.SRC_IN));
            this.tintedIcon = drawableMutate;
        }
    }

    public final void setScreenCentering(boolean z) {
        this.layoutHeight = z ? -1 : -2;
    }

    public ZeroStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public ZeroStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ ZeroStatePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public ZeroStatePreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
