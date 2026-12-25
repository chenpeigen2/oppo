package com.android.launcher3.icons;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ClockDrawableWrapper extends AdaptiveIconDrawable implements BitmapInfo.Extender {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_HOUR_METADATA_KEY = "com.android.launcher3.DEFAULT_HOUR";
    private static final String DEFAULT_MINUTE_METADATA_KEY = "com.android.launcher3.DEFAULT_MINUTE";
    private static final String DEFAULT_SECOND_METADATA_KEY = "com.android.launcher3.DEFAULT_SECOND";
    private static final String HOUR_INDEX_METADATA_KEY = "com.android.launcher3.HOUR_LAYER_INDEX";
    private static final String LAUNCHER_PACKAGE = "com.android.launcher3";
    private static final String MINUTE_INDEX_METADATA_KEY = "com.android.launcher3.MINUTE_LAYER_INDEX";
    private static final String ROUND_ICON_METADATA_KEY = "com.android.launcher3.LEVEL_PER_TICK_ICON_ROUND";
    private static final String SECOND_INDEX_METADATA_KEY = "com.android.launcher3.SECOND_LAYER_INDEX";
    private static final String TAG = "ClockDrawableWrapper";
    private final ClockAnimationInfo animationInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockAnimationInfo implements FastBitmapDrawableDelegate.DelegateFactory {
        private final Drawable.ConstantState baseDrawableState;
        public final int defaultHour;
        public final int defaultMinute;
        public final int defaultSecond;
        public final int hourLayerIndex;
        public final int minuteLayerIndex;
        public final int secondLayerIndex;
        private final Shader shader;
        public final int themeFgColor;

        public ClockAnimationInfo(int i, int i2, int i3, int i4, int i5, int i6, Drawable.ConstantState constantState, int i7, Shader shader) {
            this.hourLayerIndex = i;
            this.minuteLayerIndex = i2;
            this.secondLayerIndex = i3;
            this.defaultHour = i4;
            this.defaultMinute = i5;
            this.defaultSecond = i6;
            this.baseDrawableState = constantState;
            this.themeFgColor = i7;
            this.shader = shader;
        }

        public static /* synthetic */ ClockAnimationInfo copy$default(ClockAnimationInfo clockAnimationInfo, Drawable.ConstantState constantState, int i, Shader shader, int i2) {
            int i3 = clockAnimationInfo.hourLayerIndex;
            int i4 = clockAnimationInfo.minuteLayerIndex;
            int i5 = (i2 & 4) != 0 ? clockAnimationInfo.secondLayerIndex : -1;
            int i6 = clockAnimationInfo.defaultHour;
            int i7 = clockAnimationInfo.defaultMinute;
            int i8 = clockAnimationInfo.defaultSecond;
            if ((i2 & 64) != 0) {
                constantState = clockAnimationInfo.baseDrawableState;
            }
            Drawable.ConstantState constantState2 = constantState;
            if ((i2 & 128) != 0) {
                i = clockAnimationInfo.themeFgColor;
            }
            int i9 = i;
            if ((i2 & 256) != 0) {
                shader = clockAnimationInfo.shader;
            }
            return clockAnimationInfo.copy(i3, i4, i5, i6, i7, i8, constantState2, i9, shader);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean applyTime(java.util.Calendar r9, android.graphics.drawable.LayerDrawable r10) {
            /*
                r8 = this;
                long r0 = java.lang.System.currentTimeMillis()
                r9.setTimeInMillis(r0)
                com.android.launcher3.icons.ClockDrawableWrapper$Companion r0 = com.android.launcher3.icons.ClockDrawableWrapper.Companion
                r0 = 10
                r1 = 0
                r2 = 1
                r3 = 12
                int r4 = r8.hourLayerIndex
                r5 = -1
                if (r4 == r5) goto L31
                android.graphics.drawable.Drawable r4 = r10.getDrawable(r4)
                int r6 = r9.get(r0)
                int r7 = r8.defaultHour
                int r7 = 12 - r7
                int r7 = r7 + r6
                int r7 = r7 % r3
                int r7 = r7 * 60
                int r6 = r9.get(r3)
                int r6 = r6 + r7
                boolean r4 = r4.setLevel(r6)
                if (r4 == 0) goto L31
                r4 = r2
                goto L32
            L31:
                r4 = r1
            L32:
                int r6 = r8.minuteLayerIndex
                if (r6 == r5) goto L54
                android.graphics.drawable.Drawable r6 = r10.getDrawable(r6)
                int r3 = r9.get(r3)
                int r7 = r8.defaultMinute
                int r7 = 60 - r7
                int r7 = r7 + r3
                int r7 = r7 % 60
                int r3 = r9.get(r0)
                int r3 = r3 * 60
                int r3 = r3 + r7
                boolean r3 = r6.setLevel(r3)
                if (r3 == 0) goto L54
                r3 = r2
                goto L55
            L54:
                r3 = r1
            L55:
                int r6 = r8.secondLayerIndex
                if (r6 == r5) goto L73
                android.graphics.drawable.Drawable r10 = r10.getDrawable(r6)
                r5 = 13
                int r9 = r9.get(r5)
                int r8 = r8.defaultSecond
                int r8 = 60 - r8
                int r8 = r8 + r9
                int r8 = r8 % 60
                int r8 = r8 * r0
                boolean r8 = r10.setLevel(r8)
                if (r8 == 0) goto L73
                r8 = r2
                goto L74
            L73:
                r8 = r1
            L74:
                if (r4 != 0) goto L7c
                if (r3 != 0) goto L7c
                if (r8 == 0) goto L7b
                goto L7c
            L7b:
                return r1
            L7c:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.launcher3.icons.ClockDrawableWrapper.ClockAnimationInfo.applyTime(java.util.Calendar, android.graphics.drawable.LayerDrawable):boolean");
        }

        public final Drawable.ConstantState component7() {
            return this.baseDrawableState;
        }

        public final Shader component9() {
            return this.shader;
        }

        public final ClockAnimationInfo copy(int i, int i2, int i3, int i4, int i5, int i6, Drawable.ConstantState constantState, int i7, Shader shader) {
            return new ClockAnimationInfo(i, i2, i3, i4, i5, i6, constantState, i7, shader);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockAnimationInfo)) {
                return false;
            }
            ClockAnimationInfo clockAnimationInfo = (ClockAnimationInfo) obj;
            return this.hourLayerIndex == clockAnimationInfo.hourLayerIndex && this.minuteLayerIndex == clockAnimationInfo.minuteLayerIndex && this.secondLayerIndex == clockAnimationInfo.secondLayerIndex && this.defaultHour == clockAnimationInfo.defaultHour && this.defaultMinute == clockAnimationInfo.defaultMinute && this.defaultSecond == clockAnimationInfo.defaultSecond && Intrinsics.areEqual(this.baseDrawableState, clockAnimationInfo.baseDrawableState) && this.themeFgColor == clockAnimationInfo.themeFgColor && Intrinsics.areEqual(this.shader, clockAnimationInfo.shader);
        }

        public final Drawable.ConstantState getBaseDrawableState() {
            return this.baseDrawableState;
        }

        public final int getDefaultHour() {
            return this.defaultHour;
        }

        public final int getDefaultMinute() {
            return this.defaultMinute;
        }

        public final int getDefaultSecond() {
            return this.defaultSecond;
        }

        public final int getHourLayerIndex() {
            return this.hourLayerIndex;
        }

        public final int getMinuteLayerIndex() {
            return this.minuteLayerIndex;
        }

        public final int getSecondLayerIndex() {
            return this.secondLayerIndex;
        }

        public final Shader getShader() {
            return this.shader;
        }

        public final int getThemeFgColor() {
            return this.themeFgColor;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.themeFgColor, (this.baseDrawableState.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.defaultSecond, MonoSpline$$ExternalSyntheticOutline0.m(this.defaultMinute, MonoSpline$$ExternalSyntheticOutline0.m(this.defaultHour, MonoSpline$$ExternalSyntheticOutline0.m(this.secondLayerIndex, MonoSpline$$ExternalSyntheticOutline0.m(this.minuteLayerIndex, Integer.hashCode(this.hourLayerIndex) * 31, 31), 31), 31), 31), 31)) * 31, 31);
            Shader shader = this.shader;
            return iM + (shader == null ? 0 : shader.hashCode());
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            return new ClockDrawableDelegate(this, fastBitmapDrawable, paint, iconShape);
        }

        public String toString() {
            Drawable.ConstantState constantState = this.baseDrawableState;
            Shader shader = this.shader;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("ClockAnimationInfo(hourLayerIndex=", this.hourLayerIndex, this.minuteLayerIndex, ", minuteLayerIndex=", ", secondLayerIndex=");
            RectList$$ExternalSyntheticOutline0.m(this.secondLayerIndex, this.defaultHour, ", defaultHour=", ", defaultMinute=", sbM);
            RectList$$ExternalSyntheticOutline0.m(this.defaultMinute, this.defaultSecond, ", defaultSecond=", ", baseDrawableState=", sbM);
            sbM.append(constantState);
            sbM.append(", themeFgColor=");
            sbM.append(this.themeFgColor);
            sbM.append(", shader=");
            sbM.append(shader);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ClockDrawableDelegate implements FastBitmapDrawableDelegate, Runnable {
        private final ClockAnimationInfo animInfo;
        private final LayerDrawable foreground;
        private final FastBitmapDrawable host;
        private final IconShape iconShape;
        private final Paint paint;
        public final int themedFgColor;
        public final Calendar time = Calendar.getInstance();

        public ClockDrawableDelegate(ClockAnimationInfo clockAnimationInfo, FastBitmapDrawable fastBitmapDrawable, Paint paint, IconShape iconShape) {
            this.animInfo = clockAnimationInfo;
            this.host = fastBitmapDrawable;
            this.paint = paint;
            this.iconShape = iconShape;
            int themeFgColor = clockAnimationInfo.getThemeFgColor();
            this.themedFgColor = themeFgColor;
            LayerDrawable layerDrawable = (LayerDrawable) ((AdaptiveIconDrawable) clockAnimationInfo.getBaseDrawableState().newDrawable().mutate()).getForeground();
            float extraInsetFraction = AdaptiveIconDrawable.getExtraInsetFraction();
            int i = iconShape.pathSize;
            int i2 = (int) (extraInsetFraction * i);
            int i3 = -i2;
            layerDrawable.setBounds(i3, i3, i + i2, i + i2);
            layerDrawable.setColorFilter(GraphicsUtils.getColorMultipliedFilter(themeFgColor, paint.getColorFilter()));
            this.foreground = layerDrawable;
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            FastBitmapDrawableDelegate.Companion.drawShaderInBounds(canvas, rect, iconShape, paint, this.animInfo.getShader());
            this.animInfo.applyTime(this.time, this.foreground);
            GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
            float f = iconShape.pathSize;
            int iSave = canvas.save();
            canvas.translate(rect.left, rect.top);
            canvas.scale(rect.width() / f, rect.height() / f);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            float f3 = f / 2.0f;
            canvas.scale(f2, f2, f3, f3);
            canvas.clipPath(iconShape.path);
            this.foreground.draw(canvas);
            canvas.restoreToCount(iSave);
            reschedule();
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public int getIconColor(BitmapInfo bitmapInfo) {
            int i = this.themedFgColor;
            return i != 0 ? i : super.getIconColor(bitmapInfo);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public /* bridge */ /* synthetic */ void onBoundsChange(Rect rect) {
            super.onBoundsChange(rect);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public final void onVisibilityChanged(boolean z) {
            if (z) {
                reschedule();
            } else {
                this.host.unscheduleSelf(this);
            }
        }

        public final void reschedule() {
            if (this.host.isVisible()) {
                this.host.unscheduleSelf(this);
                long jUptimeMillis = SystemClock.uptimeMillis();
                long tick_ms = ClockDrawableWrapper.Companion.getTICK_MS();
                this.host.scheduleSelf(this, (jUptimeMillis - (jUptimeMillis % tick_ms)) + tick_ms);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.animInfo.applyTime(this.time, this.foreground)) {
                this.host.invalidateSelf();
            } else {
                reschedule();
            }
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void setAlpha(int i) {
            this.foreground.setAlpha(i);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void updateFilter(ColorFilter colorFilter) {
            this.foreground.setColorFilter(GraphicsUtils.getColorMultipliedFilter(this.themedFgColor, colorFilter));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static ClockDrawableWrapper loadClockDrawableUnsafe(Context context, int i, String str) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 8320);
            if (applicationInfo != null) {
                Resources resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    Drawable drawableForDensity = resourcesForApplication.getDrawableForDensity(bundle.getInt(ClockDrawableWrapper.ROUND_ICON_METADATA_KEY, 0), i);
                    Drawable drawableMutate = drawableForDensity != null ? drawableForDensity.mutate() : null;
                    AdaptiveIconDrawable adaptiveIconDrawable = drawableMutate instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawableMutate : null;
                    if (adaptiveIconDrawable != null) {
                        Drawable foreground = adaptiveIconDrawable.getForeground();
                        LayerDrawable layerDrawable = foreground instanceof LayerDrawable ? (LayerDrawable) foreground : null;
                        if (layerDrawable != null) {
                            int numberOfLayers = layerDrawable.getNumberOfLayers();
                            int i2 = bundle.getInt(ClockDrawableWrapper.HOUR_INDEX_METADATA_KEY, -1);
                            if (i2 < 0 || i2 >= numberOfLayers) {
                                i2 = -1;
                            }
                            int i3 = bundle.getInt(ClockDrawableWrapper.MINUTE_INDEX_METADATA_KEY, -1);
                            if (i3 < 0 || i3 >= numberOfLayers) {
                                i3 = -1;
                            }
                            int i4 = bundle.getInt(ClockDrawableWrapper.SECOND_INDEX_METADATA_KEY, -1);
                            if (i4 < 0 || i4 >= numberOfLayers) {
                                i4 = -1;
                            }
                            int i5 = bundle.getInt(ClockDrawableWrapper.DEFAULT_HOUR_METADATA_KEY, 0);
                            int i6 = bundle.getInt(ClockDrawableWrapper.DEFAULT_MINUTE_METADATA_KEY, 0);
                            int i7 = bundle.getInt(ClockDrawableWrapper.DEFAULT_SECOND_METADATA_KEY, 0);
                            Drawable.ConstantState constantState = adaptiveIconDrawable.getConstantState();
                            constantState.getClass();
                            ClockAnimationInfo clockAnimationInfo = new ClockAnimationInfo(i2, i3, i4, i5, i6, i7, constantState, 0, null);
                            if (clockAnimationInfo.getSecondLayerIndex() != -1) {
                                layerDrawable.setDrawable(clockAnimationInfo.getSecondLayerIndex(), null);
                                clockAnimationInfo = ClockAnimationInfo.copy$default(clockAnimationInfo, null, 0, null, 507);
                            }
                            clockAnimationInfo.applyTime(Calendar.getInstance(), layerDrawable);
                            return new ClockDrawableWrapper(adaptiveIconDrawable, clockAnimationInfo);
                        }
                    }
                }
            }
            return null;
        }

        public final ClockDrawableWrapper forPackage(Context context, String str, int i) {
            try {
                return loadClockDrawableUnsafe(context, i, str);
            } catch (Exception e) {
                Log.d(ClockDrawableWrapper.TAG, "Unable to load clock drawable info", e);
                return null;
            }
        }

        public final long getTICK_MS() {
            Companion companion = ClockDrawableWrapper.Companion;
            return 60000L;
        }
    }

    public ClockDrawableWrapper(AdaptiveIconDrawable adaptiveIconDrawable, ClockAnimationInfo clockAnimationInfo) {
        super(adaptiveIconDrawable.getBackground(), adaptiveIconDrawable.getForeground());
        this.animationInfo = clockAnimationInfo;
    }

    public static final ClockDrawableWrapper forPackage(Context context, String str, int i) {
        return Companion.forPackage(context, str, i);
    }

    public final void drawForPersistence() {
        LayerDrawable layerDrawable = (LayerDrawable) getForeground();
        int hourLayerIndex = this.animationInfo.getHourLayerIndex();
        if (hourLayerIndex != -1) {
            layerDrawable.getDrawable(hourLayerIndex).setLevel(0);
        }
        int minuteLayerIndex = this.animationInfo.getMinuteLayerIndex();
        if (minuteLayerIndex != -1) {
            layerDrawable.getDrawable(minuteLayerIndex).setLevel(0);
        }
        int secondLayerIndex = this.animationInfo.getSecondLayerIndex();
        if (secondLayerIndex != -1) {
            layerDrawable.getDrawable(secondLayerIndex).setLevel(0);
        }
    }

    @Override // android.graphics.drawable.AdaptiveIconDrawable
    public Drawable getMonochrome() {
        Drawable drawableMutate = this.animationInfo.getBaseDrawableState().newDrawable().mutate();
        AdaptiveIconDrawable adaptiveIconDrawable = drawableMutate instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawableMutate : null;
        Drawable monochrome = adaptiveIconDrawable != null ? adaptiveIconDrawable.getMonochrome() : null;
        if (monochrome instanceof LayerDrawable) {
            this.animationInfo.applyTime(Calendar.getInstance(), (LayerDrawable) monochrome);
        }
        return monochrome;
    }

    @Override // com.android.launcher3.icons.BitmapInfo.Extender
    public BitmapInfo getUpdatedBitmapInfo(BitmapInfo bitmapInfo, BaseIconFactory baseIconFactory) {
        int i = baseIconFactory.iconBitmapSize;
        GraphicsUtils.noteNewBitmapCreated();
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i);
        Drawable.ConstantState constantState = getBackground().getConstantState();
        constantState.getClass();
        AdaptiveIconDrawable adaptiveIconDrawable = new AdaptiveIconDrawable(constantState.newDrawable(), null);
        adaptiveIconDrawable.setBounds(0, 0, i, i);
        canvasBeginRecording.drawColor(-16777216);
        Drawable background = adaptiveIconDrawable.getBackground();
        if (background != null) {
            background.draw(canvasBeginRecording);
        }
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        ClockAnimationInfo clockAnimationInfo = this.animationInfo;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        return BitmapInfo.copy$default(bitmapInfo, 0, null, null, ClockAnimationInfo.copy$default(clockAnimationInfo, null, 0, new BitmapShader(bitmapCreateBitmap, tileMode, tileMode), 127), null, 191);
    }
}
