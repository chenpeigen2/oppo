package com.android.launcher3.icons;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.UserHandle;
import android.util.SparseArray;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.mono.MonoIconThemeController;
import com.android.launcher3.util.FlagOp;
import com.android.launcher3.util.FlagOp$$ExternalSyntheticLambda1;
import com.android.launcher3.util.UserIconInfo;
import com.android.users.UserType;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class BaseIconFactory implements AutoCloseable {
    private static final int DEFAULT_WRAPPER_BACKGROUND = -1;
    private static final float ICON_BADGE_SCALE = 0.444f;
    public static final int MODE_DEFAULT = 0;
    public static final int MODE_HARDWARE = 2;
    public static final int MODE_HARDWARE_WITH_SHADOW = 3;
    public static final int MODE_WITH_SHADOW = 1;
    private final int MULTI_USER_ID;
    private final SparseArray<UserIconInfo> cachedUserInfo;
    public final Context context;
    private final Lazy defaultIconShape$delegate;
    private final boolean drawFullBleedIcons;
    public final int fullResIconDpi;
    public final int iconBitmapSize;
    private boolean mBadgeOnLeft;
    private final Lazy shadowGenerator$delegate;
    private final IconThemeController themeController;
    public static final Companion Companion = new Companion();
    private static final double MAX_SQUARE_AREA_FACTOR = 0.6510416666666666d;
    private static final float LEGACY_ICON_SCALE = (1.0f / ((AdaptiveIconDrawable.getExtraInsetFraction() * 2.0f) + 1.0f)) * (((float) Math.sqrt(MAX_SQUARE_AREA_FACTOR)) * 0.7f);
    private static final int PLACEHOLDER_BACKGROUND_COLOR = Color.rgb(245, 245, 245);
    private static final SparseArray<WeakReference<IconShape>> defaultIconShapeCache = new SparseArray<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CenterTextDrawable extends ColorDrawable {
        private final String mText;
        private final Rect textBounds = new Rect();
        private final Paint textPaint;

        public CenterTextDrawable(String str, int i) {
            this.mText = str;
            Paint paint = new Paint(3);
            paint.setColor(i);
            this.textPaint = paint;
        }

        @Override // android.graphics.drawable.ColorDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            this.textPaint.setTextSize(bounds.height() / 3.0f);
            Paint paint = this.textPaint;
            String str = this.mText;
            paint.getTextBounds(str, 0, str.length(), this.textBounds);
            canvas.drawText(this.mText, bounds.exactCenterX() - this.textBounds.exactCenterX(), bounds.exactCenterY() - this.textBounds.exactCenterY(), this.textPaint);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class NoopDrawable extends ColorDrawable {
        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicHeight() {
            return 1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getIntrinsicWidth() {
            return 1;
        }
    }

    /* renamed from: $r8$lambda$LmohRlx-iZooBxgosWaWF5liUfI, reason: not valid java name */
    public static Unit m5139$r8$lambda$LmohRlxiZooBxgosWaWF5liUfI(boolean z, Drawable drawable, IconOptions iconOptions, BaseIconFactory baseIconFactory, Canvas canvas, Bitmap bitmap) {
        if (z) {
            canvas.drawColor(-16777216);
        }
        drawable.draw(canvas);
        if (iconOptions.getAddShadows$SettingsLibIconLoaderLib_release() && bitmap != null && !z) {
            ShadowGenerator shadowGenerator = baseIconFactory.getShadowGenerator();
            synchronized (shadowGenerator) {
                shadowGenerator.mBlurPaint.setMaskFilter(shadowGenerator.mDefaultBlurMaskFilter);
                Bitmap bitmapExtractAlpha = bitmap.extractAlpha(shadowGenerator.mBlurPaint, new int[2]);
                shadowGenerator.mDrawPaint.setAlpha(25);
                canvas.drawBitmap(bitmapExtractAlpha, r6[0], r6[1], shadowGenerator.mDrawPaint);
                shadowGenerator.mDrawPaint.setAlpha(7);
                canvas.drawBitmap(bitmapExtractAlpha, r6[0], (shadowGenerator.mIconSize * 0.020833334f) + r6[1], shadowGenerator.mDrawPaint);
            }
            drawable.draw(canvas);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: $r8$lambda$Y9cPiENB9sJNWaF-If6zWy3ZiKg, reason: not valid java name */
    public static Unit m5140$r8$lambda$Y9cPiENB9sJNWaFIf6zWy3ZiKg(int i, IconOptions iconOptions, boolean z, BaseIconFactory baseIconFactory, Drawable drawable, Canvas canvas) {
        GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
        int iSave = canvas.save();
        float f = i;
        canvas.translate(f, f);
        if (iconOptions.getAddShadows$SettingsLibIconLoaderLib_release() && !z) {
            baseIconFactory.getShadowGenerator().addPathShadow(canvas, ((AdaptiveIconDrawable) drawable).getIconMask());
        }
        if (drawable instanceof BitmapInfo.Extender) {
            ((ClockDrawableWrapper) ((BitmapInfo.Extender) drawable)).drawForPersistence();
        }
        if (z) {
            canvas.drawColor(-16777216);
            AdaptiveIconDrawable adaptiveIconDrawable = (AdaptiveIconDrawable) drawable;
            Drawable background = adaptiveIconDrawable.getBackground();
            if (background != null) {
                background.draw(canvas);
            }
            Drawable foreground = adaptiveIconDrawable.getForeground();
            if (foreground != null) {
                foreground.draw(canvas);
            }
        } else {
            ((AdaptiveIconDrawable) drawable).draw(canvas);
        }
        canvas.restoreToCount(iSave);
        return Unit.INSTANCE;
    }

    public BaseIconFactory(Context context, int i, int i2, boolean z, IconThemeController iconThemeController) {
        this.context = context;
        this.fullResIconDpi = i;
        this.iconBitmapSize = i2;
        this.drawFullBleedIcons = z;
        this.themeController = iconThemeController;
        this.MULTI_USER_ID = 999;
        this.cachedUserInfo = new SparseArray<>();
        BaseIconFactory$$ExternalSyntheticLambda0 baseIconFactory$$ExternalSyntheticLambda0 = new BaseIconFactory$$ExternalSyntheticLambda0(0);
        baseIconFactory$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.shadowGenerator$delegate = LazyKt__LazyJVMKt.lazy(baseIconFactory$$ExternalSyntheticLambda0);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        BaseIconFactory$$ExternalSyntheticLambda0 baseIconFactory$$ExternalSyntheticLambda02 = new BaseIconFactory$$ExternalSyntheticLambda0(1);
        baseIconFactory$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultIconShape$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) baseIconFactory$$ExternalSyntheticLambda02);
    }

    public static /* synthetic */ BitmapInfo createBadgedIconBitmap$default(BaseIconFactory baseIconFactory, Drawable drawable, IconOptions iconOptions, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createBadgedIconBitmap");
            return null;
        }
        if ((i & 2) != 0) {
            iconOptions = new IconOptions();
        }
        return baseIconFactory.createBadgedIconBitmap(drawable, iconOptions);
    }

    public static /* synthetic */ Bitmap createIconBitmap$default(BaseIconFactory baseIconFactory, Drawable drawable, float f, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: createIconBitmap");
            return null;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            z = baseIconFactory.drawFullBleedIcons;
        }
        return baseIconFactory.createIconBitmap(drawable, f, i, z);
    }

    public static final int getBadgeSizeForIconSize(int i) {
        Companion.getClass();
        return (int) (i * ICON_BADGE_SCALE);
    }

    private final ShadowGenerator getShadowGenerator() {
        return (ShadowGenerator) this.shadowGenerator$delegate.getValue();
    }

    public static boolean isIconFullBleed(Bitmap bitmap) {
        return bitmap.getHeight() == bitmap.getWidth() && !bitmap.hasAlpha();
    }

    public static Drawable wrapIntoSquareDrawable(Drawable drawable, float f) {
        float f2;
        float intrinsicHeight = drawable.getIntrinsicHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicHeight <= intrinsicWidth || intrinsicWidth <= 0.0f) {
            f2 = (intrinsicWidth <= intrinsicHeight || intrinsicHeight <= 0.0f) ? f : (intrinsicHeight / intrinsicWidth) * f;
        } else {
            float f3 = (intrinsicWidth / intrinsicHeight) * f;
            f2 = f;
            f = f3;
        }
        float f4 = (1.0f - f) / 2.0f;
        float f5 = (1.0f - f2) / 2.0f;
        return new InsetDrawable(drawable, f4, f5, f4, f5);
    }

    public static /* synthetic */ AdaptiveIconDrawable wrapToAdaptiveIcon$default(BaseIconFactory baseIconFactory, Drawable drawable, IconOptions iconOptions, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: wrapToAdaptiveIcon");
            return null;
        }
        if ((i & 2) != 0) {
            iconOptions = null;
        }
        return baseIconFactory.wrapToAdaptiveIcon(drawable, iconOptions);
    }

    public final void clear() {
        this.mBadgeOnLeft = false;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final BitmapInfo createBadgedIconBitmap(Drawable drawable, IconOptions iconOptions) {
        Drawable drawableWrapToAdaptiveIcon;
        Bitmap bitmapCreateBitmap;
        BitmapDrawable bitmapDrawable;
        Bitmap bitmap;
        IconThemeController iconThemeController;
        Bitmap bitmapCreateBitmap2;
        if (drawable == 0) {
            boolean useHardware$SettingsLibIconLoaderLib_release = iconOptions.getUseHardware$SettingsLibIconLoaderLib_release();
            int i = this.iconBitmapSize;
            if (useHardware$SettingsLibIconLoaderLib_release) {
                GraphicsUtils.noteNewBitmapCreated();
                Picture picture = new Picture();
                picture.beginRecording(i, i);
                picture.endRecording();
                bitmapCreateBitmap2 = Bitmap.createBitmap(picture);
            } else {
                bitmapCreateBitmap2 = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            }
            bitmapCreateBitmap2.getClass();
            return new BitmapInfo(bitmapCreateBitmap2, 0, 0, null, 252);
        }
        Rect bounds = drawable.getBounds();
        if (iconOptions.isFullBleed && (drawable instanceof BitmapDrawable)) {
            float extraInsetFraction = AdaptiveIconDrawable.getExtraInsetFraction();
            float f = extraInsetFraction / ((2.0f * extraInsetFraction) + 1.0f);
            drawableWrapToAdaptiveIcon = new AdaptiveIconDrawable(new ColorDrawable(-16777216), new InsetDrawable(drawable, f, f, f, f));
        } else {
            drawableWrapToAdaptiveIcon = drawable;
        }
        if (iconOptions.getWrapNonAdaptiveIcon$SettingsLibIconLoaderLib_release()) {
            drawableWrapToAdaptiveIcon = wrapToAdaptiveIcon(drawableWrapToAdaptiveIcon, iconOptions);
        }
        Boolean drawFullBleed$SettingsLibIconLoaderLib_release = iconOptions.getDrawFullBleed$SettingsLibIconLoaderLib_release();
        boolean zBooleanValue = drawFullBleed$SettingsLibIconLoaderLib_release != null ? drawFullBleed$SettingsLibIconLoaderLib_release.booleanValue() : this.drawFullBleedIcons;
        if (drawableWrapToAdaptiveIcon instanceof AdaptiveIconDrawable) {
            int iMax = zBooleanValue ? 0 : Math.max((int) Math.ceil(this.iconBitmapSize * 0.035f), Math.round(((1.0f - iconOptions.getIconScale$SettingsLibIconLoaderLib_release()) * this.iconBitmapSize) / 2.0f));
            int i2 = this.iconBitmapSize - (iMax * 2);
            drawableWrapToAdaptiveIcon.setBounds(0, 0, i2, i2);
            BaseIconFactory$$ExternalSyntheticLambda2 baseIconFactory$$ExternalSyntheticLambda2 = new BaseIconFactory$$ExternalSyntheticLambda2();
            baseIconFactory$$ExternalSyntheticLambda2.f$0 = iMax;
            baseIconFactory$$ExternalSyntheticLambda2.f$1 = iconOptions;
            baseIconFactory$$ExternalSyntheticLambda2.f$2 = zBooleanValue;
            baseIconFactory$$ExternalSyntheticLambda2.f$3 = this;
            baseIconFactory$$ExternalSyntheticLambda2.f$4 = drawableWrapToAdaptiveIcon;
            VarHandle.storeStoreFence();
            bitmapCreateBitmap = createBitmap(iconOptions, baseIconFactory$$ExternalSyntheticLambda2);
        } else {
            if ((drawableWrapToAdaptiveIcon instanceof BitmapDrawable) && (bitmap = (bitmapDrawable = (BitmapDrawable) drawableWrapToAdaptiveIcon).getBitmap()) != null && bitmap.getDensity() == 0) {
                bitmapDrawable.setTargetDensity(this.context.getResources().getDisplayMetrics());
            }
            Drawable drawableWrapIntoSquareDrawable = (drawableWrapToAdaptiveIcon.getIntrinsicWidth() == drawableWrapToAdaptiveIcon.getIntrinsicHeight() && iconOptions.getIconScale$SettingsLibIconLoaderLib_release() == 1.0f) ? drawableWrapToAdaptiveIcon : wrapIntoSquareDrawable(drawableWrapToAdaptiveIcon, iconOptions.getIconScale$SettingsLibIconLoaderLib_release());
            int i3 = this.iconBitmapSize;
            drawableWrapIntoSquareDrawable.setBounds(0, 0, i3, i3);
            BaseIconFactory$$ExternalSyntheticLambda3 baseIconFactory$$ExternalSyntheticLambda3 = new BaseIconFactory$$ExternalSyntheticLambda3();
            baseIconFactory$$ExternalSyntheticLambda3.f$0 = zBooleanValue;
            baseIconFactory$$ExternalSyntheticLambda3.f$1 = drawableWrapIntoSquareDrawable;
            baseIconFactory$$ExternalSyntheticLambda3.f$2 = iconOptions;
            baseIconFactory$$ExternalSyntheticLambda3.f$3 = this;
            VarHandle.storeStoreFence();
            bitmapCreateBitmap = createBitmap(iconOptions, baseIconFactory$$ExternalSyntheticLambda3);
        }
        Bitmap bitmap2 = bitmapCreateBitmap;
        drawable.setBounds(bounds);
        Integer extractedColor$SettingsLibIconLoaderLib_release = iconOptions.getExtractedColor$SettingsLibIconLoaderLib_release();
        int iIntValue = extractedColor$SettingsLibIconLoaderLib_release != null ? extractedColor$SettingsLibIconLoaderLib_release.intValue() : ColorExtractor.findDominantColorByHue(bitmap2);
        FlagOp bitmapFlagOp = getBitmapFlagOp(iconOptions);
        if (zBooleanValue) {
            bitmapFlagOp.getClass();
            FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda1 = new FlagOp$$ExternalSyntheticLambda1(0);
            flagOp$$ExternalSyntheticLambda1.f$0 = bitmapFlagOp;
            flagOp$$ExternalSyntheticLambda1.f$1 = 16;
            VarHandle.storeStoreFence();
            bitmap2.setHasAlpha(false);
            bitmapFlagOp = flagOp$$ExternalSyntheticLambda1;
        }
        BitmapInfo bitmapInfo = new BitmapInfo(bitmap2, iIntValue, bitmapFlagOp.apply(0), getDefaultIconShape(), 240);
        if (drawable instanceof BitmapInfo.Extender) {
            bitmapInfo = ((ClockDrawableWrapper) ((BitmapInfo.Extender) drawable)).getUpdatedBitmapInfo(bitmapInfo, this);
        }
        if (!IconProvider.ATLEAST_T || (iconThemeController = this.themeController) == null) {
            return BitmapInfo.copy$default(bitmapInfo, 0, ThemedBitmap.NOT_SUPPORTED, null, null, null, 239);
        }
        return BitmapInfo.copy$default(bitmapInfo, 0, drawableWrapToAdaptiveIcon instanceof AdaptiveIconDrawable ? iconThemeController.createThemedBitmap((AdaptiveIconDrawable) drawableWrapToAdaptiveIcon, bitmapInfo, this, iconOptions.getSourceHint$SettingsLibIconLoaderLib_release()) : ThemedBitmap.NOT_SUPPORTED, null, null, this.themeController.getBadgeProvider(), AFConstants.ACTION_DEVICE_ERROR);
    }

    public final Bitmap createBitmap(IconOptions iconOptions, Function2 function2) {
        boolean useHardware$SettingsLibIconLoaderLib_release = iconOptions.getUseHardware$SettingsLibIconLoaderLib_release();
        int i = this.iconBitmapSize;
        if (!useHardware$SettingsLibIconLoaderLib_release) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ARGB_8888);
            function2.invoke(new Canvas(bitmapCreateBitmap), bitmapCreateBitmap);
            return bitmapCreateBitmap;
        }
        GraphicsUtils.noteNewBitmapCreated();
        Picture picture = new Picture();
        Object objBeginRecording = picture.beginRecording(i, i);
        objBeginRecording.getClass();
        function2.invoke(objBeginRecording, null);
        picture.endRecording();
        return Bitmap.createBitmap(picture);
    }

    public final BitmapInfo createIconBitmap(Bitmap bitmap, boolean z) {
        boolean z2 = false;
        i = 0;
        int i = 0;
        z2 = false;
        if (this.iconBitmapSize == bitmap.getWidth() && this.iconBitmapSize == bitmap.getHeight()) {
            int iFindDominantColorByHue = ColorExtractor.findDominantColorByHue(bitmap);
            IconShape defaultIconShape = getDefaultIconShape();
            if (z && isIconFullBleed(bitmap)) {
                i = 16;
            }
            return new BitmapInfo(bitmap, iFindDominantColorByHue, i, defaultIconShape, 240);
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(this.context.getResources(), bitmap);
        IconOptions iconOptionsAssumeFullBleedIcon = new IconOptions().setWrapNonAdaptiveIcon(false).setIconScale(1.0f).assumeFullBleedIcon(z && isIconFullBleed(bitmap));
        if (z && isIconFullBleed(bitmap)) {
            z2 = true;
        }
        return createBadgedIconBitmap(bitmapDrawable, iconOptionsAssumeFullBleedIcon.setDrawFullBleed(z2));
    }

    public final Bitmap createScaledBitmap(Drawable drawable, int i) {
        return createBadgedIconBitmap(drawable, new IconOptions().setBitmapGenerationMode(i).setDrawFullBleed(false)).icon;
    }

    public final FlagOp getBitmapFlagOp(IconOptions iconOptions) {
        FlagOp flagOpApplyBitmapInfoFlags = FlagOp.NO_OP;
        if (iconOptions == null) {
            return flagOpApplyBitmapInfoFlags;
        }
        if (iconOptions.isInstantApp) {
            FlagOp$$ExternalSyntheticLambda1 flagOp$$ExternalSyntheticLambda1 = new FlagOp$$ExternalSyntheticLambda1(0);
            flagOp$$ExternalSyntheticLambda1.f$0 = flagOpApplyBitmapInfoFlags;
            flagOp$$ExternalSyntheticLambda1.f$1 = 2;
            VarHandle.storeStoreFence();
            flagOpApplyBitmapInfoFlags = flagOp$$ExternalSyntheticLambda1;
        }
        UserIconInfo userIconInfo$SettingsLibIconLoaderLib_release = iconOptions.getUserIconInfo$SettingsLibIconLoaderLib_release();
        if (userIconInfo$SettingsLibIconLoaderLib_release == null) {
            UserHandle userHandle$SettingsLibIconLoaderLib_release = iconOptions.getUserHandle$SettingsLibIconLoaderLib_release();
            userIconInfo$SettingsLibIconLoaderLib_release = userHandle$SettingsLibIconLoaderLib_release != null ? getUserInfo(userHandle$SettingsLibIconLoaderLib_release) : null;
        }
        if (userIconInfo$SettingsLibIconLoaderLib_release != null) {
            flagOpApplyBitmapInfoFlags = userIconInfo$SettingsLibIconLoaderLib_release.applyBitmapInfoFlags(flagOpApplyBitmapInfoFlags);
        }
        flagOpApplyBitmapInfoFlags.getClass();
        return flagOpApplyBitmapInfoFlags;
    }

    public final IconShape getDefaultIconShape() {
        return (IconShape) this.defaultIconShape$delegate.getValue();
    }

    public final IconThemeController getThemeController() {
        return this.themeController;
    }

    public UserIconInfo getUserInfo(UserHandle userHandle) {
        int iHashCode = userHandle.hashCode();
        UserIconInfo userIconInfo = this.cachedUserInfo.get(iHashCode);
        if (userIconInfo == null) {
            NoopDrawable noopDrawable = new NoopDrawable();
            userIconInfo = new UserIconInfo(userHandle, noopDrawable != this.context.getPackageManager().getUserBadgedIcon(noopDrawable, userHandle) ? UserType.WORK : UserType.MAIN, userHandle.hashCode());
            this.cachedUserInfo.set(iHashCode, userIconInfo);
        }
        return userIconInfo;
    }

    public final BitmapInfo makeDefaultIcon(IconProvider iconProvider) throws Resources.NotFoundException {
        int i = this.fullResIconDpi;
        iconProvider.getClass();
        Drawable drawableForDensity = Resources.getSystem().getDrawableForDensity(R.drawable.sym_def_app_icon, i);
        Objects.requireNonNull(drawableForDensity);
        return createBadgedIconBitmap$default(this, drawableForDensity, null, 2, null);
    }

    public final AdaptiveIconDrawable wrapToAdaptiveIcon(Drawable drawable, IconOptions iconOptions) {
        AdaptiveIconDrawable adaptiveIconDrawable = drawable instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawable : null;
        if (adaptiveIconDrawable == null) {
            adaptiveIconDrawable = new AdaptiveIconDrawable(new ColorDrawable(iconOptions != null ? iconOptions.getWrapperBackgroundColor$SettingsLibIconLoaderLib_release() : -1), wrapIntoSquareDrawable(drawable, LEGACY_ICON_SCALE));
            adaptiveIconDrawable.setBounds(0, 0, 1, 1);
        }
        return adaptiveIconDrawable;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class IconOptions {
        private Boolean drawFullBleed;
        private Integer extractedColor;
        public boolean isFullBleed;
        public boolean isInstantApp;
        private SourceHint sourceHint;
        public boolean useHardware;
        private UserHandle userHandle;
        private UserIconInfo userIconInfo;
        public int wrapperBackgroundColor = -1;
        public boolean addShadows = true;
        public float iconScale = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        public boolean wrapNonAdaptiveIcon = true;

        public final IconOptions assumeFullBleedIcon(boolean z) {
            this.isFullBleed = z;
            return this;
        }

        public final boolean getAddShadows$SettingsLibIconLoaderLib_release() {
            return this.addShadows;
        }

        public final Boolean getDrawFullBleed$SettingsLibIconLoaderLib_release() {
            return this.drawFullBleed;
        }

        public final Integer getExtractedColor$SettingsLibIconLoaderLib_release() {
            return this.extractedColor;
        }

        public final float getIconScale$SettingsLibIconLoaderLib_release() {
            return this.iconScale;
        }

        public final SourceHint getSourceHint$SettingsLibIconLoaderLib_release() {
            return this.sourceHint;
        }

        public final boolean getUseHardware$SettingsLibIconLoaderLib_release() {
            return this.useHardware;
        }

        public final UserHandle getUserHandle$SettingsLibIconLoaderLib_release() {
            return this.userHandle;
        }

        public final UserIconInfo getUserIconInfo$SettingsLibIconLoaderLib_release() {
            return this.userIconInfo;
        }

        public final boolean getWrapNonAdaptiveIcon$SettingsLibIconLoaderLib_release() {
            return this.wrapNonAdaptiveIcon;
        }

        public final int getWrapperBackgroundColor$SettingsLibIconLoaderLib_release() {
            return this.wrapperBackgroundColor;
        }

        public final IconOptions setAddShadows(boolean z) {
            this.addShadows = z;
            return this;
        }

        public final void setAddShadows$SettingsLibIconLoaderLib_release(boolean z) {
            this.addShadows = z;
        }

        public final IconOptions setBitmapGenerationMode(int i) {
            return setUseHardware((i & 2) != 0).setAddShadows((i & 1) != 0);
        }

        public final IconOptions setDrawFullBleed(boolean z) {
            this.drawFullBleed = Boolean.valueOf(z);
            return this;
        }

        public final void setDrawFullBleed$SettingsLibIconLoaderLib_release(Boolean bool) {
            this.drawFullBleed = bool;
        }

        public final IconOptions setExtractedColor(int i) {
            this.extractedColor = Integer.valueOf(i);
            return this;
        }

        public final void setExtractedColor$SettingsLibIconLoaderLib_release(Integer num) {
            this.extractedColor = num;
        }

        public final void setFullBleed$SettingsLibIconLoaderLib_release(boolean z) {
            this.isFullBleed = z;
        }

        public final IconOptions setIconScale(float f) {
            this.iconScale = f;
            return this;
        }

        public final void setIconScale$SettingsLibIconLoaderLib_release(float f) {
            this.iconScale = f;
        }

        public final IconOptions setInstantApp(boolean z) {
            this.isInstantApp = z;
            return this;
        }

        public final void setInstantApp$SettingsLibIconLoaderLib_release(boolean z) {
            this.isInstantApp = z;
        }

        public final IconOptions setSourceHint(SourceHint sourceHint) {
            this.sourceHint = sourceHint;
            return this;
        }

        public final void setSourceHint$SettingsLibIconLoaderLib_release(SourceHint sourceHint) {
            this.sourceHint = sourceHint;
        }

        public final IconOptions setUseHardware(boolean z) {
            this.useHardware = z;
            return this;
        }

        public final void setUseHardware$SettingsLibIconLoaderLib_release(boolean z) {
            this.useHardware = z;
        }

        public final IconOptions setUser(UserHandle userHandle) {
            this.userHandle = userHandle;
            return this;
        }

        public final void setUserHandle$SettingsLibIconLoaderLib_release(UserHandle userHandle) {
            this.userHandle = userHandle;
        }

        public final void setUserIconInfo$SettingsLibIconLoaderLib_release(UserIconInfo userIconInfo) {
            this.userIconInfo = userIconInfo;
        }

        public final IconOptions setWrapNonAdaptiveIcon(boolean z) {
            this.wrapNonAdaptiveIcon = z;
            return this;
        }

        public final void setWrapNonAdaptiveIcon$SettingsLibIconLoaderLib_release(boolean z) {
            this.wrapNonAdaptiveIcon = z;
        }

        public final IconOptions setWrapperBackgroundColor(int i) {
            if (Color.alpha(i) < 255) {
                i = -1;
            }
            this.wrapperBackgroundColor = i;
            return this;
        }

        public final void setWrapperBackgroundColor$SettingsLibIconLoaderLib_release(int i) {
            this.wrapperBackgroundColor = i;
        }

        public final IconOptions setUser(UserIconInfo userIconInfo) {
            this.userIconInfo = userIconInfo;
            return this;
        }
    }

    public final AdaptiveIconDrawable wrapToAdaptiveIcon(Drawable drawable) {
        return wrapToAdaptiveIcon$default(this, drawable, null, 2, null);
    }

    public BaseIconFactory(Context context, int i, int i2, boolean z) {
        this(context, i, i2, z, null, 16);
    }

    public BaseIconFactory(Context context, int i, int i2) {
        this(context, i, i2, false, null, 24);
    }

    public /* synthetic */ BaseIconFactory(Context context, int i, int i2, boolean z, MonoIconThemeController monoIconThemeController, int i3) {
        this(context, i, i2, (i3 & 8) != 0 ? false : z, (i3 & 16) != 0 ? null : monoIconThemeController);
    }

    @Deprecated
    public final Bitmap createIconBitmap(Drawable drawable, float f, int i) {
        return createIconBitmap$default(this, drawable, f, i, false, 8, null);
    }

    public final BitmapInfo createIconBitmap(Intent.ShortcutIconResource shortcutIconResource) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        try {
            Resources resourcesForApplication = this.context.getPackageManager().getResourcesForApplication(shortcutIconResource.packageName);
            Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(resourcesForApplication.getIdentifier(shortcutIconResource.resourceName, null, null), this.fullResIconDpi);
            drawableForDensity.getClass();
            return createBadgedIconBitmap$default(this, drawableForDensity, null, 2, null);
        } catch (Exception unused) {
            return null;
        }
    }

    public final BitmapInfo createIconBitmap(String str, int i) {
        return createBadgedIconBitmap(new AdaptiveIconDrawable(new ColorDrawable(PLACEHOLDER_BACKGROUND_COLOR), new CenterTextDrawable(str, i)), new IconOptions().setExtractedColor(i));
    }

    @Deprecated
    public final Bitmap createIconBitmap(Drawable drawable, float f) {
        return createIconBitmap$default(this, drawable, f, 0, false, 12, null);
    }

    @Deprecated
    public final Bitmap createIconBitmap(Drawable drawable, float f, int i, boolean z) {
        return createBadgedIconBitmap(drawable, new IconOptions().setBitmapGenerationMode(i).setWrapNonAdaptiveIcon(false).setDrawFullBleed(z).setIconScale(f)).icon;
    }

    public final BitmapInfo createBadgedIconBitmap(Drawable drawable) {
        return createBadgedIconBitmap$default(this, drawable, null, 2, null);
    }
}
