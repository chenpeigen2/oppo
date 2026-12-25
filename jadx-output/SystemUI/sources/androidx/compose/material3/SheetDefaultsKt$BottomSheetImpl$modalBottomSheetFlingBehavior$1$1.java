package androidx.compose.material3;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1 implements FlingBehavior {
    public /* synthetic */ TargetedFlingBehavior $anchoredDraggableFlingBehavior;
    public /* synthetic */ Density $density;
    public /* synthetic */ Function0 $onDismissRequest;
    public /* synthetic */ SheetState $state;
    public /* synthetic */ ViewConfiguration $viewConfiguration;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // androidx.compose.foundation.gestures.FlingBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object performFling(androidx.compose.foundation.gestures.ScrollScope r11, float r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            kotlin.jvm.functions.Function0 r0 = r10.$onDismissRequest
            androidx.compose.ui.unit.Density r1 = r10.$density
            androidx.compose.material3.SheetState r2 = r10.$state
            boolean r3 = r13 instanceof androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1$performFling$1
            if (r3 == 0) goto L19
            r3 = r13
            androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1$performFling$1 r3 = (androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1$performFling$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1$performFling$1 r3 = new androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1$performFling$1
            r3.<init>(r10, r13)
        L1e:
            java.lang.Object r13 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r6 = 1
            if (r5 == 0) goto L3a
            if (r5 != r6) goto L33
            kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Throwable -> L30
            goto Lb2
        L30:
            r10 = move-exception
            goto Lc6
        L33:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
            r10 = 0
            return r10
        L3a:
            kotlin.ResultKt.throwOnFailure(r13)
            androidx.compose.ui.platform.ViewConfiguration r13 = r10.$viewConfiguration
            float r13 = r13.getMaximumFlingVelocity()
            kotlin.jvm.internal.Ref$FloatRef r5 = new kotlin.jvm.internal.Ref$FloatRef
            r5.<init>()
            float r7 = -r13
            float r13 = kotlin.ranges.RangesKt___RangesKt.coerceIn(r12, r7, r13)
            r5.element = r13
            r7 = 0
            int r13 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r13 <= 0) goto La5
            androidx.compose.foundation.gestures.AnchoredDraggableState r13 = r2.getAnchoredDraggableState$material3()
            androidx.compose.foundation.gestures.DraggableAnchors r13 = r13.getAnchors()
            androidx.compose.material3.SheetValue r8 = androidx.compose.material3.SheetValue.Hidden
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r13 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r13
            boolean r13 = r13.hasPositionFor(r8)
            if (r13 == 0) goto La5
            androidx.compose.foundation.gestures.AnchoredDraggableState r13 = r2.getAnchoredDraggableState$material3()
            androidx.compose.foundation.gestures.DraggableAnchors r13 = r13.getAnchors()
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r13 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r13
            float r13 = r13.positionOf(r8)
            float r8 = r2.requireOffset()
            float r13 = r13 - r8
            float r13 = java.lang.Math.max(r7, r13)
            androidx.compose.material3.BottomSheetDefaults r7 = androidx.compose.material3.BottomSheetDefaults.INSTANCE
            float r8 = r7.m1068getBoundaryDampeningZoneD9Ej5fM$material3()
            float r8 = r1.mo239toPx0680j_4(r8)
            int r9 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r9 >= 0) goto La5
            float r13 = r13 / r8
            float r8 = r5.element
            float r8 = r8 * r13
            r5.element = r8
            float r13 = r7.m1073getVelocityThresholdD9Ej5fM$material3()
            float r13 = r1.mo239toPx0680j_4(r13)
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 < 0) goto La5
            float r12 = r5.element
            float r12 = java.lang.Math.max(r12, r13)
            r5.element = r12
        La5:
            androidx.compose.foundation.gestures.TargetedFlingBehavior r10 = r10.$anchoredDraggableFlingBehavior     // Catch: java.lang.Throwable -> L30
            float r12 = r5.element     // Catch: java.lang.Throwable -> L30
            r3.label = r6     // Catch: java.lang.Throwable -> L30
            java.lang.Object r13 = r10.performFling(r11, r12, r3)     // Catch: java.lang.Throwable -> L30
            if (r13 != r4) goto Lb2
            return r4
        Lb2:
            java.lang.Number r13 = (java.lang.Number) r13     // Catch: java.lang.Throwable -> L30
            float r10 = r13.floatValue()     // Catch: java.lang.Throwable -> L30
            boolean r11 = r2.isVisible()
            if (r11 != 0) goto Lc1
            r0.invoke()
        Lc1:
            java.lang.Float r10 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
            return r10
        Lc6:
            boolean r11 = r2.isVisible()
            if (r11 != 0) goto Lcf
            r0.invoke()
        Lcf:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SheetDefaultsKt$BottomSheetImpl$modalBottomSheetFlingBehavior$1$1.performFling(androidx.compose.foundation.gestures.ScrollScope, float, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
