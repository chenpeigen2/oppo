package com.android.wm.shell.compatui.api;

import android.app.TaskInfo;
import android.graphics.Rect;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CompatUISharedStateHandler$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ TaskInfo f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return CompatUISharedStateHandler.updateDisplayLayout$lambda$0(this.f$0, this.f$1, this.f$2, (CompatUISharedState) obj);
    }
}
