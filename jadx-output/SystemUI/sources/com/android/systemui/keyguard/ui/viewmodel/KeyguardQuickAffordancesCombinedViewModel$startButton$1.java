package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.keyguard.shared.quickaffordance.KeyguardQuickAffordancePosition;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class KeyguardQuickAffordancesCombinedViewModel$startButton$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardQuickAffordancesCombinedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardQuickAffordancesCombinedViewModel$startButton$1(KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardQuickAffordancesCombinedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardQuickAffordancesCombinedViewModel$startButton$1 keyguardQuickAffordancesCombinedViewModel$startButton$1 = new KeyguardQuickAffordancesCombinedViewModel$startButton$1(this.this$0, continuation);
        keyguardQuickAffordancesCombinedViewModel$startButton$1.L$0 = obj;
        return keyguardQuickAffordancesCombinedViewModel$startButton$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardQuickAffordancesCombinedViewModel$startButton$1) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map map = (Map) this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        KeyguardQuickAffordancesCombinedViewModel keyguardQuickAffordancesCombinedViewModel = this.this$0;
        KeyguardQuickAffordancePosition keyguardQuickAffordancePosition = KeyguardQuickAffordancePosition.BOTTOM_START;
        return KeyguardQuickAffordancesCombinedViewModel.access$button(keyguardQuickAffordancesCombinedViewModel, keyguardQuickAffordancePosition, (String) map.get(keyguardQuickAffordancePosition));
    }
}
