package com.android.settingslib.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.banner.R$styleable;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class BannerMessagePreference extends Preference {
    public BannerAnimationHelper mAnimationHelper;
    public AttentionLevel mAttentionLevel;
    public int mButtonOrientation;
    public final DismissButtonInfo mDismissButtonInfo;
    public CharSequence mHeader;
    public final ButtonInfo mNegativeButtonInfo;
    public final ButtonInfo mPositiveButtonInfo;
    public AnimationState mState;
    public CharSequence mSubtitle;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class AnimationState {
        public static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState ANIMATING_IN;
        public static final AnimationState ANIMATING_OUT;
        public static final AnimationState IDLE_HIDDEN;
        public static final AnimationState IDLE_VISIBLE;

        static {
            AnimationState animationState = new AnimationState("IDLE_VISIBLE", 0);
            IDLE_VISIBLE = animationState;
            AnimationState animationState2 = new AnimationState("IDLE_HIDDEN", 1);
            IDLE_HIDDEN = animationState2;
            AnimationState animationState3 = new AnimationState("ANIMATING_IN", 2);
            ANIMATING_IN = animationState3;
            AnimationState animationState4 = new AnimationState("ANIMATING_OUT", 3);
            ANIMATING_OUT = animationState4;
            $VALUES = new AnimationState[]{animationState, animationState2, animationState3, animationState4};
        }

        public static AnimationState valueOf(String str) {
            return (AnimationState) Enum.valueOf(AnimationState.class, str);
        }

        public static AnimationState[] values() {
            return (AnimationState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum AttentionLevel {
        HIGH(0, R.color.banner_background_attention_high, R.color.banner_accent_attention_high, R.color.settingslib_banner_button_background_high, R.color.settingslib_banner_filled_button_content_high),
        /* JADX INFO: Fake field, exist only in values array */
        MEDIUM(1, R.color.banner_background_attention_medium, R.color.banner_accent_attention_medium, R.color.settingslib_banner_button_background_medium, R.color.settingslib_banner_filled_button_content_medium),
        /* JADX INFO: Fake field, exist only in values array */
        LOW(2, R.color.banner_background_attention_low, R.color.banner_accent_attention_low, R.color.settingslib_banner_button_background_low, R.color.settingslib_banner_filled_button_content_low),
        NORMAL(3, R.color.banner_background_attention_normal, R.color.banner_accent_attention_normal, R.color.settingslib_banner_button_background_normal, R.color.settingslib_banner_filled_button_content_normal);

        private final int mAccentColorResId;
        private final int mAttrValue;
        private final int mBackgroundColorResId;
        private final int mButtonBackgroundColorResId;
        private final int mButtonContentColorResId;

        AttentionLevel(int i, int i2, int i3, int i4, int i5) {
            this.mAttrValue = i;
            this.mBackgroundColorResId = i2;
            this.mAccentColorResId = i3;
            this.mButtonBackgroundColorResId = i4;
            this.mButtonContentColorResId = i5;
        }

        public static AttentionLevel fromAttr(int i) {
            for (AttentionLevel attentionLevel : values()) {
                if (attentionLevel.mAttrValue == i) {
                    return attentionLevel;
                }
            }
            Path$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }

        public int getAccentColorResId() {
            return this.mAccentColorResId;
        }

        public int getBackgroundColorResId() {
            return this.mBackgroundColorResId;
        }

        public int getButtonBackgroundColorResId() {
            return this.mButtonBackgroundColorResId;
        }

        public int getButtonContentColorResId() {
            return this.mButtonContentColorResId;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ButtonInfo {
        public ColorStateList mBackgroundColor;
        public Button mButton;
        public int mColor;
        public View.OnClickListener mListener;
        public ColorStateList mStrokeColor;
        public CharSequence mText;
        public ColorStateList mTextColor;
        public boolean mIsVisible = true;
        public boolean mIsEnabled = true;

        public final void setUpButton() {
            Button button = this.mButton;
            if (button == null) {
                return;
            }
            button.setText(this.mText);
            this.mButton.setOnClickListener(this.mListener);
            this.mButton.setEnabled(this.mIsEnabled);
            Button button2 = this.mButton;
            MaterialButton materialButton = button2 instanceof MaterialButton ? (MaterialButton) button2 : null;
            if (materialButton == null || !SettingsThemeHelper.isExpressiveTheme(materialButton.getContext())) {
                this.mButton.setTextColor(this.mColor);
            } else {
                ColorStateList colorStateList = this.mBackgroundColor;
                if (colorStateList != null) {
                    materialButton.setBackgroundTintList(colorStateList);
                }
                ColorStateList colorStateList2 = this.mStrokeColor;
                if (colorStateList2 != null) {
                    materialButton.setStrokeColor(colorStateList2);
                }
                ColorStateList colorStateList3 = this.mTextColor;
                if (colorStateList3 != null) {
                    materialButton.setTextColor(colorStateList3);
                }
            }
            boolean zShouldBeVisible = shouldBeVisible();
            Button button3 = this.mButton;
            if (zShouldBeVisible) {
                button3.setVisibility(0);
            } else {
                button3.setVisibility(8);
            }
        }

        public final boolean shouldBeVisible() {
            return this.mIsVisible && !TextUtils.isEmpty(this.mText);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DismissButtonInfo {
        public ImageButton mButton;
        public boolean mIsVisible = true;
        public BannerMessagePreference$$ExternalSyntheticLambda3 mListener;
        public View.OnClickListener mUserCallback;
    }

    public BannerMessagePreference(Context context) {
        super(context);
        this.mState = AnimationState.IDLE_VISIBLE;
        this.mPositiveButtonInfo = new ButtonInfo();
        this.mNegativeButtonInfo = new ButtonInfo();
        this.mDismissButtonInfo = new DismissButtonInfo();
        this.mAttentionLevel = AttentionLevel.HIGH;
        init$1(context, null);
    }

    public final void init$1(Context context, AttributeSet attributeSet) {
        setSelectable(false);
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_banner_message : R.layout.settingslib_banner_message);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BannerMessagePreference);
            this.mAttentionLevel = AttentionLevel.fromAttr(typedArrayObtainStyledAttributes.getInt(0, 0));
            this.mSubtitle = typedArrayObtainStyledAttributes.getString(3);
            this.mHeader = typedArrayObtainStyledAttributes.getString(1);
            this.mButtonOrientation = typedArrayObtainStyledAttributes.getInt(2, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) throws Resources.NotFoundException {
        super.onBindViewHolder(preferenceViewHolder);
        Context context = getContext();
        Resources resources = context.getResources();
        TextView textView = (TextView) preferenceViewHolder.findViewById(R.id.banner_title);
        CharSequence title = getTitle();
        int i = 0;
        if (textView != null) {
            textView.setText(title);
            textView.setVisibility(title == null ? 8 : 0);
        }
        TextView textView2 = (TextView) preferenceViewHolder.findViewById(R.id.banner_summary);
        if (textView2 != null) {
            textView2.setText(getSummary());
            textView2.setVisibility(TextUtils.isEmpty(getSummary()) ? 8 : 0);
        }
        this.mPositiveButtonInfo.mButton = (Button) preferenceViewHolder.findViewById(R.id.banner_positive_btn);
        this.mNegativeButtonInfo.mButton = (Button) preferenceViewHolder.findViewById(R.id.banner_negative_btn);
        Resources.Theme theme = context.getTheme();
        int color = resources.getColor(this.mAttentionLevel.getAccentColorResId(), theme);
        ImageView imageView = (ImageView) preferenceViewHolder.findViewById(R.id.banner_icon);
        AttentionLevel attentionLevel = AttentionLevel.NORMAL;
        if (imageView != null) {
            Drawable icon = getIcon();
            if (icon == null && SettingsThemeHelper.isExpressiveTheme(context)) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                if (icon == null) {
                    icon = context.getDrawable(R.drawable.ic_warning);
                }
                imageView.setImageDrawable(icon);
                if (this.mAttentionLevel != attentionLevel && !SettingsThemeHelper.isExpressiveTheme(context)) {
                    imageView.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
                }
            }
        }
        int color2 = resources.getColor(this.mAttentionLevel.getBackgroundColorResId(), theme);
        ColorStateList colorStateList = resources.getColorStateList(this.mAttentionLevel.getButtonBackgroundColorResId(), theme);
        ColorStateList colorStateList2 = this.mAttentionLevel == attentionLevel ? resources.getColorStateList(R.color.settingslib_banner_outline_button_stroke_normal, theme) : colorStateList;
        ColorStateList colorStateList3 = resources.getColorStateList(this.mAttentionLevel.getButtonContentColorResId(), theme);
        ColorStateList colorStateList4 = this.mAttentionLevel == attentionLevel ? colorStateList : resources.getColorStateList(R.color.settingslib_banner_outline_button_content, theme);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.banner_background);
        if (viewFindViewById != null && !SettingsThemeHelper.isExpressiveTheme(context)) {
            viewFindViewById.getBackground().setTint(color2);
        }
        ButtonInfo buttonInfo = this.mPositiveButtonInfo;
        buttonInfo.mColor = color;
        ButtonInfo buttonInfo2 = this.mNegativeButtonInfo;
        buttonInfo2.mColor = color;
        buttonInfo.mBackgroundColor = colorStateList;
        buttonInfo.mTextColor = colorStateList3;
        buttonInfo2.mStrokeColor = colorStateList2;
        buttonInfo2.mTextColor = colorStateList4;
        this.mDismissButtonInfo.mButton = (ImageButton) preferenceViewHolder.findViewById(R.id.banner_dismiss_btn);
        DismissButtonInfo dismissButtonInfo = this.mDismissButtonInfo;
        ImageButton imageButton = dismissButtonInfo.mButton;
        if (imageButton != null) {
            imageButton.setOnClickListener(dismissButtonInfo.mListener);
            if (!dismissButtonInfo.mIsVisible || dismissButtonInfo.mListener == null) {
                dismissButtonInfo.mButton.setVisibility(8);
            } else {
                dismissButtonInfo.mButton.setVisibility(0);
            }
        }
        TextView textView3 = (TextView) preferenceViewHolder.findViewById(R.id.banner_subtitle);
        if (textView3 != null) {
            textView3.setText(this.mSubtitle);
            textView3.setVisibility(this.mSubtitle == null ? 8 : 0);
        }
        TextView textView4 = (TextView) preferenceViewHolder.findViewById(R.id.banner_header);
        if (textView4 != null) {
            textView4.setText(this.mHeader);
            textView4.setVisibility(TextUtils.isEmpty(this.mHeader) ? 8 : 0);
        }
        this.mPositiveButtonInfo.setUpButton();
        this.mNegativeButtonInfo.setUpButton();
        View viewFindViewById2 = preferenceViewHolder.findViewById(R.id.banner_buttons_frame);
        int i2 = 1;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility((this.mPositiveButtonInfo.shouldBeVisible() || this.mNegativeButtonInfo.shouldBeVisible()) ? 0 : 8);
            LinearLayout linearLayout = (LinearLayout) viewFindViewById2;
            if (this.mButtonOrientation != linearLayout.getOrientation()) {
                for (int childCount = linearLayout.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = linearLayout.getChildAt(childCount);
                    linearLayout.removeViewAt(childCount);
                    linearLayout.addView(childAt);
                }
                linearLayout.setOrientation(this.mButtonOrientation);
            }
        }
        View viewFindViewById3 = preferenceViewHolder.findViewById(R.id.banner_button_space);
        if (viewFindViewById3 != null) {
            if (this.mPositiveButtonInfo.shouldBeVisible() && this.mNegativeButtonInfo.shouldBeVisible()) {
                viewFindViewById3.setVisibility(0);
            } else {
                viewFindViewById3.setVisibility(8);
            }
        }
        ResolutionAnimator.resetBannerState(preferenceViewHolder);
        View viewFindViewById4 = preferenceViewHolder.findViewById(R.id.banner_background);
        View viewFindViewById5 = preferenceViewHolder.findViewById(R.id.banner_content);
        if (viewFindViewById4 == null || viewFindViewById5 == null) {
            return;
        }
        Object tag = viewFindViewById4.getTag();
        if (tag instanceof BannerAnimationHelper) {
            ((BannerAnimationHelper) tag).cancel();
        }
        BannerAnimationHelper bannerAnimationHelper = new BannerAnimationHelper(getContext(), viewFindViewById4, viewFindViewById5);
        this.mAnimationHelper = bannerAnimationHelper;
        viewFindViewById4.setTag(bannerAnimationHelper);
        int iOrdinal = this.mState.ordinal();
        if (iOrdinal == 2) {
            BannerAnimationHelper bannerAnimationHelper2 = this.mAnimationHelper;
            BannerMessagePreference$$ExternalSyntheticLambda1 bannerMessagePreference$$ExternalSyntheticLambda1 = new BannerMessagePreference$$ExternalSyntheticLambda1(i);
            bannerMessagePreference$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            bannerAnimationHelper2.animate(true, bannerMessagePreference$$ExternalSyntheticLambda1);
            return;
        }
        if (iOrdinal == 3) {
            viewFindViewById4.setVisibility(0);
            BannerAnimationHelper bannerAnimationHelper3 = this.mAnimationHelper;
            BannerMessagePreference$$ExternalSyntheticLambda1 bannerMessagePreference$$ExternalSyntheticLambda12 = new BannerMessagePreference$$ExternalSyntheticLambda1(i2);
            bannerMessagePreference$$ExternalSyntheticLambda12.f$0 = this;
            VarHandle.storeStoreFence();
            bannerAnimationHelper3.animate(false, bannerMessagePreference$$ExternalSyntheticLambda12);
            return;
        }
        viewFindViewById4.setVisibility(0);
        viewFindViewById5.setAlpha(1.0f);
        viewFindViewById5.setTranslationY(0.0f);
        viewFindViewById4.setScaleX(1.0f);
        ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -1;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        }
        viewFindViewById4.setLayoutParams(layoutParams);
    }

    @Override // androidx.preference.Preference
    public final void onDetached() {
        unregisterDependency();
        BannerAnimationHelper bannerAnimationHelper = this.mAnimationHelper;
        if (bannerAnimationHelper != null) {
            bannerAnimationHelper.cancel();
            this.mAnimationHelper = null;
        }
    }

    public BannerMessagePreference setAttentionLevel(AttentionLevel attentionLevel) {
        if (attentionLevel == this.mAttentionLevel) {
            return this;
        }
        this.mAttentionLevel = attentionLevel;
        notifyChanged();
        return this;
    }

    public BannerMessagePreference setButtonOrientation(int i) {
        if (SettingsThemeHelper.isExpressiveTheme(getContext()) && this.mButtonOrientation != i) {
            this.mButtonOrientation = i;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setDismissButtonOnClickListener(View.OnClickListener onClickListener) {
        DismissButtonInfo dismissButtonInfo = this.mDismissButtonInfo;
        if (onClickListener != dismissButtonInfo.mUserCallback) {
            dismissButtonInfo.mUserCallback = onClickListener;
            if (onClickListener != null) {
                BannerMessagePreference$$ExternalSyntheticLambda3 bannerMessagePreference$$ExternalSyntheticLambda3 = new BannerMessagePreference$$ExternalSyntheticLambda3();
                bannerMessagePreference$$ExternalSyntheticLambda3.f$0 = this;
                bannerMessagePreference$$ExternalSyntheticLambda3.f$2 = onClickListener;
                VarHandle.storeStoreFence();
                dismissButtonInfo.mListener = bannerMessagePreference$$ExternalSyntheticLambda3;
            } else {
                dismissButtonInfo.mListener = null;
            }
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setDismissButtonVisible(boolean z) {
        DismissButtonInfo dismissButtonInfo = this.mDismissButtonInfo;
        if (z != dismissButtonInfo.mIsVisible) {
            dismissButtonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setHeader(CharSequence charSequence) {
        if (SettingsThemeHelper.isExpressiveTheme(getContext()) && !TextUtils.equals(charSequence, this.mHeader)) {
            this.mHeader = charSequence;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setNegativeButtonEnabled(boolean z) {
        ButtonInfo buttonInfo = this.mNegativeButtonInfo;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setNegativeButtonOnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mNegativeButtonInfo;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setNegativeButtonText(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.mNegativeButtonInfo.mText)) {
            this.mNegativeButtonInfo.mText = charSequence;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setNegativeButtonVisible(boolean z) {
        ButtonInfo buttonInfo = this.mNegativeButtonInfo;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setPositiveButtonEnabled(boolean z) {
        ButtonInfo buttonInfo = this.mPositiveButtonInfo;
        if (z != buttonInfo.mIsEnabled) {
            buttonInfo.mIsEnabled = z;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setPositiveButtonOnClickListener(View.OnClickListener onClickListener) {
        ButtonInfo buttonInfo = this.mPositiveButtonInfo;
        if (onClickListener != buttonInfo.mListener) {
            buttonInfo.mListener = onClickListener;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setPositiveButtonText(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.mPositiveButtonInfo.mText)) {
            this.mPositiveButtonInfo.mText = charSequence;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setPositiveButtonVisible(boolean z) {
        ButtonInfo buttonInfo = this.mPositiveButtonInfo;
        if (z != buttonInfo.mIsVisible) {
            buttonInfo.mIsVisible = z;
            notifyChanged();
        }
        return this;
    }

    public BannerMessagePreference setSubtitle(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.mSubtitle)) {
            this.mSubtitle = charSequence;
            notifyChanged();
        }
        return this;
    }

    public final void signalCollapse(boolean z, Runnable runnable) {
        AnimationState animationState;
        AnimationState animationState2 = this.mState;
        AnimationState animationState3 = AnimationState.IDLE_HIDDEN;
        if (animationState2 == animationState3 || animationState2 == (animationState = AnimationState.ANIMATING_OUT)) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        BannerAnimationHelper bannerAnimationHelper = this.mAnimationHelper;
        if (bannerAnimationHelper == null || !this.mVisible) {
            this.mState = animationState3;
            setVisible(false);
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        this.mState = animationState;
        BannerMessagePreference$$ExternalSyntheticLambda0 bannerMessagePreference$$ExternalSyntheticLambda0 = new BannerMessagePreference$$ExternalSyntheticLambda0();
        bannerMessagePreference$$ExternalSyntheticLambda0.f$0 = this;
        bannerMessagePreference$$ExternalSyntheticLambda0.f$1 = z;
        bannerMessagePreference$$ExternalSyntheticLambda0.f$2 = runnable;
        VarHandle.storeStoreFence();
        bannerAnimationHelper.animate(false, bannerMessagePreference$$ExternalSyntheticLambda0);
    }

    public final void signalExpand() {
        AnimationState animationState = this.mState;
        AnimationState animationState2 = AnimationState.ANIMATING_IN;
        if (animationState == animationState2) {
            return;
        }
        if (animationState != AnimationState.IDLE_VISIBLE || this.mAnimationHelper == null) {
            this.mState = animationState2;
            setVisible(true);
        }
    }

    public BannerMessagePreference setSubtitle(int i) {
        return setSubtitle(getContext().getString(i));
    }

    public BannerMessagePreference setNegativeButtonText(int i) {
        return setNegativeButtonText(getContext().getString(i));
    }

    public BannerMessagePreference setPositiveButtonText(int i) {
        return setPositiveButtonText(getContext().getString(i));
    }

    public BannerMessagePreference setHeader(int i) {
        return setHeader(getContext().getString(i));
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mState = AnimationState.IDLE_VISIBLE;
        this.mPositiveButtonInfo = new ButtonInfo();
        this.mNegativeButtonInfo = new ButtonInfo();
        this.mDismissButtonInfo = new DismissButtonInfo();
        this.mAttentionLevel = AttentionLevel.HIGH;
        init$1(context, attributeSet);
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mState = AnimationState.IDLE_VISIBLE;
        this.mPositiveButtonInfo = new ButtonInfo();
        this.mNegativeButtonInfo = new ButtonInfo();
        this.mDismissButtonInfo = new DismissButtonInfo();
        this.mAttentionLevel = AttentionLevel.HIGH;
        init$1(context, attributeSet);
    }

    public BannerMessagePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mState = AnimationState.IDLE_VISIBLE;
        this.mPositiveButtonInfo = new ButtonInfo();
        this.mNegativeButtonInfo = new ButtonInfo();
        this.mDismissButtonInfo = new DismissButtonInfo();
        this.mAttentionLevel = AttentionLevel.HIGH;
        init$1(context, attributeSet);
    }
}
