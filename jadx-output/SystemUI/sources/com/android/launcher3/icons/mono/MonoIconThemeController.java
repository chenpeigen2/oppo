package com.android.launcher3.icons.mono;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import com.android.launcher3.BadgeProvider;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.ClockDrawableWrapper;
import com.android.launcher3.icons.ComputationType;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.IconThemeController;
import com.android.launcher3.icons.LuminanceComputer;
import com.android.launcher3.icons.MonochromeIconFactory;
import com.android.launcher3.icons.SourceHint;
import com.android.launcher3.icons.ThemedBitmap;
import com.heytap.accessory.constant.FastPairConstants;
import java.lang.invoke.VarHandle;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MonoIconThemeController implements IconThemeController {
    private final BadgeProvider badgeProvider;
    private final Function1 colorProvider;
    public final boolean shouldForceThemeIcon;
    private final String themeID = "with-theme";

    public MonoIconThemeController(boolean z, Function1 function1) {
        this.shouldForceThemeIcon = z;
        this.colorProvider = function1;
        this.badgeProvider = new BadgeProvider.ColoredBadgeProvider(function1);
    }

    @Override // com.android.launcher3.icons.IconThemeController
    public AdaptiveIconDrawable createThemedAdaptiveIcon(Context context, AdaptiveIconDrawable adaptiveIconDrawable, BitmapInfo bitmapInfo) {
        adaptiveIconDrawable.mutate();
        Drawable monochrome = adaptiveIconDrawable.getMonochrome();
        if (monochrome != null) {
            ColorList colorList = (ColorList) this.colorProvider.invoke(context);
            monochrome.setTint(colorList.getIconForegroundColor());
            return new AdaptiveIconDrawable(new ColorDrawable(colorList.getIconBackgroundColor()), monochrome);
        }
        ThemedBitmap themedBitmap = bitmapInfo != null ? bitmapInfo.getThemedBitmap() : null;
        MonoThemedBitmap monoThemedBitmap = themedBitmap instanceof MonoThemedBitmap ? (MonoThemedBitmap) themedBitmap : null;
        if (monoThemedBitmap == null) {
            return adaptiveIconDrawable;
        }
        ColorList updatedColors = monoThemedBitmap.getUpdatedColors(context);
        int iconBackgroundColor = updatedColors.getIconBackgroundColor();
        int iconForegroundColor = updatedColors.getIconForegroundColor();
        ScaledMonoDrawable scaledMonoDrawable = new ScaledMonoDrawable(monoThemedBitmap.getMono());
        scaledMonoDrawable.setColorFilter(new BlendModeColorFilter(iconBackgroundColor, BlendMode.SRC));
        ScaledMonoDrawable scaledMonoDrawable2 = new ScaledMonoDrawable(monoThemedBitmap.getMono());
        BlendMode blendMode = BlendMode.SRC_IN;
        scaledMonoDrawable2.setColorFilter(new BlendModeColorFilter(iconForegroundColor, blendMode));
        LayerDrawable layerDrawable = new LayerDrawable(new ScaledMonoDrawable[]{scaledMonoDrawable, scaledMonoDrawable2});
        ColorDrawable colorDrawable = new ColorDrawable(iconBackgroundColor);
        colorDrawable.setColorFilter(new BlendModeColorFilter(iconForegroundColor, blendMode));
        return new AdaptiveIconDrawable(colorDrawable, layerDrawable);
    }

    @Override // com.android.launcher3.icons.IconThemeController
    public ThemedBitmap createThemedBitmap(AdaptiveIconDrawable adaptiveIconDrawable, BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory, SourceHint sourceHint) {
        Drawable monochrome;
        FastBitmapDrawableDelegate.DelegateFactory delegateFactory = bitmapInfo.getDelegateFactory();
        if (delegateFactory instanceof ClockDrawableWrapper.ClockAnimationInfo) {
            ClockDrawableWrapper.ClockAnimationInfo clockAnimationInfo = (ClockDrawableWrapper.ClockAnimationInfo) delegateFactory;
            Drawable drawableNewDrawable = clockAnimationInfo.getBaseDrawableState().newDrawable();
            AdaptiveIconDrawable adaptiveIconDrawable2 = drawableNewDrawable instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawableNewDrawable : null;
            Drawable drawableMutate = (adaptiveIconDrawable2 == null || (monochrome = adaptiveIconDrawable2.getMonochrome()) == null) ? null : monochrome.mutate();
            if (!(drawableMutate instanceof LayerDrawable)) {
                return ThemedBitmap.NOT_SUPPORTED;
            }
            Drawable.ConstantState constantState = new AdaptiveIconDrawable(null, drawableMutate).getConstantState();
            constantState.getClass();
            return new ClockThemedBitmap(ClockDrawableWrapper.ClockAnimationInfo.copy$default(clockAnimationInfo, constantState, 0, null, 447), this.colorProvider);
        }
        Drawable monochrome2 = adaptiveIconDrawable.getMonochrome();
        if (monochrome2 != null) {
            InsetDrawable insetDrawable = new InsetDrawable(monochrome2, -AdaptiveIconDrawable.getExtraInsetFraction());
            int i = baseIconFactory.iconBitmapSize;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
            insetDrawable.setBounds(0, 0, i, i);
            insetDrawable.draw(new Canvas(bitmapCreateBitmap));
            return new MonoThemedBitmap(bitmapCreateBitmap, this.colorProvider, null);
        }
        if (!this.shouldForceThemeIcon) {
            return ThemedBitmap.NOT_SUPPORTED;
        }
        int width = bitmapInfo.icon.getWidth();
        MonochromeIconFactory monochromeIconFactory = new MonochromeIconFactory();
        monochromeIconFactory.mLuminanceDiff = Double.NaN;
        int iRound = Math.round(width * 2 * (1.0f / ((AdaptiveIconDrawable.getExtraInsetFraction() * 2.0f) + 1.0f)));
        monochromeIconFactory.mBitmapSize = iRound;
        int i2 = iRound * iRound;
        byte[] bArr = new byte[i2];
        monochromeIconFactory.mPixels = bArr;
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iRound, iRound, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        monochromeIconFactory.mFlatCanvas = canvas;
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(iRound, iRound, Bitmap.Config.ALPHA_8);
        monochromeIconFactory.mAlphaBitmap = bitmapCreateBitmap3;
        Canvas canvas2 = new Canvas(bitmapCreateBitmap3);
        Paint paint = new Paint(2);
        monochromeIconFactory.mDrawPaint = paint;
        paint.setColor(-1);
        monochromeIconFactory.mSrcRect = new Rect(0, 0, iRound, iRound);
        Paint paint2 = new Paint(2);
        paint2.setBlendMode(BlendMode.SRC);
        float[] array = new ColorMatrix().getArray();
        array[17] = 0.3333f;
        array[16] = 0.3333f;
        array[15] = 0.3333f;
        array[19] = 0.0f;
        array[18] = 0.0f;
        paint2.setColorFilter(new ColorMatrixColorFilter(array));
        VarHandle.storeStoreFence();
        canvas.drawColor(-16777216);
        Drawable background = adaptiveIconDrawable.getBackground();
        Drawable foreground = adaptiveIconDrawable.getForeground();
        if (background == null || foreground == null) {
            monochromeIconFactory.drawDrawable(background);
            monochromeIconFactory.drawDrawable(foreground);
            monochromeIconFactory.mLuminanceDiff = LuminanceComputer.createDefaultLuminanceComputer(ComputationType.SPREAD).computeLuminance(bitmapCreateBitmap2, true);
        } else {
            LuminanceComputer luminanceComputerCreateDefaultLuminanceComputer = LuminanceComputer.createDefaultLuminanceComputer();
            monochromeIconFactory.drawDrawable(foreground);
            double dComputeLuminance = luminanceComputerCreateDefaultLuminanceComputer.computeLuminance(bitmapCreateBitmap2);
            canvas.drawColor(-16777216);
            monochromeIconFactory.drawDrawable(background);
            double dComputeLuminance2 = luminanceComputerCreateDefaultLuminanceComputer.computeLuminance(bitmapCreateBitmap2);
            monochromeIconFactory.drawDrawable(foreground);
            monochromeIconFactory.mLuminanceDiff = dComputeLuminance - dComputeLuminance2;
        }
        canvas2.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint2);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.rewind();
        bitmapCreateBitmap3.copyPixelsToBuffer(byteBufferWrap);
        int iMax = 0;
        int iMin = 255;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & FastPairConstants.GO_INTENT_NOT_SET;
            iMin = Math.min(iMin, i4);
            iMax = Math.max(iMax, i4);
        }
        if (iMin < iMax) {
            float f = iMax - iMin;
            int i5 = 0;
            while (true) {
                if (i5 >= monochromeIconFactory.mPixels.length) {
                    break;
                }
                monochromeIconFactory.mPixels[i5] = (byte) Math.round((((r8[i5] & FastPairConstants.GO_INTENT_NOT_SET) - iMin) * 255) / f);
                i5++;
            }
            int i6 = 0;
            while (true) {
                byte[] bArr2 = monochromeIconFactory.mPixels;
                if (i6 >= bArr2.length) {
                    break;
                }
                int i7 = bArr2[i6] & FastPairConstants.GO_INTENT_NOT_SET;
                int i8 = i7 > 128 ? 255 - ((int) ((1.0d - ((i7 - 128) / 128.0d)) * (255 - i7))) : (int) ((1.0d - ((128 - i7) / 128.0d)) * i7);
                if (i8 > 255) {
                    i8 = 255;
                } else if (i8 < 0) {
                    i8 = 0;
                }
                bArr2[i6] = (byte) i8;
                i6++;
            }
            byteBufferWrap.rewind();
            monochromeIconFactory.mAlphaBitmap.copyPixelsFromBuffer(byteBufferWrap);
        }
        InsetDrawable insetDrawable2 = new InsetDrawable(monochromeIconFactory, -AdaptiveIconDrawable.getExtraInsetFraction());
        int i9 = baseIconFactory.iconBitmapSize;
        Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(i9, i9, Bitmap.Config.ALPHA_8);
        insetDrawable2.setBounds(0, 0, i9, i9);
        insetDrawable2.draw(new Canvas(bitmapCreateBitmap4));
        return new MonoThemedBitmap(bitmapCreateBitmap4, this.colorProvider, Double.valueOf(monochromeIconFactory.getLuminanceDiff()));
    }

    @Override // com.android.launcher3.icons.IconThemeController
    public ThemedBitmap decode(byte[] bArr, BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory, SourceHint sourceHint) {
        Bitmap bitmap = bitmapInfo.icon;
        int width = bitmap.getWidth() * bitmap.getHeight();
        int length = bArr.length;
        if (length == width) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ALPHA_8);
            bitmapCreateBitmap.copyPixelsFromBuffer(byteBufferWrap);
            Bitmap bitmapCopy = bitmapCreateBitmap.copy(Bitmap.Config.HARDWARE, false);
            if (bitmapCopy != null) {
                bitmapCreateBitmap.recycle();
                bitmapCreateBitmap = bitmapCopy;
            }
            return new MonoThemedBitmap(bitmapCreateBitmap, this.colorProvider, null);
        }
        if (length != width + 8) {
            return ThemedBitmap.NOT_SUPPORTED;
        }
        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr);
        byteBufferWrap2.getClass();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap2.copyPixelsFromBuffer(byteBufferWrap2);
        Bitmap bitmapCopy2 = bitmapCreateBitmap2.copy(Bitmap.Config.HARDWARE, false);
        if (bitmapCopy2 != null) {
            bitmapCreateBitmap2.recycle();
            bitmapCreateBitmap2 = bitmapCopy2;
        }
        return new MonoThemedBitmap(bitmapCreateBitmap2, this.colorProvider, Double.valueOf(byteBufferWrap2.asDoubleBuffer().get()));
    }

    @Override // com.android.launcher3.icons.IconThemeController
    public BadgeProvider getBadgeProvider() {
        return this.badgeProvider;
    }

    @Override // com.android.launcher3.icons.IconThemeController
    public String getThemeID() {
        return this.themeID;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ScaledMonoDrawable extends Drawable {
        private final Bitmap bitmap;
        private Paint paint;
        public final float scale;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ScaledMonoState extends Drawable.ConstantState {
            private final Bitmap bitmap;
            private final Paint paint;

            public ScaledMonoState(Bitmap bitmap, Paint paint) {
                this.bitmap = bitmap;
                this.paint = paint;
            }

            public final Bitmap component1() {
                return this.bitmap;
            }

            public final Paint component2() {
                return this.paint;
            }

            public final ScaledMonoState copy(Bitmap bitmap, Paint paint) {
                return new ScaledMonoState(bitmap, paint);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ScaledMonoState)) {
                    return false;
                }
                ScaledMonoState scaledMonoState = (ScaledMonoState) obj;
                return Intrinsics.areEqual(this.bitmap, scaledMonoState.bitmap) && Intrinsics.areEqual(this.paint, scaledMonoState.paint);
            }

            public final Bitmap getBitmap() {
                return this.bitmap;
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public int getChangingConfigurations() {
                return 0;
            }

            public final Paint getPaint() {
                return this.paint;
            }

            public final int hashCode() {
                return this.paint.hashCode() + (this.bitmap.hashCode() * 31);
            }

            @Override // android.graphics.drawable.Drawable.ConstantState
            public Drawable newDrawable() {
                return new ScaledMonoDrawable(this.bitmap, new Paint(this.paint));
            }

            public String toString() {
                return "ScaledMonoState(bitmap=" + this.bitmap + ", paint=" + this.paint + ")";
            }
        }

        public ScaledMonoDrawable(Bitmap bitmap, Paint paint) {
            this.bitmap = bitmap;
            this.paint = paint;
            this.scale = 1.0f / ((AdaptiveIconDrawable.getExtraInsetFraction() * 2.0f) + 1.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            int iSave = canvas.save();
            Rect bounds = getBounds();
            float f = this.scale;
            canvas.scale(f, f, bounds.exactCenterX(), bounds.exactCenterY());
            canvas.drawBitmap(this.bitmap, (Rect) null, bounds, this.paint);
            canvas.restoreToCount(iSave);
        }

        @Override // android.graphics.drawable.Drawable
        public int getAlpha() {
            return this.paint.getAlpha();
        }

        @Override // android.graphics.drawable.Drawable
        public ColorFilter getColorFilter() {
            return this.paint.getColorFilter();
        }

        @Override // android.graphics.drawable.Drawable
        public Drawable.ConstantState getConstantState() {
            return new ScaledMonoState(this.bitmap, this.paint);
        }

        @Override // android.graphics.drawable.Drawable
        @Deprecated
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            if (this.paint.getAlpha() != i) {
                this.paint.setAlpha(i);
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.paint.setColorFilter(colorFilter);
            invalidateSelf();
        }

        public ScaledMonoDrawable(Bitmap bitmap) {
            this(bitmap, new Paint(3));
        }
    }
}
