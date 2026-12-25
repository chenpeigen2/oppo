package com.android.systemui.navigationbar.gestural.domain;

import android.app.ActivityManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class GestureInteractor$getTopActivity$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GestureInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureInteractor$getTopActivity$2(GestureInteractor gestureInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = gestureInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        GestureInteractor$getTopActivity$2 gestureInteractor$getTopActivity$2 = new GestureInteractor$getTopActivity$2(this.this$0, continuation);
        gestureInteractor$getTopActivity$2.L$0 = obj;
        return gestureInteractor$getTopActivity$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GestureInteractor$getTopActivity$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM10817constructorimpl;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        try {
            ActivityManager.RunningTaskInfo runningTask = this.this$0.activityManagerWrapper.getRunningTask();
            objM10817constructorimpl = Result.m10817constructorimpl(runningTask != null ? new TaskInfo(runningTask.topActivity, runningTask.getActivityType()) : null);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            LogUtil.e$default(LogUtil.TAG_NAVBAR, "GustureInteractor", FileProvider$$ExternalSyntheticOutline0.m("Failed to get running task: ", thM10818exceptionOrNullimpl.getMessage()), null, 8);
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            return null;
        }
        return objM10817constructorimpl;
    }
}
