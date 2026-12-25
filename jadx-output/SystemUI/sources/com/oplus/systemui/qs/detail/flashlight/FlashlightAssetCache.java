package com.oplus.systemui.qs.detail.flashlight;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.vfxsdk.rsview.RuntimeShaderOptions;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.InputStream;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlashlightAssetCache {
    private static final String FULL_COZ_ASSET_PATH = "FlashLight/flashlight_coe.coz";
    private static final String LITE_ASSET_PATH = "FlashLight/lite_light_effect.png";
    private static final String LITE_LAND_ASSET_PATH = "FlashLight/lite_light_effect_land.png";
    private static final String TAG = "FlashlightAssetCache";
    private static volatile COENeedShadowDrawable fullEffectDrawable;
    private static volatile Bitmap liteBitmap;
    private static volatile Bitmap liteLandBitmap;
    public static final FlashlightAssetCache INSTANCE = new FlashlightAssetCache();
    private static final Handler autoClearHandler = new Handler(Looper.getMainLooper());
    private static final Runnable autoClearRunnable = FlashlightAssetCache$autoClearRunnable$1.INSTANCE;

    public static String bitmapLog(Bitmap bitmap) {
        if (bitmap == null) {
            return "null";
        }
        return System.identityHashCode(bitmap) + "(" + bitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + bitmap.getHeight() + ")";
    }

    public static void cancelAutoClear() {
        autoClearHandler.removeCallbacks(autoClearRunnable);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "cancelAutoClear", null, 8);
    }

    public static void clearFullEffectCache() {
        String strValueOf;
        COENeedShadowDrawable cOENeedShadowDrawable = fullEffectDrawable;
        if (cOENeedShadowDrawable == null || (strValueOf = String.valueOf(System.identityHashCode(cOENeedShadowDrawable))) == null) {
            strValueOf = "null";
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "clearFullEffectCache: drawable=".concat(strValueOf), null, 8);
        fullEffectDrawable = null;
    }

    public static void clearLiteBitmap() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, CursorUtil$$ExternalSyntheticOutline0.m("clearLiteBitmap: portrait=", bitmapLog(liteBitmap), " landscape=", bitmapLog(liteLandBitmap)), null, 8);
        Bitmap bitmap = liteBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        liteBitmap = null;
        Bitmap bitmap2 = liteLandBitmap;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        liteLandBitmap = null;
    }

    public static void scheduleAutoClear() {
        Handler handler = autoClearHandler;
        Runnable runnable = autoClearRunnable;
        handler.removeCallbacks(runnable);
        handler.postDelayed(runnable, 300000L);
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "scheduleAutoClear: delay=300000ms", null, 8);
    }

    public final COENeedShadowDrawable getFullEffectDrawable(Context context) {
        COENeedShadowDrawable cOENeedShadowDrawable = fullEffectDrawable;
        if (cOENeedShadowDrawable == null) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "getFullEffectDrawable: cache miss", null, 8);
            return loadFullEffectDrawableIfNeeded(context);
        }
        INSTANCE.getClass();
        String strValueOf = String.valueOf(System.identityHashCode(cOENeedShadowDrawable));
        if (strValueOf == null) {
            strValueOf = "null";
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "getFullEffectDrawable: cache hit drawable=".concat(strValueOf), null, 8);
        return cOENeedShadowDrawable;
    }

    public final Bitmap getLiteBitmap(Context context, int i) {
        Object objM10817constructorimpl;
        Bitmap bitmap = i == 2 ? liteLandBitmap : liteBitmap;
        if (bitmap != null) {
            INSTANCE.getClass();
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("getLiteBitmap: cache hit orientation=", i, " bitmap=", bitmapLog(bitmap)), null, 8);
            return bitmap;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "getLiteBitmap: cache miss orientation="), null, 8);
        synchronized (this) {
            try {
                Bitmap bitmap2 = i == 2 ? liteLandBitmap : liteBitmap;
                if (bitmap2 != null) {
                    return bitmap2;
                }
                boolean z = i == 2;
                try {
                    InputStream inputStreamOpen = context.getAssets().open(i == 2 ? LITE_LAND_ASSET_PATH : LITE_ASSET_PATH);
                    try {
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen);
                        CloseableKt.closeFinally(inputStreamOpen, null);
                        objM10817constructorimpl = Result.m10817constructorimpl(bitmapDecodeStream);
                    } finally {
                    }
                } catch (Throwable th) {
                    objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    LogUtil.e$default(LogUtil.TAG_QS, TAG, "loadLiteBitmapIfNeeded: orientation=" + i + " " + thM10818exceptionOrNullimpl.getMessage(), null, 8);
                }
                if (objM10817constructorimpl instanceof Result.Failure) {
                    objM10817constructorimpl = null;
                }
                Bitmap bitmap3 = (Bitmap) objM10817constructorimpl;
                if (z) {
                    liteLandBitmap = bitmap3;
                } else {
                    liteBitmap = bitmap3;
                }
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "loadLiteBitmapIfNeeded: orientation=" + i + " created bitmap=" + bitmapLog(bitmap3), null, 8);
                return bitmap3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized COENeedShadowDrawable loadFullEffectDrawableIfNeeded(Context context) {
        COENeedShadowDrawable cOENeedShadowDrawable = fullEffectDrawable;
        if (cOENeedShadowDrawable != null) {
            return cOENeedShadowDrawable;
        }
        COENeedShadowDrawable cOENeedShadowDrawable2 = new COENeedShadowDrawable(context, FULL_COZ_ASSET_PATH, true, new RuntimeShaderOptions(false, false, false, true, false));
        fullEffectDrawable = cOENeedShadowDrawable2;
        String strValueOf = String.valueOf(System.identityHashCode(cOENeedShadowDrawable2));
        if (strValueOf == null) {
            strValueOf = "null";
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "loadFullEffectDrawableIfNeeded: created drawable=".concat(strValueOf), null, 8);
        return cOENeedShadowDrawable2;
    }

    public final void preloadFullEffect(Context context) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "preloadFullEffect", null, 8);
        loadFullEffectDrawableIfNeeded(context);
    }
}
