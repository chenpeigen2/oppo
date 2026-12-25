package com.android.systemui.display.data.repository;

import com.android.systemui.statusbar.CommandQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl f$0;
    public /* synthetic */ DisplaysWithDecorationsRepositoryImpl$decorationEvents$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl = this.f$0;
        displaysWithDecorationsRepositoryImpl.commandQueue.removeCallback((CommandQueue.Callbacks) this.f$1);
        return Unit.INSTANCE;
    }
}
