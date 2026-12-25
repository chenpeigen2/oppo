package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.intro.R;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IntroPreference extends Preference {
    public static final Companion Companion = new Companion();
    private View.OnClickListener hyperlinkListener;
    private IconType iconType;
    public boolean isCollapsable;
    private View.OnClickListener learnMoreListener;
    private CharSequence learnMoreText;
    public int minLines;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class IconType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconType[] $VALUES;
        public static final IconType APP_ICON;
        public static final IconType EXPRESSIVE_ICON;

        static {
            IconType iconType = new IconType("APP_ICON", 0);
            APP_ICON = iconType;
            IconType iconType2 = new IconType("EXPRESSIVE_ICON", 1);
            EXPRESSIVE_ICON = iconType2;
            IconType[] iconTypeArr = {iconType, iconType2};
            $VALUES = iconTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static IconType valueOf(String str) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }

        public static IconType[] values() {
            return (IconType[]) $VALUES.clone();
        }
    }

    public IntroPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.minLines = 1;
        IconType iconType = IconType.APP_ICON;
        this.iconType = iconType;
        setLayoutResource(R.layout.settingslib_expressive_preference_intro);
        setSelectable(false);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.IntroPreference, 0, 0);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IntroPreference_useExpressiveIcon, false);
            typedArrayObtainStyledAttributes.recycle();
            this.iconType = z ? IconType.EXPRESSIVE_ICON : iconType;
        }
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        int dimensionPixelSize;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.collapsable_summary);
        CollapsableTextView collapsableTextView = viewFindViewById instanceof CollapsableTextView ? (CollapsableTextView) viewFindViewById : null;
        if (collapsableTextView != null) {
            collapsableTextView.setCollapsable(this.isCollapsable);
            collapsableTextView.setMinLines(this.minLines);
            CharSequence summary = getSummary();
            collapsableTextView.setVisibility((summary == null || summary.length() == 0) ? 8 : 0);
            CharSequence summary2 = getSummary();
            if (summary2 != null) {
                collapsableTextView.setText(summary2.toString());
            }
            View.OnClickListener onClickListener = this.hyperlinkListener;
            if (onClickListener != null) {
                collapsableTextView.setHyperlinkListener(onClickListener);
            }
            View.OnClickListener onClickListener2 = this.learnMoreListener;
            if (onClickListener2 != null) {
                collapsableTextView.setLearnMoreText(this.learnMoreText);
                collapsableTextView.setLearnMoreAction(onClickListener2);
            }
        }
        View viewFindViewById2 = preferenceViewHolder.findViewById(android.R.id.icon);
        ImageView imageView = viewFindViewById2 instanceof ImageView ? (ImageView) viewFindViewById2 : null;
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.icon_background);
        ImageView imageView2 = viewFindViewById3 instanceof ImageView ? (ImageView) viewFindViewById3 : null;
        View viewFindViewById4 = preferenceViewHolder.findViewById(R.id.entity_header_bottom_spacer);
        if (viewFindViewById4 != null) {
            CharSequence summary3 = getSummary();
            viewFindViewById4.setVisibility((summary3 == null || summary3.length() == 0) ? 0 : 8);
        }
        if (getIcon() == null || imageView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iOrdinal = this.iconType.ordinal();
        if (iOrdinal == 0) {
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.settingslib_expressive_space_large3);
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            imageView.setImageTintList(ColorStateList.valueOf(getContext().getColor(com.android.systemui.R.color.settingslib_materialColorOnSecondaryContainer)));
            dimensionPixelSize = getContext().getResources().getDimensionPixelSize(com.android.systemui.R.dimen.settingslib_expressive_space_medium3);
        }
        if (layoutParams != null) {
            layoutParams.width = dimensionPixelSize;
        }
        if (layoutParams != null) {
            layoutParams.height = dimensionPixelSize;
        }
        imageView.setLayoutParams(layoutParams);
    }

    public final void setAppIcon(Drawable drawable) {
        if (!Intrinsics.areEqual(drawable, getIcon())) {
            this.iconType = IconType.APP_ICON;
            super.setIcon(drawable);
            return;
        }
        IconType iconType = this.iconType;
        IconType iconType2 = IconType.APP_ICON;
        if (iconType != iconType2) {
            this.iconType = iconType2;
            notifyChanged();
        }
    }

    public final void setCollapsable(boolean z) {
        this.isCollapsable = z;
        this.minLines = z ? 1 : 50;
        notifyChanged();
    }

    public final void setExpressiveIcon(Drawable drawable) {
        if (!Intrinsics.areEqual(drawable, getIcon())) {
            this.iconType = IconType.EXPRESSIVE_ICON;
            super.setIcon(drawable);
            return;
        }
        IconType iconType = this.iconType;
        IconType iconType2 = IconType.EXPRESSIVE_ICON;
        if (iconType != iconType2) {
            this.iconType = iconType2;
            notifyChanged();
        }
    }

    public final void setHyperlinkListener(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.hyperlinkListener, onClickListener)) {
            return;
        }
        this.hyperlinkListener = onClickListener;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    @Deprecated
    public void setIcon(Drawable drawable) {
        IconType iconType = IconType.APP_ICON;
        if (!Intrinsics.areEqual(drawable, getIcon())) {
            this.iconType = iconType;
            super.setIcon(drawable);
        } else if (this.iconType != iconType) {
            this.iconType = iconType;
            notifyChanged();
        }
    }

    public final void setLearnMoreAction(View.OnClickListener onClickListener) {
        if (Intrinsics.areEqual(this.learnMoreListener, onClickListener)) {
            return;
        }
        this.learnMoreListener = onClickListener;
        notifyChanged();
    }

    public final void setLearnMoreText(CharSequence charSequence) {
        if (TextUtils.equals(this.learnMoreText, charSequence)) {
            return;
        }
        this.learnMoreText = charSequence;
        notifyChanged();
    }

    public final void setMinLines(int i) {
        this.minLines = RangesKt___RangesKt.coerceIn(i, 1, 50);
        notifyChanged();
    }

    public final void setExpressiveIcon(int i) {
        Drawable drawable = getContext().getDrawable(i);
        if (drawable != null) {
            setExpressiveIcon(drawable);
        }
    }

    public IntroPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public IntroPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ IntroPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public IntroPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
