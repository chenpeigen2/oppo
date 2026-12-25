package com.oplus.systemui.notification.blur;

import android.graphics.Bitmap;
import android.util.Pair;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ViewBlurManager$delaySetStaticBlur$1 implements StaticBlurManager.BlurStepsObserver {
    public /* synthetic */ StaticBlurManager $staticBlurManager;
    public /* synthetic */ ViewBlurManager this$0;

    @Override // com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.BlurStepsObserver
    public final void onBlurredFinish(Bitmap bitmap, Pair pair) {
        this.this$0.updateRowsBlur();
        this.$staticBlurManager.removeBlurredBitmapObserver(this);
    }

    @Override // com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.BlurStepsObserver
    public /* bridge */ /* synthetic */ void onCompressedFinish(Bitmap bitmap) {
        super.onCompressedFinish(bitmap);
    }
}
