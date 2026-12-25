package com.android.systemui.media.controls.domain.pipeline;

import androidx.media3.session.MediaController;
import androidx.media3.session.SessionToken;
import com.android.systemui.media.controls.shared.model.MediaButton;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class Media3ActionFactory$createActionsFromSession$buttons$1$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CancellableContinuation $continuation;
    final /* synthetic */ MediaController $m3controller;
    final /* synthetic */ String $packageName;
    final /* synthetic */ SessionToken $token;
    int label;
    final /* synthetic */ Media3ActionFactory this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Media3ActionFactory$createActionsFromSession$buttons$1$job$1(Media3ActionFactory media3ActionFactory, String str, MediaController mediaController, SessionToken sessionToken, CancellableContinuation cancellableContinuation, Continuation continuation) {
        super(2, continuation);
        this.this$0 = media3ActionFactory;
        this.$packageName = str;
        this.$m3controller = mediaController;
        this.$token = sessionToken;
        this.$continuation = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Media3ActionFactory$createActionsFromSession$buttons$1$job$1(this.this$0, this.$packageName, this.$m3controller, this.$token, this.$continuation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Media3ActionFactory$createActionsFromSession$buttons$1$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Media3ActionFactory media3ActionFactory = this.this$0;
                    String str = this.$packageName;
                    MediaController mediaController = this.$m3controller;
                    SessionToken sessionToken = this.$token;
                    this.label = 1;
                    obj = Media3ActionFactory.access$getMedia3Actions(media3ActionFactory, str, mediaController, sessionToken, this);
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
                this.$continuation.resumeWith(Result.m10817constructorimpl((MediaButton) obj));
            } catch (Exception e) {
                this.$continuation.resumeWith(Result.m10817constructorimpl(ResultKt.createFailure(e)));
            }
            return Unit.INSTANCE;
        } finally {
            Media3ActionFactoryKt.access$tryRelease(this.$m3controller, this.$packageName, this.this$0.logger);
        }
    }
}
