package com.oplus.flashback.manager;

import com.oplus.flashback.model.data.FlashViewsImpl;
import com.oplus.flashback.utils.LogUtils;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashBackManager$$ExternalSyntheticLambda8 implements Function {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f$0;
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
        if (flashViewsImpl.getAppUid() == i && !ConfigurationManager.isSupportMultiViews(flashViewsImpl.getLinkedAppName()) && !Intrinsics.areEqual(flashViewsImpl.getAppName(), ConfigurationManager.PACKAGENAME_AIRVIEW)) {
            flashViewsImpl.destroy(FlashViewsImpl.REASON_ONLY_A_VIEW, true);
            LogUtils.v(FlashBackManager.TAG, "app(" + i + ") already have a flashview, this will replace the old one.");
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
