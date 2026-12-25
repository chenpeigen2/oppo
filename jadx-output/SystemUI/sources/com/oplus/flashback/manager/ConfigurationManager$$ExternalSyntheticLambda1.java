package com.oplus.flashback.manager;

import com.oplus.flashback.model.bean.RusItemInfo;
import com.oplus.flashback.model.data.FlashViewsImpl;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ConfigurationManager$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        RusItemInfo infoMayNull;
        String str = this.f$0;
        FlashViewsImpl flashViewsImpl = (FlashViewsImpl) obj;
        if (!Intrinsics.areEqual(flashViewsImpl.getLinkedAppName(), str) || (infoMayNull = ConfigurationManager.getInfoMayNull(str)) == null || infoMayNull.userEnable) {
            return Boolean.FALSE;
        }
        flashViewsImpl.destroy(FlashViewsImpl.REASON_SETTINGS, true);
        return Boolean.TRUE;
    }
}
