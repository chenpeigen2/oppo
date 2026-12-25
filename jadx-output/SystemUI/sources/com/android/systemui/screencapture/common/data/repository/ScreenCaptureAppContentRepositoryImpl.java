package com.android.systemui.screencapture.common.data.repository;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenCaptureAppContentRepositoryImpl implements ScreenCaptureAppContentRepository {
    private final CoroutineContext bgContext;
    private final Context context;
    private final CoroutineScope scope;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.common.data.repository.ScreenCaptureAppContentRepositoryImpl$appContentsFor$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $iconSizePx;
        final /* synthetic */ String $packageName;
        final /* synthetic */ int $thumbnailHeightPx;
        final /* synthetic */ int $thumbnailWidthPx;
        final /* synthetic */ UserHandle $user;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ ScreenCaptureAppContentRepositoryImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.screencapture.common.data.repository.ScreenCaptureAppContentRepositoryImpl$appContentsFor$1$1, reason: invalid class name and collision with other inner class name */
        final class C03971 extends SuspendLambda implements Function2 {
            final /* synthetic */ int $iconSizePx;
            final /* synthetic */ Intent $intent;
            final /* synthetic */ String $packageName;
            final /* synthetic */ int $thumbnailHeightPx;
            final /* synthetic */ int $thumbnailWidthPx;
            final /* synthetic */ UserHandle $user;
            private /* synthetic */ Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            final /* synthetic */ ScreenCaptureAppContentRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03971(ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl, int i, int i2, int i3, Intent intent, UserHandle userHandle, String str, Continuation continuation) {
                super(2, continuation);
                this.this$0 = screenCaptureAppContentRepositoryImpl;
                this.$thumbnailWidthPx = i;
                this.$thumbnailHeightPx = i2;
                this.$iconSizePx = i3;
                this.$intent = intent;
                this.$user = userHandle;
                this.$packageName = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03971 c03971 = new C03971(this.this$0, this.$thumbnailWidthPx, this.$thumbnailHeightPx, this.$iconSizePx, this.$intent, this.$user, this.$packageName, continuation);
                c03971.L$0 = obj;
                return c03971;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03971) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ProducerScope producerScope = (ProducerScope) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl = this.this$0;
                    int i2 = this.$thumbnailWidthPx;
                    int i3 = this.$thumbnailHeightPx;
                    int i4 = this.$iconSizePx;
                    screenCaptureAppContentRepositoryImpl.getClass();
                    ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1 screenCaptureAppContentRepositoryImpl$makeServiceConnection$1 = new ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1();
                    screenCaptureAppContentRepositoryImpl$makeServiceConnection$1.$producerScope = producerScope;
                    screenCaptureAppContentRepositoryImpl$makeServiceConnection$1.this$0 = screenCaptureAppContentRepositoryImpl;
                    screenCaptureAppContentRepositoryImpl$makeServiceConnection$1.$thumbnailWidthPx = i2;
                    screenCaptureAppContentRepositoryImpl$makeServiceConnection$1.$thumbnailHeightPx = i3;
                    screenCaptureAppContentRepositoryImpl$makeServiceConnection$1.$iconSizePx = i4;
                    VarHandle.storeStoreFence();
                    boolean zBindServiceAsUser = this.this$0.context.bindServiceAsUser(this.$intent, screenCaptureAppContentRepositoryImpl$makeServiceConnection$1, 1, this.$user);
                    if (!zBindServiceAsUser) {
                        String str = "Failed to bind service: " + this.$packageName;
                        Log.w("AppContentRepository", str);
                        producerScope.mo11133trySendJP2dKIU(new Result(Result.m10817constructorimpl(ResultKt.createFailure(new IllegalStateException(str)))));
                        producerScope.close(null);
                    }
                    ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl2 = this.this$0;
                    ScreenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0 screenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0 = new ScreenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0();
                    screenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0.f$0 = screenCaptureAppContentRepositoryImpl2;
                    screenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0.f$1 = screenCaptureAppContentRepositoryImpl$makeServiceConnection$1;
                    VarHandle.storeStoreFence();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(screenCaptureAppContentRepositoryImpl$makeServiceConnection$1);
                    this.Z$0 = zBindServiceAsUser;
                    this.label = 1;
                    if (BuildScopeKt.awaitClose(screenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl, UserHandle userHandle, int i, int i2, int i3, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.this$0 = screenCaptureAppContentRepositoryImpl;
            this.$user = userHandle;
            this.$thumbnailWidthPx = i;
            this.$thumbnailHeightPx = i2;
            this.$iconSizePx = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$packageName, this.this$0, this.$user, this.$thumbnailWidthPx, this.$thumbnailHeightPx, this.$iconSizePx, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00e2, code lost:
        
            if (r1.emit(r6, r19) == r2) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x012b, code lost:
        
            if (r1.emit(r6, r19) == r2) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0176, code lost:
        
            if (r1.emit(r7, r19) == r2) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x01c1, code lost:
        
            if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r6, r19) == r2) goto L46;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instructions count: 455
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.common.data.repository.ScreenCaptureAppContentRepositoryImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public ScreenCaptureAppContentRepositoryImpl(CoroutineScope coroutineScope, CoroutineContext coroutineContext, Context context) {
        this.scope = coroutineScope;
        this.bgContext = coroutineContext;
        this.context = context;
    }

    @Override // com.android.systemui.screencapture.common.data.repository.ScreenCaptureAppContentRepository
    public Flow appContentsFor(String str, UserHandle userHandle, int i, int i2, int i3) {
        return FlowKt.flowOn(FlowKt.flow(new AnonymousClass1(str, this, userHandle, i, i2, i3, null)), this.bgContext);
    }
}
