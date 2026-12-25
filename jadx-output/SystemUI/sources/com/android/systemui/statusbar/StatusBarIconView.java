package com.android.systemui.statusbar;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.Icon;
import android.os.Trace;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.FloatProperty;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import com.android.app.animation.Interpolators;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.internal.util.ContrastColorUtil;
import com.android.systemui.DependencyEx;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.notification.NotificationContentDescription;
import com.android.systemui.statusbar.notification.NotificationDozeHelper;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.phone.NotificationIconContainer$$ExternalSyntheticLambda0;
import com.android.systemui.util.drawable.DrawableSize;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class StatusBarIconView extends AnimatedImageView implements StatusIconDisplayable {
    public static final AnonymousClass2 DOT_APPEAR_AMOUNT;
    public static final AnonymousClass2 ICON_APPEAR_AMOUNT;
    public int mAnimationStartColor;
    public final boolean mBlocked;
    public BundleEntry mBundleEntry;
    public int mCachedContrastBackgroundColor;
    public ValueAnimator mColorAnimator;
    public final StatusBarIconView$$ExternalSyntheticLambda1 mColorUpdater;
    public final Configuration mConfiguration;
    public int mContrastedDrawableColor;
    public int mCurrentSetColor;
    public int mDecorColor;
    public StatusBarIconView$$ExternalSyntheticLambda0 mDeferredAlphaOnlyHideRunnable;
    public ObjectAnimator mDotAnimator;
    public float mDotAppearAmount;
    public final Paint mDotPaint;
    public float mDotRadius;
    public float mDozeAmount;
    public final NotificationDozeHelper mDozer;
    public int mDrawableColor;
    public final AnonymousClass1 mExt;
    public StatusBarIcon mIcon;
    public float mIconAppearAmount;
    public ObjectAnimator mIconAppearAnimator;
    public int mIconColor;
    public float mIconScale;
    public boolean mIncreasedSize;
    public boolean mIsIconColorable;
    public float[] mMatrix;
    public ColorMatrixColorFilter mMatrixColorFilter;

    @VisibleForTesting
    int mNewStatusBarIconSize;
    public boolean mNightMode;
    public StatusBarNotification mNotification;

    @VisibleForTesting
    int mOriginalStatusBarIconSize;

    @VisibleForTesting
    float mScaleToFitNewIconSize;
    public boolean mShowsConversation;
    public final String mSlot;
    public int mStaticDotRadius;

    @VisibleForTesting
    int mStatusBarIconDrawingSize;
    public int mStatusBarIconDrawingSizeIncreased;
    public float mSystemIconIntrinsicHeight;
    public int mVisibleState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.StatusBarIconView$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Supplier {
        public OplusStatusBarIconViewEx mStub;

        @Override // java.util.function.Supplier
        public OplusStatusBarIconViewEx get() {
            if (this.mStub == null) {
                this.mStub = (OplusStatusBarIconViewEx) DependencyEx.sDependency.createNewInstance(OplusStatusBarIconViewEx.class);
            }
            return this.mStub;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.android.systemui.statusbar.StatusBarIconView$2] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.android.systemui.statusbar.StatusBarIconView$2] */
    static {
        final int i = 0;
        ICON_APPEAR_AMOUNT = new FloatProperty("iconAppearAmount") { // from class: com.android.systemui.statusbar.StatusBarIconView.2
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i) {
                    case 0:
                        return Float.valueOf(((StatusBarIconView) obj).getIconAppearAmount());
                    default:
                        return Float.valueOf(((StatusBarIconView) obj).getDotAppearAmount());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((StatusBarIconView) obj).setIconAppearAmount(f);
                        break;
                    default:
                        ((StatusBarIconView) obj).setDotAppearAmount(f);
                        break;
                }
            }
        };
        final int i2 = 1;
        DOT_APPEAR_AMOUNT = new FloatProperty("dot_appear_amount") { // from class: com.android.systemui.statusbar.StatusBarIconView.2
            @Override // android.util.Property
            public final Float get(Object obj) {
                switch (i2) {
                    case 0:
                        return Float.valueOf(((StatusBarIconView) obj).getIconAppearAmount());
                    default:
                        return Float.valueOf(((StatusBarIconView) obj).getDotAppearAmount());
                }
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((StatusBarIconView) obj).setIconAppearAmount(f);
                        break;
                    default:
                        ((StatusBarIconView) obj).setDotAppearAmount(f);
                        break;
                }
            }
        };
    }

    public StatusBarIconView(Context context, String str, StatusBarNotification statusBarNotification, boolean z) throws Resources.NotFoundException {
        super(context);
        this.mSystemIconIntrinsicHeight = 17.0f;
        this.mExt = new AnonymousClass1();
        this.mStatusBarIconDrawingSizeIncreased = 1;
        this.mStatusBarIconDrawingSize = 1;
        this.mOriginalStatusBarIconSize = 1;
        this.mNewStatusBarIconSize = 1;
        this.mScaleToFitNewIconSize = 1.0f;
        this.mIconScale = 1.0f;
        this.mDotPaint = new Paint(1);
        this.mVisibleState = 0;
        this.mIconAppearAmount = 1.0f;
        this.mCurrentSetColor = 0;
        this.mAnimationStartColor = 0;
        StatusBarIconView$$ExternalSyntheticLambda1 statusBarIconView$$ExternalSyntheticLambda1 = new StatusBarIconView$$ExternalSyntheticLambda1();
        statusBarIconView$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mColorUpdater = statusBarIconView$$ExternalSyntheticLambda1;
        this.mCachedContrastBackgroundColor = 0;
        this.mIsIconColorable = true;
        NotificationDozeHelper notificationDozeHelper = new NotificationDozeHelper();
        notificationDozeHelper.mGrayscaleColorMatrix = new ColorMatrix();
        VarHandle.storeStoreFence();
        this.mDozer = notificationDozeHelper;
        this.mBlocked = z;
        this.mSlot = str;
        setNotification(statusBarNotification);
        setScaleType(ImageView.ScaleType.CENTER);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        this.mConfiguration = configuration;
        this.mNightMode = (configuration.uiMode & 48) == 32;
        if (this.mNotification != null || this.mBundleEntry != null) {
            setDecorColor(getContext().getColor(this.mNightMode ? R.color.switch_thumb_watch_default_dark : R.color.switch_track_material));
        }
        reloadDimens();
        maybeUpdateIconScaleDimens();
        setCropToPadding(true);
    }

    public static boolean equalIcons(Icon icon, Icon icon2) {
        if (icon == icon2) {
            return true;
        }
        if (icon.getType() != icon2.getType()) {
            return false;
        }
        int type = icon.getType();
        if (type == 2) {
            return icon.getResPackage().equals(icon2.getResPackage()) && icon.getResId() == icon2.getResId();
        }
        if (type == 4 || type == 6) {
            return icon.getUriString().equals(icon2.getUriString());
        }
        return false;
    }

    private float getIconHeight() {
        return getDrawable() != null ? r0.getIntrinsicHeight() : this.mSystemIconIntrinsicHeight;
    }

    public static String getVisibleStateString(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "UNKNOWN" : "HIDDEN" : "DOT" : "ICON";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorInternal(int i) {
        this.mCurrentSetColor = i;
        updateIconColor$1();
    }

    private void setDozeAmount(float f) {
        this.mDozeAmount = f;
        updateDecorColor();
        updateIconColor$1();
    }

    public final void debug(int i) {
        super.debug(i);
        Log.d("View", ImageView.debugIndent(i) + "slot=" + this.mSlot);
        Log.d("View", ImageView.debugIndent(i) + "icon=" + this.mIcon);
    }

    public float getDotAppearAmount() {
        return this.mDotAppearAmount;
    }

    @Override // android.view.View
    public final void getDrawingRect(Rect rect) {
        super.getDrawingRect(rect);
        float translationX = getTranslationX();
        float translationY = getTranslationY();
        rect.left = (int) (rect.left + translationX);
        rect.right = (int) (rect.right + translationX);
        rect.top = (int) (rect.top + translationY);
        rect.bottom = (int) (rect.bottom + translationY);
    }

    public final Drawable getIcon(StatusBarIcon statusBarIcon) throws Resources.NotFoundException {
        Drawable drawableReloadIconFromContext;
        Context context = getContext();
        StatusBarNotification statusBarNotification = this.mNotification;
        if (statusBarNotification != null) {
            context = statusBarNotification.getPackageContext(getContext());
        }
        Context context2 = getContext();
        if (context == null) {
            context = getContext();
        }
        Drawable drawable = statusBarIcon.preloadedIcon;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            drawableReloadIconFromContext = constantState != null ? constantState.newDrawable(((ImageView) this).mContext.getResources()).mutate() : statusBarIcon.preloadedIcon.mutate();
        } else {
            int identifier = statusBarIcon.user.getIdentifier();
            if (identifier == -1) {
                identifier = 0;
            }
            Drawable drawableLoadDrawableAsUser = statusBarIcon.icon.loadDrawableAsUser(context, identifier);
            drawableReloadIconFromContext = drawableLoadDrawableAsUser == null ? ((OplusStatusBarIconViewEx) this.mExt.get()).reloadIconFromContext(identifier, context, statusBarIcon) : drawableLoadDrawableAsUser;
        }
        TypedValue typedValue = new TypedValue();
        context2.getResources().getValue(com.android.systemui.R.dimen.status_bar_icon_scale_factor, typedValue, true);
        float f = typedValue.getFloat();
        if (drawableReloadIconFromContext != null) {
            Resources resources = context2.getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.taskbar_frame_height);
            drawableReloadIconFromContext = DrawableSize.downscaleToSize(resources, drawableReloadIconFromContext, dimensionPixelSize, dimensionPixelSize);
        }
        return f == 1.0f ? drawableReloadIconFromContext : new ScalingDrawableWrapper(drawableReloadIconFromContext, f);
    }

    public float getIconAppearAmount() {
        return this.mIconAppearAmount;
    }

    public float getIconScale() {
        return this.mIconScale;
    }

    public float getIconScaleIncreased() {
        return this.mStatusBarIconDrawingSizeIncreased / this.mStatusBarIconDrawingSize;
    }

    public StatusBarNotification getNotification() {
        return this.mNotification;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public String getSlot() {
        return this.mSlot;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public /* bridge */ /* synthetic */ int getSlotTag() {
        return super.getSlotTag();
    }

    public Icon getSourceIcon() {
        StatusBarIcon statusBarIcon = this.mIcon;
        if (statusBarIcon == null) {
            return null;
        }
        return statusBarIcon.icon;
    }

    public int getStaticDrawableColor() {
        return this.mDrawableColor;
    }

    public StatusBarIcon getStatusBarIcon() {
        return this.mIcon;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public int getVisibleState() {
        return this.mVisibleState;
    }

    @Override // com.android.systemui.statusbar.AnimatedImageView, android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final boolean isIconBlocked() {
        return this.mBlocked;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final boolean isIconVisible() {
        StatusBarIcon statusBarIcon = this.mIcon;
        return statusBarIcon != null && statusBarIcon.visible;
    }

    @VisibleForTesting
    public void maybeUpdateIconScaleDimens() {
        int i;
        int i2;
        StatusBarIcon statusBarIcon;
        if (this.mNotification == null && this.mBundleEntry == null && ((statusBarIcon = this.mIcon) == null || statusBarIcon.shape != StatusBarIcon.Shape.FIXED_SPACE)) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        float fMin = 1.0f;
        if ((getDrawable() instanceof GradientDrawable) && layoutParams != null && (i = layoutParams.width) > 0 && (i2 = layoutParams.height) > 0) {
            float intrinsicWidth = getDrawable().getIntrinsicWidth();
            float intrinsicHeight = getDrawable().getIntrinsicHeight();
            float fMin2 = Math.min(i / intrinsicWidth, i2 / intrinsicHeight);
            if (fMin2 > 1.0f) {
                fMin2 = 1.0f;
            }
            float f = this.mOriginalStatusBarIconSize;
            float fMin3 = Math.min(f / (intrinsicWidth * fMin2), f / (intrinsicHeight * fMin2));
            fMin = fMin3 > 1.0f ? Math.min(fMin3, 1.0f / fMin2) : fMin3;
        }
        this.mIconScale = ((this.mIncreasedSize ? this.mStatusBarIconDrawingSizeIncreased : this.mStatusBarIconDrawingSize) / this.mOriginalStatusBarIconSize) * fMin * this.mScaleToFitNewIconSize;
        updatePivot();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int iDiff = configuration.diff(this.mConfiguration);
        this.mConfiguration.setTo(configuration);
        if ((iDiff & 1073745920) != 0) {
            updateIconDimens();
        }
        boolean z = (configuration.uiMode & 48) == 32;
        if (z != this.mNightMode) {
            this.mNightMode = z;
        }
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList arrayList, float f, int i) {
        int tint = DarkIconDispatcher.getTint(arrayList, this, i);
        setImageTintList(ColorStateList.valueOf(tint));
        setDecorColor(tint);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        float fInterpolate;
        if (this.mIconAppearAmount > 0.0f) {
            canvas.save();
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            float f = this.mIconScale;
            float f2 = this.mIconAppearAmount;
            canvas.scale(f * f2, f * f2, width, height);
            super.onDraw(canvas);
            canvas.restore();
        }
        if (this.mDotAppearAmount != 0.0f) {
            float fAlpha = Color.alpha(this.mDecorColor) / 255.0f;
            float f3 = this.mDotAppearAmount;
            if (f3 <= 1.0f) {
                fInterpolate = this.mDotRadius * f3;
            } else {
                float f4 = f3 - 1.0f;
                fAlpha *= 1.0f - f4;
                fInterpolate = NotificationUtils.interpolate(this.mDotRadius, getWidth() / 4, f4);
            }
            this.mDotPaint.setAlpha((int) (fAlpha * 255.0f));
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, fInterpolate, this.mDotPaint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        StatusBarNotification statusBarNotification = this.mNotification;
        if (statusBarNotification != null) {
            accessibilityEvent.setParcelableData(statusBarNotification.getNotification());
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updatePivot();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mNotification == null && this.mBundleEntry == null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            if ((measuredWidth <= 0 || measuredHeight <= 0) && this.mVisibleState == 0 && getDrawable() != null) {
                Drawable drawable = getDrawable();
                Log.w("StatusBarIconView", "Icon '" + this.mSlot + "' measured 0x0 but state=ICON: visibleState=" + this.mVisibleState + " intrinsicW=" + drawable.getIntrinsicWidth() + " intrinsicH=" + drawable.getIntrinsicHeight() + " class=" + drawable.getClass().getSimpleName() + " density=" + getResources().getDisplayMetrics().density + " fallbackSize=" + this.mStatusBarIconDrawingSize + " iconScale=" + this.mIconScale + " appearAmount=" + this.mIconAppearAmount);
            }
            setMeasuredDimension((int) (measuredWidth * this.mScaleToFitNewIconSize), measuredHeight);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        updateDrawable(true);
    }

    public final void reloadDimens() throws Resources.NotFoundException {
        boolean z = this.mDotRadius == ((float) this.mStaticDotRadius);
        Resources resources = getResources();
        this.mStaticDotRadius = resources.getDimensionPixelSize(com.android.systemui.R.dimen.overflow_dot_radius);
        this.mOriginalStatusBarIconSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.status_bar_icon_size);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.status_bar_icon_size_sp);
        this.mNewStatusBarIconSize = dimensionPixelSize;
        this.mScaleToFitNewIconSize = dimensionPixelSize / this.mOriginalStatusBarIconSize;
        this.mStatusBarIconDrawingSizeIncreased = resources.getDimensionPixelSize(com.android.systemui.R.dimen.status_bar_icon_drawing_size_dark);
        this.mStatusBarIconDrawingSize = resources.getDimensionPixelSize(com.android.systemui.R.dimen.status_bar_icon_drawing_size);
        if (z) {
            this.mDotRadius = this.mStaticDotRadius;
        }
        resources.getDimension(17105805);
        this.mSystemIconIntrinsicHeight = resources.getDimension(17105804);
    }

    public boolean set(StatusBarIcon statusBarIcon) {
        StatusBarIcon statusBarIcon2 = this.mIcon;
        boolean z = statusBarIcon2 != null && equalIcons(statusBarIcon2.icon, statusBarIcon.icon);
        boolean z2 = z && this.mIcon.iconLevel == statusBarIcon.iconLevel;
        StatusBarIcon statusBarIcon3 = this.mIcon;
        boolean z3 = statusBarIcon3 != null && statusBarIcon3.visible == statusBarIcon.visible;
        this.mIcon = statusBarIcon.clone();
        setContentDescription(statusBarIcon.contentDescription);
        if (!z) {
            if (!updateDrawable(false)) {
                return false;
            }
            if (this.mNotification == null) {
                setTag(com.android.systemui.R.id.icon_is_grayscale, null);
            }
            maybeUpdateIconScaleDimens();
        }
        if (!z2) {
            setImageLevel(statusBarIcon.iconLevel);
        }
        if (statusBarIcon.shape == StatusBarIcon.Shape.FIXED_SPACE) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (!z3) {
            setVisibility((!statusBarIcon.visible || this.mBlocked) ? 8 : 0);
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public void setDecorColor(int i) {
        this.mDecorColor = i;
        updateDecorColor();
    }

    public void setDotAppearAmount(float f) {
        if (this.mDotAppearAmount != f) {
            this.mDotAppearAmount = f;
            invalidate();
        }
    }

    public void setIconAppearAmount(float f) {
        if (this.mIconAppearAmount != f) {
            this.mIconAppearAmount = f;
            invalidate();
        }
    }

    public final void setIconColor(int i, boolean z) {
        if (this.mIconColor != i) {
            this.mIconColor = i;
            ValueAnimator valueAnimator = this.mColorAnimator;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            int i2 = this.mCurrentSetColor;
            if (i2 == i) {
                return;
            }
            if (!z || i2 == 0) {
                setColorInternal(i);
                return;
            }
            this.mAnimationStartColor = i2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mColorAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            this.mColorAnimator.setDuration(100L);
            this.mColorAnimator.addUpdateListener(this.mColorUpdater);
            this.mColorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    StatusBarIconView statusBarIconView = StatusBarIconView.this;
                    statusBarIconView.mColorAnimator = null;
                    statusBarIconView.mAnimationStartColor = 0;
                }
            });
            this.mColorAnimator.start();
        }
    }

    public void setIncreasedSize(boolean z) {
        this.mIncreasedSize = z;
        maybeUpdateIconScaleDimens();
    }

    public void setIsIconColorable(boolean z) {
        if (this.mIsIconColorable != z) {
            this.mIsIconColorable = z;
            updateIconColor$1();
        }
    }

    public final void setNotification(StatusBarNotification statusBarNotification, CharSequence charSequence) {
        this.mNotification = statusBarNotification;
        if (!TextUtils.isEmpty(charSequence)) {
            setContentDescription(charSequence);
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().updateStatusBarIconGrayScale(drawable, this, this.mNotification);
        }
        maybeUpdateIconScaleDimens();
    }

    public void setShowsConversation(boolean z) {
        if (this.mShowsConversation != z) {
            this.mShowsConversation = z;
            updateIconColor$1();
        }
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public void setStaticDrawableColor(int i) {
        this.mDrawableColor = i;
        setColorInternal(i);
        updateContrastedStaticColor();
        this.mIconColor = i;
    }

    public void setTintAlpha(float f) {
        setDozeAmount(f);
    }

    public final void setVisibleState(int i, boolean z, final NotificationIconContainer$$ExternalSyntheticLambda0 notificationIconContainer$$ExternalSyntheticLambda0) {
        boolean z2;
        char c;
        boolean z3;
        boolean z4 = false;
        if (i != this.mVisibleState) {
            this.mVisibleState = i;
            ObjectAnimator objectAnimator = this.mIconAppearAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.mDotAnimator;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            float f = 2.0f;
            if ((ScrimUtil.isBAnimLevel(false) || ScrimUtil.isBPAnimLevel(false) || ScrimUtil.isC3AnimLevel()) && this.mNotification == null && this.mBundleEntry == null) {
                Runnable runnable = this.mDeferredAlphaOnlyHideRunnable;
                if (runnable != null) {
                    removeCallbacks(runnable);
                    this.mDeferredAlphaOnlyHideRunnable = null;
                }
                View view = (View) getParent();
                if (!z || view == null || !view.isShown() || i == 0 || getIconAppearAmount() == 0.0f) {
                    setIconAppearAmount(i == 0 ? 1.0f : 0.0f);
                    if (i == 1) {
                        f = 1.0f;
                    } else if (i != 0) {
                        f = 0.0f;
                    }
                    setDotAppearAmount(f);
                } else {
                    if (getIconAppearAmount() != 1.0f) {
                        setIconAppearAmount(1.0f);
                    }
                    StatusBarIconView$$ExternalSyntheticLambda0 statusBarIconView$$ExternalSyntheticLambda0 = new StatusBarIconView$$ExternalSyntheticLambda0();
                    statusBarIconView$$ExternalSyntheticLambda0.f$0 = this;
                    statusBarIconView$$ExternalSyntheticLambda0.f$1 = i;
                    statusBarIconView$$ExternalSyntheticLambda0.f$2 = notificationIconContainer$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    this.mDeferredAlphaOnlyHideRunnable = statusBarIconView$$ExternalSyntheticLambda0;
                    postDelayed(statusBarIconView$$ExternalSyntheticLambda0, 200L);
                    z4 = true;
                }
            } else {
                View view2 = (View) getParent();
                if (z && view2 != null && view2.isShown()) {
                    Interpolator interpolator = Interpolators.TOUCH_RESPONSE;
                    boolean z5 = i == 0;
                    float f2 = z5 ? 1.0f : 0.0f;
                    float iconAppearAmount = getIconAppearAmount();
                    if (f2 != iconAppearAmount) {
                        c = 0;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, ICON_APPEAR_AMOUNT, iconAppearAmount, f2);
                        this.mIconAppearAnimator = objectAnimatorOfFloat;
                        objectAnimatorOfFloat.setInterpolator(interpolator);
                        this.mIconAppearAnimator.setDuration(z5 ? 200L : 333L);
                        this.mIconAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.5
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                StatusBarIconView.this.mIconAppearAnimator = null;
                                Runnable runnable2 = notificationIconContainer$$ExternalSyntheticLambda0;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                            }
                        });
                        this.mIconAppearAnimator.start();
                        z3 = true;
                    } else {
                        c = 0;
                        z3 = false;
                    }
                    char c2 = (this.mVisibleState == 1 || i == 1) ? (char) 1 : c;
                    float f3 = i == 0 ? 2.0f : 0.0f;
                    Interpolator interpolator2 = Interpolators.FAST_OUT_LINEAR_IN;
                    if (i == 1) {
                        interpolator2 = Interpolators.LINEAR_OUT_SLOW_IN;
                        f3 = 1.0f;
                    }
                    float dotAppearAmount = getDotAppearAmount();
                    if (f3 == dotAppearAmount || c2 == 0) {
                        if (i == 1) {
                            f = 1.0f;
                        } else if (i != 0) {
                            f = 0.0f;
                        }
                        setDotAppearAmount(f);
                        z4 = z3;
                    } else {
                        AnonymousClass2 anonymousClass2 = DOT_APPEAR_AMOUNT;
                        float[] fArr = new float[2];
                        fArr[c] = dotAppearAmount;
                        fArr[1] = f3;
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, anonymousClass2, fArr);
                        this.mDotAnimator = objectAnimatorOfFloat2;
                        objectAnimatorOfFloat2.setInterpolator(interpolator2);
                        this.mDotAnimator.setDuration(100L);
                        final boolean z6 = !z3;
                        this.mDotAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.6
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                Runnable runnable2;
                                StatusBarIconView.this.mDotAnimator = null;
                                if (!z6 || (runnable2 = notificationIconContainer$$ExternalSyntheticLambda0) == null) {
                                    return;
                                }
                                runnable2.run();
                            }
                        });
                        this.mDotAnimator.start();
                        z4 = true;
                    }
                } else {
                    z2 = false;
                    setIconAppearAmount(i == 0 ? 1.0f : 0.0f);
                    if (i == 1) {
                        f = 1.0f;
                    } else if (i != 0) {
                        f = 0.0f;
                    }
                    setDotAppearAmount(f);
                }
            }
            if (!z4 || notificationIconContainer$$ExternalSyntheticLambda0 == null) {
            }
            notificationIconContainer$$ExternalSyntheticLambda0.run();
            return;
        }
        z2 = false;
        z4 = z2;
        if (z4) {
        }
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusBarIconView(slot='");
        sb.append(this.mSlot);
        sb.append("' alpha=");
        sb.append(getAlpha());
        sb.append(" icon=");
        sb.append(this.mIcon);
        sb.append(" icon.width='");
        sb.append(getWidth());
        sb.append("' height='");
        sb.append(getHeight());
        sb.append(" iconScale=");
        sb.append(this.mIconScale);
        sb.append(" density=");
        sb.append(getResources().getDisplayMetrics().density);
        sb.append(" visibleState=");
        sb.append(getVisibleStateString(getVisibleState()));
        sb.append(" iconColor=#");
        sb.append(Integer.toHexString(this.mIconColor));
        sb.append(" staticDrawableColor=#");
        sb.append(Integer.toHexString(this.mDrawableColor));
        sb.append(" decorColor=#");
        sb.append(Integer.toHexString(this.mDecorColor));
        sb.append(" animationStartColor=#");
        sb.append(Integer.toHexString(this.mAnimationStartColor));
        sb.append(" currentSetColor=#");
        sb.append(Integer.toHexString(this.mCurrentSetColor));
        sb.append(" isIconColorable=");
        sb.append(this.mIsIconColorable);
        sb.append(" mIconAppearAmount=");
        sb.append(this.mIconAppearAmount);
        sb.append(" drawable=");
        sb.append(getDrawable() != null);
        sb.append(" notification=");
        sb.append(this.mNotification);
        sb.append(')');
        return sb.toString();
    }

    public final void updateContrastedStaticColor() {
        int iAlpha = Color.alpha(this.mCachedContrastBackgroundColor);
        int iResolveContrastColor = this.mDrawableColor;
        if (iAlpha != 255) {
            this.mContrastedDrawableColor = iResolveContrastColor;
            return;
        }
        if (!ContrastColorUtil.satisfiesTextContrast(this.mCachedContrastBackgroundColor, iResolveContrastColor)) {
            float[] fArr = new float[3];
            ColorUtils.colorToHSL(this.mDrawableColor, fArr);
            if (fArr[1] < 0.2f) {
                iResolveContrastColor = 0;
            }
            iResolveContrastColor = ContrastColorUtil.resolveContrastColor(((ImageView) this).mContext, iResolveContrastColor, this.mCachedContrastBackgroundColor, !ContrastColorUtil.isColorLight(this.mCachedContrastBackgroundColor));
        }
        this.mContrastedDrawableColor = iResolveContrastColor;
    }

    public final void updateDecorColor() {
        int iInterpolateColors = NotificationUtils.interpolateColors(this.mDozeAmount, this.mDecorColor, -1);
        if (this.mDotPaint.getColor() != iInterpolateColors) {
            this.mDotPaint.setColor(iInterpolateColors);
            if (this.mDotAppearAmount != 0.0f) {
                invalidate();
            }
        }
    }

    public final boolean updateDrawable(Drawable drawable, boolean z) {
        if (this.mIcon == null) {
            return false;
        }
        if (drawable == null) {
            try {
                Trace.beginSection("StatusBarIconView#updateDrawable()");
                drawable = getIcon(this.mIcon);
                if (drawable == null) {
                    Log.w("StatusBarIconView", "No icon for slot " + this.mSlot + "; " + this.mIcon.icon);
                    return false;
                }
            } catch (OutOfMemoryError unused) {
                Log.w("StatusBarIconView", "OOM while inflating " + this.mIcon.icon + " for slot " + this.mSlot);
                return false;
            } finally {
                Trace.endSection();
            }
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            Log.w("StatusBarIconView", "Drawable for '" + this.mSlot + "' has zero intrinsic dimensions: w=" + drawable.getIntrinsicWidth() + " h=" + drawable.getIntrinsicHeight() + " class=" + drawable.getClass().getSimpleName() + " density=" + getResources().getDisplayMetrics().density + ", traces =  " + Log.getStackTraceString(new Throwable()));
        }
        StatusBarIcon statusBarIcon = this.mIcon;
        if (statusBarIcon.preloadedIcon == null) {
            statusBarIcon.preloadedIcon = drawable;
        }
        OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().updateStatusBarIconGrayScale(drawable, this, this.mNotification);
        if (z) {
            setImageDrawable(null);
        }
        setImageDrawable(drawable);
        getLayoutDirection();
        return true;
    }

    public final void updateIconColor$1() {
        if (this.mShowsConversation) {
            setColorFilter((ColorFilter) null);
            return;
        }
        if (!this.mIsIconColorable) {
            setColorFilter((ColorFilter) null);
            return;
        }
        if (this.mCurrentSetColor == 0) {
            NotificationDozeHelper notificationDozeHelper = this.mDozer;
            float f = this.mDozeAmount;
            if (f > 0.0f) {
                notificationDozeHelper.mGrayscaleColorMatrix.setSaturation(1.0f - f);
                setColorFilter(new ColorMatrixColorFilter(notificationDozeHelper.mGrayscaleColorMatrix));
                return;
            } else {
                notificationDozeHelper.getClass();
                setColorFilter((ColorFilter) null);
                return;
            }
        }
        if (this.mMatrixColorFilter == null) {
            this.mMatrix = new float[20];
            this.mMatrixColorFilter = new ColorMatrixColorFilter(this.mMatrix);
        }
        int iInterpolateColors = NotificationUtils.interpolateColors(this.mDozeAmount, this.mCurrentSetColor, -1);
        float[] fArr = this.mMatrix;
        float f2 = this.mDozeAmount * 0.67f;
        Arrays.fill(fArr, 0.0f);
        fArr[4] = Color.red(iInterpolateColors);
        fArr[9] = Color.green(iInterpolateColors);
        fArr[14] = Color.blue(iInterpolateColors);
        fArr[18] = (Color.alpha(iInterpolateColors) / 255.0f) + f2;
        this.mMatrixColorFilter.setColorMatrixArray(this.mMatrix);
        setColorFilter((ColorFilter) null);
        setColorFilter(this.mMatrixColorFilter);
    }

    public final void updateIconDimens() {
        Trace.beginSection("StatusBarIconView#updateIconDimens");
        try {
            reloadDimens();
            updateDrawable(true);
            maybeUpdateIconScaleDimens();
        } finally {
            Trace.endSection();
        }
    }

    public final void updatePivot() {
        boolean zIsLayoutRtl = isLayoutRtl();
        float f = this.mIconScale;
        if (zIsLayoutRtl) {
            setPivotX(((f + 1.0f) / 2.0f) * getWidth());
        } else {
            setPivotX(((1.0f - f) / 2.0f) * getWidth());
        }
        setPivotY((getHeight() - (this.mIconScale * getWidth())) / 2.0f);
    }

    public void setNotification(StatusBarNotification statusBarNotification) {
        setNotification(statusBarNotification, statusBarNotification != null ? NotificationContentDescription.contentDescForNotification(((ImageView) this).mContext, statusBarNotification.getNotification()) : null);
    }

    public final boolean updateDrawable(boolean z) {
        if (this.mIcon == null) {
            return false;
        }
        if (OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusStatusBarIconControllerEx().updateStatusBarIconDrawable(this, this.mNotification, this.mIcon, z)) {
            return true;
        }
        return updateDrawable(null, z);
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public final void setVisibleState(int i, boolean z) {
        setVisibleState(i, z, null);
    }

    @Override // com.android.systemui.statusbar.StatusIconDisplayable
    public void setVisibleState(int i) {
        setVisibleState(i, true, null);
    }
}
