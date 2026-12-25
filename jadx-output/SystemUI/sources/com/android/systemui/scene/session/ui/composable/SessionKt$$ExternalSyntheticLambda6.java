package com.android.systemui.scene.session.ui.composable;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SessionKt$$ExternalSyntheticLambda6 implements Function0 {
    public /* synthetic */ CoroutineContext f$0;
    public /* synthetic */ CompletableJob f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return CoroutineScopeKt.CoroutineScope(this.f$0.plus(this.f$1).plus((CoroutineContext) this.f$2.invoke()));
    }
}
