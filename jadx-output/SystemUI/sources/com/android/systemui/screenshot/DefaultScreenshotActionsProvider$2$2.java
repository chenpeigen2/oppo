package com.android.systemui.screenshot;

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
final class DefaultScreenshotActionsProvider$2$2 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultScreenshotActionsProvider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultScreenshotActionsProvider$2$2(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider, Continuation continuation) {
        super(2, continuation);
        this.this$0 = defaultScreenshotActionsProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DefaultScreenshotActionsProvider$2$2 defaultScreenshotActionsProvider$2$2 = new DefaultScreenshotActionsProvider$2$2(this.this$0, continuation);
        defaultScreenshotActionsProvider$2$2.L$0 = obj;
        return defaultScreenshotActionsProvider$2$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DefaultScreenshotActionsProvider$2$2) create((ScreenshotSavedResult) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScreenshotSavedResult screenshotSavedResult = (ScreenshotSavedResult) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        Uri uri = this.this$0.webUri;
        DefaultScreenshotActionsProvider defaultScreenshotActionsProvider = this.this$0;
        this.this$0.getActionExecutor().startSharedTransition(uri != null ? defaultScreenshotActionsProvider.actionIntentCreator.createShareWithText(screenshotSavedResult.getUri(), uri.toString()) : defaultScreenshotActionsProvider.actionIntentCreator.createShareWithSubject(screenshotSavedResult.getUri(), screenshotSavedResult.getSubject()), screenshotSavedResult.getUser(), false);
        return Unit.INSTANCE;
    }
}
