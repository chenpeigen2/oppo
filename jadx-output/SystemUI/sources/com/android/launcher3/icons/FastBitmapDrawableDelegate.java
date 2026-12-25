package com.android.launcher3.icons;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import androidx.core.graphics.ColorUtils;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface FastBitmapDrawableDelegate {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final void drawShaderInBounds(Canvas canvas, Rect rect, IconShape iconShape, Paint paint, Shader shader) {
            canvas.drawBitmap(iconShape.shadowLayer, (Rect) null, rect, paint);
            GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
            float f = iconShape.pathSize;
            int iSave = canvas.save();
            canvas.translate(rect.left, rect.top);
            canvas.scale(rect.width() / f, rect.height() / f);
            float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
            float f3 = f / 2.0f;
            canvas.scale(f2, f2, f3, f3);
            paint.setShader(shader);
            iconShape.shapeRenderer.render(canvas, paint);
            paint.setShader(null);
            canvas.restoreToCount(iSave);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DelegateFactory {
        FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullBleedDrawableDelegate implements FastBitmapDrawableDelegate {
        private final BitmapShader shader;

        public FullBleedDrawableDelegate(BitmapInfo bitmapInfo) {
            Bitmap bitmap = bitmapInfo.icon;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.shader = new BitmapShader(bitmap, tileMode, tileMode);
        }

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            FastBitmapDrawableDelegate.Companion.drawShaderInBounds(canvas, rect, iconShape, paint, this.shader);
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SimpleDelegateFactory implements DelegateFactory {
        public static final SimpleDelegateFactory INSTANCE = new SimpleDelegateFactory();

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate.DelegateFactory
        public FastBitmapDrawableDelegate newDelegate(BitmapInfo bitmapInfo, IconShape iconShape, Paint paint, FastBitmapDrawable fastBitmapDrawable) {
            return (bitmapInfo.getFlags() & 16) != 0 ? new FullBleedDrawableDelegate(bitmapInfo) : SimpleDrawableDelegate.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SimpleDrawableDelegate implements FastBitmapDrawableDelegate {
        public static final SimpleDrawableDelegate INSTANCE = new SimpleDrawableDelegate();

        @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
        public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
            canvas.drawBitmap(bitmapInfo.icon, (Rect) null, rect, paint);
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

    void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint);

    default int getIconColor(BitmapInfo bitmapInfo) {
        GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
        return ColorUtils.compositeColors((RangesKt___RangesKt.coerceIn(138, 0, 255) << 24) | 16777215, bitmapInfo.color);
    }

    default void onBoundsChange(Rect rect) {
    }

    default void onVisibilityChanged(boolean z) {
    }

    default void setAlpha(int i) {
    }

    default void updateFilter(ColorFilter colorFilter) {
    }
}
