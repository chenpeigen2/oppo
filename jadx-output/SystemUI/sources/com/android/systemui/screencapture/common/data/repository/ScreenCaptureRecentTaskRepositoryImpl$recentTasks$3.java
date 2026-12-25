package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ RecentTaskListProvider $recentTaskListProvider;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(RecentTaskListProvider recentTaskListProvider, Continuation continuation) {
        super(2, continuation);
        this.$recentTaskListProvider = recentTaskListProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3(this.$recentTaskListProvider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureRecentTaskRepositoryImpl$recentTasks$3) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        RecentTaskListProvider recentTaskListProvider = this.$recentTaskListProvider;
        this.label = 1;
        Object objLoadRecentTasks = recentTaskListProvider.loadRecentTasks(this);
        return objLoadRecentTasks == coroutine_suspended ? coroutine_suspended : objLoadRecentTasks;
    }
}
