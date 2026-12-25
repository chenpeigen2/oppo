package com.oplus.systemui.notification.aod.notification;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ImageViewAodWrapper implements AodViewWrapper {
    public static final Companion Companion = new Companion();
    private final Lazy colorCustom$delegate;
    private final Lazy colorOther$delegate;
    private final Context context;
    private final Lazy expandIconColor$delegate;
    public ImageView view;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final int access$getCurrentColor(Companion companion, ImageView imageView) {
            companion.getClass();
            ColorFilter colorFilter = imageView.getColorFilter();
            PorterDuffColorFilter porterDuffColorFilter = colorFilter instanceof PorterDuffColorFilter ? (PorterDuffColorFilter) colorFilter : null;
            if (porterDuffColorFilter != null) {
                return porterDuffColorFilter.getColor();
            }
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ImageAodColor extends AodColor {
        public int curr;
        public final int end;
        private final Float endAlpha;
        public final int start;
        public int state;

        public ImageAodColor(int i, int i2, int i3, int i4, Float f) {
            super(i);
            this.state = i;
            this.curr = i2;
            this.start = i3;
            this.end = i4;
            this.endAlpha = f;
        }

        public final float getAlpha(float f) {
            Float f2 = this.endAlpha;
            if (f2 == null) {
                return 1.0f;
            }
            return DrawerArrowDrawable$$ExternalSyntheticOutline0.m(1.0f, f, 1.0f - this.endAlpha.floatValue(), f2.floatValue());
        }

        public final int getCurr() {
            return this.curr;
        }

        public final int getEnd() {
            return this.end;
        }

        public final Float getEndAlpha() {
            return this.endAlpha;
        }

        public final int getStart() {
            return this.start;
        }

        @Override // com.oplus.systemui.notification.aod.notification.AodColor
        public int getState() {
            return this.state;
        }

        public final void setCurr(int i) {
            this.curr = i;
        }

        @Override // com.oplus.systemui.notification.aod.notification.AodColor
        public void setState(int i) {
            this.state = i;
        }
    }

    public ImageViewAodWrapper(Context context) {
        this.context = context;
        ImageViewAodWrapper$$ExternalSyntheticLambda0 imageViewAodWrapper$$ExternalSyntheticLambda0 = new ImageViewAodWrapper$$ExternalSyntheticLambda0(0);
        imageViewAodWrapper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorOther$delegate = LazyKt__LazyJVMKt.lazy(imageViewAodWrapper$$ExternalSyntheticLambda0);
        ImageViewAodWrapper$$ExternalSyntheticLambda0 imageViewAodWrapper$$ExternalSyntheticLambda02 = new ImageViewAodWrapper$$ExternalSyntheticLambda0(1);
        imageViewAodWrapper$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.expandIconColor$delegate = LazyKt__LazyJVMKt.lazy(imageViewAodWrapper$$ExternalSyntheticLambda02);
        ImageViewAodWrapper$$ExternalSyntheticLambda0 imageViewAodWrapper$$ExternalSyntheticLambda03 = new ImageViewAodWrapper$$ExternalSyntheticLambda0(2);
        imageViewAodWrapper$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.colorCustom$delegate = LazyKt__LazyJVMKt.lazy(imageViewAodWrapper$$ExternalSyntheticLambda03);
    }

    private final int getColorCustom() {
        return ((Number) this.colorCustom$delegate.getValue()).intValue();
    }

    private final int getColorOther() {
        return ((Number) this.colorOther$delegate.getValue()).intValue();
    }

    private final int getExpandIconColor() {
        return ((Number) this.expandIconColor$delegate.getValue()).intValue();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public ImageAodColor createAodColor(int i) {
        Companion companion = Companion;
        return new ImageAodColor(2, Companion.access$getCurrentColor(companion, getView()), Companion.access$getCurrentColor(companion, getView()), i != 3 ? (i == 7 || i == 9) ? getColorCustom() : getColorOther() : getExpandIconColor(), i == 4 ? Float.valueOf(0.2f) : null);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ AodColor getAodColor() {
        return super.getAodColor();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public ImageView getView() {
        ImageView imageView = this.view;
        if (imageView != null) {
            return imageView;
        }
        return null;
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public boolean isSame(ImageAodColor imageAodColor) {
        return Companion.access$getCurrentColor(Companion, getView()) == imageAodColor.getCurr();
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void restoreColor(ImageAodColor imageAodColor) {
        if (imageAodColor.getStart() == 0) {
            getView().setColorFilter((ColorFilter) null);
        } else if (getView().getId() == 16909091) {
            getView().setColorFilter(imageAodColor.getStart(), PorterDuff.Mode.SRC_IN);
        } else {
            getView().setColorFilter(imageAodColor.getStart());
        }
        if (imageAodColor.getEndAlpha() != null) {
            getView().setTransitionAlpha(1.0f);
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public /* bridge */ /* synthetic */ void setAodColor(AodColor aodColor) {
        super.setAodColor(aodColor);
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void updateColor(ImageAodColor imageAodColor, float f) {
        imageAodColor.getClass();
        ArgbEvaluatorCompat argbEvaluatorCompat = ArgbEvaluatorCompat.getInstance();
        Integer numValueOf = Integer.valueOf(imageAodColor.start);
        Integer numValueOf2 = Integer.valueOf(imageAodColor.end);
        argbEvaluatorCompat.getClass();
        imageAodColor.setCurr(ArgbEvaluatorCompat.evaluate(f, numValueOf, numValueOf2).intValue());
        if (getView().getId() == 16909091) {
            getView().setColorFilter(imageAodColor.getCurr(), PorterDuff.Mode.SRC_IN);
        } else {
            getView().setColorFilter(imageAodColor.getCurr());
        }
        if (imageAodColor.getEndAlpha() != null) {
            getView().setTransitionAlpha(imageAodColor.getAlpha(f));
        }
    }

    @Override // com.oplus.systemui.notification.aod.notification.AodViewWrapper
    public void setView(ImageView imageView) {
        this.view = imageView;
    }
}
