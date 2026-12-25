package android.graphics;

import android.graphics.BitmapFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BitmapFactoryAddon$Options {
    public static final BitmapFactoryAddon$Options INSTANCE = new BitmapFactoryAddon$Options();

    public static final void setDisableMT(BitmapFactory.Options options, boolean z) {
        options.disableMT = z;
    }
}
