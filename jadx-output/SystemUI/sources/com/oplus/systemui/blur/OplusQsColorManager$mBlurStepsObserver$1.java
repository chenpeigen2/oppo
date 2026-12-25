package com.oplus.systemui.blur;

import android.graphics.Bitmap;
import android.util.Pair;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsColorManager$mBlurStepsObserver$1 implements StaticBlurManager.BlurStepsObserver {
    public /* synthetic */ OplusQsColorManager this$0;

    @Override // com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.BlurStepsObserver
    public /* bridge */ /* synthetic */ void onBlurredFinish(Bitmap bitmap, Pair pair) {
        super.onBlurredFinish(bitmap, pair);
    }

    @Override // com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager.BlurStepsObserver
    public final void onCompressedFinish(Bitmap bitmap) {
        OplusQsColorManager oplusQsColorManager = this.this$0;
        OplusQsColorManager.access$setBitmap(oplusQsColorManager, bitmap, oplusQsColorManager.context);
    }
}
