package com.android.systemui.screenshot;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DefaultScreenshotActionsProvider$5$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultScreenshotActionsProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenshotActionsProvider$5$2(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultScreenshotActionsProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultScreenshotActionsProvider$5$2 defaultScreenshotActionsProvider$5$2 = new DefaultScreenshotActionsProvider$5$2(this.this$0, continuation);
        defaultScreenshotActionsProvider$5$2.L$0 = obj;
        return defaultScreenshotActionsProvider$5$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultScreenshotActionsProvider$5$2) create((ScreenshotSavedResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ActionIntentCreator actionIntentCreator = this.this$0.actionIntentCreator;
            Uri uri = screenshotSavedResult.getUri();
            this.L$0 = screenshotSavedResult;
            this.label = 1;
            obj = actionIntentCreator.createOpenInFiles(uri, this);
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
        if (intent != null) {
            this.this$0.getActionExecutor().startSharedTransition(intent, screenshotSavedResult.getUser(), false);
        } else {
            Boxing.boxInt(Log.e("ScreenshotActionsPrvdr", "Failed to create Intent for mediaStoreUri: " + screenshotSavedResult.getUri() + " "));
        }
        return Unit.INSTANCE;
    }
}
