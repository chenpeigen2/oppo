package com.oplus.keyguard.binder;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.util.LogLimitUtils;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WallpaperHardwareBufferBinder extends Binder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WallpaperHardwareBufferBinder";
    public static final int TRANSACTION_GET_HARDWARE_BUFFER = 3;
    private final ColorSpace colorSpace;
    private final HardwareBuffer hardwareBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @Deprecated
        public static /* synthetic */ void getTRANSACTION_GET_HARDWARE_BUFFER$annotations() {
        }

        public final WallpaperHardwareBufferBinder create(Bitmap bitmap) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (bitmap == null) {
                LogLimitUtils.logWarning(WallpaperHardwareBufferBinder.TAG, "create: bitmap is null, return null", 5000L, 5);
                return null;
            }
            if (bitmap.isRecycled()) {
                LogLimitUtils.logWarning(WallpaperHardwareBufferBinder.TAG, "create: bitmap recycled, return null", 5000L, 5);
                return null;
            }
            if (bitmap.getConfig() != Bitmap.Config.HARDWARE) {
                LogLimitUtils.logDebug(WallpaperHardwareBufferBinder.TAG, "create: skip non-HARDWARE config=" + bitmap.getConfig() + ", size=" + bitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + bitmap.getHeight(), 5000L, 5);
                return null;
            }
            HardwareBuffer hardwareBuffer = bitmap.getHardwareBuffer();
            if (hardwareBuffer.isClosed()) {
                LogLimitUtils.logWarning(WallpaperHardwareBufferBinder.TAG, "create: hardwareBuffer null or closed", 5000L, 5);
                return null;
            }
            WallpaperHardwareBufferBinder wallpaperHardwareBufferBinder = new WallpaperHardwareBufferBinder(hardwareBuffer, bitmap.getColorSpace(), defaultConstructorMarker);
            LogLimitUtils.logDebug(WallpaperHardwareBufferBinder.TAG, "create: success, binder=" + wallpaperHardwareBufferBinder + ", buffer=" + hardwareBuffer, 5000L, 5);
            return wallpaperHardwareBufferBinder;
        }

        public final Bitmap unwrapBitmap(IBinder iBinder) {
            LogLimitUtils.logDebug(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap: binder=" + iBinder, 5000L, 5);
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                    if (iBinder.transact(3, parcelObtain, parcelObtain2, 0)) {
                        parcelObtain2.readException();
                        HardwareBuffer hardwareBuffer = (HardwareBuffer) parcelObtain2.readParcelable(HardwareBuffer.class.getClassLoader(), HardwareBuffer.class);
                        if (hardwareBuffer != null) {
                            ColorSpace fromParcel = ColorSpaceCodec.INSTANCE.readFromParcel(parcelObtain2);
                            LogLimitUtils.logDebug(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap: got buffer=" + hardwareBuffer + ", colorSpace=" + fromParcel, 5000L, 5);
                            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, fromParcel);
                            LogLimitUtils.logDebug(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap: result " + WallpaperPeerTransfer.describeBitmap(bitmapWrapHardwareBuffer), 5000L, 5);
                            return bitmapWrapHardwareBuffer;
                        }
                        LogLimitUtils.logWarning(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap: hardwareBuffer from parcel is null, replySize=" + parcelObtain2.dataSize(), 5000L, 5);
                    } else {
                        LogLimitUtils.logWarning(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap: transact returned false, remote may not support GET_HARDWARE_BUFFER", 5000L, 5);
                    }
                } catch (Exception e) {
                    LogLimitUtils.logError(WallpaperHardwareBufferBinder.TAG, "unwrapBitmap failed", e, 5000L, 5);
                }
                return null;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
    }

    private WallpaperHardwareBufferBinder(HardwareBuffer hardwareBuffer, ColorSpace colorSpace) {
        this.hardwareBuffer = hardwareBuffer;
        this.colorSpace = colorSpace;
    }

    public static final WallpaperHardwareBufferBinder create(Bitmap bitmap) {
        return Companion.create(bitmap);
    }

    public static final Bitmap unwrapBitmap(IBinder iBinder) {
        return Companion.unwrapBitmap(iBinder);
    }

    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    public final HardwareBuffer getHardwareBuffer() {
        return this.hardwareBuffer;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 3) {
            LogLimitUtils.logDebug(TAG, "onTransact: unknown code=" + i + ", delegate to super", 5000L, 5);
            return super.onTransact(i, parcel, parcel2, i2);
        }
        LogLimitUtils.logDebug(TAG, "onTransact: GET_HARDWARE_BUFFER, buffer=" + this.hardwareBuffer + ", colorSpace=" + this.colorSpace, 5000L, 5);
        if (parcel2 == null) {
            LogLimitUtils.logWarning(TAG, "onTransact: reply is null", 5000L, 5);
            return false;
        }
        parcel2.writeNoException();
        if (this.hardwareBuffer.isClosed()) {
            LogLimitUtils.logWarning(TAG, "onTransact: hardwareBuffer closed, write null", 5000L, 5);
            parcel2.writeParcelable(null, 0);
            return true;
        }
        try {
            parcel2.writeParcelable(this.hardwareBuffer, 0);
            ColorSpaceCodec.INSTANCE.writeToParcel(parcel2, this.colorSpace);
            LogLimitUtils.logDebug(TAG, "onTransact: hardwareBuffer written to parcel", 5000L, 5);
            return true;
        } catch (Exception e) {
            LogLimitUtils.logError(TAG, "onTransact: writing hardwareBuffer failed", e, 5000L, 5);
            return false;
        }
    }

    public /* synthetic */ WallpaperHardwareBufferBinder(HardwareBuffer hardwareBuffer, ColorSpace colorSpace, DefaultConstructorMarker defaultConstructorMarker) {
        this(hardwareBuffer, colorSpace);
    }
}
