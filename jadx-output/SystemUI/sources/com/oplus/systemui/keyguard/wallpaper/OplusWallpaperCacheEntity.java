package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.Bitmap;
import androidx.core.view.DisplayShapeCompat$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.util.Arrays;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusWallpaperCacheEntity {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusWallpaperCacheEntity";
    private Bitmap curWallpaper;
    public boolean isLightColor;
    private int[] sample;
    public long elapseTime = -1;
    public int width = -1;
    public int height = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusWallpaperCacheEntity() {
        int[] iArr = new int[9];
        for (int i = 0; i < 9; i++) {
            iArr[i] = 0;
        }
        this.sample = iArr;
    }

    public static void getSample(Bitmap bitmap, int[] iArr) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return;
        }
        for (int i = 0; i < 9; i++) {
            iArr[i] = bitmap.getPixel(((bitmap.getWidth() - 1) * (i / 3)) / 3, ((bitmap.getHeight() - 1) * (i % 3)) / 3);
        }
    }

    public final Bitmap getCurWallpaper() {
        return this.curWallpaper;
    }

    public final long getElapseTime() {
        return this.elapseTime;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void reset() {
        this.elapseTime = -1L;
        this.curWallpaper = null;
    }

    public final boolean sampleEquals(Bitmap bitmap, int i) {
        Object objM10817constructorimpl;
        int i2;
        try {
            KgdLogUtil.w(TAG, "sampleEquals come,displayId=" + i);
            i2 = this.width;
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (i2 >= 0 && this.height >= 0) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            if (width == this.width && height == this.height) {
                if (width > 0 && height > 0) {
                    int[] iArr = new int[9];
                    for (int i3 = 0; i3 < 9; i3++) {
                        iArr[i3] = 0;
                    }
                    getSample(bitmap, iArr);
                    if (Arrays.equals(iArr, this.sample)) {
                        return true;
                    }
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    KgdLogUtil.e(TAG, "sampleEquals error:" + thM10818exceptionOrNullimpl.getMessage() + ",displayId=" + i);
                }
            }
            return false;
        }
        KgdLogUtil.w(TAG, "sampleEquals false-width=" + i2 + ",height=" + this.height + ",displayId=" + i);
        return false;
    }

    public final void setCurWallpaper(Bitmap bitmap) {
        this.curWallpaper = bitmap;
    }

    public final void setData(Bitmap bitmap, int i) {
        KgdLogUtil.w(TAG, "setData come,displayId=" + i);
        this.width = bitmap.getWidth();
        int height = bitmap.getHeight();
        this.height = height;
        if (this.width <= 0 || height <= 0) {
            return;
        }
        getSample(bitmap, this.sample);
    }

    public final void setElapseTime(long j) {
        this.elapseTime = j;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setLightColor(boolean z) {
        this.isLightColor = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public String toString() {
        long j = this.elapseTime;
        boolean z = this.isLightColor;
        int i = this.width;
        int i2 = this.height;
        int[] iArr = this.sample;
        StringBuilder sb = new StringBuilder("OplusWallpaperCacheEntity:elapseTime=");
        sb.append(j);
        sb.append(",isLightColor=");
        sb.append(z);
        DisplayShapeCompat$$ExternalSyntheticOutline0.m(i, i2, ",width=", ",height=", sb);
        sb.append(",sample=");
        sb.append(iArr);
        return sb.toString();
    }
}
