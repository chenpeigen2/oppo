package com.android.systemui.accessibility.extradim;

import com.android.internal.accessibility.AccessibilityShortcutController;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class ExtraDimDialogDelegate$onRemoveExtraDimShortcutButtonClicked$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ ExtraDimDialogDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtraDimDialogDelegate$onRemoveExtraDimShortcutButtonClicked$2(ExtraDimDialogDelegate extraDimDialogDelegate, Continuation continuation) {
        super(2, continuation);
        this.this$0 = extraDimDialogDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExtraDimDialogDelegate$onRemoveExtraDimShortcutButtonClicked$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ExtraDimDialogDelegate$onRemoveExtraDimShortcutButtonClicked$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.accessibilityManager.enableShortcutsForTargets(false, 503, SetsKt__SetsJVMKt.setOf(AccessibilityShortcutController.REDUCE_BRIGHT_COLORS_COMPONENT_NAME.flattenToString()), this.this$0.userTracker.getUserId());
        return Unit.INSTANCE;
    }
}
