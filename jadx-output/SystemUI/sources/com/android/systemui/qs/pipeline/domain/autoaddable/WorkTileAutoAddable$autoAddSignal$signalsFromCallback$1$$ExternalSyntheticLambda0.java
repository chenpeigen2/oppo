package com.android.systemui.qs.pipeline.domain.autoaddable;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ WorkTileAutoAddable f$0;
    public /* synthetic */ WorkTileAutoAddable$autoAddSignal$signalsFromCallback$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        WorkTileAutoAddable workTileAutoAddable = this.f$0;
        workTileAutoAddable.userTracker.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
