package com.android.systemui.display.data.repository;

import com.android.wm.shell.shared.ShellTransitions;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FocusedDisplayRepositoryImpl$focusTransitionData$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ShellTransitions f$0;
    public /* synthetic */ FocusedDisplayRepositoryImpl$focusTransitionData$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unsetFocusTransitionListener(this.f$1);
        return Unit.INSTANCE;
    }
}
