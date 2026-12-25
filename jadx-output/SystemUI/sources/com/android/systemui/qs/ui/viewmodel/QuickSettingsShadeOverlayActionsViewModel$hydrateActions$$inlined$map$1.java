package com.android.systemui.qs.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1 implements Flow {
    public /* synthetic */ StateFlow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1$2$1 r9 = (com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb7
            L33:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                r11 = r10
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                com.android.compose.animation.scene.UserActionResult$HideOverlay r2 = new com.android.compose.animation.scene.UserActionResult$HideOverlay
                com.android.compose.animation.scene.OverlayKey r5 = com.android.systemui.scene.shared.model.Overlays.QuickSettingsShade
                r2.<init>(r5)
                java.util.Map r6 = kotlin.collections.MapsKt__MapsJVMKt.createMapBuilder()
                if (r11 == 0) goto L61
                com.android.compose.animation.scene.Swipe$Companion r11 = com.android.compose.animation.scene.Swipe.Companion
                com.android.systemui.scene.ui.viewmodel.SceneContainerArea$BottomEdge r7 = com.android.systemui.scene.ui.viewmodel.SceneContainerArea.BottomEdge.INSTANCE
                com.android.compose.animation.scene.Swipe r11 = r11.m4920UploWS4t8(r4, r3, r7)
                java.lang.Object r11 = r6.put(r11, r2)
                com.android.compose.animation.scene.UserActionResult r11 = (com.android.compose.animation.scene.UserActionResult) r11
                goto L72
            L61:
                com.android.compose.animation.scene.Back r11 = com.android.compose.animation.scene.Back.INSTANCE
                r6.put(r11, r2)
                com.android.compose.animation.scene.Swipe$Companion r11 = com.android.compose.animation.scene.Swipe.Companion
                com.android.compose.animation.scene.Swipe r11 = r11.getUp()
                java.lang.Object r11 = r6.put(r11, r2)
                com.android.compose.animation.scene.UserActionResult r11 = (com.android.compose.animation.scene.UserActionResult) r11
            L72:
                com.android.compose.animation.scene.Swipe$Companion r11 = com.android.compose.animation.scene.Swipe.Companion
                com.android.systemui.scene.ui.viewmodel.SceneContainerArea$TopEdgeStartHalf r2 = com.android.systemui.scene.ui.viewmodel.SceneContainerArea.TopEdgeStartHalf.INSTANCE
                r7 = 3
                r8 = 0
                com.android.compose.animation.scene.Swipe r11 = com.android.compose.animation.scene.Swipe.Companion.m4914DownloWS4t8$default(r11, r8, r3, r2, r7)
                com.android.compose.animation.scene.UserActionResult$ShowOverlay r2 = new com.android.compose.animation.scene.UserActionResult$ShowOverlay
                com.android.compose.animation.scene.OverlayKey r3 = com.android.systemui.scene.shared.model.Overlays.NotificationsShade
                com.android.compose.animation.scene.UserActionResult$ShowOverlay$HideCurrentOverlays$Some r7 = new com.android.compose.animation.scene.UserActionResult$ShowOverlay$HideCurrentOverlays$Some
                com.android.compose.animation.scene.OverlayKey[] r5 = new com.android.compose.animation.scene.OverlayKey[]{r5}
                r7.<init>(r5)
                r5 = 6
                r2.<init>(r3, r7, r5)
                r6.put(r11, r2)
                java.util.Map r11 = kotlin.collections.MapsKt__MapsJVMKt.build(r6)
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r0.L$2 = r10
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r0.L$3 = r10
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r9 = r9.emit(r11, r0)
                if (r9 != r1) goto Lb7
                return r1
            Lb7:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayActionsViewModel$hydrateActions$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        StateFlow stateFlow = this.$this_unsafeTransform$inlined;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        VarHandle.storeStoreFence();
        Object objCollect = stateFlow.collect(anonymousClass2, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
