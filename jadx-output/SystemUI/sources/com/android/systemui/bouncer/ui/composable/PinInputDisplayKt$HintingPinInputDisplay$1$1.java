package com.android.systemui.bouncer.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.bouncer.ui.viewmodel.EntryToken;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class PinInputDisplayKt$HintingPinInputDisplay$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $currentClearAll$delegate;
    final /* synthetic */ int $hintedPinLength;
    final /* synthetic */ EntryToken.ClearAll $mostRecentClearAll;
    final /* synthetic */ SnapshotStateList $pinEntryDrawable;
    final /* synthetic */ ShapeAnimations $shapeAnimations;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinInputDisplayKt$HintingPinInputDisplay$1$1(EntryToken.ClearAll clearAll, int i, ShapeAnimations shapeAnimations, SnapshotStateList snapshotStateList, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$mostRecentClearAll = clearAll;
        this.$hintedPinLength = i;
        this.$shapeAnimations = shapeAnimations;
        this.$pinEntryDrawable = snapshotStateList;
        this.$currentClearAll$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PinInputDisplayKt$HintingPinInputDisplay$1$1(this.$mostRecentClearAll, this.$hintedPinLength, this.$shapeAnimations, this.$pinEntryDrawable, this.$currentClearAll$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PinInputDisplayKt$HintingPinInputDisplay$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005d -> B:20:0x0060). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L11
            int r1 = r5.I$0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L60
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            r5 = 0
            return r5
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.compose.runtime.MutableState r6 = r5.$currentClearAll$delegate
            java.lang.Object r6 = r6.getValue()
            com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r6 = (com.android.systemui.bouncer.ui.viewmodel.EntryToken.ClearAll) r6
            com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r1 = r5.$mostRecentClearAll
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r6 == 0) goto L2e
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L2e:
            r6 = 0
            r1 = r6
        L30:
            int r6 = r5.$hintedPinLength
            if (r1 >= r6) goto L62
            com.android.systemui.bouncer.ui.composable.ShapeAnimations r6 = r5.$shapeAnimations
            androidx.compose.runtime.snapshots.SnapshotStateList r3 = r5.$pinEntryDrawable
            java.lang.Object r3 = r3.get(r1)
            com.android.systemui.bouncer.ui.composable.LoadableAnimation r3 = (com.android.systemui.bouncer.ui.composable.LoadableAnimation) r3
            boolean r6 = r6.isDotShape(r3)
            if (r6 == 0) goto L62
            androidx.compose.runtime.snapshots.SnapshotStateList r6 = r5.$pinEntryDrawable
            com.android.systemui.bouncer.ui.composable.ShapeAnimations r3 = r5.$shapeAnimations
            com.android.systemui.bouncer.ui.composable.LoadableAnimation r3 = r3.getDotToCircle()
            r6.set(r1, r3)
            com.android.systemui.bouncer.ui.composable.ShapeAnimations r6 = r5.$shapeAnimations
            long r3 = r6.m5509getDismissStaggerDelayUwyO8pc()
            r5.I$0 = r1
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.DelayKt.m11125delayVtjQ1oo(r3, r5)
            if (r6 != r0) goto L60
            return r0
        L60:
            int r1 = r1 + r2
            goto L30
        L62:
            androidx.compose.runtime.MutableState r6 = r5.$currentClearAll$delegate
            com.android.systemui.bouncer.ui.viewmodel.EntryToken$ClearAll r5 = r5.$mostRecentClearAll
            r6.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.composable.PinInputDisplayKt$HintingPinInputDisplay$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
