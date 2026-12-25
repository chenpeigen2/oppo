package com.oplus.systemui.shutdown;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ShutdownBlurManager$tryTakeScreenshotForShutdownBlur$1$2$2 implements Runnable {
    public /* synthetic */ ShutdownBlurManager$$ExternalSyntheticLambda3 $defaultDrawableProvider;
    public /* synthetic */ int $degree;
    public /* synthetic */ StaticBlurManager $this_apply;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$degree;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "execute rotateBitmap ", " for landscape->portrait", "ShutdownBlurManager-->", "SystemUi--Common");
        }
        StaticBlurManager staticBlurManager = this.$this_apply;
        int i2 = this.$degree;
        ShutdownBlurManager$$ExternalSyntheticLambda3 shutdownBlurManager$$ExternalSyntheticLambda3 = this.$defaultDrawableProvider;
        StaticBlurManager.Companion companion = StaticBlurManager.Companion;
        staticBlurManager.rotateBlurBitmap(i2, "shutdown_landscape_fix", null, shutdownBlurManager$$ExternalSyntheticLambda3);
    }
}
