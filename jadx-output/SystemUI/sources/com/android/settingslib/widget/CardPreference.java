package com.android.settingslib.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class CardPreference extends Preference {
    private Function1 action;
    private Drawable actionIcon;
    private CharSequence actionIconContentDescription;

    public /* synthetic */ CardPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.icon1);
        imageView.setVisibility(this.actionIcon != null ? 0 : 8);
        imageView.setImageDrawable(this.actionIcon);
        imageView.setContentDescription(this.actionIconContentDescription);
        CardPreference$onBindViewHolder$1$1 cardPreference$onBindViewHolder$1$1 = new CardPreference$onBindViewHolder$1$1();
        cardPreference$onBindViewHolder$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        imageView.setOnClickListener(cardPreference$onBindViewHolder$1$1);
        imageView.setClickable(this.action != null);
    }

    public final void setAdditionalAction(int i, CharSequence charSequence, Function1 function1) {
        setAdditionalAction(getContext().getDrawable(i), charSequence, function1);
    }

    public final void setAdditionalAction(Drawable drawable, CharSequence charSequence, Function1 function1) {
        this.actionIcon = drawable;
        this.actionIconContentDescription = charSequence;
        this.action = function1;
        notifyChanged();
    }

    public CardPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public CardPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public CardPreference(Context context) {
        this(context, null, 0, 14, 0);
    }

    public CardPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setLayoutResource(com.android.settingslib.widget.preference.card.R.layout.settingslib_expressive_preference_card);
    }
}
