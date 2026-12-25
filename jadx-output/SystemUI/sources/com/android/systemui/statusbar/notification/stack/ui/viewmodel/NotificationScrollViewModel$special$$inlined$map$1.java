package com.android.systemui.statusbar.notification.stack.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class NotificationScrollViewModel$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* renamed from: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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
        public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r9
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L33
                java.lang.Object r7 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
                java.lang.Object r7 = r0.L$1
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1$2$1 r7 = (com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r7
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lc0
            L33:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r3
            L39:
                kotlin.ResultKt.throwOnFailure(r9)
                kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
                r9 = r8
                com.android.compose.animation.scene.ObservableTransitionState r9 = (com.android.compose.animation.scene.ObservableTransitionState) r9
                boolean r2 = r9 instanceof com.android.compose.animation.scene.ObservableTransitionState.Idle
                if (r2 == 0) goto L59
                com.android.compose.animation.scene.ObservableTransitionState$Idle r9 = (com.android.compose.animation.scene.ObservableTransitionState.Idle) r9
                com.android.compose.animation.scene.SceneKey r9 = r9.getCurrentScene()
                com.android.compose.animation.scene.SceneKey r2 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
                boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
                if (r9 == 0) goto L56
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$HeightSuppressionState r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.HeightSuppressionState.EndHeightOnly
                goto L9c
            L56:
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$HeightSuppressionState r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.HeightSuppressionState.None
                goto L9c
            L59:
                boolean r2 = r9 instanceof com.android.compose.animation.scene.ObservableTransitionState.Transition
                if (r2 == 0) goto Lc3
                r2 = r9
                com.android.compose.animation.scene.ObservableTransitionState$Transition r2 = (com.android.compose.animation.scene.ObservableTransitionState.Transition) r2
                com.android.compose.animation.scene.ContentKey r5 = r2.getFromContent()
                com.android.compose.animation.scene.SceneKey r6 = com.android.systemui.scene.shared.model.Scenes.Lockscreen
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                if (r5 == 0) goto L87
                com.android.compose.animation.scene.ContentKey r5 = r2.getToContent()
                com.android.compose.animation.scene.OverlayKey r6 = com.android.systemui.scene.shared.model.Overlays.Bouncer
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
                if (r5 != 0) goto L84
                com.android.compose.animation.scene.ContentKey r2 = r2.getToContent()
                com.android.compose.animation.scene.SceneKey r5 = com.android.systemui.scene.shared.model.Scenes.Gone
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
                if (r2 == 0) goto L87
            L84:
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$HeightSuppressionState r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.HeightSuppressionState.All
                goto L9c
            L87:
                com.android.compose.animation.scene.SceneKey r2 = com.android.systemui.scene.shared.model.Scenes.QuickSettings
                boolean r2 = r9.isTransitioningFromOrTo(r2)
                if (r2 == 0) goto L9a
                com.android.compose.animation.scene.SceneKey r2 = com.android.systemui.scene.shared.model.Scenes.Shade
                boolean r9 = com.android.compose.animation.scene.ObservableTransitionState.isTransitioning$default(r9, r3, r2, r4)
                if (r9 != 0) goto L9a
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$HeightSuppressionState r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.HeightSuppressionState.EndHeightOnly
                goto L9c
            L9a:
                com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$HeightSuppressionState r9 = com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel.HeightSuppressionState.None
            L9c:
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r0.L$1 = r2
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r0.L$2 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r0.L$3 = r8
                r8 = 0
                r0.I$0 = r8
                r0.label = r4
                java.lang.Object r7 = r7.emit(r9, r0)
                if (r7 != r1) goto Lc0
                return r1
            Lc0:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            Lc3:
                kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationScrollViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ NotificationScrollViewModel$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                StateFlow stateFlow = (StateFlow) this.$this_unsafeTransform$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect = stateFlow.collect(anonymousClass2, continuation);
                if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                StateFlow stateFlow2 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$1$2 notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$1$2 = new NotificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$1$2();
                notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect2 = stateFlow2.collect(notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$1$2, continuation);
                if (objCollect2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 2:
                StateFlow stateFlow3 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$2$2 notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$2$2 = new NotificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$2$2();
                notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect3 = stateFlow3.collect(notificationScrollViewModel$allowScrimClipping$1$invokeSuspend$$inlined$map$2$2, continuation);
                if (objCollect3 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 3:
                StateFlow stateFlow4 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$expandFractionDuringSceneChange$lambda$1$$inlined$map$1$2 notificationScrollViewModel$expandFractionDuringSceneChange$lambda$1$$inlined$map$1$2 = new NotificationScrollViewModel$expandFractionDuringSceneChange$lambda$1$$inlined$map$1$2();
                notificationScrollViewModel$expandFractionDuringSceneChange$lambda$1$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect4 = stateFlow4.collect(notificationScrollViewModel$expandFractionDuringSceneChange$lambda$1$$inlined$map$1$2, continuation);
                if (objCollect4 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 4:
                StateFlow stateFlow5 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$map$2$2 notificationScrollViewModel$special$$inlined$map$2$2 = new NotificationScrollViewModel$special$$inlined$map$2$2();
                notificationScrollViewModel$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect5 = stateFlow5.collect(notificationScrollViewModel$special$$inlined$map$2$2, continuation);
                if (objCollect5 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 5:
                StateFlow stateFlow6 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$map$4$2 notificationScrollViewModel$special$$inlined$map$4$2 = new NotificationScrollViewModel$special$$inlined$map$4$2();
                notificationScrollViewModel$special$$inlined$map$4$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect6 = stateFlow6.collect(notificationScrollViewModel$special$$inlined$map$4$2, continuation);
                if (objCollect6 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 6:
                StateFlow stateFlow7 = (StateFlow) this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$mapNotNull$1$2 notificationScrollViewModel$special$$inlined$mapNotNull$1$2 = new NotificationScrollViewModel$special$$inlined$mapNotNull$1$2();
                notificationScrollViewModel$special$$inlined$mapNotNull$1$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect7 = stateFlow7.collect(notificationScrollViewModel$special$$inlined$mapNotNull$1$2, continuation);
                if (objCollect7 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                Flow flow = this.$this_unsafeTransform$inlined;
                NotificationScrollViewModel$special$$inlined$map$3$2 notificationScrollViewModel$special$$inlined$map$3$2 = new NotificationScrollViewModel$special$$inlined$map$3$2();
                notificationScrollViewModel$special$$inlined$map$3$2.$this_unsafeFlow = flowCollector;
                VarHandle.storeStoreFence();
                Object objCollect8 = flow.collect(notificationScrollViewModel$special$$inlined$map$3$2, continuation);
                if (objCollect8 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
