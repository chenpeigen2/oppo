package com.android.systemui.screenshot;

import android.content.Intent;
import android.net.Uri;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DefaultScreenshotActionsProvider$1$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DefaultScreenshotActionsProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenshotActionsProvider$1$2(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultScreenshotActionsProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultScreenshotActionsProvider$1$2 defaultScreenshotActionsProvider$1$2 = new DefaultScreenshotActionsProvider$1$2(this.this$0, continuation);
        defaultScreenshotActionsProvider$1$2.L$0 = obj;
        return defaultScreenshotActionsProvider$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultScreenshotActionsProvider$1$2) create((ScreenshotSavedResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ActionExecutor actionExecutor;
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActionExecutor actionExecutor2 = this.this$0.getActionExecutor();
            ActionIntentCreator actionIntentCreator = this.this$0.actionIntentCreator;
            Uri uri = screenshotSavedResult.getUri();
            this.L$0 = screenshotSavedResult;
            this.L$1 = actionExecutor2;
            this.label = 1;
            Object objCreateEdit = actionIntentCreator.createEdit(uri, this);
            if (objCreateEdit == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = objCreateEdit;
            actionExecutor = actionExecutor2;
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            actionExecutor = (ActionExecutor) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        actionExecutor.startSharedTransition((Intent) obj, screenshotSavedResult.getUser(), true);
        return Unit.INSTANCE;
    }
}
