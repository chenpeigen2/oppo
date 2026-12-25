package com.android.systemui.media.controls.util;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Looper;
import androidx.media3.session.SessionToken;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MediaControllerFactory {
    private final String TAG = "MediaControllerFactory";
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.util.MediaControllerFactory$create$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaControllerFactory.create$suspendImpl(MediaControllerFactory.this, null, null, this);
        }
    }

    public MediaControllerFactory(Context context) {
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object create$suspendImpl(com.android.systemui.media.controls.util.MediaControllerFactory r7, androidx.media3.session.SessionToken r8, android.os.Looper r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof com.android.systemui.media.controls.util.MediaControllerFactory.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.media.controls.util.MediaControllerFactory$create$1 r0 = (com.android.systemui.media.controls.util.MediaControllerFactory.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.media.controls.util.MediaControllerFactory$create$1 r0 = new com.android.systemui.media.controls.util.MediaControllerFactory$create$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 != r4) goto L38
            java.lang.Object r7 = r0.L$2
            android.os.Looper r7 = (android.os.Looper) r7
            java.lang.Object r7 = r0.L$1
            androidx.media3.session.SessionToken r7 = (androidx.media3.session.SessionToken) r7
            java.lang.Object r7 = r0.L$0
            com.android.systemui.media.controls.util.MediaControllerFactory r7 = (com.android.systemui.media.controls.util.MediaControllerFactory) r7
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.util.concurrent.ExecutionException -> L36
            return r10
        L36:
            r8 = move-exception
            goto L8a
        L38:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.media3.session.MediaController$Builder r10 = new androidx.media3.session.MediaController$Builder     // Catch: java.util.concurrent.ExecutionException -> L36
            android.content.Context r2 = r7.context     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.<init>()     // Catch: java.util.concurrent.ExecutionException -> L36
            r2.getClass()     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.context = r2     // Catch: java.util.concurrent.ExecutionException -> L36
            r8.getClass()     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.token = r8     // Catch: java.util.concurrent.ExecutionException -> L36
            android.os.Bundle r2 = android.os.Bundle.EMPTY     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.connectionHints = r2     // Catch: java.util.concurrent.ExecutionException -> L36
            androidx.media3.session.MediaController$Builder$1 r2 = new androidx.media3.session.MediaController$Builder$1     // Catch: java.util.concurrent.ExecutionException -> L36
            r2.<init>()     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.listener = r2     // Catch: java.util.concurrent.ExecutionException -> L36
            android.os.Looper r2 = androidx.media3.common.util.Util.getCurrentOrMainLooper()     // Catch: java.util.concurrent.ExecutionException -> L36
            r10.applicationLooper = r2     // Catch: java.util.concurrent.ExecutionException -> L36
            r5 = 100
            r10.platformSessionCallbackAggregationTimeoutMs = r5     // Catch: java.util.concurrent.ExecutionException -> L36
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.util.concurrent.ExecutionException -> L36
            androidx.media3.session.MediaController$Builder r10 = r10.setApplicationLooper(r9)     // Catch: java.util.concurrent.ExecutionException -> L36
            androidx.media3.session.MediaControllerHolder r10 = r10.buildAsync()     // Catch: java.util.concurrent.ExecutionException -> L36
            r0.L$0 = r7     // Catch: java.util.concurrent.ExecutionException -> L36
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)     // Catch: java.util.concurrent.ExecutionException -> L36
            r0.L$1 = r8     // Catch: java.util.concurrent.ExecutionException -> L36
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: java.util.concurrent.ExecutionException -> L36
            r0.L$2 = r8     // Catch: java.util.concurrent.ExecutionException -> L36
            r0.label = r4     // Catch: java.util.concurrent.ExecutionException -> L36
            java.lang.Object r7 = androidx.concurrent.futures.ListenableFutureKt.await(r10, r0)     // Catch: java.util.concurrent.ExecutionException -> L36
            if (r7 != r1) goto L89
            return r1
        L89:
            return r7
        L8a:
            java.lang.Throwable r8 = r8.getCause()
            boolean r8 = r8 instanceof java.lang.SecurityException
            if (r8 == 0) goto L99
            java.lang.String r7 = r7.TAG
            java.lang.String r8 = "SecurityException creating media3 controller"
            android.util.Log.d(r7, r8)
        L99:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.controls.util.MediaControllerFactory.create$suspendImpl(com.android.systemui.media.controls.util.MediaControllerFactory, androidx.media3.session.SessionToken, android.os.Looper, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public MediaController create(MediaSession.Token token) {
        return new MediaController(this.context, token);
    }

    public Object create(SessionToken sessionToken, Looper looper, Continuation continuation) {
        return create$suspendImpl(this, sessionToken, looper, continuation);
    }

    public MediaController create(Context context, MediaSession.Token token) {
        return new MediaController(context, token);
    }
}
