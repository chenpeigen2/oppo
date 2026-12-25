package com.oplus.flashback.manager;

import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.utils.LogUtils;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda2 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ FlashBackManager$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                FlashBackManager.m9950$r8$lambda$xPmtoJxFtBlVXRNok6bMynNQUI();
                break;
            default:
                FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
                long jNanoTime = System.nanoTime();
                if (Intrinsics.areEqual(flashViewsImpl.getLinkedAppName(), ConfigurationManager.PACKAGENAME_MEITUAN)) {
                    FlashBackManager.mFinalizeTimeout = FlashBackManager.mFinalizeTimeoutOrder;
                }
                if (flashViewsImpl.mLastUpdateTime + FlashBackManager.mFinalizeTimeout > jNanoTime) {
                    break;
                } else {
                    LogUtils.d(FlashViewsImpl.TAG, flashViewsImpl.getAppName() + " no message for more than " + (FlashBackManager.mFinalizeTimeout / 60000000000L) + " minutes so do doFinalize time = {lastTime = " + flashViewsImpl.getLasttime() + ", now = " + jNanoTime);
                    flashViewsImpl.destroy(FlashViewsImpl.REASON_FINALIZE, true);
                    break;
                }
        }
        return Boolean.FALSE;
    }
}
