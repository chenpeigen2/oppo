package com.android.settingslib.widget;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.core.view.ViewGroupKt;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.oplus.systemui.volume.observer.VolumeSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class StatusBannerPreference extends Preference {
    private static final AnimationConstants AnimationConstants = new AnimationConstants();
    public boolean applyIconTint;
    private ImageView backgroundView;
    private BannerStatus buttonLevel;
    private String buttonText;
    private CircularProgressIndicator circularProgressIndicator;
    private IconState currentState;
    public boolean isAnimationPending;
    public boolean isButtonEnabled;
    public boolean isDefaultIcon;
    public boolean isFirstBind;
    private View.OnClickListener listener;
    public boolean playIconAnimationInLoop;
    private BannerStatus previousButtonLevel;
    private IconState previousState;
    public boolean shouldAnimate;
    public boolean showIconBackground;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationConstants {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BannerStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BannerStatus[] $VALUES;
        public static final BannerStatus GENERIC;
        public static final BannerStatus HIGH;
        public static final BannerStatus LOADING_DETERMINATE;
        public static final BannerStatus LOADING_INDETERMINATE;
        public static final BannerStatus LOW;
        public static final BannerStatus MEDIUM;
        public static final BannerStatus OFF;

        static {
            BannerStatus bannerStatus = new BannerStatus("GENERIC", 0);
            GENERIC = bannerStatus;
            BannerStatus bannerStatus2 = new BannerStatus("LOW", 1);
            LOW = bannerStatus2;
            BannerStatus bannerStatus3 = new BannerStatus("MEDIUM", 2);
            MEDIUM = bannerStatus3;
            BannerStatus bannerStatus4 = new BannerStatus("HIGH", 3);
            HIGH = bannerStatus4;
            BannerStatus bannerStatus5 = new BannerStatus("OFF", 4);
            OFF = bannerStatus5;
            BannerStatus bannerStatus6 = new BannerStatus("LOADING_DETERMINATE", 5);
            LOADING_DETERMINATE = bannerStatus6;
            BannerStatus bannerStatus7 = new BannerStatus("LOADING_INDETERMINATE", 6);
            LOADING_INDETERMINATE = bannerStatus7;
            BannerStatus[] bannerStatusArr = {bannerStatus, bannerStatus2, bannerStatus3, bannerStatus4, bannerStatus5, bannerStatus6, bannerStatus7};
            $VALUES = bannerStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bannerStatusArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static BannerStatus valueOf(String str) {
            return (BannerStatus) Enum.valueOf(BannerStatus.class, str);
        }

        public static BannerStatus[] values() {
            return (BannerStatus[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconState {
        private final Drawable icon;
        private final BannerStatus level;

        public IconState(Drawable drawable, BannerStatus bannerStatus) {
            this.icon = drawable;
            this.level = bannerStatus;
        }

        public final Drawable component1() {
            return this.icon;
        }

        public final BannerStatus component2() {
            return this.level;
        }

        public final IconState copy(Drawable drawable, BannerStatus bannerStatus) {
            return new IconState(drawable, bannerStatus);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof IconState)) {
                return false;
            }
            IconState iconState = (IconState) obj;
            return Intrinsics.areEqual(this.icon, iconState.icon) && this.level == iconState.level;
        }

        public final Drawable getIcon() {
            return this.icon;
        }

        public final BannerStatus getLevel() {
            return this.level;
        }

        public final int hashCode() {
            Drawable drawable = this.icon;
            return this.level.hashCode() + ((drawable == null ? 0 : drawable.hashCode()) * 31);
        }

        public String toString() {
            return "IconState(icon=" + this.icon + ", level=" + this.level + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewHolder {
        private final ImageView backgroundView;
        private final MaterialButton button;
        private final CircularProgressIndicator circularProgressIndicator;
        private final View iconFrame;
        private final ImageView iconView;
        private final View loadingIndicator;
        private final List<DynamicAnimation> runningAnimations = new ArrayList();

        public ViewHolder(View view) {
            this.iconFrame = view.findViewById(R.id.icon_frame);
            this.backgroundView = (ImageView) view.findViewById(com.android.settingslib.widget.preference.statusbanner.R.id.icon_background);
            this.iconView = (ImageView) view.findViewById(R.id.icon);
            this.circularProgressIndicator = (CircularProgressIndicator) view.findViewById(com.android.settingslib.widget.preference.statusbanner.R.id.progress_indicator);
            this.loadingIndicator = view.findViewById(com.android.settingslib.widget.preference.statusbanner.R.id.loading_indicator);
            this.button = (MaterialButton) view.findViewById(com.android.settingslib.widget.preference.statusbanner.R.id.status_banner_button);
        }

        public final void cleanup() {
            Iterator<T> it = this.runningAnimations.iterator();
            while (it.hasNext()) {
                ((DynamicAnimation) it.next()).cancel();
            }
            this.runningAnimations.clear();
            ViewParent parent = this.iconView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                for (View view : SequencesKt___SequencesKt.toList(ViewGroupKt.getChildren(viewGroup))) {
                    if ((view instanceof ImageView) && ((ImageView) view).getId() == -1) {
                        viewGroup.removeView(view);
                    }
                }
            }
            for (View view2 : CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new View[]{this.iconView, this.circularProgressIndicator, this.loadingIndicator})) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                view2.setAlpha(1.0f);
                view2.setVisibility(0);
            }
            Drawable drawable = this.iconView.getDrawable();
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                animatedVectorDrawable.stop();
                animatedVectorDrawable.clearAnimationCallbacks();
            }
            ImageView imageView = this.backgroundView;
            Drawable drawable2 = imageView != null ? imageView.getDrawable() : null;
            if (drawable2 instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable2 = (AnimatedVectorDrawable) drawable2;
                animatedVectorDrawable2.stop();
                animatedVectorDrawable2.clearAnimationCallbacks();
            }
        }

        public final ImageView getBackgroundView() {
            return this.backgroundView;
        }

        public final MaterialButton getButton() {
            return this.button;
        }

        public final CircularProgressIndicator getCircularProgressIndicator() {
            return this.circularProgressIndicator;
        }

        public final View getIconFrame() {
            return this.iconFrame;
        }

        public final ImageView getIconView() {
            return this.iconView;
        }

        public final View getLoadingIndicator() {
            return this.loadingIndicator;
        }

        public final void maybeStartIconAnimationOnBackgroundView(boolean z) {
            ImageView imageView = this.backgroundView;
            final Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof AnimatedVectorDrawable) {
                AnimatedVectorDrawable animatedVectorDrawable = (AnimatedVectorDrawable) drawable;
                animatedVectorDrawable.clearAnimationCallbacks();
                if (z) {
                    animatedVectorDrawable.registerAnimationCallback(new Animatable2.AnimationCallback() { // from class: com.android.settingslib.widget.StatusBannerPreference$ViewHolder$maybeStartIconAnimationOnBackgroundView$1
                        @Override // android.graphics.drawable.Animatable2.AnimationCallback
                        public final void onAnimationEnd(Drawable drawable2) {
                            Drawable drawable3 = this.this$0.getBackgroundView().getDrawable();
                            Drawable drawable4 = drawable;
                            if (drawable3 == drawable4) {
                                ((AnimatedVectorDrawable) drawable4).start();
                            }
                        }
                    });
                }
                animatedVectorDrawable.start();
            }
        }

        public final void trackAnimation(DynamicAnimation dynamicAnimation) {
            this.runningAnimations.add(dynamicAnimation);
        }
    }

    public StatusBannerPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.isDefaultIcon = true;
        BannerStatus bannerStatus = BannerStatus.GENERIC;
        this.currentState = new IconState(getIconDrawable(bannerStatus), bannerStatus);
        this.isFirstBind = true;
        this.applyIconTint = true;
        this.showIconBackground = true;
        this.buttonLevel = bannerStatus;
        this.isButtonEnabled = true;
        this.buttonText = "";
        setLayoutResource(com.android.settingslib.widget.preference.statusbanner.R.layout.settingslib_expressive_preference_statusbanner);
        initAttributes$2(context, attributeSet, i);
    }

    public static void animateTransition$default(StatusBannerPreference statusBannerPreference, View view, View view2, int i, int i2, ViewHolder viewHolder) {
        if (Intrinsics.areEqual(view, view2)) {
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        if (view2 != null) {
            view2.setAlpha(1.0f);
            view2.setScaleX(0.4f);
            view2.setScaleY(0.4f);
            view2.setVisibility(4);
        }
        if (view == null) {
            if (view2 != null) {
                startRevealAnimation(view2, viewHolder);
                return;
            }
            return;
        }
        view.setVisibility(0);
        if (view instanceof ImageView) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
            valueAnimatorOfObject.setDuration(48L);
            valueAnimatorOfObject.setInterpolator(new LinearInterpolator());
            StatusBannerPreference$animateTransition$2$1$1 statusBannerPreference$animateTransition$2$1$1 = new StatusBannerPreference$animateTransition$2$1$1();
            statusBannerPreference$animateTransition$2$1$1.$view = view;
            VarHandle.storeStoreFence();
            valueAnimatorOfObject.addUpdateListener(statusBannerPreference$animateTransition$2$1$1);
            valueAnimatorOfObject.start();
        }
        SpringAnimation springAnimation = new SpringAnimation(view, DynamicAnimation.SCALE_X, 0.0f);
        springAnimation.getSpring().setDampingRatio(0.7f);
        springAnimation.getSpring().setStiffness(800.0f);
        SpringAnimation springAnimation2 = new SpringAnimation(view, DynamicAnimation.SCALE_Y, 0.0f);
        springAnimation2.getSpring().setDampingRatio(0.7f);
        springAnimation2.getSpring().setStiffness(800.0f);
        viewHolder.trackAnimation(springAnimation);
        viewHolder.trackAnimation(springAnimation2);
        StatusBannerPreference$animateTransition$2$updateListener$1 statusBannerPreference$animateTransition$2$updateListener$1 = new StatusBannerPreference$animateTransition$2$updateListener$1();
        statusBannerPreference$animateTransition$2$updateListener$1.$view = view;
        statusBannerPreference$animateTransition$2$updateListener$1.$toView = view2;
        statusBannerPreference$animateTransition$2$updateListener$1.this$0 = statusBannerPreference;
        statusBannerPreference$animateTransition$2$updateListener$1.$views = viewHolder;
        VarHandle.storeStoreFence();
        springAnimation2.addUpdateListener(statusBannerPreference$animateTransition$2$updateListener$1);
        StatusBannerPreference$animateTransition$2$2 statusBannerPreference$animateTransition$2$2 = new StatusBannerPreference$animateTransition$2$2();
        statusBannerPreference$animateTransition$2$2.$view = view;
        VarHandle.storeStoreFence();
        springAnimation2.addEndListener(statusBannerPreference$animateTransition$2$2);
        springAnimation.start();
        springAnimation2.start();
    }

    private final void setupIconFrameVisibility(View view) {
        if (view != null) {
            view.setVisibility((this.currentState.getIcon() != null || this.currentState.getLevel() == BannerStatus.LOADING_DETERMINATE || this.currentState.getLevel() == BannerStatus.LOADING_INDETERMINATE) ? 0 : 8);
        }
    }

    public static void startRevealAnimation(View view, ViewHolder viewHolder) {
        view.setVisibility(0);
        SpringAnimation springAnimation = new SpringAnimation(view, DynamicAnimation.SCALE_X, 1.0f);
        springAnimation.getSpring().setDampingRatio(0.7f);
        springAnimation.getSpring().setStiffness(800.0f);
        SpringAnimation springAnimation2 = new SpringAnimation(view, DynamicAnimation.SCALE_Y, 1.0f);
        springAnimation2.getSpring().setDampingRatio(0.7f);
        springAnimation2.getSpring().setStiffness(800.0f);
        viewHolder.trackAnimation(springAnimation);
        viewHolder.trackAnimation(springAnimation2);
        springAnimation.start();
        springAnimation2.start();
    }

    public final boolean getApplyIconTint() {
        return this.applyIconTint;
    }

    public final int getBackgroundColor(BannerStatus bannerStatus) {
        int iOrdinal = bannerStatus.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? getContext().getColor(com.android.systemui.R.color.settingslib_materialColorPrimary) : getContext().getColor(com.android.settingslib.widget.preference.statusbanner.R.color.settingslib_expressive_color_status_level_off) : getContext().getColor(com.android.settingslib.widget.preference.statusbanner.R.color.settingslib_expressive_color_status_level_high) : getContext().getColor(com.android.settingslib.widget.preference.statusbanner.R.color.settingslib_expressive_color_status_level_medium) : getContext().getColor(com.android.settingslib.widget.preference.statusbanner.R.color.settingslib_expressive_color_status_level_low);
    }

    public final Drawable getBackgroundDrawable(BannerStatus bannerStatus) {
        if (!this.showIconBackground) {
            return null;
        }
        int iOrdinal = bannerStatus.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_background_generic) : getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_background_level_high) : getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_background_level_medium) : getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_background_level_low);
    }

    public final BannerStatus getButtonLevel() {
        return this.buttonLevel;
    }

    public final Drawable getIconDrawable(BannerStatus bannerStatus) {
        int iOrdinal = bannerStatus.ordinal();
        if (iOrdinal == 1) {
            return getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_icon_status_level_low);
        }
        if (iOrdinal == 2) {
            return getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_icon_status_level_medium);
        }
        if (iOrdinal == 3) {
            return getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_icon_status_level_high);
        }
        if (iOrdinal != 4) {
            return null;
        }
        return getContext().getDrawable(com.android.settingslib.widget.preference.statusbanner.R.drawable.settingslib_expressive_icon_status_level_off);
    }

    public final BannerStatus getIconLevel() {
        return this.currentState.getLevel();
    }

    public final boolean getPlayIconAnimationInLoop() {
        return this.playIconAnimationInLoop;
    }

    public final CircularProgressIndicator getProgressIndicator() {
        return this.circularProgressIndicator;
    }

    public final boolean getShowIconBackground() {
        return this.showIconBackground;
    }

    public final void initAttributes$2(Context context, AttributeSet attributeSet, int i) {
        BannerStatus bannerStatus;
        BannerStatus bannerStatus2;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.android.settingslib.widget.preference.statusbanner.R.styleable.StatusBanner, i, 0);
        switch (typedArrayObtainStyledAttributes.getInteger(com.android.settingslib.widget.preference.statusbanner.R.styleable.StatusBanner_iconLevel, 0)) {
            case 1:
                bannerStatus = BannerStatus.LOW;
                break;
            case 2:
                bannerStatus = BannerStatus.MEDIUM;
                break;
            case 3:
                bannerStatus = BannerStatus.HIGH;
                break;
            case 4:
                bannerStatus = BannerStatus.OFF;
                break;
            case 5:
                bannerStatus = BannerStatus.LOADING_DETERMINATE;
                break;
            case 6:
                bannerStatus = BannerStatus.LOADING_INDETERMINATE;
                break;
            default:
                bannerStatus = BannerStatus.GENERIC;
                break;
        }
        setIconAndStatusLevel(getIcon(), bannerStatus);
        switch (typedArrayObtainStyledAttributes.getInteger(com.android.settingslib.widget.preference.statusbanner.R.styleable.StatusBanner_buttonLevel, 0)) {
            case 1:
                bannerStatus2 = BannerStatus.LOW;
                break;
            case 2:
                bannerStatus2 = BannerStatus.MEDIUM;
                break;
            case 3:
                bannerStatus2 = BannerStatus.HIGH;
                break;
            case 4:
                bannerStatus2 = BannerStatus.OFF;
                break;
            case 5:
                bannerStatus2 = BannerStatus.LOADING_DETERMINATE;
                break;
            case 6:
                bannerStatus2 = BannerStatus.LOADING_INDETERMINATE;
                break;
            default:
                bannerStatus2 = BannerStatus.GENERIC;
                break;
        }
        setButtonLevel(bannerStatus2);
        String string = typedArrayObtainStyledAttributes.getString(com.android.settingslib.widget.preference.statusbanner.R.styleable.StatusBanner_buttonText);
        if (string == null) {
            string = "";
        }
        setButtonText(string);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        if (getOnPreferenceClickListener() == null) {
            preferenceViewHolder.itemView.setClickable(false);
        }
        Object tag = preferenceViewHolder.itemView.getTag();
        ViewHolder viewHolder = tag instanceof ViewHolder ? (ViewHolder) tag : null;
        if (viewHolder == null) {
            viewHolder = new ViewHolder(preferenceViewHolder.itemView);
            preferenceViewHolder.itemView.setTag(viewHolder);
        }
        ViewHolder viewHolder2 = viewHolder;
        viewHolder2.cleanup();
        this.backgroundView = viewHolder2.getBackgroundView();
        this.circularProgressIndicator = viewHolder2.getCircularProgressIndicator();
        setupIconFrameVisibility(viewHolder2.getIconFrame());
        if (Settings.Global.getFloat(getContext().getContentResolver(), VolumeSettingsValueProxy.SETTINGS_ANIMATION_SCALE, 1.0f) <= 0.0f || !this.shouldAnimate || this.isFirstBind) {
            setupDirectView(this.currentState, viewHolder2);
        } else {
            IconState iconState = this.previousState;
            if (iconState == null) {
                iconState = this.currentState;
            }
            IconState iconState2 = this.currentState;
            BannerStatus level = iconState.getLevel();
            ImageView iconView = viewHolder2.getIconView();
            CircularProgressIndicator circularProgressIndicator = viewHolder2.getCircularProgressIndicator();
            View loadingIndicator = viewHolder2.getLoadingIndicator();
            int iOrdinal = level.ordinal();
            ImageView imageView = iOrdinal != 5 ? iOrdinal != 6 ? iconView : loadingIndicator : circularProgressIndicator;
            BannerStatus level2 = iconState2.getLevel();
            ImageView iconView2 = viewHolder2.getIconView();
            CircularProgressIndicator circularProgressIndicator2 = viewHolder2.getCircularProgressIndicator();
            View loadingIndicator2 = viewHolder2.getLoadingIndicator();
            int iOrdinal2 = level2.ordinal();
            ImageView imageView2 = iOrdinal2 != 5 ? iOrdinal2 != 6 ? iconView2 : loadingIndicator2 : circularProgressIndicator2;
            int backgroundColor = getBackgroundColor(iconState.getLevel());
            int backgroundColor2 = getBackgroundColor(iconState2.getLevel());
            Drawable backgroundDrawable = getBackgroundDrawable(iconState.getLevel());
            Drawable backgroundDrawable2 = getBackgroundDrawable(iconState2.getLevel());
            if (backgroundDrawable == null || backgroundDrawable2 == null) {
                ImageView imageView3 = this.backgroundView;
                if (imageView3 != null) {
                    imageView3.setImageDrawable(backgroundDrawable2);
                }
            } else {
                TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{backgroundDrawable, backgroundDrawable2});
                ImageView imageView4 = this.backgroundView;
                if (imageView4 != null) {
                    imageView4.setImageDrawable(transitionDrawable);
                }
                transitionDrawable.startTransition(150);
            }
            viewHolder2.getIconView().setVisibility(8);
            CircularProgressIndicator circularProgressIndicator3 = viewHolder2.getCircularProgressIndicator();
            if (circularProgressIndicator3 != null) {
                circularProgressIndicator3.setVisibility(8);
            }
            View loadingIndicator3 = viewHolder2.getLoadingIndicator();
            if (loadingIndicator3 != null) {
                loadingIndicator3.setVisibility(8);
            }
            if (Intrinsics.areEqual(imageView, imageView2) && Intrinsics.areEqual(imageView, viewHolder2.getIconView())) {
                ViewParent parent = viewHolder2.getIconView().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null && iconState.getIcon() != null) {
                    ImageView imageView5 = new ImageView(getContext());
                    imageView5.setLayoutParams(viewHolder2.getIconView().getLayoutParams());
                    imageView5.setScaleType(viewHolder2.getIconView().getScaleType());
                    imageView5.setImageDrawable(iconState.getIcon());
                    imageView5.setId(-1);
                    viewGroup.addView(imageView5, viewGroup.indexOfChild(viewHolder2.getIconView()));
                    setIconDrawable(viewHolder2, iconState2.getIcon());
                    viewHolder2.maybeStartIconAnimationOnBackgroundView(this.playIconAnimationInLoop);
                    animateTransition$default(this, imageView5, viewHolder2.getIconView(), backgroundColor, backgroundColor2, viewHolder2);
                } else if (iconState.getLevel() == BannerStatus.GENERIC && this.isDefaultIcon) {
                    viewHolder2.getIconView().setImageDrawable(iconState2.getIcon());
                    imageView.setVisibility(0);
                    if (imageView2 != null) {
                        imageView2.setAlpha(1.0f);
                        imageView2.setScaleX(0.4f);
                        imageView2.setScaleY(0.4f);
                        imageView2.setVisibility(4);
                        startRevealAnimation(imageView2, viewHolder2);
                    }
                } else {
                    setupDirectView(iconState2, viewHolder2);
                }
            } else if (Intrinsics.areEqual(imageView, imageView2)) {
                setupDirectView(iconState2, viewHolder2);
            } else {
                if (Intrinsics.areEqual(imageView2, viewHolder2.getIconView())) {
                    setIconDrawable(viewHolder2, iconState2.getIcon());
                    viewHolder2.maybeStartIconAnimationOnBackgroundView(this.playIconAnimationInLoop);
                }
                if (Intrinsics.areEqual(imageView, viewHolder2.getIconView())) {
                    viewHolder2.getIconView().setImageDrawable(iconState.getIcon());
                }
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                animateTransition$default(this, imageView, imageView2, backgroundColor, backgroundColor2, viewHolder2);
                this = this;
            }
        }
        MaterialButton button = viewHolder2.getButton();
        BannerStatus bannerStatus = this.buttonLevel;
        if (button != null) {
            BannerStatus bannerStatus2 = this.previousButtonLevel;
            if (bannerStatus2 == null) {
                bannerStatus2 = bannerStatus;
            }
            BannerStatus bannerStatus3 = BannerStatus.OFF;
            if (bannerStatus2 == bannerStatus3) {
                bannerStatus2 = BannerStatus.GENERIC;
            }
            int backgroundColor3 = this.getBackgroundColor(bannerStatus2);
            if (bannerStatus == bannerStatus3) {
                bannerStatus = BannerStatus.GENERIC;
            }
            int backgroundColor4 = this.getBackgroundColor(bannerStatus);
            ColorStateList textColors = button.getTextColors();
            int colorForState = textColors.getColorForState(new int[]{R.attr.state_enabled}, textColors.getDefaultColor());
            button.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}, new int[]{-16842910}}, new int[]{colorForState, ColorUtils.setAlphaComponent(colorForState, 230)}));
            int[][] iArr = {new int[]{R.attr.state_enabled}, new int[]{-16842910}};
            if (!this.shouldAnimate || backgroundColor3 == backgroundColor4) {
                button.setBackgroundTintList(new ColorStateList(iArr, new int[]{backgroundColor4, ColorUtils.setAlphaComponent(backgroundColor4, 97)}));
            } else {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(backgroundColor3), Integer.valueOf(backgroundColor4));
                valueAnimatorOfObject.setDuration(150L);
                StatusBannerPreference$setupButton$1$1 statusBannerPreference$setupButton$1$1 = new StatusBannerPreference$setupButton$1$1();
                statusBannerPreference$setupButton$1$1.$this_apply = button;
                statusBannerPreference$setupButton$1$1.$backgroundStates = iArr;
                VarHandle.storeStoreFence();
                valueAnimatorOfObject.addUpdateListener(statusBannerPreference$setupButton$1$1);
                valueAnimatorOfObject.start();
            }
            button.setText(this.buttonText);
            button.setOnClickListener(this.listener);
            button.setVisibility(this.listener != null ? 0 : 8);
            button.setEnabled(this.isButtonEnabled);
        }
        this.isFirstBind = false;
        this.shouldAnimate = false;
        this.previousState = null;
        this.isAnimationPending = false;
        this.previousButtonLevel = null;
    }

    public final void setApplyIconTint(boolean z) {
        this.applyIconTint = z;
    }

    public final void setButtonEnabled(boolean z) {
        this.isButtonEnabled = z;
        notifyChanged();
    }

    public final void setButtonLevel(BannerStatus bannerStatus) {
        this.previousButtonLevel = this.buttonLevel;
        this.buttonLevel = bannerStatus;
        notifyChanged();
    }

    public final void setButtonOnClickListener(View.OnClickListener onClickListener) {
        this.listener = onClickListener;
        notifyChanged();
    }

    public final void setButtonText(int i) {
        setButtonText(getContext().getString(i));
    }

    @Override // androidx.preference.Preference
    public void setIcon(Drawable drawable) {
        boolean z = drawable == null;
        this.isDefaultIcon = z;
        if (z) {
            drawable = getIconDrawable(this.currentState.getLevel());
        }
        updateState(drawable, this.currentState.getLevel());
    }

    public final void setIconAndStatusLevel(Drawable drawable, BannerStatus bannerStatus) {
        boolean z = drawable == null;
        this.isDefaultIcon = z;
        if (z) {
            drawable = getIconDrawable(bannerStatus);
        }
        updateState(drawable, bannerStatus);
    }

    public final void setIconDrawable(ViewHolder viewHolder, Drawable drawable) {
        if (this.showIconBackground) {
            viewHolder.getIconView().setImageDrawable(drawable);
            return;
        }
        ImageView imageView = this.backgroundView;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        viewHolder.getIconView().setImageDrawable(null);
    }

    public final void setIconLevel(BannerStatus bannerStatus) {
        updateState(this.isDefaultIcon ? getIconDrawable(bannerStatus) : this.currentState.getIcon(), bannerStatus);
    }

    public final void setPlayIconAnimationInLoop(boolean z) {
        this.playIconAnimationInLoop = z;
    }

    public final void setShowIconBackground(boolean z) {
        this.showIconBackground = z;
    }

    public final void setupDirectView(IconState iconState, ViewHolder viewHolder) {
        BannerStatus level = iconState.getLevel();
        ImageView iconView = viewHolder.getIconView();
        CircularProgressIndicator circularProgressIndicator = viewHolder.getCircularProgressIndicator();
        View loadingIndicator = viewHolder.getLoadingIndicator();
        int iOrdinal = level.ordinal();
        if (iOrdinal == 5) {
            iconView = circularProgressIndicator;
        } else if (iOrdinal == 6) {
            iconView = loadingIndicator;
        }
        viewHolder.getIconView().setVisibility(Intrinsics.areEqual(iconView, viewHolder.getIconView()) ? 0 : 8);
        CircularProgressIndicator circularProgressIndicator2 = viewHolder.getCircularProgressIndicator();
        if (circularProgressIndicator2 != null) {
            circularProgressIndicator2.setVisibility(Intrinsics.areEqual(iconView, viewHolder.getCircularProgressIndicator()) ? 0 : 8);
        }
        View loadingIndicator2 = viewHolder.getLoadingIndicator();
        if (loadingIndicator2 != null) {
            loadingIndicator2.setVisibility(Intrinsics.areEqual(iconView, viewHolder.getLoadingIndicator()) ? 0 : 8);
        }
        ImageView imageView = this.backgroundView;
        if (imageView != null) {
            imageView.setImageDrawable(getBackgroundDrawable(iconState.getLevel()));
        }
        if (Intrinsics.areEqual(iconView, viewHolder.getIconView())) {
            setIconDrawable(viewHolder, iconState.getIcon());
            viewHolder.getIconView().setScaleX(1.0f);
            viewHolder.getIconView().setScaleY(1.0f);
            viewHolder.getIconView().setAlpha(1.0f);
            viewHolder.maybeStartIconAnimationOnBackgroundView(this.playIconAnimationInLoop);
        }
    }

    public final void updateState(Drawable drawable, BannerStatus bannerStatus) {
        Drawable.ConstantState constantState;
        Drawable drawableNewDrawable;
        Drawable drawableMutate = (drawable == null || (constantState = drawable.getConstantState()) == null || (drawableNewDrawable = constantState.newDrawable(getContext().getResources())) == null) ? null : drawableNewDrawable.mutate();
        if (!this.isDefaultIcon && this.applyIconTint && drawableMutate != null) {
            drawableMutate.setTintList(ColorStateList.valueOf(getBackgroundColor(bannerStatus)));
        }
        IconState iconState = new IconState(drawableMutate, bannerStatus);
        if (iconState.equals(this.currentState)) {
            return;
        }
        if (!this.isAnimationPending) {
            this.previousState = this.currentState;
        }
        this.currentState = iconState;
        if (!this.isFirstBind) {
            this.shouldAnimate = true;
            this.isAnimationPending = true;
        }
        notifyChanged();
    }

    private final void setButtonText(String str) {
        this.buttonText = str;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void setIcon(int i) {
        setIcon(i != 0 ? getContext().getDrawable(i) : null);
    }

    public StatusBannerPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public StatusBannerPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ StatusBannerPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public StatusBannerPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
