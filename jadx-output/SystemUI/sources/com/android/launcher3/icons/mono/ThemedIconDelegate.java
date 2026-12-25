package com.android.launcher3.icons.mono;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.GraphicsUtils;
import com.android.launcher3.icons.IconNormalizer;
import com.android.launcher3.icons.IconShape;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ThemedIconDelegate implements FastBitmapDrawableDelegate {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ThemedIconDrawable";
    private final BitmapInfo bitmapInfo;
    public final int colorFg;
    private final Bitmap monoIcon;
    private final Paint monoPaint;
    private final Paint paint;
    private final Rect shapeBounds;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final ColorList getColors(Context context) {
            Resources resources = context.getResources();
            return new ColorList(resources.getColor(R.color.themed_icon_background_color), resources.getColor(R.color.themed_icon_color), resources.getColor(R.color.themed_icon_adaptive_background_color), resources.getColor(R.color.themed_badge_icon_background_color), resources.getColor(R.color.themed_badge_icon_color));
        }
    }

    public ThemedIconDelegate(ThemedIconInfo themedIconInfo, BitmapInfo bitmapInfo, Paint paint) {
        this.bitmapInfo = bitmapInfo;
        this.paint = paint;
        int colorFg = themedIconInfo.getColorFg();
        this.colorFg = colorFg;
        this.monoIcon = themedIconInfo.getMono();
        Paint paint2 = new Paint(3);
        paint2.setColorFilter(GraphicsUtils.getColorMultipliedFilter(colorFg, paint.getColorFilter()));
        this.monoPaint = paint2;
        this.shapeBounds = new Rect(0, 0, bitmapInfo.icon.getWidth(), bitmapInfo.icon.getHeight());
        paint.setColor(themedIconInfo.getColorBg());
    }

    public static final ColorList getColors(Context context) {
        return Companion.getColors(context);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public void drawContent(BitmapInfo bitmapInfo, IconShape iconShape, Canvas canvas, Rect rect, Paint paint) {
        canvas.drawBitmap(iconShape.shadowLayer, (Rect) null, rect, paint);
        GraphicsUtils graphicsUtils = GraphicsUtils.INSTANCE;
        float f = iconShape.pathSize;
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.scale(rect.width() / f, rect.height() / f);
        float f2 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        float f3 = f / 2.0f;
        canvas.scale(f2, f2, f3, f3);
        canvas.clipPath(iconShape.path);
        canvas.drawPaint(paint);
        canvas.drawBitmap(this.monoIcon, (Rect) null, this.shapeBounds, this.monoPaint);
        canvas.restoreToCount(iSave);
    }

    public final BitmapInfo getBitmapInfo() {
        return this.bitmapInfo;
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public int getIconColor(BitmapInfo bitmapInfo) {
        return this.colorFg;
    }

    public final Paint getPaint() {
        return this.paint;
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public /* bridge */ /* synthetic */ void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public void setAlpha(int i) {
        this.monoPaint.setAlpha(i);
    }

    @Override // com.android.launcher3.icons.FastBitmapDrawableDelegate
    public void updateFilter(ColorFilter colorFilter) {
        this.monoPaint.setColorFilter(GraphicsUtils.getColorMultipliedFilter(this.colorFg, colorFilter));
    }
}
