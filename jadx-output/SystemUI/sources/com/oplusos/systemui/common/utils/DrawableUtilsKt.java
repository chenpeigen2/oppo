package com.oplusos.systemui.common.utils;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DrawableUtilsKt {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.graphics.drawable.Drawable getRoundRectDrawable(android.graphics.drawable.Drawable r7, int r8, int r9, int r10, android.content.Context r11) {
        /*
            float r8 = (float) r8
            float r0 = (float) r9
            float r8 = r8 / r0
            if (r7 != 0) goto L7
            r7 = 0
            return r7
        L7:
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable
            r1.<init>()
            boolean r2 = r7 instanceof android.graphics.drawable.BitmapDrawable
            if (r2 == 0) goto L21
            r2 = r7
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r3 = r2.getBitmap()
            android.graphics.Bitmap$Config r3 = r3.getConfig()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.HARDWARE
            if (r3 == r4) goto L21
            r1 = r2
            goto L3e
        L21:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r9, r10, r2)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r2)
            int r4 = r3.getWidth()
            int r5 = r3.getHeight()
            r6 = 0
            r7.setBounds(r6, r6, r4, r5)
            r7.draw(r3)
            r1.setBitmap(r2)
        L3e:
            android.graphics.Bitmap r2 = r1.getBitmap()
            int r2 = r2.getWidth()
            if (r2 <= r9) goto L49
            goto L4a
        L49:
            r9 = r2
        L4a:
            android.graphics.Bitmap r2 = r1.getBitmap()
            int r2 = r2.getHeight()
            if (r2 <= r10) goto L55
            r2 = r10
        L55:
            if (r9 <= 0) goto L99
            if (r2 > 0) goto L5a
            goto L99
        L5a:
            android.graphics.Bitmap$Config r7 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r7 = android.graphics.Bitmap.createBitmap(r9, r2, r7)
            android.graphics.Canvas r9 = new android.graphics.Canvas
            r9.<init>(r7)
            android.graphics.BitmapShader r2 = new android.graphics.BitmapShader
            android.graphics.Bitmap r1 = r1.getBitmap()
            android.graphics.Shader$TileMode r3 = android.graphics.Shader.TileMode.CLAMP
            r2.<init>(r1, r3, r3)
            android.graphics.Paint r1 = new android.graphics.Paint
            r1.<init>()
            r3 = 1
            r1.setAntiAlias(r3)
            r1.setShader(r2)
            android.graphics.RectF r2 = new android.graphics.RectF
            float r10 = (float) r10
            r3 = 0
            r2.<init>(r3, r3, r0, r10)
            com.oplus.util.OplusRoundRectUtil r10 = com.oplus.util.OplusRoundRectUtil.getInstance()
            float r0 = r0 * r8
            android.graphics.Path r8 = r10.getPath(r2, r0)
            r9.drawPath(r8, r1)
            android.graphics.drawable.BitmapDrawable r8 = new android.graphics.drawable.BitmapDrawable
            android.content.res.Resources r9 = r11.getResources()
            r8.<init>(r9, r7)
            return r8
        L99:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplusos.systemui.common.utils.DrawableUtilsKt.getRoundRectDrawable(android.graphics.drawable.Drawable, int, int, int, android.content.Context):android.graphics.drawable.Drawable");
    }

    public static final Bitmap getScaleDrawable(Bitmap bitmap, int i, int i2) {
        if (bitmap != null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width <= 0 || height <= 0) {
                return bitmap;
            }
            if (width != i || height != i2) {
                Matrix matrix = new Matrix();
                matrix.postScale(i / width, i2 / height);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                return bitmapCreateBitmap;
            }
        }
        return bitmap;
    }

    public static final void recycleImageViewBitmap(ImageView imageView) {
        Bitmap bitmap;
        Drawable drawable = imageView != null ? imageView.getDrawable() : null;
        if ((drawable instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) drawable).getBitmap()) != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }
}
