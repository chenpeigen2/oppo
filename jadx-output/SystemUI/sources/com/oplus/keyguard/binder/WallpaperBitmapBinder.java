package com.oplus.keyguard.binder;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.Parcel;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Deprecated
/* loaded from: classes8.dex */
public final class WallpaperBitmapBinder extends Binder {
    public static final Companion Companion = new Companion();
    public static final int TRANSACTION_GET_BITMAP = 2;
    private final Bitmap bitmap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WallpaperBitmapBinder(Bitmap bitmap) {
        this.bitmap = bitmap;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i != 2) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        if (parcel2 != null) {
            parcel2.writeNoException();
        }
        if (parcel2 == null) {
            return true;
        }
        parcel2.writeTypedObject(this.bitmap.isRecycled() ? null : this.bitmap, 0);
        return true;
    }
}
