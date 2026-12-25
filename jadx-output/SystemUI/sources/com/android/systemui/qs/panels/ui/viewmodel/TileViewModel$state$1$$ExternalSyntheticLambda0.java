package com.android.systemui.qs.panels.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class TileViewModel$state$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ TileViewModel f$0;
    public /* synthetic */ TileViewModel$state$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileViewModel tileViewModel = this.f$0;
        tileViewModel.tile.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
