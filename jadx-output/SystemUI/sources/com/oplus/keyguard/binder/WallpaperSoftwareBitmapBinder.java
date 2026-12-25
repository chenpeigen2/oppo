package com.oplus.keyguard.binder;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.keyguard.util.LogLimitUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WallpaperSoftwareBitmapBinder extends Binder {
    public static final Companion Companion = new Companion();
    private static final String TAG = "WallpaperSoftwareBitmapBinder";
    private final Bitmap bitmap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final WallpaperSoftwareBitmapBinder create(Bitmap bitmap) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (bitmap == null) {
                LogLimitUtils.logWarning(WallpaperSoftwareBitmapBinder.TAG, "create: bitmap is null, return null", 5000L, 5);
                return null;
            }
            if (!bitmap.isRecycled()) {
                return new WallpaperSoftwareBitmapBinder(bitmap, defaultConstructorMarker);
            }
            LogLimitUtils.logWarning(WallpaperSoftwareBitmapBinder.TAG, "create: bitmap recycled, return null", 5000L, 5);
            return null;
        }

        public final Bitmap unwrapBitmap(IBinder iBinder) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                try {
                } catch (Exception e) {
                    LogLimitUtils.logError(WallpaperSoftwareBitmapBinder.TAG, "unwrapBitmap failed", e, 5000L, 5);
                }
                if (iBinder.transact(2, parcelObtain, parcelObtain2, 0)) {
                    parcelObtain2.readException();
                    return (Bitmap) parcelObtain2.readTypedObject(Bitmap.CREATOR);
                }
                LogLimitUtils.logWarning(WallpaperSoftwareBitmapBinder.TAG, "unwrapBitmap: transact returned false", 5000L, 5);
                return null;
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        }
    }

    private WallpaperSoftwareBitmapBinder(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public static final WallpaperSoftwareBitmapBinder create(Bitmap bitmap) {
        return Companion.create(bitmap);
    }

    public static final Bitmap unwrapBitmap(IBinder iBinder) {
        return Companion.unwrapBitmap(iBinder);
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 == null) {
            return false;
        }
        parcel2.writeNoException();
        Bitmap bitmap = this.bitmap;
        if (bitmap == null || bitmap.isRecycled()) {
            LogLimitUtils.logWarning(TAG, "onTransact: bitmap is null or recycled, write null", 5000L, 5);
            parcel2.writeTypedObject(null, 0);
            return true;
        }
        try {
            parcel2.writeTypedObject(this.bitmap, 0);
            LogLimitUtils.logDebug(TAG, "onTransact: GET_BITMAP config=" + this.bitmap.getConfig() + ", size=" + this.bitmap.getWidth() + SurfaceAnimValueHolder.PROPERTY_X + this.bitmap.getHeight(), 5000L, 5);
            return true;
        } catch (Exception e) {
            LogLimitUtils.logError(TAG, "onTransact: writing bitmap failed", e, 5000L, 5);
            return false;
        }
    }

    public /* synthetic */ WallpaperSoftwareBitmapBinder(Bitmap bitmap, DefaultConstructorMarker defaultConstructorMarker) {
        this(bitmap);
    }
}
