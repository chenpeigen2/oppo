package com.oplus.anim.manager;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.anim.EffectiveImageAsset;
import com.oplus.anim.ImageAssetDelegate;
import com.oplus.anim.utils.Logger;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImageAssetManager {
    public static final Object bitmapHashLock = new Object();
    public Context context;
    public Map imageAssets;
    public String imagesFolder;

    public final void putBitmap(Bitmap bitmap, String str) {
        synchronized (bitmapHashLock) {
            Logger.warning("putBitmap key = " + str);
            ((EffectiveImageAsset) this.imageAssets.get(str)).setBitmap(bitmap);
        }
    }

    public void setDelegate(ImageAssetDelegate imageAssetDelegate) {
    }
}
