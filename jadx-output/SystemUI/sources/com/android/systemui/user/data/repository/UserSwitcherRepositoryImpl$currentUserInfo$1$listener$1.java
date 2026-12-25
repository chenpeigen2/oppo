package com.android.systemui.user.data.repository;

import android.graphics.drawable.Drawable;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.statusbar.policy.UserInfoController;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.SendChannel;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserSwitcherRepositoryImpl$currentUserInfo$1$listener$1 implements UserInfoController.OnUserInfoChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ UserSwitcherRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.data.repository.UserSwitcherRepositoryImpl$currentUserInfo$1$listener$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        final /* synthetic */ Drawable $picture;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ UserSwitcherRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProducerScope producerScope, Drawable drawable, UserSwitcherRepositoryImpl userSwitcherRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$$this$conflatedCallbackFlow = producerScope;
            this.$picture = drawable;
            this.this$0 = userSwitcherRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$conflatedCallbackFlow, this.$picture, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SendChannel sendChannel;
            ChannelExt channelExt;
            Drawable drawable;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ChannelExt channelExt2 = ChannelExt.INSTANCE;
                sendChannel = this.$$this$conflatedCallbackFlow;
                Drawable drawable2 = this.$picture;
                UserSwitcherRepositoryImpl userSwitcherRepositoryImpl = this.this$0;
                this.L$0 = channelExt2;
                this.L$1 = sendChannel;
                this.L$2 = drawable2;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(userSwitcherRepositoryImpl.bgDispatcher, new UserSwitcherRepositoryImpl$isGuestUser$2(userSwitcherRepositoryImpl, null), this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objWithContext;
                channelExt = channelExt2;
                drawable = drawable2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                drawable = (Drawable) this.L$2;
                sendChannel = (SendChannel) this.L$1;
                channelExt = (ChannelExt) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            channelExt.trySendWithFailureLogging(sendChannel, TuplesKt.to(drawable, obj), "UserSwitcherRepositoryImpl", "updated state");
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.statusbar.policy.UserInfoController.OnUserInfoChangedListener
    public final void onUserInfoChanged(String str, Drawable drawable, String str2) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        CoroutineTracingKt.launchTraced$default(producerScope, null, null, null, new AnonymousClass1(producerScope, drawable, this.this$0, null), 7);
    }
}
