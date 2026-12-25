package com.android.systemui.statusbar.core;

import com.android.systemui.statusbar.data.model.StatusBarMode;
import com.android.systemui.statusbar.window.shared.model.StatusBarWindowState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class StatusBarOrchestrator$statusBarVisible$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StatusBarOrchestrator$statusBarVisible$1 statusBarOrchestrator$statusBarVisible$1 = new StatusBarOrchestrator$statusBarVisible$1(3, (Continuation) obj3);
        statusBarOrchestrator$statusBarVisible$1.L$0 = (StatusBarMode) obj;
        statusBarOrchestrator$statusBarVisible$1.L$1 = (StatusBarWindowState) obj2;
        return statusBarOrchestrator$statusBarVisible$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StatusBarMode statusBarMode = (StatusBarMode) this.L$0;
        StatusBarWindowState statusBarWindowState = (StatusBarWindowState) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean((statusBarMode == StatusBarMode.LIGHTS_OUT || statusBarMode == StatusBarMode.LIGHTS_OUT_TRANSPARENT || statusBarWindowState == StatusBarWindowState.Hidden) ? false : true);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
