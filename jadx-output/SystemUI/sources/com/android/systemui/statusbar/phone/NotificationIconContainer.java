package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Icon;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.ArrayMap;
import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.settingslib.Utils;
import com.android.systemui.R;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class NotificationIconContainer extends ViewGroup {
    public static final AnimationProperties ADD_ICON_PROPERTIES;
    public static final AnimationProperties ALPHA_PROPERTY;
    public static final AnimationProperties DOT_ANIMATION_PROPERTIES;
    public static final AnimationProperties ICON_ANIMATION_PROPERTIES;
    public static final AnonymousClass3 sTempProperties;
    public final int[] mAbsolutePosition;
    public int mActualLayoutWidth;
    public float mActualPaddingEnd;
    public float mActualPaddingStart;
    public int mAddAnimationStartIndex;
    public boolean mAnimationsEnabled;
    public int mCannedAnimationStartIndex;
    public boolean mChangingViewPositions;
    public boolean mDisableAnimationForShade;
    public Function mExtraViewStateProcessor;
    public int mFirstOverflowIndex;
    public IconState mFirstVisibleIconState;
    public int mIconSize;
    public final HashMap mIconStates;
    public boolean mIsShowingOverflowDot;
    public boolean mIsStaticLayout;
    public String mLogTag;
    public int mMaxIcons;
    public boolean mOverrideIconColor;
    public ArrayMap mReplacingIcons;
    public int mThemedTextColorPrimary;
    public int mThemedTextColorPrimaryInverse;
    public boolean mUseIncreasedIconScale;
    public boolean mUseInverseOverrideIconColor;
    public float mVisualOverflowStart;
    public boolean mWasOverflowForced;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$1, reason: invalid class name */
    public final class AnonymousClass1 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$4, reason: invalid class name */
    public final class AnonymousClass4 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$5, reason: invalid class name */
    public final class AnonymousClass5 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class IconState extends ViewState {
        public float clampedAppearAmount;
        public float iconAppearAmount;
        public boolean justAdded;
        public boolean justReplaced;
        public final NotificationIconContainer$IconState$$ExternalSyntheticLambda0 mCannedAnimationEndListener;
        public final View mView;
        public boolean needsCannedAnimation;
        public boolean noAnimations;
        public int visibleState;

        public IconState(View view) {
            super(false);
            this.iconAppearAmount = 1.0f;
            this.clampedAppearAmount = 1.0f;
            this.justAdded = true;
            this.mView = view;
            NotificationIconContainer$IconState$$ExternalSyntheticLambda0 notificationIconContainer$IconState$$ExternalSyntheticLambda0 = new NotificationIconContainer$IconState$$ExternalSyntheticLambda0();
            notificationIconContainer$IconState$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mCannedAnimationEndListener = notificationIconContainer$IconState$$ExternalSyntheticLambda0;
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            boolean z;
            AnimationProperties animationProperties;
            if (view instanceof StatusBarIconView) {
                StatusBarIconView statusBarIconView = (StatusBarIconView) view;
                boolean z2 = (this.visibleState == 2 && statusBarIconView.getVisibleState() == 1) || (this.visibleState == 1 && statusBarIconView.getVisibleState() == 2);
                AnimationProperties animationProperties2 = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                NotificationIconContainer notificationIconContainer = NotificationIconContainer.this;
                boolean z3 = (notificationIconContainer.mDisableAnimationForShade || !notificationIconContainer.mAnimationsEnabled || this.noAnimations || z2) ? false : true;
                if (z3) {
                    if (this.justAdded || this.justReplaced) {
                        super.applyToView(statusBarIconView);
                        if (this.justAdded && this.iconAppearAmount != 0.0f) {
                            statusBarIconView.setAlpha(0.0f);
                            statusBarIconView.setVisibleState(2, false, null);
                            animationProperties = NotificationIconContainer.ADD_ICON_PROPERTIES;
                            z = true;
                        }
                        z = false;
                        animationProperties = null;
                    } else {
                        if (this.visibleState != statusBarIconView.getVisibleState()) {
                            animationProperties = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                            z = true;
                        }
                        z = false;
                        animationProperties = null;
                    }
                    if (!z && notificationIconContainer.mAddAnimationStartIndex >= 0 && notificationIconContainer.indexOfChild(view) >= notificationIconContainer.mAddAnimationStartIndex && (statusBarIconView.getVisibleState() != 2 || this.visibleState != 2)) {
                        animationProperties = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                        z = true;
                    }
                    if (this.needsCannedAnimation) {
                        AnimationProperties animationProperties3 = NotificationIconContainer.sTempProperties;
                        AnimationFilter animationFilter = animationProperties3.getAnimationFilter();
                        animationFilter.reset();
                        AnimationProperties animationProperties4 = NotificationIconContainer.ICON_ANIMATION_PROPERTIES;
                        animationFilter.combineFilter(animationProperties4.getAnimationFilter());
                        animationProperties3.mInterpolatorMap = null;
                        android.util.ArrayMap arrayMap = animationProperties4.mInterpolatorMap;
                        if (arrayMap != null) {
                            animationProperties3.mInterpolatorMap = new android.util.ArrayMap();
                            animationProperties3.mInterpolatorMap.putAll(arrayMap);
                        }
                        animationProperties3.setCustomInterpolator(View.TRANSLATION_Y, statusBarIconView.mShowsConversation ? Interpolators.ICON_OVERSHOT_LESS : Interpolators.ICON_OVERSHOT);
                        animationProperties3.setAnimationEndAction(this.mCannedAnimationEndListener);
                        if (animationProperties != null) {
                            animationFilter.combineFilter(animationProperties.getAnimationFilter());
                            android.util.ArrayMap arrayMap2 = animationProperties.mInterpolatorMap;
                            if (arrayMap2 != null) {
                                if (animationProperties3.mInterpolatorMap == null) {
                                    animationProperties3.mInterpolatorMap = new android.util.ArrayMap();
                                }
                                animationProperties3.mInterpolatorMap.putAll(arrayMap2);
                            }
                        }
                        animationProperties3.setDuration(100L);
                        notificationIconContainer.mCannedAnimationStartIndex = notificationIconContainer.indexOfChild(view);
                        animationProperties = animationProperties3;
                        z = true;
                    }
                    if (!z && notificationIconContainer.mCannedAnimationStartIndex >= 0 && notificationIconContainer.indexOfChild(view) > notificationIconContainer.mCannedAnimationStartIndex && (statusBarIconView.getVisibleState() != 2 || this.visibleState != 2)) {
                        animationProperties = NotificationIconContainer.sTempProperties;
                        AnimationFilter animationFilter2 = animationProperties.getAnimationFilter();
                        animationFilter2.reset();
                        animationFilter2.animateX = true;
                        animationProperties.mInterpolatorMap = null;
                        animationProperties.setDuration(100L);
                        z = true;
                    }
                    if (!z && this.visibleState != 2 && statusBarIconView.getAlpha() != getAlpha()) {
                        animationProperties = NotificationIconContainer.ALPHA_PROPERTY;
                        z = true;
                    }
                } else {
                    z = false;
                    animationProperties = null;
                }
                statusBarIconView.setVisibleState(this.visibleState, z3, null);
                if (notificationIconContainer.mOverrideIconColor) {
                    statusBarIconView.setIconColor(notificationIconContainer.mUseInverseOverrideIconColor ? notificationIconContainer.mThemedTextColorPrimaryInverse : notificationIconContainer.mThemedTextColorPrimary, this.needsCannedAnimation && z3);
                }
                if (z) {
                    animateTo(statusBarIconView, animationProperties);
                } else {
                    super.applyToView(view);
                }
                NotificationIconContainer.sTempProperties.setAnimationEndAction(null);
            }
            this.justAdded = false;
            this.justReplaced = false;
            this.needsCannedAnimation = false;
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void initFrom(View view) {
            super.initFrom(view);
            if (view instanceof StatusBarIconView) {
                ((StatusBarIconView) view).getStaticDrawableColor();
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateX = true;
        anonymousClass1.mAnimationFilter = animationFilter;
        VarHandle.storeStoreFence();
        DOT_ANIMATION_PROPERTIES = anonymousClass1.setDuration(200L);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        AnimationFilter animationFilter2 = new AnimationFilter();
        animationFilter2.animateX = true;
        animationFilter2.animateY = true;
        animationFilter2.animateAlpha = true;
        animationFilter2.animateScale();
        anonymousClass2.mAnimationFilter = animationFilter2;
        VarHandle.storeStoreFence();
        ICON_ANIMATION_PROPERTIES = anonymousClass2.setDuration(100L);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.mAnimationFilter = new AnimationFilter();
        VarHandle.storeStoreFence();
        sTempProperties = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        AnimationFilter animationFilter3 = new AnimationFilter();
        animationFilter3.animateAlpha = true;
        anonymousClass4.mAnimationFilter = animationFilter3;
        VarHandle.storeStoreFence();
        ADD_ICON_PROPERTIES = anonymousClass4.setDuration(200L).setDelay(50L);
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        AnimationFilter animationFilter4 = new AnimationFilter();
        animationFilter4.animateAlpha = true;
        anonymousClass5.mAnimationFilter = animationFilter4;
        VarHandle.storeStoreFence();
        ALPHA_PROPERTY = anonymousClass5.setDuration(300L);
    }

    public NotificationIconContainer(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.mMaxIcons = Integer.MAX_VALUE;
        this.mIsStaticLayout = true;
        this.mIconStates = new HashMap();
        this.mActualLayoutWidth = Integer.MIN_VALUE;
        this.mActualPaddingEnd = -2.1474836E9f;
        this.mActualPaddingStart = -2.1474836E9f;
        this.mAddAnimationStartIndex = -1;
        this.mCannedAnimationStartIndex = -1;
        this.mAnimationsEnabled = true;
        this.mAbsolutePosition = new int[2];
        this.mLogTag = PersonalityData.NONE_LIVE_CLOCK;
        this.mExtraViewStateProcessor = null;
        this.mDisableAnimationForShade = false;
        initResources();
        setWillNotDraw(true);
    }

    public final void applyIconStates() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            ViewState viewState = (ViewState) this.mIconStates.get(childAt);
            if (viewState != null) {
                viewState.applyToView(childAt);
            }
        }
        this.mAddAnimationStartIndex = -1;
        this.mCannedAnimationStartIndex = -1;
    }

    public final void calculateIconXTranslations() {
        float leftBound = getLeftBound();
        this.mFirstOverflowIndex = -1;
        this.mIsShowingOverflowDot = false;
        this.mWasOverflowForced = false;
        int childCount = getChildCount();
        int i = this.mMaxIcons;
        float rightBound = getRightBound();
        this.mVisualOverflowStart = 0.0f;
        this.mFirstVisibleIconState = null;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            IconState iconState = (IconState) this.mIconStates.get(childAt);
            float iconScaleIncreased = 1.0f;
            if (iconState.iconAppearAmount == 1.0f) {
                iconState.setXTranslation(leftBound);
            }
            if (this.mFirstVisibleIconState == null) {
                this.mFirstVisibleIconState = iconState;
            }
            iconState.visibleState = iconState.hidden ? 2 : 0;
            boolean zShouldForceOverflow = shouldForceOverflow(i2, iconState.iconAppearAmount, i);
            if (!zShouldForceOverflow) {
                if (!isOverflowing(i2 == childCount + (-1), leftBound, rightBound, this.mIconSize)) {
                    z = false;
                }
            }
            if (this.mFirstOverflowIndex == -1 && z) {
                this.mFirstOverflowIndex = i2;
                this.mWasOverflowForced = zShouldForceOverflow;
                this.mVisualOverflowStart = leftBound;
            }
            if (this.mUseIncreasedIconScale && (childAt instanceof StatusBarIconView)) {
                iconScaleIncreased = ((StatusBarIconView) childAt).getIconScaleIncreased();
            }
            leftBound = Cam$$ExternalSyntheticOutline0.m(iconState.iconAppearAmount, childAt.getWidth(), iconScaleIncreased, leftBound);
            i2++;
        }
        int i3 = this.mFirstOverflowIndex;
        if (i3 != -1) {
            float f = this.mVisualOverflowStart;
            while (i3 < childCount) {
                IconState iconState2 = (IconState) this.mIconStates.get(getChildAt(i3));
                iconState2.setXTranslation(f);
                boolean z2 = i3 == childCount + (-1);
                if (this.mIsShowingOverflowDot) {
                    iconState2.visibleState = z2 ? 1 : 2;
                } else if (iconState2.iconAppearAmount >= 0.8f || !z2) {
                    iconState2.visibleState = !z2 ? 2 : 1;
                    this.mIsShowingOverflowDot = true;
                } else {
                    iconState2.visibleState = 0;
                }
                i3++;
            }
        } else if (childCount > 0) {
            getChildAt(childCount - 1);
            this.mFirstVisibleIconState = (IconState) this.mIconStates.get(getChildAt(0));
        }
        if (isLayoutRtl()) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt2 = getChildAt(i4);
                IconState iconState3 = (IconState) this.mIconStates.get(childAt2);
                iconState3.setXTranslation(getRtlIconTranslationX(iconState3, childAt2));
            }
        }
    }

    public final void detachAllIcons() {
        boolean z = this.mAnimationsEnabled;
        boolean z2 = this.mChangingViewPositions;
        this.mAnimationsEnabled = false;
        this.mChangingViewPositions = true;
        removeAllViews();
        this.mChangingViewPositions = z2;
        this.mAnimationsEnabled = z;
    }

    public float getActualPaddingEnd() {
        float f = this.mActualPaddingEnd;
        return f == -2.1474836E9f ? getPaddingEnd() : f;
    }

    public float getActualPaddingStart() {
        float f = this.mActualPaddingStart;
        return f == -2.1474836E9f ? getPaddingStart() : f;
    }

    public int getActualWidth() {
        int i = this.mActualLayoutWidth;
        return i == Integer.MIN_VALUE ? getWidth() : i;
    }

    public int getFinalTranslationX() {
        return 0;
    }

    public int getIconSize() {
        return this.mIconSize;
    }

    public float getLeftBound() {
        return getActualPaddingStart();
    }

    public float getRightBound() {
        return getActualWidth() - getActualPaddingEnd();
    }

    public float getRtlIconTranslationX(IconState iconState, View view) {
        return (getWidth() - iconState.getXTranslation()) - view.getWidth();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void initResources() throws Resources.NotFoundException {
        getResources().getDimensionPixelSize(R.dimen.overflow_icon_dot_padding);
        getResources().getDimensionPixelSize(R.dimen.overflow_dot_radius);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), android.R.style.Theme.DeviceDefault.DayNight);
        this.mThemedTextColorPrimary = Utils.getColorAttr(android.R.attr.textColorPrimary, contextThemeWrapper).getDefaultColor();
        this.mThemedTextColorPrimaryInverse = Utils.getColorAttr(android.R.attr.textColorPrimaryInverse, contextThemeWrapper).getDefaultColor();
    }

    public boolean isOverflowing(boolean z, float f, float f2, float f3) {
        return z ? f + f3 > f2 : (f3 * 2.0f) + f > f2;
    }

    public final boolean isReplacingIcon(View view) {
        StatusBarIconView statusBarIconView;
        Icon sourceIcon;
        StatusBarIcon statusBarIcon;
        if (!(view instanceof StatusBarIconView) || (sourceIcon = (statusBarIconView = (StatusBarIconView) view).getSourceIcon()) == null) {
            return false;
        }
        String groupKey = statusBarIconView.getNotification() != null ? statusBarIconView.getNotification().getGroupKey() : null;
        ArrayMap arrayMap = this.mReplacingIcons;
        return (arrayMap == null || (statusBarIcon = (StatusBarIcon) arrayMap.get(groupKey)) == null || !sourceIcon.sameAs(statusBarIcon.icon)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        super.onConfigurationChanged(configuration);
        initResources();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(getActualPaddingStart(), 0.0f, getRightBound(), getHeight(), paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float height = getHeight() / 2.0f;
        this.mIconSize = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = (int) (height - (measuredHeight / 2.0f));
            childAt.layout(0, i6, measuredWidth, measuredHeight + i6);
            if (i5 == 0) {
                setIconSize(childAt.getWidth());
            }
        }
        getLocationOnScreen(this.mAbsolutePosition);
        if (this.mIsStaticLayout) {
            updateState();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int i3 = this.mMaxIcons;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        int actualPaddingEnd = (int) (getActualPaddingEnd() + getActualPaddingStart());
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            measureChild(childAt, iMakeMeasureSpec, i2);
            if (i4 <= i3) {
                actualPaddingEnd = childAt.getMeasuredWidth() + actualPaddingEnd;
            }
        }
        setMeasuredDimension(ViewGroup.resolveSize(actualPaddingEnd, i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        boolean zIsReplacingIcon = isReplacingIcon(view);
        if (!this.mChangingViewPositions) {
            IconState iconState = new IconState(view);
            if (zIsReplacingIcon) {
                iconState.justAdded = false;
                iconState.justReplaced = true;
            }
            this.mIconStates.put(view, iconState);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild < getChildCount() - 1 && !zIsReplacingIcon) {
            View childAt = getChildAt(iIndexOfChild + 1);
            IconState iconState2 = (IconState) this.mIconStates.get(childAt);
            if (iconState2 == null) {
                Status$$ExternalSyntheticBUOutline0.m("onViewAdded: nextChildIconState is null.\nContainer tag = ", this.mLogTag, ", nextChild =", childAt);
                return;
            } else if (iconState2.iconAppearAmount > 0.0f) {
                int i = this.mAddAnimationStartIndex;
                if (i < 0) {
                    this.mAddAnimationStartIndex = iIndexOfChild;
                } else {
                    this.mAddAnimationStartIndex = Math.min(i, iIndexOfChild);
                }
            }
        }
        if (!(view instanceof StatusBarIconView) || this.mChangingViewPositions) {
            return;
        }
        ((StatusBarIconView) view).updateIconDimens();
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof StatusBarIconView) {
            boolean zIsReplacingIcon = isReplacingIcon(view);
            StatusBarIconView statusBarIconView = (StatusBarIconView) view;
            if (!this.mDisableAnimationForShade && this.mAnimationsEnabled && statusBarIconView.getVisibleState() != 2 && view.getVisibility() == 0 && zIsReplacingIcon) {
                float translationX = statusBarIconView.getTranslationX();
                int childCount = 0;
                while (true) {
                    if (childCount >= getChildCount()) {
                        childCount = getChildCount();
                        break;
                    } else if (getChildAt(childCount).getTranslationX() > translationX) {
                        break;
                    } else {
                        childCount++;
                    }
                }
                int i = this.mAddAnimationStartIndex;
                if (i < 0) {
                    this.mAddAnimationStartIndex = childCount;
                } else {
                    this.mAddAnimationStartIndex = Math.min(i, childCount);
                }
            }
            if (this.mChangingViewPositions) {
                return;
            }
            this.mIconStates.remove(view);
            if (this.mDisableAnimationForShade || !this.mAnimationsEnabled || zIsReplacingIcon) {
                return;
            }
            addTransientView(statusBarIconView, 0);
            NotificationIconContainer$$ExternalSyntheticLambda0 notificationIconContainer$$ExternalSyntheticLambda0 = new NotificationIconContainer$$ExternalSyntheticLambda0();
            notificationIconContainer$$ExternalSyntheticLambda0.f$0 = this;
            notificationIconContainer$$ExternalSyntheticLambda0.f$1 = statusBarIconView;
            VarHandle.storeStoreFence();
            statusBarIconView.setVisibleState(2, true, notificationIconContainer$$ExternalSyntheticLambda0);
        }
    }

    public final void resetViewStates() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            ViewState viewState = (ViewState) this.mIconStates.get(childAt);
            if (viewState == null) {
                Status$$ExternalSyntheticBUOutline0.m("resetViewStates: iconState is null.\nContainer tag = ", this.mLogTag, ", view =", childAt);
                return;
            }
            viewState.initFrom(childAt);
            viewState.setAlpha(1.0f, "notifIconContainer reset");
            viewState.hidden = false;
        }
    }

    public void setActualLayoutWidth(int i) {
        this.mActualLayoutWidth = i;
    }

    public void setActualPaddingEnd(float f) {
        this.mActualPaddingEnd = f;
    }

    public void setActualPaddingStart(float f) {
        this.mActualPaddingStart = f;
    }

    public void setAnimationsEnabled(boolean z) {
        if (!z && this.mAnimationsEnabled) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                ViewState viewState = (ViewState) this.mIconStates.get(childAt);
                if (viewState != null) {
                    viewState.cancelAnimations(childAt);
                    viewState.applyToView(childAt);
                }
            }
        }
        this.mAnimationsEnabled = z;
    }

    public void setChangingViewPositions(boolean z) {
        this.mChangingViewPositions = z;
    }

    public void setDisableAnimation(boolean z) {
        this.mDisableAnimationForShade = z;
    }

    public void setExtraViewStateProcessor(Function<NotificationIconContainer, Boolean> function) {
        this.mExtraViewStateProcessor = function;
    }

    public void setIconSize(int i) {
        this.mIconSize = i;
    }

    public void setIsStaticLayout(boolean z) {
        this.mIsStaticLayout = z;
    }

    public void setLogTag(String str) {
        this.mLogTag = str;
    }

    public void setMaxIconsAmount(int i) {
        this.mMaxIcons = i;
    }

    public void setOverrideIconColor(boolean z) {
        this.mOverrideIconColor = z;
    }

    public void setReplacingIcons(ArrayMap arrayMap) {
        this.mReplacingIcons = arrayMap;
    }

    public void setUseIncreasedIconScale(boolean z) {
        this.mUseIncreasedIconScale = z;
    }

    public void setUseInverseOverrideIconColor(boolean z) {
        this.mUseInverseOverrideIconColor = z;
    }

    public boolean shouldForceOverflow(int i, float f, int i2) {
        return i >= i2 && f > 0.0f;
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" { logTag=");
        sb.append(this.mLogTag);
        sb.append(", overrideIconColor=");
        sb.append(this.mOverrideIconColor);
        sb.append(", maxIcons=");
        sb.append(this.mMaxIcons);
        sb.append(", isStaticLayout=");
        sb.append(this.mIsStaticLayout);
        sb.append(", iconSize=");
        sb.append(this.mIconSize);
        sb.append(", rightBound=");
        sb.append(getRightBound());
        sb.append(", themedTextColorPrimary=#");
        sb.append(Integer.toHexString(this.mThemedTextColorPrimary));
        sb.append(", showingOverflowDot=");
        sb.append(this.mIsShowingOverflowDot);
        sb.append(", firstOverflowIndex=");
        sb.append(this.mFirstOverflowIndex);
        sb.append(", wasOverflowForced=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(" }", sb, this.mWasOverflowForced);
    }

    public final void updateState() {
        resetViewStates();
        calculateIconXTranslations();
        Function function = this.mExtraViewStateProcessor;
        if (function != null) {
            function.apply(this);
        }
        applyIconStates();
    }
}
