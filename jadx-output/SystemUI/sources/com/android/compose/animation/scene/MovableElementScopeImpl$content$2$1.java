package com.android.compose.animation.scene;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MovableElementScopeImpl$content$2$1 implements MeasurePolicy {
    public /* synthetic */ ContentKey $contentKey;
    public /* synthetic */ List $transitionStates;
    public /* synthetic */ MovableElementScopeImpl this$0;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c1  */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.ui.layout.MeasureResult mo33measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, java.util.List r12, long r13) {
        /*
            r10 = this;
            com.android.compose.animation.scene.MovableElementScopeImpl r12 = r10.this$0
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r13 = com.android.compose.animation.scene.MovableElementScopeImpl.access$getLayoutImpl$p(r12)
            com.android.compose.animation.scene.ContentKey r14 = r10.$contentKey
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r0 = com.android.compose.animation.scene.MovableElementScopeImpl.access$getLayoutImpl$p(r12)
            java.util.Map r0 = r0.getElements$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            com.android.compose.animation.scene.MovableElementKey r1 = com.android.compose.animation.scene.MovableElementScopeImpl.access$getElement$p(r12)
            java.lang.Object r0 = kotlin.collections.MapsKt__MapsKt.getValue(r0, r1)
            com.android.compose.animation.scene.Element r0 = (com.android.compose.animation.scene.Element) r0
            com.android.compose.animation.scene.MovableElementKey r12 = com.android.compose.animation.scene.MovableElementScopeImpl.access$getElement$p(r12)
            java.util.List r10 = r10.$transitionStates
            androidx.compose.runtime.snapshots.SnapshotStateMap r1 = r0.getStateByContent()
            java.lang.Object r1 = kotlin.collections.MapsKt__MapsKt.getValue(r1, r14)
            com.android.compose.animation.scene.Element$State r1 = (com.android.compose.animation.scene.Element.State) r1
            long r1 = r1.m4883getTargetSizeYbymL2g()
            com.android.compose.animation.scene.Element$Companion r3 = com.android.compose.animation.scene.Element.Companion
            long r4 = r3.m4875getSizeUnspecifiedYbymL2g()
            boolean r4 = androidx.compose.ui.unit.IntSize.m4575equalsimpl0(r1, r4)
            if (r4 != 0) goto L3c
            goto Lc7
        L3c:
            com.android.compose.animation.scene.content.state.TransitionState r10 = com.android.compose.animation.scene.MovableElementKt.movableElementState(r12, r10)
            if (r10 != 0) goto L4a
            androidx.compose.ui.unit.IntSize$Companion r10 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r10.m4577getZeroYbymL2g()
            goto Lc7
        L4a:
            boolean r1 = r10 instanceof com.android.compose.animation.scene.content.state.TransitionState.Idle
            r2 = 0
            if (r1 == 0) goto L54
            com.android.compose.animation.scene.ContentKey r10 = com.android.compose.animation.scene.MovableElementKt.movableElementContentWhenIdle(r13, r12, r10)
            goto L9e
        L54:
            boolean r12 = r10 instanceof com.android.compose.animation.scene.content.state.TransitionState.Transition.ReplaceOverlay
            if (r12 == 0) goto L85
            r12 = r10
            com.android.compose.animation.scene.content.state.TransitionState$Transition r12 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r12
            com.android.compose.animation.scene.ContentKey r13 = r12.getFromContent()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L6a
            com.android.compose.animation.scene.ContentKey r12 = r12.getToContent()
            goto L6e
        L6a:
            com.android.compose.animation.scene.ContentKey r12 = r12.getFromContent()
        L6e:
            androidx.compose.runtime.snapshots.SnapshotStateMap r13 = r0.getStateByContent()
            boolean r13 = r13.containsKey(r12)
            if (r13 == 0) goto L79
            goto L7a
        L79:
            r12 = r2
        L7a:
            if (r12 != 0) goto L83
            com.android.compose.animation.scene.content.state.TransitionState$Transition$ReplaceOverlay r10 = (com.android.compose.animation.scene.content.state.TransitionState.Transition.ReplaceOverlay) r10
            com.android.compose.animation.scene.SceneKey r10 = r10.getCurrentScene()
            goto L9e
        L83:
            r10 = r12
            goto L9e
        L85:
            boolean r12 = r10 instanceof com.android.compose.animation.scene.content.state.TransitionState.Transition
            if (r12 == 0) goto Le1
            com.android.compose.animation.scene.content.state.TransitionState$Transition r10 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r10
            com.android.compose.animation.scene.ContentKey r12 = r10.getFromContent()
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r14)
            if (r12 == 0) goto L9a
            com.android.compose.animation.scene.ContentKey r10 = r10.getToContent()
            goto L9e
        L9a:
            com.android.compose.animation.scene.ContentKey r10 = r10.getFromContent()
        L9e:
            androidx.compose.runtime.snapshots.SnapshotStateMap r12 = r0.getStateByContent()
            java.lang.Object r10 = r12.get(r10)
            com.android.compose.animation.scene.Element$State r10 = (com.android.compose.animation.scene.Element.State) r10
            if (r10 == 0) goto Lb2
            long r12 = r10.m4883getTargetSizeYbymL2g()
            androidx.compose.ui.unit.IntSize r2 = androidx.compose.ui.unit.IntSize.m4573boximpl(r12)
        Lb2:
            if (r2 == 0) goto Lc1
            long r1 = r2.packedValue
            long r12 = r3.m4875getSizeUnspecifiedYbymL2g()
            boolean r10 = androidx.compose.ui.unit.IntSize.m4575equalsimpl0(r1, r12)
            if (r10 != 0) goto Lc1
            goto Lc7
        Lc1:
            androidx.compose.ui.unit.IntSize$Companion r10 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r10.m4577getZeroYbymL2g()
        Lc7:
            r10 = 32
            long r12 = r1 >> r10
            int r4 = (int) r12
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r12 = r12 & r1
            int r5 = (int) r12
            com.android.compose.animation.scene.MovableElementScopeImpl$content$2$1$$ExternalSyntheticLambda0 r7 = new com.android.compose.animation.scene.MovableElementScopeImpl$content$2$1$$ExternalSyntheticLambda0
            r7.<init>()
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r10
        Le1:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.MovableElementScopeImpl$content$2$1.mo33measure3p2s80s(androidx.compose.ui.layout.MeasureScope, java.util.List, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
