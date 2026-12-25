package com.android.systemui.util.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimatedRotateDrawable;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Trace;
import android.util.Log;
import com.android.app.tracing.TraceUtilsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DrawableSize {
    public static final Companion Companion = new Companion();
    public static final String TAG = "SysUiDrawableSize";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static boolean isComplicatedBitmap(Drawable drawable) {
            if (!drawable.isStateful() && !(drawable instanceof Animatable) && !(drawable instanceof Animatable2) && !(drawable instanceof AnimatedImageDrawable) && !(drawable instanceof AnimatedRotateDrawable) && !(drawable instanceof AnimatedStateListDrawable) && !(drawable instanceof AnimatedVectorDrawable)) {
                if (drawable instanceof LayerDrawable) {
                    LayerDrawable layerDrawable = (LayerDrawable) drawable;
                    if (layerDrawable.getNumberOfLayers() != 1) {
                        Class<?> cls = layerDrawable.getDrawable(0).getClass();
                        int numberOfLayers = layerDrawable.getNumberOfLayers();
                        for (int i = 1; i < numberOfLayers; i++) {
                            Drawable drawable2 = layerDrawable.getDrawable(i);
                            if (drawable2.getClass().equals(cls) && !isComplicatedBitmap(drawable2)) {
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }

        public final Drawable downscaleToSize(Resources resources, Drawable drawable, int i, int i2) throws Throwable {
            long j;
            Bitmap.Config config;
            Bitmap bitmap;
            Bitmap bitmap2;
            Bitmap bitmap3;
            String str = Trace.isTagEnabled(4096L) ? "DrawableSize#downscaleToSize" : null;
            boolean z = str != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, str);
            }
            try {
                BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                int intrinsicWidth = (bitmapDrawable == null || (bitmap3 = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap3.getWidth();
                BitmapDrawable bitmapDrawable2 = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                int intrinsicHeight = (bitmapDrawable2 == null || (bitmap2 = bitmapDrawable2.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap2.getHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    j = 4096;
                    try {
                        if (intrinsicWidth > i || intrinsicHeight > i2) {
                            DrawableSize.Companion.getClass();
                            if (!isComplicatedBitmap(drawable)) {
                                float f = intrinsicWidth;
                                float f2 = intrinsicHeight;
                                float fMin = Math.min(i2 / f2, i / f);
                                int i3 = (int) (f * fMin);
                                int i4 = (int) (f2 * fMin);
                                if (i3 > 0 && i4 > 0) {
                                    if (Log.isLoggable(DrawableSize.TAG, 3)) {
                                        Log.d(DrawableSize.TAG, "Resizing large drawable (" + drawable.getClass().getSimpleName() + ") from " + intrinsicWidth + " x " + intrinsicHeight + " to " + i3 + " x " + i4);
                                    }
                                    BitmapDrawable bitmapDrawable3 = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
                                    if (bitmapDrawable3 == null || (bitmap = bitmapDrawable3.getBitmap()) == null || (config = bitmap.getConfig()) == null) {
                                        config = Bitmap.Config.ARGB_8888;
                                    }
                                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, config);
                                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                                    Rect bounds = drawable.getBounds();
                                    drawable.setBounds(0, 0, i3, i4);
                                    drawable.draw(canvas);
                                    drawable.setBounds(bounds);
                                    BitmapDrawable bitmapDrawable4 = new BitmapDrawable(resources, bitmapCreateBitmap);
                                    if (z) {
                                        Trace.traceEnd(4096L);
                                    }
                                    return bitmapDrawable4;
                                }
                                Log.w(DrawableSize.TAG, "Attempted to resize " + drawable.getClass().getSimpleName() + " from " + intrinsicWidth + " x " + intrinsicHeight + " to invalid " + i3 + " x " + i4 + ".");
                                if (z) {
                                    Trace.traceEnd(4096L);
                                }
                            } else if (z) {
                                Trace.traceEnd(4096L);
                                return drawable;
                            }
                            return drawable;
                        }
                        if (Log.isLoggable(DrawableSize.TAG, 3)) {
                            Log.d(DrawableSize.TAG, "Not resizing " + intrinsicWidth + " x " + intrinsicHeight + " to " + i + " x " + i2);
                        }
                        if (z) {
                            Trace.traceEnd(4096L);
                            return drawable;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (z) {
                            Trace.traceEnd(j);
                        }
                        throw th;
                    }
                } else if (z) {
                    Trace.traceEnd(4096L);
                }
                return drawable;
            } catch (Throwable th2) {
                th = th2;
                j = 4096;
            }
        }
    }

    public static final Drawable downscaleToSize(Resources resources, Drawable drawable, int i, int i2) {
        return Companion.downscaleToSize(resources, drawable, i, i2);
    }
}
