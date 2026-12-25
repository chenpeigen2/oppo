package com.oplus.systemui.keyguard.anim.transition;

import android.content.Context;
import com.android.keyguard.KeyguardViewController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.InterruptibleKt;
import kotlinx.coroutines.TimeoutKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ KeyguardViewController $keyguardViewController;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ KeyguardViewController $keyguardViewController;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.anim.transition.OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1, reason: invalid class name and collision with other inner class name */
        final class C07121 extends SuspendLambda implements Function2 {
            final /* synthetic */ Context $context;
            final /* synthetic */ KeyguardViewController $keyguardViewController;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07121(Context context, KeyguardViewController keyguardViewController, Continuation continuation) {
                super(2, continuation);
                this.$context = context;
                this.$keyguardViewController = keyguardViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07121(this.$context, this.$keyguardViewController, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07121) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                Context context = this.$context;
                KeyguardViewController keyguardViewController = this.$keyguardViewController;
                OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0 oplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0 = new OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0();
                oplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0.f$0 = context;
                oplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0.f$1 = keyguardViewController;
                VarHandle.storeStoreFence();
                this.label = 1;
                Object objRunInterruptible = InterruptibleKt.runInterruptible(EmptyCoroutineContext.INSTANCE, oplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1$1$1$$ExternalSyntheticLambda0, this);
                return objRunInterruptible == coroutine_suspended ? coroutine_suspended : objRunInterruptible;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, KeyguardViewController keyguardViewController, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$keyguardViewController = keyguardViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$context, this.$keyguardViewController, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C07121 c07121 = new C07121(this.$context, this.$keyguardViewController, null);
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(io2, c07121, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1(Context context, KeyguardViewController keyguardViewController, Continuation continuation) {
        super(2, continuation);
        this.$context = context;
        this.$keyguardViewController = keyguardViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1(this.$context, this.$keyguardViewController, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusGetOpenStartRectUtilKt$getOpenStartRectByContentProvider$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$context, this.$keyguardViewController, null);
        this.label = 1;
        Object objWithTimeout = TimeoutKt.withTimeout(300L, anonymousClass1, this);
        return objWithTimeout == coroutine_suspended ? coroutine_suspended : objWithTimeout;
    }
}
