package com.oplus.flashback.manager.panel;

import com.oplus.flashback.model.data.FlashViewsImpl;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda23 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        ((FlashViewsImpl) obj).destroy(FlashViewsImpl.REASON_PANEL_REMOVE, false);
        return Boolean.TRUE;
    }
}
