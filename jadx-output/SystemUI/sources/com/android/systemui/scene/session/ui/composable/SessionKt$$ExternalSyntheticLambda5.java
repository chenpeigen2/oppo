package com.android.systemui.scene.session.ui.composable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletableJob;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ CompletableJob f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CompletableJob completableJob = this.f$0;
        SessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1 sessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1 = new SessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1();
        sessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1.$job$inlined = completableJob;
        VarHandle.storeStoreFence();
        return sessionKt$sessionCoroutineScope$lambda$9$lambda$8$$inlined$onDispose$1;
    }
}
