package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import com.android.systemui.log.table.TableRowLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DualSimKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DualSim f$0;
    public /* synthetic */ DualSim f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.logDiffs(this.f$1, (TableRowLogger) obj);
        return Unit.INSTANCE;
    }
}
