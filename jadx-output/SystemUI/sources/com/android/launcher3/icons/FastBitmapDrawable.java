package com.android.launcher3.icons;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.FloatProperty;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class FastBitmapDrawable extends Drawable implements Drawable.Callback {
    private final Drawable badge;
    public final BitmapInfo bitmapInfo;
    public final int creationFlags;
    private final FastBitmapDrawableDelegate delegate;
    private final FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
    public final float disabledAlpha;
    public boolean hoverScaleEnabledForDisplay;
    private final IconShape iconShape;
    public boolean isAnimationEnabled;
    public boolean isDisabled;
    public boolean isHovered;
    public boolean isPressed;
    protected final Paint paint;
    public int paintAlpha;
    private ColorFilter paintFilter;
    public float scale;
    public ObjectAnimator scaleAnimation;
    public static final Companion Companion = new Companion();
    private static final Interpolator ACCEL = new AccelerateInterpolator();
    private static final Interpolator DEACCEL = new DecelerateInterpolator();
    private static final Interpolator HOVER_EMPHASIZED_DECELERATE_INTERPOLATOR = new PathInterpolator(0.05f, 0.7f, 0.1f, 1.0f);
    public static final FloatProperty<FastBitmapDrawable> SCALE = new FastBitmapDrawable$Companion$SCALE$1(SurfaceAnimValueHolder.PROPERTY_SCALE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FastBitmapConstantState extends Drawable.ConstantState {
        private final Drawable.ConstantState badgeConstantState;
        private final BitmapInfo bitmapInfo;
        public final int creationFlags;
        private final FastBitmapDrawableDelegate.DelegateFactory delegateFactory;
        public final float disabledAlpha;
        private final IconShape iconShape;
        public final boolean isDisabled;
        public final int level;

        public FastBitmapConstantState(BitmapInfo bitmapInfo, boolean z, Drawable.ConstantState constantState, IconShape iconShape, int i, float f, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i2) {
            this.bitmapInfo = bitmapInfo;
            this.isDisabled = z;
            this.badgeConstantState = constantState;
            this.iconShape = iconShape;
            this.creationFlags = i;
            this.disabledAlpha = f;
            this.delegateFactory = delegateFactory;
            this.level = i2;
        }

        public final BitmapInfo component1() {
            return this.bitmapInfo;
        }

        public final Drawable.ConstantState component3() {
            return this.badgeConstantState;
        }

        public final IconShape component4() {
            return this.iconShape;
        }

        public final FastBitmapDrawableDelegate.DelegateFactory component7() {
            return this.delegateFactory;
        }

        public final FastBitmapConstantState copy(BitmapInfo bitmapInfo, boolean z, Drawable.ConstantState constantState, IconShape iconShape, int i, float f, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i2) {
            return new FastBitmapConstantState(bitmapInfo, z, constantState, iconShape, i, f, delegateFactory, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FastBitmapConstantState)) {
                return false;
            }
            FastBitmapConstantState fastBitmapConstantState = (FastBitmapConstantState) obj;
            return Intrinsics.areEqual(this.bitmapInfo, fastBitmapConstantState.bitmapInfo) && this.isDisabled == fastBitmapConstantState.isDisabled && Intrinsics.areEqual(this.badgeConstantState, fastBitmapConstantState.badgeConstantState) && Intrinsics.areEqual(this.iconShape, fastBitmapConstantState.iconShape) && this.creationFlags == fastBitmapConstantState.creationFlags && Float.compare(this.disabledAlpha, fastBitmapConstantState.disabledAlpha) == 0 && Intrinsics.areEqual(this.delegateFactory, fastBitmapConstantState.delegateFactory) && this.level == fastBitmapConstantState.level;
        }

        public final Drawable.ConstantState getBadgeConstantState() {
            return this.badgeConstantState;
        }

        public final BitmapInfo getBitmapInfo() {
            return this.bitmapInfo;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public final int getCreationFlags() {
            return this.creationFlags;
        }

        public final FastBitmapDrawableDelegate.DelegateFactory getDelegateFactory() {
            return this.delegateFactory;
        }

        public final float getDisabledAlpha() {
            return this.disabledAlpha;
        }

        public final IconShape getIconShape() {
            return this.iconShape;
        }

        public final int getLevel() {
            return this.level;
        }

        public final int hashCode() {
            int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.bitmapInfo.hashCode() * 31, 31, this.isDisabled);
            Drawable.ConstantState constantState = this.badgeConstantState;
            return Integer.hashCode(this.level) + ((this.delegateFactory.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.disabledAlpha, MonoSpline$$ExternalSyntheticOutline0.m(this.creationFlags, (this.iconShape.hashCode() + ((iM + (constantState == null ? 0 : constantState.hashCode())) * 31)) * 31, 31), 31)) * 31);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public FastBitmapDrawable newDrawable() {
            BitmapInfo bitmapInfo = this.bitmapInfo;
            IconShape iconShape = this.iconShape;
            FastBitmapDrawableDelegate.DelegateFactory delegateFactory = this.delegateFactory;
            int i = this.creationFlags;
            Drawable.ConstantState constantState = this.badgeConstantState;
            FastBitmapDrawable fastBitmapDrawable = new FastBitmapDrawable(bitmapInfo, iconShape, delegateFactory, i, this.disabledAlpha, constantState != null ? constantState.newDrawable() : null);
            fastBitmapDrawable.setDisabled(this.isDisabled);
            fastBitmapDrawable.setLevel(this.level);
            return fastBitmapDrawable;
        }

        public String toString() {
            BitmapInfo bitmapInfo = this.bitmapInfo;
            boolean z = this.isDisabled;
            Drawable.ConstantState constantState = this.badgeConstantState;
            IconShape iconShape = this.iconShape;
            int i = this.creationFlags;
            float f = this.disabledAlpha;
            FastBitmapDrawableDelegate.DelegateFactory delegateFactory = this.delegateFactory;
            int i2 = this.level;
            StringBuilder sb = new StringBuilder("FastBitmapConstantState(bitmapInfo=");
            sb.append(bitmapInfo);
            sb.append(", isDisabled=");
            sb.append(z);
            sb.append(", badgeConstantState=");
            sb.append(constantState);
            sb.append(", iconShape=");
            sb.append(iconShape);
            sb.append(", creationFlags=");
            IconProvider$$ExternalSyntheticOutline0.m(f, i, ", disabledAlpha=", ", delegateFactory=", sb);
            sb.append(delegateFactory);
            sb.append(", level=");
            sb.append(i2);
            sb.append(")");
            return sb.toString();
        }
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i, float f, Drawable drawable) {
        this.iconShape = iconShape;
        this.delegateFactory = delegateFactory;
        this.creationFlags = i;
        this.disabledAlpha = f;
        this.badge = drawable;
        bitmapInfo = bitmapInfo == null ? BitmapInfo.LOW_RES_INFO : bitmapInfo;
        this.bitmapInfo = bitmapInfo;
        this.isAnimationEnabled = true;
        Paint paint = new Paint(3);
        this.paint = paint;
        this.delegate = delegateFactory.newDelegate(bitmapInfo, iconShape, paint, this);
        this.hoverScaleEnabledForDisplay = true;
        this.scale = 1.0f;
        this.paintAlpha = 255;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    public static final ColorFilter getDisabledColorFilter() {
        return Companion.getDisabledColorFilter();
    }

    public static /* synthetic */ void getScaleAnimation$annotations() {
    }

    public static /* synthetic */ void isHovered$annotations() {
    }

    public static /* synthetic */ void isPressed$annotations() {
    }

    public static final void setBadgeBounds(Drawable drawable, Rect rect) {
        Companion.setBadgeBounds(drawable, rect);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.scale == 1.0f) {
            this.delegate.drawContent(this.bitmapInfo, this.iconShape, canvas, getBounds(), this.paint);
            Drawable drawable = this.badge;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        int iSave = canvas.save();
        Rect bounds = getBounds();
        float f = this.scale;
        canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
        this.delegate.drawContent(this.bitmapInfo, this.iconShape, canvas, bounds, this.paint);
        Drawable drawable2 = this.badge;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.paintAlpha;
    }

    public final float getAnimatedScale() {
        if (this.scaleAnimation == null) {
            return 1.0f;
        }
        return this.scale;
    }

    public final Drawable getBadge() {
        return this.badge;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.paint.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public FastBitmapConstantState getConstantState() {
        BitmapInfo bitmapInfo = this.bitmapInfo;
        boolean z = this.isDisabled;
        Drawable drawable = this.badge;
        return new FastBitmapConstantState(bitmapInfo, z, drawable != null ? drawable.getConstantState() : null, this.iconShape, this.creationFlags, this.disabledAlpha, this.delegateFactory, getLevel());
    }

    public final FastBitmapDrawableDelegate getDelegate() {
        return this.delegate;
    }

    public final boolean getHoverScaleEnabledForDisplay() {
        return this.hoverScaleEnabledForDisplay;
    }

    public final int getIconColor() {
        return this.delegate.getIconColor(this.bitmapInfo);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.bitmapInfo.icon.getHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.bitmapInfo.icon.getWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return getBounds().width();
    }

    @Override // android.graphics.drawable.Drawable
    @Deprecated
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        if (drawable == this.badge) {
            invalidateSelf();
        }
    }

    public final boolean isSameInfo(BitmapInfo bitmapInfo) {
        return this.bitmapInfo == bitmapInfo;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.badge;
        if (drawable != null) {
            Companion.setBadgeBounds(drawable, rect);
        }
        this.delegate.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i) {
        this.delegate.getClass();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        if (!this.isAnimationEnabled) {
            return false;
        }
        int length = iArr.length;
        int i = 0;
        boolean z2 = false;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            int i2 = iArr[i];
            if (i2 == 16842919) {
                z = true;
                break;
            }
            if (i2 == 16843623 && this.hoverScaleEnabledForDisplay) {
                z2 = true;
            }
            i++;
        }
        if (this.isPressed == z && this.isHovered == z2) {
            return false;
        }
        ObjectAnimator objectAnimator = this.scaleAnimation;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        float f = 1.1f;
        if (!z && !z2) {
            f = 1.0f;
        }
        if (this.scale != f) {
            if (isVisible()) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, SCALE, f);
                objectAnimatorOfFloat.setDuration(z != this.isPressed ? 200L : 300L);
                objectAnimatorOfFloat.setInterpolator(z != this.isPressed ? z ? ACCEL : DEACCEL : HOVER_EMPHASIZED_DECELERATE_INTERPOLATOR);
                this.scaleAnimation = objectAnimatorOfFloat;
                objectAnimatorOfFloat.start();
            } else {
                this.scale = f;
                invalidateSelf();
            }
        }
        this.isPressed = z;
        this.isHovered = z2;
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        if (drawable == this.badge) {
            scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.paintAlpha != i) {
            this.paintAlpha = i;
            this.paint.setAlpha(i);
            invalidateSelf();
            Drawable drawable = this.badge;
            if (drawable != null) {
                drawable.setAlpha(i);
            }
            this.delegate.setAlpha(i);
        }
    }

    public final void setAnimationEnabled(boolean z) {
        this.isAnimationEnabled = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.paintFilter = colorFilter;
        updateFilter();
    }

    public final void setDisabled(boolean z) {
        if (this.isDisabled != z) {
            this.isDisabled = z;
            Drawable drawable = this.badge;
            if (drawable instanceof FastBitmapDrawable) {
                ((FastBitmapDrawable) drawable).setDisabled(z);
            }
            updateFilter();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z) {
        this.paint.setFilterBitmap(z);
        this.paint.setAntiAlias(z);
    }

    public final void setHoverScaleEnabledForDisplay(boolean z) {
        this.hoverScaleEnabledForDisplay = z;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        this.delegate.onVisibilityChanged(z);
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public final void updateFilter() {
        ColorFilter disabledColorFilter = this.isDisabled ? Companion.getDisabledColorFilter(this.disabledAlpha) : this.paintFilter;
        this.paint.setColorFilter(disabledColorFilter);
        Drawable drawable = this.badge;
        if (drawable != null) {
            drawable.setColorFilter(disabledColorFilter);
        }
        this.delegate.updateFilter(disabledColorFilter);
        invalidateSelf();
    }

    public static final ColorFilter getDisabledColorFilter(float f) {
        return Companion.getDisabledColorFilter(f);
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape) {
        this(bitmapInfo, iconShape, (FastBitmapDrawableDelegate.DelegateFactory) null, 0, 0.0f, 60);
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory) {
        this(bitmapInfo, iconShape, delegateFactory, 0, 0.0f, 56);
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i) {
        this(bitmapInfo, iconShape, delegateFactory, i, 0.0f, 48);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getHOVERED_SCALE$annotations() {
        }

        public static /* synthetic */ void getPRESSED_SCALE$annotations() {
        }

        public static /* synthetic */ void getSCALE$annotations() {
        }

        public final ColorFilter getDisabledColorFilter(float f) {
            ColorMatrix colorMatrix = new ColorMatrix();
            ColorMatrix colorMatrix2 = new ColorMatrix();
            colorMatrix2.setSaturation(0.0f);
            float[] array = colorMatrix.getArray();
            array[0] = 0.5f;
            array[6] = 0.5f;
            array[12] = 0.5f;
            array[4] = 127.0f;
            array[9] = 127.0f;
            array[14] = 127.0f;
            array[18] = f;
            colorMatrix2.preConcat(colorMatrix);
            return new ColorMatrixColorFilter(colorMatrix2);
        }

        public final void setBadgeBounds(Drawable drawable, Rect rect) {
            BaseIconFactory.Companion companion = BaseIconFactory.Companion;
            int iWidth = rect.width();
            companion.getClass();
            int i = (int) (iWidth * 0.444f);
            int i2 = rect.right;
            int i3 = rect.bottom;
            drawable.setBounds(i2 - i, i3 - i, i2, i3);
        }

        public final ColorFilter getDisabledColorFilter() {
            return getDisabledColorFilter(1.0f);
        }
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i, float f) {
        this(bitmapInfo, iconShape, delegateFactory, i, f, 32);
    }

    public /* synthetic */ FastBitmapDrawable(BitmapInfo bitmapInfo, IconShape iconShape, FastBitmapDrawableDelegate.DelegateFactory delegateFactory, int i, float f, int i2) {
        this(bitmapInfo, (i2 & 2) != 0 ? IconShape.EMPTY : iconShape, (i2 & 4) != 0 ? FastBitmapDrawableDelegate.SimpleDelegateFactory.INSTANCE : delegateFactory, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? 1.0f : f, (Drawable) null);
    }

    public FastBitmapDrawable(BitmapInfo bitmapInfo) {
        this(bitmapInfo, (IconShape) null, (FastBitmapDrawableDelegate.DelegateFactory) null, 0, 0.0f, 62);
    }

    public FastBitmapDrawable(Bitmap bitmap) {
        this(bitmap, 0);
    }

    public FastBitmapDrawable(Bitmap bitmap, int i) {
        this(BitmapInfo.Companion.of(bitmap, i, IconShape.EMPTY), (IconShape) null, (FastBitmapDrawableDelegate.DelegateFactory) null, 0, 0.0f, 62);
    }
}
