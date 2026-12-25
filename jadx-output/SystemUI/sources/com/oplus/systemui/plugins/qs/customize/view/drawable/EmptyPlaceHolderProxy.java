package com.oplus.systemui.plugins.qs.customize.view.drawable;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.systemui.R;
import com.oplus.posteffect.BlurDrawable;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.util.QSColorUtil;
import com.oplus.systemui.qs.base.springtransition.DrawableTransitionProperty;
import com.oplus.systemui.qs.base.util.QsColorUtil;
import com.oplus.systemui.qs.base.widget.QsViewBackgroundKt;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.QSBlurConfigProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class EmptyPlaceHolderProxy {
    public static final Companion Companion = new Companion();
    private final Lazy bottomBg$delegate;
    private final Context context;
    private final Lazy drawable$delegate;
    private final View targetView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class PlaceHolderLayerDrawable extends Drawable implements Drawable.Callback {
        public static final Companion Companion = new Companion();
        private final Context context;
        private final Drawable[] layers;
        public int wholeAlpha = 255;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public PlaceHolderLayerDrawable(Context context, Drawable[] drawableArr) {
            this.context = context;
            this.layers = drawableArr;
            for (Drawable drawable : drawableArr) {
                drawable.setCallback(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v5, types: [android.graphics.drawable.Drawable] */
        /* JADX WARN: Type inference failed for: r2v7, types: [com.oplus.posteffect.BlurDrawable, com.oplus.posteffect.drawable.BaseDrawable, com.oplus.posteffect.drawable.BlendDrawable] */
        /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r2v9 */
        public final PlaceHolderLayerDrawable copy() {
            Drawable drawableNewDrawable;
            List<??> list = ArraysKt___ArraysKt.toList(this.layers);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (?? Copy : list) {
                Drawable.ConstantState constantState = Copy.getConstantState();
                if (constantState != null && (drawableNewDrawable = constantState.newDrawable()) != null) {
                    Copy = drawableNewDrawable;
                } else if (Copy instanceof BlurDrawable) {
                    Copy = ((BlurDrawable) Copy).copy(this.context);
                    Copy.setShaderBlendParams(QSBlurConfigProvider.getSepEmptyHolderBlurConfig(this.context.getResources().getConfiguration().isNightModeActive(), 1.0f).getMixMultiShaderParams());
                    Companion companion = EmptyPlaceHolderProxy.Companion;
                    Context context = this.context;
                    companion.getClass();
                    float fDpToPxWithInitialDensity = CellCalculatorManager.Companion.getInstance(context).dpToPxWithInitialDensity(62.0f) / 2.0f;
                    Copy.setSmoothCorner(fDpToPxWithInitialDensity, fDpToPxWithInitialDensity, 1.0f, true);
                }
                arrayList.add(Copy);
            }
            PlaceHolderLayerDrawable placeHolderLayerDrawable = new PlaceHolderLayerDrawable(this.context, (Drawable[]) arrayList.toArray(new Drawable[0]));
            placeHolderLayerDrawable.wholeAlpha = this.wholeAlpha;
            return placeHolderLayerDrawable;
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int i = this.wholeAlpha;
            int i2 = 0;
            if (i == 255) {
                Drawable[] drawableArr = this.layers;
                int length = drawableArr.length;
                while (i2 < length) {
                    drawableArr[i2].draw(canvas);
                    i2++;
                }
                return;
            }
            canvas.saveLayerAlpha(null, i);
            Drawable[] drawableArr2 = this.layers;
            int length2 = drawableArr2.length;
            while (i2 < length2) {
                drawableArr2[i2].draw(canvas);
                i2++;
            }
            canvas.restore();
        }

        @Override // android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.wholeAlpha;
        }

        public final int getFgAlpha() {
            Drawable drawable = (Drawable) CollectionsKt___CollectionsKt.firstOrNull(ArraysKt___ArraysKt.toList(this.layers).subList(1, this.layers.length));
            if (drawable != null) {
                return drawable.getAlpha();
            }
            return 255;
        }

        public final Drawable[] getLayers() {
            return this.layers;
        }

        @Override // android.graphics.drawable.Drawable
        @Deprecated
        public int getOpacity() {
            Drawable drawable = (Drawable) ArraysKt___ArraysKt.firstOrNull(this.layers);
            if (drawable != null) {
                return drawable.getOpacity();
            }
            return -2;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            if (ArraysKt___ArraysKt.contains(this.layers, drawable)) {
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void onBoundsChange(Rect rect) {
            for (Drawable drawable : this.layers) {
                drawable.setBounds(rect);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            scheduleSelf(runnable, j);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            if (this.wholeAlpha != i) {
                this.wholeAlpha = i;
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            for (Drawable drawable : this.layers) {
                drawable.setColorFilter(colorFilter);
            }
        }

        public final void setFgAlpha(int i) {
            Drawable[] drawableArr = this.layers;
            int length = drawableArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                Drawable drawable = drawableArr[i2];
                int i4 = i3 + 1;
                if (i3 == 0) {
                    drawable.setAlpha(255 - i);
                } else {
                    drawable.setAlpha(i);
                }
                i2++;
                i3 = i4;
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            unscheduleSelf(runnable);
        }
    }

    /* renamed from: $r8$lambda$Aeki1dzKZbJT-PZGD_4ZT6YKjVY, reason: not valid java name */
    public static Drawable m10389$r8$lambda$Aeki1dzKZbJTPZGD_4ZT6YKjVY(EmptyPlaceHolderProxy emptyPlaceHolderProxy) {
        boolean zIsMixColorSupport = QsViewBackgroundKt.isMixColorSupport(emptyPlaceHolderProxy.context, QSColorUtil.isGaussBlurDisabled());
        Context context = emptyPlaceHolderProxy.context;
        return zIsMixColorSupport ? QSBlurConfigProvider.getSepEmptyHolderBlurDrawable$default(context, emptyPlaceHolderProxy.targetView.getViewRootImpl().getSurfaceControl(), CellCalculatorManager.Companion.getInstance(emptyPlaceHolderProxy.context).dpToPxWithInitialDensity(62.0f) / 2.0f, false, Float.valueOf(1.0f), 40) : context.getResources().getDrawable(R.drawable.empty_cell_placeholder, null);
    }

    public static PlaceHolderLayerDrawable $r8$lambda$YEZa34Ns4DG03q3zNJ8lzSRWNqg(EmptyPlaceHolderProxy emptyPlaceHolderProxy) {
        boolean zIsLowGaussianLevelColor = QsColorUtil.isLowGaussianLevelColor(emptyPlaceHolderProxy.context, true);
        Context context = emptyPlaceHolderProxy.context;
        Drawable drawable = zIsLowGaussianLevelColor ? context.getResources().getDrawable(R.drawable.qs_place_holder_fg_low, null) : context.getResources().getDrawable(R.drawable.qs_place_holder_fg, null);
        Context context2 = emptyPlaceHolderProxy.context;
        drawable.getClass();
        PlaceHolderLayerDrawable placeHolderLayerDrawable = new PlaceHolderLayerDrawable(context2, new Drawable[]{emptyPlaceHolderProxy.getBottomBg(), drawable});
        placeHolderLayerDrawable.setFgAlpha(255);
        return placeHolderLayerDrawable;
    }

    public EmptyPlaceHolderProxy(View view) {
        this.targetView = view;
        this.context = view.getContext();
        EmptyPlaceHolderProxy$$ExternalSyntheticLambda0 emptyPlaceHolderProxy$$ExternalSyntheticLambda0 = new EmptyPlaceHolderProxy$$ExternalSyntheticLambda0(0);
        emptyPlaceHolderProxy$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.bottomBg$delegate = LazyKt__LazyJVMKt.lazy(emptyPlaceHolderProxy$$ExternalSyntheticLambda0);
        EmptyPlaceHolderProxy$$ExternalSyntheticLambda0 emptyPlaceHolderProxy$$ExternalSyntheticLambda02 = new EmptyPlaceHolderProxy$$ExternalSyntheticLambda0(1);
        emptyPlaceHolderProxy$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.drawable$delegate = LazyKt__LazyJVMKt.lazy(emptyPlaceHolderProxy$$ExternalSyntheticLambda02);
    }

    private final Drawable getBottomBg() {
        return (Drawable) this.bottomBg$delegate.getValue();
    }

    public final Drawable copy() {
        return ((PlaceHolderLayerDrawable) getDrawable()).copy();
    }

    public final Drawable getDrawable() {
        return (Drawable) this.drawable$delegate.getValue();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PlaceHolderFgAlphaTransition extends DrawableTransitionProperty {
        public static final Companion Companion = new Companion();
        private static final String TAG = "PlaceHolderFgAlphaTransition";

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public PlaceHolderFgAlphaTransition(Drawable drawable) {
            super(drawable, Integer.MIN_VALUE);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
        public final void captureEndValue() {
            super.captureEndValue();
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[captureEndValue] " + getEndValue() + " for " + getTargetObject(), null, 8);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
        public final void captureStartValue() {
            super.captureStartValue();
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "[captureStartValue] " + getStartValue() + " for " + getTargetObject(), null, 8);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
        public Integer getValue() {
            Object targetObject = getTargetObject();
            PlaceHolderLayerDrawable placeHolderLayerDrawable = targetObject instanceof PlaceHolderLayerDrawable ? (PlaceHolderLayerDrawable) targetObject : null;
            return Integer.valueOf(placeHolderLayerDrawable != null ? placeHolderLayerDrawable.getFgAlpha() : 255);
        }

        @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
        public void setProgress(float f) {
            if (((Number) getStartValue()).intValue() != ((Number) getInvalidValue()).intValue() && ((Number) getEndValue()).intValue() != ((Number) getInvalidValue()).intValue()) {
                f = ((((Number) getEndValue()).intValue() - ((Number) getStartValue()).intValue()) * f) + ((Number) getStartValue()).floatValue();
            }
            setValue((int) f);
        }

        public void setValue(int i) {
            Object targetObject = getTargetObject();
            PlaceHolderLayerDrawable placeHolderLayerDrawable = targetObject instanceof PlaceHolderLayerDrawable ? (PlaceHolderLayerDrawable) targetObject : null;
            if (placeHolderLayerDrawable != null) {
                placeHolderLayerDrawable.setFgAlpha(i);
            }
        }

        @Override // com.oplus.systemui.qs.base.springtransition.TransitionProperty
        public /* bridge */ /* synthetic */ void setValue(Object obj) {
            setValue(((Number) obj).intValue());
        }
    }
}
