package com.coui.appcompat.card;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.coui.appcompat.tintimageview.COUITintUtil;
import com.support.card.R$styleable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUICardEntrancePreference extends COUIPressFeedbackJumpPreference {
    public static final Companion Companion = new Companion();
    public int cardType;
    public boolean showSummary;
    public boolean statusOn;
    private TextView summaryView;
    public int tintIcon;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public COUICardEntrancePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.cardType = 1;
        this.showSummary = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUICardEntrancePreference, i, i2);
        setCardType(typedArrayObtainStyledAttributes.getInteger(0, 1));
        setShowSummary(typedArrayObtainStyledAttributes.getBoolean(1, true));
        setTintIcon(typedArrayObtainStyledAttributes.getInteger(2, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final int getCardType() {
        return this.cardType;
    }

    public final boolean getShowSummary() {
        return this.showSummary;
    }

    public final boolean getStatusOn() {
        return this.statusOn;
    }

    public final int getTintIcon() {
        return this.tintIcon;
    }

    public final void initSummaryView(PreferenceViewHolder preferenceViewHolder) {
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.summary);
        this.summaryView = textView;
        if (textView != null) {
            textView.setForceDarkAllowed(false);
        }
        setSummaryStatus(this.statusOn);
    }

    @Override // com.coui.appcompat.card.COUIPressFeedbackJumpPreference, com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws ClassNotFoundException {
        Drawable drawable;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.itemView.setForceDarkAllowed(false);
        initSummaryView(preferenceViewHolder);
        int i = this.tintIcon;
        if (i == 2 || i == 1) {
            COUIThemeOverlay cOUIThemeOverlay = COUIThemeOverlay.getInstance();
            Context context = getContext();
            View viewFindViewById = preferenceViewHolder.findViewById(R.id.icon);
            ImageView imageView = viewFindViewById instanceof ImageView ? (ImageView) viewFindViewById : null;
            boolean z = this.tintIcon == 2;
            if (imageView == null) {
                cOUIThemeOverlay.getClass();
                return;
            }
            cOUIThemeOverlay.getClass();
            if (COUIThemeOverlay.isRejectTheme(context)) {
                return;
            }
            COUIThemeOverlay.getInstance().getClass();
            long cOUITheme = COUIThemeOverlay.getCOUITheme(context.getResources().getConfiguration());
            if (((cOUITheme <= 0 || (cOUITheme & 2147483647L) == 0) && !z) || (drawable = imageView.getDrawable()) == null) {
                return;
            }
            if (drawable instanceof LayerDrawable) {
                COUITintUtil.tintDrawable(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorPrimaryText), ((LayerDrawable) drawable).getDrawable(0));
            } else {
                drawable.mutate().setTint(COUIContextUtil.getAttrColor(context, com.android.systemui.R.attr.couiColorPrimaryText));
            }
            imageView.setForceDarkAllowed(false);
            imageView.setImageDrawable(drawable);
        }
    }

    public final void setCardType(int i) {
        int i2 = com.android.systemui.R.layout.coui_component_card_entrance_preference_type_small;
        if (i != 1 && i == 2) {
            i2 = com.android.systemui.R.layout.coui_component_card_entrance_preference_type_large;
        }
        setLayoutResource(i2);
        this.cardType = i;
        notifyChanged();
    }

    public final void setShowSummary(boolean z) {
        this.showSummary = z;
        notifyChanged();
    }

    public final void setStatusOn(boolean z) {
        this.statusOn = z;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void setSummary(CharSequence charSequence) {
        if (this.showSummary) {
            super.setSummary(charSequence);
        } else {
            setStatusText1(charSequence);
        }
    }

    @SuppressLint({"PrivateResource"})
    public final void setSummaryStatus(boolean z) {
        int attrColor = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorSecondNeutral, 0, getContext());
        int attrColor2 = COUIContextUtil.getAttrColor(com.android.systemui.R.attr.couiColorPrimaryText, 0, getContext());
        TextView textView = this.summaryView;
        if (textView != null) {
            if (z) {
                attrColor = attrColor2;
            }
            textView.setTextColor(attrColor);
        }
    }

    public final void setTintIcon(int i) {
        this.tintIcon = i;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void setSummary(int i) {
        setSummary(getContext().getString(i));
    }

    public final void setSummary(CharSequence charSequence, boolean z) {
        if (z) {
            super.setSummary(charSequence);
        } else {
            setSummary(charSequence);
        }
    }

    public COUICardEntrancePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public COUICardEntrancePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ COUICardEntrancePreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? com.android.systemui.R.attr.couiJumpPreferenceStyle : i, 0);
    }

    public COUICardEntrancePreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
