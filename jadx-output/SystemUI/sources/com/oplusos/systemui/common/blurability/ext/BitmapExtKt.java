package com.oplusos.systemui.common.blurability.ext;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import android.util.Log;
import com.oplus.launcher.graphic.GaussianBlur;
import com.oplus.wallpaper.sdk.ImageProcess;
import com.oplusos.systemui.common.blurability.report.ReportManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BitmapExtKt {
    private static final String TAG = "BitmapExt";

    public static final Bitmap blur(Bitmap bitmap, int i) {
        Object objM10817constructorimpl;
        if (bitmap.isRecycled()) {
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "[blur] is already recycled", null, 8);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (bitmap.hasAlpha()) {
                bitmap = bitmap.copy(Bitmap.Config.RGB_565, false);
            }
            objM10817constructorimpl = Result.m10817constructorimpl(GaussianBlur.getInstance().generateGaussianBitmap(bitmap, i, 1.0f, false));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[blur] exception " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        Bitmap bitmap2 = (Bitmap) objM10817constructorimpl;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "[blur] cost " + jCurrentTimeMillis2 + " ms, " + bitmap2, null, 8);
        ReportManager.INSTANCE.report("event_blur_cost", MapsKt__MapsKt.hashMapOf(new Pair("key_blur_cost_in_milli", String.valueOf(jCurrentTimeMillis2))));
        return bitmap2;
    }

    public static final boolean checkBitmapIsPureBlack(Bitmap bitmap) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.RGB_565, false) : bitmap;
        int height = bitmap.getHeight() * bitmap.getWidth();
        int[] iArr = new int[height];
        bitmapCopy.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        if (!bitmapCopy.equals(bitmap)) {
            bitmapCopy.recycle();
        }
        for (int i = 0; i < height; i += 20) {
            if (iArr[i] != -16777216) {
                StringBuilder sb = new StringBuilder("[checkBitmapIsPureBlack] ");
                sb.append(Integer.toHexString(iArr[i]));
                sb.append(' ');
                sb.append(bitmap);
                sb.append(" = false, cost ");
                LogUtil.i$default(LogUtil.TAG_COMMON, TAG, MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(System.currentTimeMillis() - jCurrentTimeMillis, "ms", sb), null, 8);
                return false;
            }
        }
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "[checkBitmapIsPureBlack] " + bitmap + " = true, cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null, 8);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bitmap compressAsBitmap(Bitmap bitmap, int i, int i2) {
        Bitmap bitmapM10817constructorimpl;
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0 || bitmap.isRecycled()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "BitmapExt-->".concat("[compress] width=" + bitmap.getWidth() + ", height=" + bitmap.getHeight() + ", isRecycled = " + bitmap.isRecycled()));
            }
            return null;
        }
        if (bitmap.getHeight() <= i2 && bitmap.getWidth() <= i) {
            LogUtil.w$default(LogUtil.TAG_COMMON, TAG, "[compress] width=" + bitmap.getWidth() + ", height=" + bitmap.getHeight() + ", dstHeight = " + i2 + ", dstHeight=" + i2, null, 8);
            return bitmap;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float fMax = Math.max(i2 / bitmap.getHeight(), i / bitmap.getWidth());
        try {
            Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.RGB_565, false) : bitmap;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) (bitmap.getWidth() * fMax), (int) (bitmap.getHeight() * fMax), Bitmap.Config.RGB_565);
            new Canvas(bitmapCreateBitmap).drawBitmap(bitmapCopy, (Rect) null, new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight()), (Paint) null);
            bitmapM10817constructorimpl = Result.m10817constructorimpl(bitmapCreateBitmap);
        } catch (Throwable th) {
            bitmapM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(bitmapM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[compressAsBitmap] exception " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
        }
        if (!(bitmapM10817constructorimpl instanceof Result.Failure)) {
            bitmap = bitmapM10817constructorimpl;
        }
        Bitmap bitmap2 = bitmap;
        LogUtil.i$default(LogUtil.TAG_COMMON, TAG, "[compressAsBitmap] cost " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms, " + bitmap2, null, 8);
        return bitmap2;
    }

    public static final Integer getBitmapBrightness(Bitmap bitmap) {
        Object objM10817constructorimpl;
        if (bitmap.isRecycled()) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[getBitmapBrightness] " + bitmap + " is isRecycled!", null, 8);
            return null;
        }
        try {
            Bitmap bitmapCopy = bitmap.getConfig() == Bitmap.Config.HARDWARE ? bitmap.copy(Bitmap.Config.RGB_565, false) : bitmap;
            int bitmapBrightnessValue = ImageProcess.getBitmapBrightnessValue(bitmapCopy);
            if (!Intrinsics.areEqual(bitmapCopy, bitmap)) {
                bitmapCopy.recycle();
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(bitmapBrightnessValue));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_COMMON, TAG, "[getBitmapBrightness] " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
        }
        return (Integer) (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) == null ? objM10817constructorimpl : null);
    }

    public static final void saveLocal(Bitmap bitmap, Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/images/");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, System.currentTimeMillis() + ".jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "BitmapExt-->".concat("[Bitmap.saveLocal] " + file2.getAbsoluteFile() + " is saved"));
            }
            Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
    }
}
