package com.android.systemui.media.controls.util;

import android.content.Context;
import android.media.session.MediaSession;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SessionTokenFactory {
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.util.SessionTokenFactory$createTokenFromLegacy$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SessionTokenFactory.createTokenFromLegacy$suspendImpl(SessionTokenFactory.this, null, this);
        }
    }

    public SessionTokenFactory(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object createTokenFromLegacy$suspendImpl(com.android.systemui.media.controls.util.SessionTokenFactory r14, android.media.session.MediaSession.Token r15, kotlin.coroutines.Continuation r16) {
        /*
            r0 = r16
            boolean r1 = r0 instanceof com.android.systemui.media.controls.util.SessionTokenFactory.AnonymousClass1
            if (r1 == 0) goto L15
            r1 = r0
            com.android.systemui.media.controls.util.SessionTokenFactory$createTokenFromLegacy$1 r1 = (com.android.systemui.media.controls.util.SessionTokenFactory.AnonymousClass1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.android.systemui.media.controls.util.SessionTokenFactory$createTokenFromLegacy$1 r1 = new com.android.systemui.media.controls.util.SessionTokenFactory$createTokenFromLegacy$1
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L3a
            if (r3 != r5) goto L34
            java.lang.Object r14 = r1.L$1
            android.media.session.MediaSession$Token r14 = (android.media.session.MediaSession.Token) r14
            java.lang.Object r14 = r1.L$0
            com.android.systemui.media.controls.util.SessionTokenFactory r14 = (com.android.systemui.media.controls.util.SessionTokenFactory) r14
            kotlin.ResultKt.throwOnFailure(r0)
            return r0
        L34:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
            return r4
        L3a:
            kotlin.ResultKt.throwOnFailure(r0)
            android.content.Context r0 = r14.context
            java.lang.String r3 = androidx.media3.session.SessionToken.FIELD_IMPL_TYPE
            androidx.media3.session.legacy.MediaSessionCompat$Token r10 = new androidx.media3.session.legacy.MediaSessionCompat$Token
            r10.<init>(r15, r4, r4)
            android.os.HandlerThread r12 = new android.os.HandlerThread
            java.lang.String r6 = "SessionTokenThread"
            r12.<init>(r6)
            r12.start()
            android.os.Looper r6 = r12.getLooper()
            r0.getClass()
            com.google.common.util.concurrent.SettableFuture r9 = new com.google.common.util.concurrent.SettableFuture
            r9.<init>()
            androidx.media3.session.legacy.MediaControllerCompat r13 = new androidx.media3.session.legacy.MediaControllerCompat
            r13.<init>(r0, r10)
            java.lang.String r7 = r13.getPackageName()
            r7.getClass()
            android.os.Handler r8 = new android.os.Handler
            r8.<init>(r6)
            androidx.media3.session.SessionToken$$ExternalSyntheticLambda1 r11 = new androidx.media3.session.SessionToken$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$0 = r0
            r11.f$1 = r7
            r11.f$2 = r10
            r11.f$3 = r13
            r11.f$4 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r6 = 500(0x1f4, double:2.47E-321)
            r8.postDelayed(r11, r6)
            androidx.media3.session.SessionToken$1 r6 = new androidx.media3.session.SessionToken$1
            r7 = r8
            r6.<init>(r7)
            java.lang.String r0 = "androidx.media3.session.SESSION_COMMAND_REQUEST_SESSION3_TOKEN"
            boolean r7 = android.text.TextUtils.isEmpty(r0)
            if (r7 != 0) goto Lc0
            androidx.media3.session.legacy.MediaControllerCompat$MediaControllerImplApi29 r7 = r13.impl
            android.media.session.MediaController r7 = r7.controllerFwk
            r7.sendCommand(r0, r4, r6)
            androidx.media3.session.SessionToken$$ExternalSyntheticLambda0 r0 = new androidx.media3.session.SessionToken$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            java.util.concurrent.Executor r4 = com.google.common.util.concurrent.MoreExecutors.directExecutor()
            r9.addListener(r4, r0)
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r1.L$0 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
            r1.L$1 = r14
            r1.label = r5
            java.lang.Object r14 = androidx.concurrent.futures.ListenableFutureKt.await(r9, r1)
            if (r14 != r2) goto Lbf
            return r2
        Lbf:
            return r14
        Lc0:
            java.lang.String r14 = "command must neither be null nor empty"
            okio.Path$$ExternalSyntheticBUOutline0.m(r14)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.util.SessionTokenFactory.createTokenFromLegacy$suspendImpl(com.android.systemui.media.controls.util.SessionTokenFactory, android.media.session.MediaSession$Token, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object createTokenFromLegacy(MediaSession.Token token, Continuation continuation) {
        return createTokenFromLegacy$suspendImpl(this, token, continuation);
    }
}
