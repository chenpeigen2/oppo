package com.android.systemui.globalactions;

import com.android.systemui.plugins.GlobalActions;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class GlobalActionsComponent$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ GlobalActionsComponent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        GlobalActionsComponent globalActionsComponent = this.f$0;
        GlobalActions globalActions = (GlobalActions) obj;
        GlobalActions globalActions2 = globalActionsComponent.mPlugin;
        if (globalActions2 != null) {
            globalActions2.destroy();
        }
        globalActionsComponent.mPlugin = globalActions;
    }
}
