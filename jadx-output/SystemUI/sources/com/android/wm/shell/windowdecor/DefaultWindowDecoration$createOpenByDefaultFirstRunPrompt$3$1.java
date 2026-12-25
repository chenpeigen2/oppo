package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Intent;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class DefaultWindowDecoration$createOpenByDefaultFirstRunPrompt$3$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ DefaultWindowDecoration this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultWindowDecoration$createOpenByDefaultFirstRunPrompt$3$1(DefaultWindowDecoration defaultWindowDecoration, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultWindowDecoration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DefaultWindowDecoration$createOpenByDefaultFirstRunPrompt$3$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DefaultWindowDecoration$createOpenByDefaultFirstRunPrompt$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AppToWebRepository appToWebRepository = this.this$0.appToWebRepository;
            ActivityManager.RunningTaskInfo taskInfo = this.this$0.getTaskInfo();
            this.label = 1;
            obj = appToWebRepository.getAppToWebIntent(taskInfo, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Intent intent = (Intent) obj;
        if (intent == null) {
            return Unit.INSTANCE;
        }
        this.this$0.windowDecorationActions.onSwitchToBrowser(this.this$0.getTaskInfo(), intent);
        return Unit.INSTANCE;
    }
}
