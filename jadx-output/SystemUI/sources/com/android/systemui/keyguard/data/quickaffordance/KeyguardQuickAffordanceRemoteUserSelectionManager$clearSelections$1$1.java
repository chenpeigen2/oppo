package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.shared.customization.data.content.CustomizationProviderClient;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CustomizationProviderClient $client;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1(CustomizationProviderClient customizationProviderClient, Continuation continuation) {
        super(2, continuation);
        this.$client = customizationProviderClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1(this.$client, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0037, code lost:
    
        if (r5.deleteAllSelections("bottom_end", r4) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3a
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L19:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L2d
        L1d:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r5 = r4.$client
            r4.label = r3
            java.lang.String r1 = "bottom_start"
            java.lang.Object r5 = r5.deleteAllSelections(r1, r4)
            if (r5 != r0) goto L2d
            goto L39
        L2d:
            com.android.systemui.shared.customization.data.content.CustomizationProviderClient r5 = r4.$client
            r4.label = r2
            java.lang.String r1 = "bottom_end"
            java.lang.Object r4 = r5.deleteAllSelections(r1, r4)
            if (r4 != r0) goto L3a
        L39:
            return r0
        L3a:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceRemoteUserSelectionManager$clearSelections$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
