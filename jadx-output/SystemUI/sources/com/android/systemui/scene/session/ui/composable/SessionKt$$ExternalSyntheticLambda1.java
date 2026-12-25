package com.android.systemui.scene.session.ui.composable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Function1 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f$0;
        SessionKt$SessionDisposableEffect$1$1$1 sessionKt$SessionDisposableEffect$1$1$1 = new SessionKt$SessionDisposableEffect$1$1$1();
        sessionKt$SessionDisposableEffect$1$1$1.$effect = function1;
        VarHandle.storeStoreFence();
        return sessionKt$SessionDisposableEffect$1$1$1;
    }
}
