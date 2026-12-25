package com.android.systemui.util.settings;

import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SettingsProxyExt {
    public static final SettingsProxyExt INSTANCE = new SettingsProxyExt();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $names;
        final /* synthetic */ UserSettingsProxy $this_observerFlow;
        final /* synthetic */ int $userId;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String[] strArr, UserSettingsProxy userSettingsProxy, int i, Continuation continuation) {
            super(2, continuation);
            this.$names = strArr;
            this.$this_observerFlow = userSettingsProxy;
            this.$userId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$names, this.$this_observerFlow, this.$userId, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0081, code lost:
        
            if (r10.registerContentObserverForUser(r15, r12, r9, r14) == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00ae, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r2, r14) == r1) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0081 -> B:15:0x0084). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                r14 = this;
                java.lang.Object r0 = r14.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r14.label
                r3 = 2
                r4 = 0
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L43
                if (r2 == r5) goto L23
                if (r2 != r3) goto L1d
                java.lang.Object r14 = r14.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r14 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1) r14
                kotlin.ResultKt.throwOnFailure(r15)
                goto Lb1
            L1d:
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r14)
                return r6
            L23:
                int r2 = r14.I$3
                int r7 = r14.I$2
                int r8 = r14.I$1
                int r9 = r14.I$0
                java.lang.Object r10 = r14.L$5
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r14.L$4
                java.lang.String r10 = (java.lang.String) r10
                java.lang.Object r10 = r14.L$3
                com.android.systemui.util.settings.UserSettingsProxy r10 = (com.android.systemui.util.settings.UserSettingsProxy) r10
                java.lang.Object r11 = r14.L$2
                java.lang.String[] r11 = (java.lang.String[]) r11
                java.lang.Object r12 = r14.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r12 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1) r12
                kotlin.ResultKt.throwOnFailure(r15)
                goto L84
            L43:
                kotlin.ResultKt.throwOnFailure(r15)
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1 r15 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$observer$1
                r15.<init>()
                java.lang.String[] r2 = r14.$names
                com.android.systemui.util.settings.UserSettingsProxy r7 = r14.$this_observerFlow
                int r8 = r14.$userId
                int r9 = r2.length
                r12 = r15
                r11 = r2
                r10 = r7
                r2 = r9
                r7 = r4
                r9 = r8
                r8 = r7
            L59:
                if (r7 >= r2) goto L86
                r15 = r11[r7]
                r14.L$0 = r0
                r14.L$1 = r12
                r14.L$2 = r11
                r14.L$3 = r10
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
                r14.L$4 = r13
                java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r15)
                r14.L$5 = r13
                r14.I$0 = r9
                r14.I$1 = r8
                r14.I$2 = r7
                r14.I$3 = r2
                r14.I$4 = r4
                r14.label = r5
                java.lang.Object r15 = r10.registerContentObserverForUser(r15, r12, r9, r14)
                if (r15 != r1) goto L84
                goto Lb0
            L84:
                int r7 = r7 + r5
                goto L59
            L86:
                com.android.systemui.util.settings.UserSettingsProxy r15 = r14.$this_observerFlow
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0 r2 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0
                r2.<init>(r4)
                r2.f$0 = r15
                r2.f$1 = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r14.L$0 = r15
                java.lang.Object r15 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r14.L$1 = r15
                r14.L$2 = r6
                r14.L$3 = r6
                r14.L$4 = r6
                r14.L$5 = r6
                r14.label = r3
                java.lang.Object r14 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r2, r14)
                if (r14 != r1) goto Lb1
            Lb0:
                return r1
            Lb1:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxyExt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String[] $names;
        final /* synthetic */ SettingsProxy $this_observerFlow;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String[] strArr, SettingsProxy settingsProxy, Continuation continuation) {
            super(2, continuation);
            this.$names = strArr;
            this.$this_observerFlow = settingsProxy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$names, this.$this_observerFlow, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x007a, code lost:
        
            if (r9.registerContentObserver(r14, r11, r13) == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00a7, code lost:
        
            if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r2, r13) == r1) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007a -> B:15:0x007d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = r13.L$0
                kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r13.label
                r3 = 2
                r4 = 0
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L41
                if (r2 == r5) goto L23
                if (r2 != r3) goto L1d
                java.lang.Object r13 = r13.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r13 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1) r13
                kotlin.ResultKt.throwOnFailure(r14)
                goto Laa
            L1d:
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r13)
                return r6
            L23:
                int r2 = r13.I$2
                int r7 = r13.I$1
                int r8 = r13.I$0
                java.lang.Object r9 = r13.L$5
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r9 = r13.L$4
                java.lang.String r9 = (java.lang.String) r9
                java.lang.Object r9 = r13.L$3
                com.android.systemui.util.settings.SettingsProxy r9 = (com.android.systemui.util.settings.SettingsProxy) r9
                java.lang.Object r10 = r13.L$2
                java.lang.String[] r10 = (java.lang.String[]) r10
                java.lang.Object r11 = r13.L$1
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r11 = (com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1) r11
                kotlin.ResultKt.throwOnFailure(r14)
                goto L7d
            L41:
                kotlin.ResultKt.throwOnFailure(r14)
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1 r14 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$2$observer$1
                r14.<init>()
                java.lang.String[] r2 = r13.$names
                com.android.systemui.util.settings.SettingsProxy r7 = r13.$this_observerFlow
                int r8 = r2.length
                r11 = r14
                r10 = r2
                r9 = r7
                r2 = r8
                r7 = r4
                r8 = r7
            L54:
                if (r7 >= r2) goto L7f
                r14 = r10[r7]
                r13.L$0 = r0
                r13.L$1 = r11
                r13.L$2 = r10
                r13.L$3 = r9
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
                r13.L$4 = r12
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
                r13.L$5 = r12
                r13.I$0 = r8
                r13.I$1 = r7
                r13.I$2 = r2
                r13.I$3 = r4
                r13.label = r5
                java.lang.Object r14 = r9.registerContentObserver(r14, r11, r13)
                if (r14 != r1) goto L7d
                goto La9
            L7d:
                int r7 = r7 + r5
                goto L54
            L7f:
                com.android.systemui.util.settings.SettingsProxy r14 = r13.$this_observerFlow
                com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0 r2 = new com.android.systemui.util.settings.SettingsProxyExt$observerFlow$1$$ExternalSyntheticLambda0
                r2.<init>(r5)
                r2.f$0 = r14
                r2.f$1 = r11
                java.lang.invoke.VarHandle.storeStoreFence()
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r13.L$0 = r14
                java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                r13.L$1 = r14
                r13.L$2 = r6
                r13.L$3 = r6
                r13.L$4 = r6
                r13.L$5 = r6
                r13.label = r3
                java.lang.Object r13 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r2, r13)
                if (r13 != r1) goto Laa
            La9:
                return r1
            Laa:
                kotlin.Unit r13 = kotlin.Unit.INSTANCE
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.settings.SettingsProxyExt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Flow observerFlow(UserSettingsProxy userSettingsProxy, int i, String... strArr) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(strArr, userSettingsProxy, i, null));
    }

    public final Flow observerFlow(SettingsProxy settingsProxy, String... strArr) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass2(strArr, settingsProxy, null));
    }
}
