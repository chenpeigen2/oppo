package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.model.ClockSizeSetting;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class KeyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        KeyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1 keyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1 = new KeyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1(3, (Continuation) obj3);
        keyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1.L$0 = (ClockSizeSetting) obj;
        keyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1.L$1 = (String) obj2;
        return keyguardPreviewSmartspaceViewModel$shouldHideSmartspace$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zAreEqual;
        ClockSizeSetting clockSizeSetting = (ClockSizeSetting) this.L$0;
        String str = (String) this.L$1;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        int iOrdinal = clockSizeSetting.ordinal();
        if (iOrdinal == 0) {
            zAreEqual = Intrinsics.areEqual(str, "DIGITAL_CLOCK_WEATHER");
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            zAreEqual = false;
        }
        return Boxing.boxBoolean(zAreEqual);
    }
}
