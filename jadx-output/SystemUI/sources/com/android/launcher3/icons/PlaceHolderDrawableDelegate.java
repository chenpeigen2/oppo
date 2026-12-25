package com.android.launcher3.icons;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PlaceHolderDrawableDelegate implements FastBitmapDrawableDelegate {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final int fillColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PlaceHolderDelegateFactory implements FastBitmapDrawableDelegate.DelegateFactory {
        public final int loadingColor;

        public PlaceHolderDelegateFactory(Context context) {
            this.loadingColor = GraphicsUtils.getAttrColor(context, R.attr.loadingIconColor);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            return new PlaceHolderDrawableDelegate(bitmapInfo, paint, this.loadingColor);
        }
    }

    public PlaceHolderDrawableDelegate(BitmapInfo bitmapInfo, Paint paint, int i) {
        int iCompositeColors = ColorUtils.compositeColors(i, bitmapInfo.color);
        this.fillColor = iCompositeColors;
        paint.setColor(iCompositeColors);
    }

    public final void animateIconUpdate(final Drawable drawable) {
        int i = this.fillColor;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(Color.alpha(i), 0);
        valueAnimatorOfInt.setDuration(375L);
        PlaceHolderDrawableDelegate$$ExternalSyntheticLambda0 placeHolderDrawableDelegate$$ExternalSyntheticLambda0 = new PlaceHolderDrawableDelegate$$ExternalSyntheticLambda0();
        placeHolderDrawableDelegate$$ExternalSyntheticLambda0.f$0 = drawable;
        placeHolderDrawableDelegate$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        valueAnimatorOfInt.addUpdateListener(placeHolderDrawableDelegate$$ExternalSyntheticLambda0);
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.android.launcher3.icons.PlaceHolderDrawableDelegate$animateIconUpdate$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                drawable.setColorFilter(null);
            }
        });
        valueAnimatorOfInt.start();
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
        GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
        float f = iconShape.pathSize;
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.scale(rect.width() / f, rect.height() / f);
        float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        float f3 = f / 2.0f;
        canvas.scale(f2, f2, f3, f3);
        iconShape.shapeRenderer.render(canvas, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public /* bridge */ /* synthetic */ int getIconColor(BitmapInfo bitmapInfo) {
        return super.getIconColor(bitmapInfo);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public /* bridge */ /* synthetic */ void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public /* bridge */ /* synthetic */ void setAlpha(int i) {
        super.setAlpha(i);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public /* bridge */ /* synthetic */ void updateFilter(ColorFilter colorFilter) {
        super.updateFilter(colorFilter);
    }
}
