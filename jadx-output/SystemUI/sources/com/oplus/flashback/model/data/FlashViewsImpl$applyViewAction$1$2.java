package com.oplus.flashback.model.data;

import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbacksdk.FlashViewsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class FlashViewsImpl$applyViewAction$1$2 extends Lambda implements Function0 {
    final /* synthetic */ FlashViewsManager.Companion.ViewAction $action;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LogUtils.e(FlashViewsImpl.TAG, "can't find view for " + FlashViewsManager.Companion.convertToName(this.$action.getId()) + '.');
        return Unit.INSTANCE;
    }
}
