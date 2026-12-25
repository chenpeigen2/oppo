package com.android.launcher3.icons;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import androidx.core.graphics.ColorUtils;
import com.android.launcher3.icons.ShapeRenderer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GraphicsUtils {
    private static final String TAG = "GraphicsUtils";
    public static final GraphicsUtils INSTANCE = new GraphicsUtils();
    public static Runnable sOnNewBitmapRunnable = new GraphicsUtils$$ExternalSyntheticLambda0();

    public static final byte[] createDefaultFlatBitmap(BitmapInfo bitmapInfo) throws IOException {
        Bitmap bitmap = bitmapInfo.icon;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCopy = bitmap.copy(config, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCopy.getWidth(), bitmapCopy.getHeight(), config);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawPath(bitmapInfo.getDefaultIconShape().path, paint);
        Paint paint2 = new Paint(3);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCopy, 0.0f, 0.0f, paint2);
        byte[] bArrFlattenBitmap = flattenBitmap(bitmapCreateBitmap);
        bitmapCreateBitmap.recycle();
        bitmapCopy.recycle();
        return bArrFlattenBitmap;
    }

    public static final byte[] flattenBitmap(Bitmap bitmap) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(getExpectedBitmapSize(bitmap));
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            Log.w(TAG, "Could not write bitmap");
            return new byte[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final IconShape generateIconShape(int i, Path path) {
        ShapeRenderer.AlphaMaskRenderer alphaMaskRenderer;
        float f = i;
        int iMax = Math.max((int) Math.ceil(0.035f * f), Math.round(((1.0f - IconNormalizer.ICON_VISIBLE_AREA_FACTOR) * f) / 2.0f));
        noteNewBitmapCreated();
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(i, i);
        int iSave = canvasBeginRecording.save();
        float f2 = iMax;
        canvasBeginRecording.translate(f2, f2);
        new ShadowGenerator(i).addPathShadow(canvasBeginRecording, resize(path, i, i - (iMax * 2)));
        canvasBeginRecording.restoreToCount(iSave);
        picture.endRecording();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(picture);
        float fEstimateRadius = RoundRectEstimator.INSTANCE.estimateRadius(path, f);
        bitmapCreateBitmap.getClass();
        if (fEstimateRadius >= 1.0f) {
            ShapeRenderer.CircleRenderer circleRenderer = new ShapeRenderer.CircleRenderer();
            circleRenderer.r = f / 2.0f;
            VarHandle.storeStoreFence();
            alphaMaskRenderer = circleRenderer;
        } else if (fEstimateRadius >= 0.0f) {
            ShapeRenderer.RoundedRectRenderer roundedRectRenderer = new ShapeRenderer.RoundedRectRenderer();
            roundedRectRenderer.size = f;
            roundedRectRenderer.r = (fEstimateRadius * f) / 2.0f;
            VarHandle.storeStoreFence();
            alphaMaskRenderer = roundedRectRenderer;
        } else {
            alphaMaskRenderer = new ShapeRenderer.AlphaMaskRenderer(path, i);
        }
        return new IconShape(i, path, bitmapCreateBitmap, alphaMaskRenderer);
    }

    public static final int getAttrColor(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            int color = typedArrayObtainStyledAttributes.getColor(0, 0);
            AutoCloseableKt.closeFinally(typedArrayObtainStyledAttributes, null);
            return color;
        } finally {
        }
    }

    public static final ColorFilter getColorMultipliedFilter(int i, ColorFilter colorFilter) {
        if (Color.alpha(i) == 0) {
            return colorFilter;
        }
        if (colorFilter == null) {
            return new BlendModeColorFilter(i, BlendMode.SRC_IN);
        }
        if (colorFilter instanceof BlendModeColorFilter) {
            BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) colorFilter;
            BlendMode mode = blendModeColorFilter.getMode();
            BlendMode blendMode = BlendMode.SRC_IN;
            if (mode == blendMode) {
                return new BlendModeColorFilter(ColorUtils.compositeColors(blendModeColorFilter.getColor(), i), blendMode);
            }
        }
        if (!(colorFilter instanceof ColorMatrixColorFilter)) {
            noteNewBitmapCreated();
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            paint.setColor(i);
            paint.setColorFilter(colorFilter);
            canvas.drawPaint(paint);
            return new BlendModeColorFilter(bitmapCreateBitmap.getPixel(0, 0), BlendMode.SRC_IN);
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        ((ColorMatrixColorFilter) colorFilter).getColorMatrix(colorMatrix);
        float[] array = colorMatrix.getArray();
        int[] iArr = new int[4];
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 * 5;
            iArr[i2] = RangesKt___RangesKt.coerceIn((int) ((Color.alpha(i) * array[i3 + 3]) + (Color.blue(i) * array[i3 + 2]) + (Color.green(i) * array[i3 + 1]) + (Color.red(i) * array[i3]) + array[i3 + 4]), 0, 255);
        }
        return new BlendModeColorFilter(Color.argb(iArr[3], iArr[0], iArr[1], iArr[2]), BlendMode.SRC_IN);
    }

    public static final int getExpectedBitmapSize(Bitmap bitmap) {
        return bitmap.getHeight() * bitmap.getWidth() * 4;
    }

    public static final float getFloat(Context context, int i, float f) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
        try {
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, f);
            AutoCloseableKt.closeFinally(typedArrayObtainStyledAttributes, null);
            return f2;
        } finally {
        }
    }

    public static final void noteNewBitmapCreated() {
        sOnNewBitmapRunnable.run();
    }

    public static final Path resize(Path path, int i, int i2) {
        Path path2 = new Path(path);
        Matrix matrix = new Matrix();
        float f = i;
        float f2 = i2;
        matrix.setRectToRect(new RectF(0.0f, 0.0f, f, f), new RectF(0.0f, 0.0f, f2, f2), Matrix.ScaleToFit.CENTER);
        path2.transform(matrix);
        return path2;
    }

    public final Bitmap parseBitmapSafe(byte[] bArr, Bitmap.Config config) {
        try {
            int length = bArr.length;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = config;
            return BitmapFactory.decodeByteArray(bArr, 0, length, options);
        } catch (Exception e) {
            Log.e(TAG, "Error parsing persisted bitmap", e);
            return null;
        }
    }

    public final void resizeToContentSize(Canvas canvas, Rect rect, float f, float f2, Function1 function1) {
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        canvas.scale(rect.width() / f, rect.height() / f2);
        float f3 = IconNormalizer.ICON_VISIBLE_AREA_FACTOR;
        canvas.scale(f3, f3, f / 2.0f, f2 / 2.0f);
        function1.invoke(canvas);
        canvas.restoreToCount(iSave);
    }

    public final void transformed(Canvas canvas, Function1 function1) {
        int iSave = canvas.save();
        function1.invoke(canvas);
        canvas.restoreToCount(iSave);
    }
}
