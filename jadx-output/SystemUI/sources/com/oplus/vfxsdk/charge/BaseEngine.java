package com.oplus.vfxsdk.charge;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.view.Surface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseEngine implements IEngine {
    static final String TAG = "BaseEngine";
    protected long mHandle = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public enum TextureID {
        /* JADX INFO: Fake field, exist only in values array */
        BACKGROUND(0),
        /* JADX INFO: Fake field, exist only in values array */
        FOREGROUND(1),
        TEXTURE3(2),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE4(3),
        TEXTURE5(4),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE6(5),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE7(6),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE8(7),
        TEXTURE9(8),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE10(9),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE11(10),
        /* JADX INFO: Fake field, exist only in values array */
        TEXTURE12(11);

        public final int id;

        TextureID(int i) {
            this.id = i;
        }
    }

    static {
        System.loadLibrary("nativeChargingRing");
    }

    public static native void nativeDestroySurface(long j);

    public static native void nativeExit(long j);

    public static native void nativeSetAssetManager(long j, AssetManager assetManager);

    public static native void nativeSetBitmap(long j, Bitmap bitmap, int i);

    public static native void nativeSetDensity(long j, double d);

    public static native void nativeSetSurface(long j, Surface surface);

    public void destroySurface() {
        nativeDestroySurface(this.mHandle);
    }

    public void exit() {
        nativeExit(this.mHandle);
        this.mHandle = 0L;
    }

    @Override // com.oplus.vfxsdk.charge.IEngine
    public void setAssetManager(AssetManager assetManager) {
        nativeSetAssetManager(this.mHandle, assetManager);
    }

    public void setBitmap(Bitmap bitmap, TextureID textureID) {
        Debugger.i(TAG, "setBitmap handler" + this.mHandle);
        nativeSetBitmap(this.mHandle, bitmap, textureID.id);
    }

    @Override // com.oplus.vfxsdk.charge.IEngine
    public void setDensity(float f) {
        nativeSetDensity(this.mHandle, f);
    }

    @Override // com.oplus.vfxsdk.charge.IEngine
    public void setSurface(Surface surface) {
        Debugger.i(TAG, "setSurface");
        nativeSetSurface(this.mHandle, surface);
    }
}
