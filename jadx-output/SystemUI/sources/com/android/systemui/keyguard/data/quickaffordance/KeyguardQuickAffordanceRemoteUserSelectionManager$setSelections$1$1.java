package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<String> $affordanceIds;
    final /* synthetic */ CustomizationProviderClient $client;
    final /* synthetic */ String $slotId;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(CustomizationProviderClient customizationProviderClient, String str, List list, Continuation continuation) {
        super(2, continuation);
        this.$client = customizationProviderClient;
        this.$slotId = str;
        this.$affordanceIds = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1(this.$client, this.$slotId, this.$affordanceIds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r11.deleteAllSelections(r1, r10) == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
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
            if (r1 == 0) goto L34
            if (r1 == r4) goto L30
            if (r1 != r3) goto L29
            int r1 = r10.I$0
            java.lang.Object r4 = r10.L$5
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r4 = r10.L$3
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r10.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r10.L$1
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r6 = (com.android.systemui.shared.customization.data.content.CustomizationProviderClient) r6
            java.lang.Object r7 = r10.L$0
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            kotlin.ResultKt.throwOnFailure(r11)
            goto L56
        L29:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L30:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L44
        L34:
            kotlin.ResultKt.throwOnFailure(r11)
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r11 = r10.$client
            java.lang.String r1 = r10.$slotId
            r10.label = r4
            java.lang.Object r11 = r11.deleteAllSelections(r1, r10)
            if (r11 != r0) goto L44
            goto L87
        L44:
            java.util.List<java.lang.String> r11 = r10.$affordanceIds
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r1 = r10.$client
            java.lang.String r4 = r10.$slotId
            java.util.Iterator r5 = r11.iterator()
            r6 = r5
            r5 = r4
            r4 = r6
            r7 = r11
            r6 = r1
            r1 = r2
        L56:
            boolean r11 = r4.hasNext()
            if (r11 == 0) goto L88
            java.lang.Object r11 = r4.next()
            r8 = r11
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r10.L$0 = r9
            r10.L$1 = r6
            r10.L$2 = r5
            r10.L$3 = r4
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$4 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r10.L$5 = r11
            r10.I$0 = r1
            r10.I$1 = r2
            r10.label = r3
            java.lang.Object r11 = r6.insertSelection(r5, r8, r10)
            if (r11 != r0) goto L56
        L87:
            return r0
        L88:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager$setSelections$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
