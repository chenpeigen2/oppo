package com.oplus.keyguard.binder;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Bundle;
import android.os.IBinder;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.util.LogLimitUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WallpaperPeerTransfer {
    public static final WallpaperPeerTransfer INSTANCE = new WallpaperPeerTransfer();
    public static final String KEY_CALLING_PKG = "callingPackage";
    public static final String KEY_COLOR_SPACE_ID = "wallpaperColorSpaceId";
    public static final String KEY_COLOR_SPACE_NAME = "wallpaperColorSpaceName";
    public static final String KEY_HARDWARE_BUFFER = "wallpaperHardwareBuffer";
    private static final String TAG = "WallpaperPeerTransfer";

    public static final void appendHardwareBufferIfPresent(Bundle bundle, Bitmap bitmap) {
        HardwareBuffer hardwareBuffer;
        if (bitmap == null || bitmap.isRecycled()) {
            LogLimitUtils.logWarning(TAG, "appendHardwareBufferIfPresent: bitmap invalid", 5000L, 5);
            return;
        }
        if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
            return;
        }
        try {
            hardwareBuffer = bitmap.getHardwareBuffer();
        } catch (Exception e) {
            LogLimitUtils.logError(TAG, "appendHardwareBufferIfPresent: getHardwareBuffer failed", e, 5000L, 5);
            hardwareBuffer = null;
        }
        if (hardwareBuffer == null) {
            return;
        }
        if (hardwareBuffer.isClosed()) {
            LogLimitUtils.logWarning(TAG, "appendHardwareBufferIfPresent: buffer already closed, skip", 5000L, 5);
            return;
        }
        bundle.putParcelable(KEY_HARDWARE_BUFFER, hardwareBuffer);
        ColorSpaceCodec.INSTANCE.writeToBundle(bundle, bitmap.getColorSpace());
        LogLimitUtils.logDebug(TAG, "appendHardwareBufferIfPresent: wrote buffer=" + hardwareBuffer + ", colorSpace=" + bitmap.getColorSpace(), 5000L, 5);
    }

    public static final String describeBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return "null";
        }
        boolean z = bitmap.getConfig() == Bitmap.Config.HARDWARE;
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        boolean zIsRecycled = bitmap.isRecycled();
        StringBuilder sb = new StringBuilder("config=");
        sb.append(config);
        sb.append(", isHardwareConfig=");
        sb.append(z);
        sb.append(", size=");
        RectList$$ExternalSyntheticOutline0.m(width, height, SurfaceAnimValueHolder.PROPERTY_X, ", recycled=", sb);
        sb.append(zIsRecycled);
        return sb.toString();
    }

    public static final Bitmap resolveBitmapFromBinder(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: binder=" + iBinder + ", class=" + iBinder.getClass().getName(), 5000L, 5);
        if (iBinder instanceof WallpaperHardwareBufferBinder) {
            LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: path=same-process WallpaperHardwareBufferBinder", 5000L, 5);
            HardwareBuffer hardwareBuffer = ((WallpaperHardwareBufferBinder) iBinder).getHardwareBuffer();
            if (hardwareBuffer == null) {
                LogLimitUtils.logWarning(TAG, "resolveBitmapFromBinder: same-process buffer null/closed", 5000L, 5);
                return null;
            }
            try {
                return Bitmap.wrapHardwareBuffer(hardwareBuffer, ((WallpaperHardwareBufferBinder) iBinder).getColorSpace());
            } catch (Exception e) {
                LogLimitUtils.logError(TAG, "resolveBitmapFromBinder: wrapHardwareBuffer failed", e, 5000L, 5);
                return null;
            }
        }
        if (iBinder instanceof WallpaperBitmapBinder) {
            LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: path=same-process WallpaperBitmapBinder", 5000L, 5);
            return ((WallpaperBitmapBinder) iBinder).getBitmap();
        }
        if (iBinder instanceof WallpaperSoftwareBitmapBinder) {
            LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: path=same-process WallpaperSoftwareBitmapBinder", 5000L, 5);
            return ((WallpaperSoftwareBitmapBinder) iBinder).getBitmap();
        }
        LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: path=cross-process, try HardwareBuffer transact", 5000L, 5);
        Bitmap bitmapUnwrapBitmap = WallpaperHardwareBufferBinder.Companion.unwrapBitmap(iBinder);
        if (bitmapUnwrapBitmap != null) {
            return bitmapUnwrapBitmap;
        }
        LogLimitUtils.logDebug(TAG, "resolveBitmapFromBinder: path=cross-process, try SoftwareBitmap transact", 5000L, 5);
        return WallpaperSoftwareBitmapBinder.Companion.unwrapBitmap(iBinder);
    }

    public static final Bitmap resolveHardwareBufferFromBundle(Bundle bundle) {
        HardwareBuffer hardwareBuffer;
        try {
            hardwareBuffer = (HardwareBuffer) bundle.getParcelable(KEY_HARDWARE_BUFFER, HardwareBuffer.class);
        } catch (Exception e) {
            LogLimitUtils.logError(TAG, "resolveHardwareBufferFromBundle: read buffer failed", e, 5000L, 5);
            hardwareBuffer = null;
        }
        if (hardwareBuffer == null) {
            return null;
        }
        if (hardwareBuffer.isClosed()) {
            LogLimitUtils.logWarning(TAG, "resolveHardwareBufferFromBundle: buffer closed, fall back to binder", 5000L, 5);
            return null;
        }
        ColorSpace fromBundle = ColorSpaceCodec.INSTANCE.readFromBundle(bundle);
        try {
            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, fromBundle);
            LogLimitUtils.logDebug(TAG, "resolveHardwareBufferFromBundle: config=" + (bitmapWrapHardwareBuffer != null ? bitmapWrapHardwareBuffer.getConfig() : null) + ", isHardware=" + ((bitmapWrapHardwareBuffer != null ? bitmapWrapHardwareBuffer.getConfig() : null) == Bitmap.Config.HARDWARE) + ", size=" + (bitmapWrapHardwareBuffer != null ? Integer.valueOf(bitmapWrapHardwareBuffer.getWidth()) : null) + SurfaceAnimValueHolder.PROPERTY_X + (bitmapWrapHardwareBuffer != null ? Integer.valueOf(bitmapWrapHardwareBuffer.getHeight()) : null) + ", colorSpace=" + fromBundle, 5000L, 5);
            return bitmapWrapHardwareBuffer;
        } catch (Exception e2) {
            LogLimitUtils.logError(TAG, "resolveHardwareBufferFromBundle: wrapHardwareBuffer failed", e2, 5000L, 5);
            return null;
        }
    }
}
