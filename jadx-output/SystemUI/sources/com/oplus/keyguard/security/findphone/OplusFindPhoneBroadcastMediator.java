package com.oplus.keyguard.security.findphone;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFindPhoneBroadcastMediator {
    public static final Companion Companion = new Companion();
    private static final String KEY_FIND_PHONE_BROADCAST_SEND = "pref.find.ble.config";
    public static final String TAG = "OplusFindPhoneBroadcastMediator";
    private static volatile OplusFindPhoneBroadcastMediator instance;
    private final Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final OplusFindPhoneBroadcastMediator getInstance(Context context) {
            if (OplusFindPhoneBroadcastMediator.instance == null) {
                synchronized (Reflection.getOrCreateKotlinClass(OplusFindPhoneBroadcastMediator.class)) {
                    if (OplusFindPhoneBroadcastMediator.instance == null) {
                        OplusFindPhoneBroadcastMediator.instance = new OplusFindPhoneBroadcastMediator(context);
                    }
                }
            }
            OplusFindPhoneBroadcastMediator oplusFindPhoneBroadcastMediator = OplusFindPhoneBroadcastMediator.instance;
            oplusFindPhoneBroadcastMediator.getClass();
            return oplusFindPhoneBroadcastMediator;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator$onPasswordLocked$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $failCount;
        final /* synthetic */ int $timeoutMs;
        int I$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, int i2, Continuation continuation) {
            super(2, continuation);
            this.$failCount = i;
            this.$timeoutMs = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusFindPhoneBroadcastMediator.this.new AnonymousClass1(this.$failCount, this.$timeoutMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
        
            if (kotlinx.coroutines.BuildersKt.withContext(r8, r9, r10) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 0
                r3 = 2
                r4 = 1
                java.lang.String r5 = "OplusFindPhoneBroadcastMediator"
                if (r1 == 0) goto L28
                if (r1 == r4) goto L24
                if (r1 != r3) goto L1e
                java.lang.Object r0 = r10.L$1
                android.content.Intent r0 = (android.content.Intent) r0
                java.lang.Object r10 = r10.L$0
                android.content.Intent r10 = (android.content.Intent) r10
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                goto La3
            L1e:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                return r2
            L24:
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L9e
                goto L3f
            L28:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.CoroutineDispatcher r11 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.lang.Exception -> L9e
                com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1 r1 = new com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator$onPasswordLocked$1$canSendBroadcast$1     // Catch: java.lang.Exception -> L9e
                com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator r6 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.this     // Catch: java.lang.Exception -> L9e
                r1.<init>(r6, r2)     // Catch: java.lang.Exception -> L9e
                r10.label = r4     // Catch: java.lang.Exception -> L9e
                java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r11, r1, r10)     // Catch: java.lang.Exception -> L9e
                if (r11 != r0) goto L3f
                goto L97
            L3f:
                java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Exception -> L9e
                boolean r11 = r11.booleanValue()     // Catch: java.lang.Exception -> L9e
                if (r11 == 0) goto La3
                android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> L9e
                com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator r4 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.this     // Catch: java.lang.Exception -> L9e
                android.content.Context r4 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.access$getMContext$p(r4)     // Catch: java.lang.Exception -> L9e
                r6 = 2131953240(0x7f130658, float:1.9542945E38)
                java.lang.String r4 = r4.getString(r6)     // Catch: java.lang.Exception -> L9e
                r1.<init>(r4)     // Catch: java.lang.Exception -> L9e
                com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator r4 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.this     // Catch: java.lang.Exception -> L9e
                int r6 = r10.$failCount     // Catch: java.lang.Exception -> L9e
                int r7 = r10.$timeoutMs     // Catch: java.lang.Exception -> L9e
                android.content.Context r8 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.access$getMContext$p(r4)     // Catch: java.lang.Exception -> L9e
                r9 = 2131953239(0x7f130657, float:1.9542943E38)
                java.lang.String r8 = r8.getString(r9)     // Catch: java.lang.Exception -> L9e
                r1.setPackage(r8)     // Catch: java.lang.Exception -> L9e
                android.content.Context r8 = com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.access$getMContext$p(r4)     // Catch: java.lang.Exception -> L9e
                r8.sendBroadcast(r1)     // Catch: java.lang.Exception -> L9e
                java.lang.String r8 = "FindPhoneBroad lock_action"
                com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r8)     // Catch: java.lang.Exception -> L9e
                kotlinx.coroutines.CoroutineDispatcher r8 = kotlinx.coroutines.Dispatchers.getIO()     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1 r9 = new com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator$onPasswordLocked$1$1$1     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r9.<init>(r4, r6, r7, r2)     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r10.L$0 = r1     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r10.L$1 = r1     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r10.Z$0 = r11     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r11 = 0
                r10.I$0 = r11     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                r10.label = r3     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r8, r9, r10)     // Catch: java.io.IOException -> L98 java.lang.Exception -> L9e
                if (r10 != r0) goto La3
            L97:
                return r0
            L98:
                java.lang.String r10 = "FindPhoneBroad onPasswordLocked io error"
                com.oplusos.keyguard.utils.KgdLogUtil.e(r5, r10)     // Catch: java.lang.Exception -> L9e
                goto La3
            L9e:
                java.lang.String r10 = "FindPhoneBroad onPasswordLocked error"
                com.oplusos.keyguard.utils.KgdLogUtil.e(r5, r10)
            La3:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.security.findphone.OplusFindPhoneBroadcastMediator.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public OplusFindPhoneBroadcastMediator(Context context) {
        this.mContext = context;
    }

    public final void onPasswordLocked(int i, int i2) {
        BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(i, i2, null), 3);
    }
}
