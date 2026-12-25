package com.oplus.systemui.wallpaperblur;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class WallpaperBlurDrawable extends Drawable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "WallpaperBlurDrawable";
    public int currentAlpha;
    private BitmapDrawable currentWallpaperBlurDrawable;
    public int drawableColor;
    public final boolean isOverlayEnabled;
    private final LogBuffer logBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public WallpaperBlurDrawable(boolean z, LogBuffer logBuffer) {
        this.isOverlayEnabled = z;
        this.logBuffer = logBuffer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        BitmapDrawable bitmapDrawable = this.currentWallpaperBlurDrawable;
        if (bitmapDrawable != null) {
            bitmapDrawable.setAlpha(this.currentAlpha);
            bitmapDrawable.setBounds(getBounds());
            bitmapDrawable.draw(canvas);
            if (!this.isOverlayEnabled || (i = this.drawableColor) == 0) {
                return;
            }
            canvas.drawColor(Color.argb((int) (this.currentAlpha * 0.3d), Color.red(i), Color.green(this.drawableColor), Color.blue(this.drawableColor)));
        }
    }

    public final void dump(PrintWriter printWriter, String str) {
        Bitmap bitmap;
        printWriter.println(str + "WallpaperBlurDrawable@" + hashCode() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        printWriter.println(str + "  isOverlayEnabled=" + this.isOverlayEnabled);
        printWriter.println(str + "  currentAlpha=" + this.currentAlpha);
        printWriter.println(str + "  drawableColor=" + Integer.toHexString(this.drawableColor));
        printWriter.println(str + "  bounds=" + getBounds());
        printWriter.println(str + "  currentWallpaperBlurDrawable=" + this.currentWallpaperBlurDrawable);
        BitmapDrawable bitmapDrawable = this.currentWallpaperBlurDrawable;
        Boolean boolValueOf = null;
        Bitmap bitmap2 = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        BitmapDrawable bitmapDrawable2 = this.currentWallpaperBlurDrawable;
        if (bitmapDrawable2 != null && (bitmap = bitmapDrawable2.getBitmap()) != null) {
            boolValueOf = Boolean.valueOf(bitmap.isRecycled());
        }
        printWriter.println(str + "  bitmap=" + bitmap2 + ", recycled=" + boolValueOf);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.currentAlpha = i;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public final void setDrawableConfig(BitmapDrawable bitmapDrawable, int i) {
        this.currentWallpaperBlurDrawable = bitmapDrawable;
        this.drawableColor = i;
        int iHashCode = hashCode();
        boolean z = this.isOverlayEnabled;
        Bitmap bitmap = bitmapDrawable != null ? bitmapDrawable.getBitmap() : null;
        String hexString = Integer.toHexString(i);
        int i2 = this.currentAlpha;
        Rect bounds = getBounds();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("setDrawableConfig hash=", iHashCode, ", isOverlayEnabled=", ", drawable=", z);
        sbM.append(bitmapDrawable);
        sbM.append(", bitmap=");
        sbM.append(bitmap);
        sbM.append(", drawableColor=");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i2, hexString, ", currentAlpha=", ", bounds=", sbM);
        sbM.append(bounds);
        String string = sbM.toString();
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, string, null, 8);
        LogBuffer logBuffer = this.logBuffer;
        if (logBuffer != null) {
            logBuffer.log(TAG, LogLevel.INFO, string, (Throwable) null);
        }
    }

    public String toString() {
        return "WallpaperBlurDrawable@" + hashCode() + ", " + this.currentWallpaperBlurDrawable;
    }
}
