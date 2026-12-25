package com.android.systemui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PixelFormat;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.hardware.graphics.common.DisplayDecorationSupport;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.IndentingPrintWriter;
import android.util.Size;
import android.view.DisplayCutout;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KFunction;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ScreenDecorHwcLayer extends DisplayCutoutBaseView {
    public static final Companion Companion = new Companion();
    public final int bgColor;
    private final Paint clearPaint;
    public int color;
    public final int colorMode;
    private final ColorFilter cornerBgFilter;
    private ColorFilter cornerFilter;
    public final boolean debug;
    private final Paint debugTransparentRegionPaint;
    private final Lazy ex$delegate;
    public boolean hasBottomRoundedCorner;
    public boolean hasTopRoundedCorner;
    private final KFunction oplusInternalDrawer;
    public int roundedCornerBottomSize;
    private Drawable roundedCornerDrawableBottom;
    private Drawable roundedCornerDrawableTop;
    public int roundedCornerTopSize;
    private final Rect tempRect;
    public final Rect transparentRect;
    public final boolean useInvertedAlphaColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScreenDecorHwcLayer(Context context, DisplayDecorationSupport displayDecorationSupport, boolean z) {
        super(context);
        this.debug = z;
        this.color = -16777216;
        this.transparentRect = new Rect();
        this.tempRect = new Rect();
        this.ex$delegate = LazyKt__LazyJVMKt.lazy(new ScreenDecorHwcLayer$$ExternalSyntheticLambda0());
        this.oplusInternalDrawer = new ScreenDecorHwcLayer$oplusInternalDrawer$1(3, this, ScreenDecorHwcLayer.class, "drawInternal", "drawInternal(Landroid/graphics/Canvas;Landroid/graphics/drawable/Drawable;Landroid/util/Size;)V", 0);
        int i = displayDecorationSupport.format;
        if (i != 56) {
            Path$$ExternalSyntheticBUOutline0.m(FileProvider$$ExternalSyntheticOutline0.m("Attempting to use unsupported mode ", PixelFormat.formatToString(i)));
            throw null;
        }
        if (z) {
            setColor(-16711936);
            this.bgColor = 0;
            this.colorMode = 0;
            this.useInvertedAlphaColor = false;
            Paint paint = new Paint();
            paint.setColor(788594432);
            paint.setStyle(Paint.Style.FILL);
            this.debugTransparentRegionPaint = paint;
        } else {
            this.colorMode = 4;
            boolean z2 = displayDecorationSupport.alphaInterpretation == 0;
            this.useInvertedAlphaColor = z2;
            if (z2) {
                setColor(0);
                this.bgColor = -16777216;
            } else {
                setColor(-16777216);
                this.bgColor = 0;
            }
            this.debugTransparentRegionPaint = null;
        }
        this.cornerFilter = new PorterDuffColorFilter(this.color, PorterDuff.Mode.SRC_IN);
        this.cornerBgFilter = new PorterDuffColorFilter(this.bgColor, PorterDuff.Mode.SRC_OUT);
        Paint paint2 = new Paint();
        this.clearPaint = paint2;
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static final void access$drawInternal(ScreenDecorHwcLayer screenDecorHwcLayer, Canvas canvas, Drawable drawable, Size size) {
        Canvas canvas2;
        if (screenDecorHwcLayer.useInvertedAlphaColor) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, size.getWidth(), size.getHeight(), screenDecorHwcLayer.clearPaint);
            if (drawable != null) {
                drawable.setColorFilter(screenDecorHwcLayer.cornerBgFilter);
            }
        } else {
            canvas2 = canvas;
            if (drawable != null) {
                drawable.setColorFilter(screenDecorHwcLayer.cornerFilter);
            }
        }
        if (drawable != null) {
            drawable.draw(canvas2);
        }
        if (drawable != null) {
            drawable.clearColorFilter();
        }
    }

    private final OplusScreenDecorHwcLayerEx getEx() {
        return (OplusScreenDecorHwcLayerEx) this.ex$delegate.getValue();
    }

    private final void setColor(int i) {
        this.color = i;
        this.paint.setColor(i);
    }

    public final void calculateTransparentRect() {
        boolean z;
        boolean z2;
        this.transparentRect.set(0, 0, getWidth(), getHeight());
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null) {
            if (!displayCutout.getBoundingRectLeft().isEmpty()) {
                Rect rect = this.transparentRect;
                int i = displayCutout.getBoundingRectLeft().right;
                int i2 = this.transparentRect.left;
                if (i < i2) {
                    i = i2;
                }
                rect.left = i;
            }
            if (!displayCutout.getBoundingRectTop().isEmpty()) {
                Rect rect2 = this.transparentRect;
                int i3 = displayCutout.getBoundingRectTop().bottom;
                int i4 = this.transparentRect.top;
                if (i3 < i4) {
                    i3 = i4;
                }
                rect2.top = i3;
            }
            if (!displayCutout.getBoundingRectRight().isEmpty()) {
                Rect rect3 = this.transparentRect;
                int i5 = displayCutout.getBoundingRectRight().left;
                int i6 = this.transparentRect.right;
                if (i5 > i6) {
                    i5 = i6;
                }
                rect3.right = i5;
            }
            if (!displayCutout.getBoundingRectBottom().isEmpty()) {
                Rect rect4 = this.transparentRect;
                int i7 = displayCutout.getBoundingRectBottom().top;
                int i8 = this.transparentRect.bottom;
                if (i7 > i8) {
                    i7 = i8;
                }
                rect4.bottom = i7;
            }
        }
        if (!this.protectionRect.isEmpty()) {
            float fCenterX = this.protectionRect.centerX();
            float fCenterY = this.protectionRect.centerY();
            float cameraProtectionProgress = getCameraProtectionProgress() * (fCenterX - this.protectionRect.left);
            float cameraProtectionProgress2 = getCameraProtectionProgress() * (fCenterY - this.protectionRect.top);
            this.tempRect.set((int) Math.floor(fCenterX - cameraProtectionProgress), (int) Math.floor(fCenterY - cameraProtectionProgress2), (int) Math.ceil(fCenterX + cameraProtectionProgress), (int) Math.ceil(fCenterY + cameraProtectionProgress2));
            Rect rect5 = this.tempRect;
            int i9 = rect5.left;
            int i10 = rect5.top;
            int width = getWidth() - this.tempRect.right;
            int height = getHeight() - this.tempRect.bottom;
            int iMinOf = ComparisonsKt___ComparisonsJvmKt.minOf(i9, i10, width, height);
            if (iMinOf == i9) {
                Rect rect6 = this.transparentRect;
                int i11 = this.tempRect.right;
                int i12 = rect6.left;
                if (i11 < i12) {
                    i11 = i12;
                }
                rect6.left = i11;
            } else if (iMinOf == i10) {
                Rect rect7 = this.transparentRect;
                int i13 = this.tempRect.bottom;
                int i14 = rect7.top;
                if (i13 < i14) {
                    i13 = i14;
                }
                rect7.top = i13;
            } else if (iMinOf == width) {
                Rect rect8 = this.transparentRect;
                int i15 = this.tempRect.left;
                int i16 = rect8.right;
                if (i15 > i16) {
                    i15 = i16;
                }
                rect8.right = i15;
            } else if (iMinOf == height) {
                Rect rect9 = this.transparentRect;
                int i17 = this.tempRect.top;
                int i18 = rect9.bottom;
                if (i17 > i18) {
                    i17 = i18;
                }
                rect9.bottom = i17;
            }
        }
        DisplayCutout displayCutout2 = this.displayInfo.displayCutout;
        if (displayCutout2 != null) {
            z2 = (displayCutout2.getBoundingRectTop().isEmpty() && displayCutout2.getBoundingRectBottom().isEmpty()) ? false : true;
            z = (displayCutout2.getBoundingRectLeft().isEmpty() && displayCutout2.getBoundingRectRight().isEmpty()) ? false : true;
        } else {
            z = false;
            z2 = false;
        }
        if (getWidth() < getHeight()) {
            if (z2 || !z) {
                Rect rect10 = this.transparentRect;
                int roundedCornerSizeByPosition = getRoundedCornerSizeByPosition(1);
                Rect rect11 = this.transparentRect;
                int i19 = rect11.top;
                if (roundedCornerSizeByPosition < i19) {
                    roundedCornerSizeByPosition = i19;
                }
                rect10.top = roundedCornerSizeByPosition;
                int height2 = getHeight() - getRoundedCornerSizeByPosition(3);
                int i20 = this.transparentRect.bottom;
                if (height2 > i20) {
                    height2 = i20;
                }
                rect11.bottom = height2;
                return;
            }
            Rect rect12 = this.transparentRect;
            int roundedCornerSizeByPosition2 = getRoundedCornerSizeByPosition(0);
            Rect rect13 = this.transparentRect;
            int i21 = rect13.left;
            if (roundedCornerSizeByPosition2 < i21) {
                roundedCornerSizeByPosition2 = i21;
            }
            rect12.left = roundedCornerSizeByPosition2;
            int width2 = getWidth() - getRoundedCornerSizeByPosition(2);
            int i22 = this.transparentRect.right;
            if (width2 > i22) {
                width2 = i22;
            }
            rect13.right = width2;
            return;
        }
        if (!z2 || z) {
            Rect rect14 = this.transparentRect;
            int roundedCornerSizeByPosition3 = getRoundedCornerSizeByPosition(0);
            Rect rect15 = this.transparentRect;
            int i23 = rect15.left;
            if (roundedCornerSizeByPosition3 < i23) {
                roundedCornerSizeByPosition3 = i23;
            }
            rect14.left = roundedCornerSizeByPosition3;
            int width3 = getWidth() - getRoundedCornerSizeByPosition(2);
            int i24 = this.transparentRect.right;
            if (width3 > i24) {
                width3 = i24;
            }
            rect15.right = width3;
            return;
        }
        Rect rect16 = this.transparentRect;
        int roundedCornerSizeByPosition4 = getRoundedCornerSizeByPosition(1);
        Rect rect17 = this.transparentRect;
        int i25 = rect17.top;
        if (roundedCornerSizeByPosition4 < i25) {
            roundedCornerSizeByPosition4 = i25;
        }
        rect16.top = roundedCornerSizeByPosition4;
        int height3 = getHeight() - getRoundedCornerSizeByPosition(3);
        int i26 = this.transparentRect.bottom;
        if (height3 > i26) {
            height3 = i26;
        }
        rect17.bottom = height3;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        indentingPrintWriterAsIndenting.println("ScreenDecorHwcLayer:");
        super.dump(printWriter);
        indentingPrintWriterAsIndenting.println("this=" + this);
        indentingPrintWriterAsIndenting.println("transparentRect=" + this.transparentRect);
        ExpandHelper$$ExternalSyntheticOutline0.m("hasTopRoundedCorner=", this.hasTopRoundedCorner, indentingPrintWriterAsIndenting);
        ExpandHelper$$ExternalSyntheticOutline0.m("hasBottomRoundedCorner=", this.hasBottomRoundedCorner, indentingPrintWriterAsIndenting);
        indentingPrintWriterAsIndenting.println("roundedCornerTopSize=" + this.roundedCornerTopSize);
        indentingPrintWriterAsIndenting.println("roundedCornerBottomSize=" + this.roundedCornerBottomSize);
        indentingPrintWriterAsIndenting.decreaseIndent();
    }

    @Override // android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return false;
        }
        calculateTransparentRect();
        if (this.debug) {
            region.setEmpty();
            return false;
        }
        region.op(this.transparentRect, Region.Op.INTERSECT);
        return false;
    }

    public final int getColorMode() {
        return this.colorMode;
    }

    public final int getRoundedCornerSizeByPosition(int i) {
        int displayRotation = (getDisplayRotation() + i) % 4;
        if (displayRotation == 0) {
            int i2 = this.roundedCornerTopSize;
            int i3 = this.roundedCornerBottomSize;
            return i2 < i3 ? i3 : i2;
        }
        if (displayRotation == 1) {
            return this.roundedCornerTopSize;
        }
        if (displayRotation == 2) {
            int i4 = this.roundedCornerTopSize;
            int i5 = this.roundedCornerBottomSize;
            return i4 < i5 ? i5 : i4;
        }
        if (displayRotation == 3) {
            return this.roundedCornerBottomSize;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Incorrect position: "));
        return 0;
    }

    @Override // com.android.systemui.DisplayCutoutBaseView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getParent().requestTransparentRegion(this);
        updateColors();
    }

    @Override // com.android.systemui.DisplayCutoutBaseView, android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        int width;
        int width2;
        if (this.useInvertedAlphaColor) {
            canvas.drawColor(this.bgColor);
        }
        int displayRotation = (360 - (getDisplayRotation() * 90)) % 360;
        canvas.save();
        canvas.rotate(displayRotation);
        int i2 = 0;
        if (displayRotation == 0 || displayRotation == 90) {
            i = 0;
        } else {
            if (displayRotation == 180) {
                width2 = getWidth();
            } else {
                if (displayRotation != 270) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(displayRotation, "Incorrect degree: "));
                    return;
                }
                width2 = getHeight();
            }
            i = -width2;
        }
        float f = i;
        if (displayRotation != 0) {
            if (displayRotation == 90) {
                width = getWidth();
            } else if (displayRotation == 180) {
                width = getHeight();
            } else if (displayRotation != 270) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(displayRotation, "Incorrect degree: "));
                return;
            }
            i2 = -width;
        }
        canvas.translate(f, i2);
        int height = (displayRotation == 90 || displayRotation == 270) ? getHeight() : getWidth();
        int width3 = (displayRotation == 90 || displayRotation == 270) ? getWidth() : getHeight();
        getEx().drawRoundedCorners(canvas, height, width3, (Function3) this.oplusInternalDrawer);
        getEx().drawCutout(canvas, height, width3, (Function3) this.oplusInternalDrawer);
        canvas.restore();
        Paint paint = this.debugTransparentRegionPaint;
        if (paint != null) {
            canvas.drawRect(this.transparentRect, paint);
        }
    }

    @Override // com.android.systemui.DisplayCutoutBaseView
    public final void onUpdate() {
        getParent().requestTransparentRegion(this);
    }

    public final void setDebugColor(int i) {
        if (this.debug && this.color != i) {
            setColor(i);
            updateColors();
            invalidate();
        }
    }

    public final void updateColors() {
        if (!this.debug) {
            getViewRootImpl().setDisplayDecoration(true);
        }
        this.cornerFilter = new PorterDuffColorFilter(this.color, PorterDuff.Mode.SRC_IN);
        boolean z = this.useInvertedAlphaColor;
        Paint paint = this.paint;
        if (z) {
            paint.set(this.clearPaint);
        } else {
            paint.setColor(this.color);
            this.paint.setStyle(Paint.Style.FILL);
        }
    }

    public final void updateOplusCutoutDrawable(Drawable drawable) {
        getEx().updateCutoutDrawable(drawable);
        invalidate();
    }

    public final void updateOplusCutoutDrawableExistenceAndSize(boolean z, Size size) {
        if (getEx().updateCutoutExistenceAndSize(z, size)) {
            requestLayout();
        }
    }

    public final void updateRoundedCornerDrawable(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        this.roundedCornerDrawableTop = drawable;
        this.roundedCornerDrawableBottom = drawable3;
        getEx().updateRoundedCornerDrawable(drawable, drawable2, drawable3, drawable4);
        Drawable drawable5 = this.roundedCornerDrawableTop;
        if (drawable5 != null) {
            int i = this.roundedCornerTopSize;
            drawable5.setBounds(0, 0, i, i);
        }
        Drawable drawable6 = this.roundedCornerDrawableBottom;
        if (drawable6 != null) {
            int i2 = this.roundedCornerBottomSize;
            drawable6.setBounds(0, 0, i2, i2);
        }
        invalidate();
        invalidate();
    }

    public final void updateRoundedCornerExistenceAndSize(boolean z, boolean z2, Size size, Size size2) {
        if (this.hasTopRoundedCorner == z && this.hasBottomRoundedCorner == z2 && getEx().isRoundedCornerExistenceAndSizeSame(z, z2, size, size2)) {
            return;
        }
        this.hasTopRoundedCorner = z;
        this.hasBottomRoundedCorner = z2;
        this.roundedCornerTopSize = size.getWidth();
        this.roundedCornerBottomSize = size2.getWidth();
        getEx().updateRoundedCornerExistenceAndSize(z, z2, size, size2);
        Drawable drawable = this.roundedCornerDrawableTop;
        if (drawable != null) {
            int i = this.roundedCornerTopSize;
            drawable.setBounds(0, 0, i, i);
        }
        Drawable drawable2 = this.roundedCornerDrawableBottom;
        if (drawable2 != null) {
            int i2 = this.roundedCornerBottomSize;
            drawable2.setBounds(0, 0, i2, i2);
        }
        invalidate();
        requestLayout();
    }
}
