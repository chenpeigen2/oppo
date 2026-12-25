package com.android.systemui.keyguard.data.quickaffordance;

import android.content.SharedPreferences;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public /* synthetic */ SharedPreferences.OnSharedPreferenceChangeListener $listener;
        public /* synthetic */ KeyguardQuickAffordanceLocalUserSelectionManager this$0;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.this$0.sharedPrefs.unregisterOnSharedPreferenceChangeListener(this.$listener);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1(KeyguardQuickAffordanceLocalUserSelectionManager keyguardQuickAffordanceLocalUserSelectionManager, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardQuickAffordanceLocalUserSelectionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1 = new KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1(this.this$0, continuation);
        keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1.L$0 = obj;
        return keyguardQuickAffordanceLocalUserSelectionManager$selections$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007d, code lost:
    
        if (kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r6, r5) == r1) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.content.SharedPreferences$OnSharedPreferenceChangeListener] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws android.content.res.Resources.NotFoundException {
        /*
            r5 = this;
            java.lang.Object r0 = r5.L$0
            kotlinx.coroutines.channels.ProducerScope r0 = (kotlinx.coroutines.channels.ProducerScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r5.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L29
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r5 = r5.L$1
            android.content.SharedPreferences$OnSharedPreferenceChangeListener r5 = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L80
        L1a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L21:
            java.lang.Object r2 = r5.L$1
            android.content.SharedPreferences$OnSharedPreferenceChangeListener r2 = (android.content.SharedPreferences.OnSharedPreferenceChangeListener) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5d
        L29:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r6 = r5.this$0
            android.content.SharedPreferences r2 = r6.instantiateSharedPrefs()
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager.access$setSharedPrefs$p(r6, r2)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$listener$1 r2 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$listener$1
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r6 = r5.this$0
            r2.<init>()
            r2.$$this$conflatedCallbackFlow = r0
            r2.this$0 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            android.content.SharedPreferences r6 = com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager.access$getSharedPrefs$p(r6)
            r6.registerOnSharedPreferenceChangeListener(r2)
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r6 = r5.this$0
            java.util.Map r6 = r6.getSelections()
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r4
            java.lang.Object r6 = r0.send(r6, r5)
            if (r6 != r1) goto L5d
            goto L7f
        L5d:
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1 r6 = new com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1$1
            com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager r4 = r5.this$0
            r6.<init>()
            r6.this$0 = r4
            r6.$listener = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r5.L$0 = r4
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r5.L$1 = r2
            r5.label = r3
            java.lang.Object r5 = kotlinx.coroutines.channels.ProduceKt.awaitClose(r0, r6, r5)
            if (r5 != r1) goto L80
        L7f:
            return r1
        L80:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceLocalUserSelectionManager$selections$3$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
