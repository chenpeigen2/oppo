package com.android.systemui.shade;

import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ShadeControllerImpl$$ExternalSyntheticLambda7 implements Consumer {
    public /* synthetic */ ShadeControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ShadeControllerImpl shadeControllerImpl = this.f$0;
        if (((Boolean) obj).booleanValue()) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_QS, "ShadeControllerImpl", "runPostCollapseActions");
        }
        shadeControllerImpl.runPostCollapseActions();
    }
}
