package com.oplus.systemui.blur;

import android.graphics.Bitmap;
import com.oplusos.systemui.common.blurability.ext.BitmapExtKt;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsColorManager$setBitmap$1 implements Runnable {
    public /* synthetic */ OplusQsColorManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap;
        Integer bitmapBrightness;
        WeakReference weakReference = this.this$0.mBitmapRef;
        if (weakReference == null || (bitmap = (Bitmap) weakReference.get()) == null) {
            return;
        }
        OplusQsColorManager oplusQsColorManager = this.this$0;
        if (bitmap.isRecycled() || (bitmapBrightness = BitmapExtKt.getBitmapBrightness(bitmap)) == null) {
            return;
        }
        oplusQsColorManager.setQsColorState(Integer.valueOf(bitmapBrightness.intValue()));
    }
}
