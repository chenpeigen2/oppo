package com.oplus.posteffect.image;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import com.oplus.posteffect.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContentImage {
    private final Bitmap bitmap;
    private BitmapShader bitmapShader;
    private Shader.TileMode bitmapShaderTileMode = Shader.TileMode.MIRROR;
    private Function0 cleaner;
    public boolean isRecycled;

    public ContentImage(Bitmap bitmap, Function0 function0) {
        this.bitmap = bitmap;
        this.cleaner = function0;
        boolean zIsRecycled = bitmap.isRecycled();
        this.isRecycled = zIsRecycled;
        if (zIsRecycled && Log.DEBUG) {
            Log.d("ContentImage", "The bitmap has been recycled in the initial state.");
        }
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private final Method getDiscardBitmapShaderMethod() throws NoSuchMethodException, SecurityException {
        Method declaredMethod = null;
        try {
            Class[] clsArr = new Class[0];
            declaredMethod = Shader.class.getDeclaredMethod("discardNativeInstance", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (NoSuchMethodException e) {
            Log.e("ContentImage", "Fail to get method", e);
            return declaredMethod;
        }
    }

    public final void discardInstance(BitmapShader bitmapShader) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method discardBitmapShaderMethod = getDiscardBitmapShaderMethod();
        if (discardBitmapShaderMethod != null) {
            discardBitmapShaderMethod.invoke(bitmapShader, null);
        }
    }

    public final Bitmap get() {
        if (!this.isRecycled) {
            return this.bitmap;
        }
        Log.w("ContentImage", "[get] image is already recycled");
        return null;
    }

    public final int getHeight() {
        return this.bitmap.getHeight();
    }

    public final int getWidth() {
        return this.bitmap.getWidth();
    }

    public final void recycle() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.isRecycled) {
            return;
        }
        this.isRecycled = true;
        BitmapShader bitmapShader = this.bitmapShader;
        if (bitmapShader != null) {
            discardInstance(bitmapShader);
        }
        this.bitmapShader = null;
        Function0 function0 = this.cleaner;
        if (function0 != null) {
            function0.invoke();
        }
        this.cleaner = null;
    }

    public final Bitmap require() {
        if (!this.isRecycled) {
            return this.bitmap;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("[require] image is already recycled");
        return null;
    }

    public final BitmapShader requireShader(Shader.TileMode tileMode, boolean z) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.isRecycled || this.bitmap.isRecycled()) {
            Path$$ExternalSyntheticBUOutline0.m$1("[requireShader] image is already recycled");
            return null;
        }
        if (z || this.bitmapShader == null || this.bitmapShaderTileMode != tileMode) {
            BitmapShader bitmapShader = this.bitmapShader;
            if (bitmapShader != null) {
                discardInstance(bitmapShader);
            }
            this.bitmapShaderTileMode = tileMode;
            BitmapShader bitmapShader2 = new BitmapShader(this.bitmap, tileMode, tileMode);
            this.bitmapShader = bitmapShader2;
            bitmapShader2.setFilterMode(2);
        }
        BitmapShader bitmapShader3 = this.bitmapShader;
        bitmapShader3.getClass();
        return bitmapShader3;
    }
}
