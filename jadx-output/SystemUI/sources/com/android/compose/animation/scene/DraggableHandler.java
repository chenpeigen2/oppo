package com.android.compose.animation.scene;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.Velocity;
import com.android.compose.animation.scene.effect.GestureEffect;
import com.android.compose.gesture.NestedDraggable;
import com.android.compose.ui.util.SpaceVectorConverter;
import com.android.compose.ui.util.SpaceVectorConverterKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DraggableHandler implements NestedDraggable {
    private DragControllerImpl dragController;
    private final Function1 gestureEffectProvider;
    private final SceneTransitionLayoutImpl layoutImpl;
    private final Orientation orientation;
    private final OverscrollEffect overscrollEffect;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DelegatingOverscrollEffect implements OverscrollEffect, SpaceVectorConverter {
        public /* synthetic */ SpaceVectorConverter $$delegate_0;
        private ContentKey currentContent;
        private GestureEffect currentDelegate;
        public /* synthetic */ DraggableHandler this$0;

        private final void setCurrentDelegate(GestureEffect gestureEffect) {
            GestureEffect gestureEffect2 = this.currentDelegate;
            if (gestureEffect2 != null) {
                DraggableHandler draggableHandler = this.this$0;
                if (gestureEffect2.isInProgress()) {
                    BuildersKt.launch$default(draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getAnimationScope$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, null, new DraggableHandler$DelegatingOverscrollEffect$currentDelegate$1$1(gestureEffect2, null), 3);
                }
            }
            this.currentDelegate = gestureEffect;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        /* renamed from: applyToFling-BMRW4eQ */
        public Object mo122applyToFlingBMRW4eQ(long j, Function2 function2, Continuation continuation) {
            float fMo4866toFloatTH1AsA0$1 = this.$$delegate_0.mo4866toFloatTH1AsA0$1(j);
            if (fMo4866toFloatTH1AsA0$1 != 0.0f && this.this$0.isDrivingTransition$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
                ensureDelegateIsNotNull(fMo4866toFloatTH1AsA0$1);
            }
            GestureEffect gestureEffect = this.currentDelegate;
            setCurrentDelegate(null);
            this.currentContent = null;
            if (gestureEffect == null || !gestureEffect.getNode().getNode().isAttached) {
                Object objInvoke = function2.invoke(Velocity.m4600boximpl(j), continuation);
                return objInvoke == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
            }
            Object objMo122applyToFlingBMRW4eQ = gestureEffect.mo122applyToFlingBMRW4eQ(j, function2, continuation);
            return objMo122applyToFlingBMRW4eQ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo122applyToFlingBMRW4eQ : Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        /* renamed from: applyToScroll-Rhakbz0 */
        public long mo123applyToScrollRhakbz0(long j, int i, Function1 function1) {
            float fMo4867toFloatk4lQ0M$1 = this.$$delegate_0.mo4867toFloatk4lQ0M$1(j);
            if (fMo4867toFloatk4lQ0M$1 == 0.0f) {
                return ((Offset) function1.invoke(Offset.m2828boximpl(j))).packedValue;
            }
            ensureDelegateIsNotNull(fMo4867toFloatk4lQ0M$1);
            GestureEffect gestureEffect = this.currentDelegate;
            if (gestureEffect != null) {
                return gestureEffect.getNode().getNode().isAttached ? gestureEffect.mo123applyToScrollRhakbz0(j, i, function1) : ((Offset) function1.invoke(Offset.m2828boximpl(j))).packedValue;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return 0L;
        }

        public final void ensureDelegateIsNotNull(float f) {
            ContentKey key;
            DraggableHandler draggableHandler = this.this$0;
            if (f == 0.0f) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            if (isInProgress()) {
                return;
            }
            if (draggableHandler.isDrivingTransition$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()) {
                DragControllerImpl dragControllerImpl = draggableHandler.dragController;
                if (dragControllerImpl == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                    return;
                }
                key = dragControllerImpl.getSwipeAnimation().contentByDirection(f);
            } else {
                key = draggableHandler.getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().getKey();
            }
            if (Intrinsics.areEqual(key, this.currentContent)) {
                return;
            }
            this.currentContent = key;
            setCurrentDelegate((GestureEffect) draggableHandler.gestureEffectProvider.invoke(key));
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public /* bridge */ /* synthetic */ Modifier getEffectModifier() {
            return super.getEffectModifier();
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public /* bridge */ /* synthetic */ DelegatableNode getNode() {
            return super.getNode();
        }

        @Override // androidx.compose.foundation.OverscrollEffect
        public final boolean isInProgress() {
            GestureEffect gestureEffect = this.currentDelegate;
            if (gestureEffect != null) {
                return gestureEffect.isInProgress();
            }
            return false;
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* renamed from: toFloat-TH1AsA0$1 */
        public final float mo4866toFloatTH1AsA0$1(long j) {
            return this.$$delegate_0.mo4866toFloatTH1AsA0$1(j);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* renamed from: toFloat-k-4lQ0M$1 */
        public final float mo4867toFloatk4lQ0M$1(long j) {
            return this.$$delegate_0.mo4867toFloatk4lQ0M$1(j);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* renamed from: toIntOffset-Bjo55l4 */
        public final long mo4868toIntOffsetBjo55l4(int i) {
            return this.$$delegate_0.mo4868toIntOffsetBjo55l4(i);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* renamed from: toOffset-tuRUvjQ$1 */
        public final long mo4869toOffsettuRUvjQ$1(float f) {
            return this.$$delegate_0.mo4869toOffsettuRUvjQ$1(f);
        }

        @Override // com.android.compose.ui.util.SpaceVectorConverter
        /* renamed from: toVelocity-adjELrA$1 */
        public final long mo4870toVelocityadjELrA$1(float f) {
            return this.$$delegate_0.mo4870toVelocityadjELrA$1(f);
        }
    }

    public DraggableHandler(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Orientation orientation, Function1 function1) {
        this.layoutImpl = sceneTransitionLayoutImpl;
        this.orientation = orientation;
        this.gestureEffectProvider = function1;
        DelegatingOverscrollEffect delegatingOverscrollEffect = new DelegatingOverscrollEffect();
        delegatingOverscrollEffect.this$0 = this;
        delegatingOverscrollEffect.$$delegate_0 = SpaceVectorConverterKt.SpaceVectorConverter(getOrientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
        VarHandle.storeStoreFence();
        this.overscrollEffect = delegatingOverscrollEffect;
    }

    public final SceneTransitionLayoutImpl getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutImpl;
    }

    public final Orientation getOrientation$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.orientation;
    }

    public final OverscrollEffect getOverscrollEffect$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.overscrollEffect;
    }

    public final float getPositionalThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().mo239toPx0680j_4(Dp.m4514constructorimpl(56.0f));
    }

    public final float getVelocityThreshold$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        return this.layoutImpl.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().mo239toPx0680j_4(this.layoutImpl.getSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().mo4898getVelocityThresholdD9Ej5fM());
    }

    public final boolean isDrivingTransition$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        DragControllerImpl dragControllerImpl = this.dragController;
        return dragControllerImpl != null && dragControllerImpl.isDrivingTransition();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    @Override // com.android.compose.gesture.NestedDraggable
    /* renamed from: onDragStarted-w4f02Oo, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.compose.gesture.NestedDraggable.Controller mo4871onDragStartedw4f02Oo(long r18, float r20, int r21, androidx.compose.ui.input.pointer.PointerType r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r21
            r2 = r22
            r3 = 0
            int r4 = (r20 > r3 ? 1 : (r20 == r3 ? 0 : -1))
            r5 = 0
            r6 = 1
            if (r4 != 0) goto Lf
            r7 = r6
            goto L10
        Lf:
            r7 = r5
        L10:
            r8 = 0
            if (r7 != 0) goto Lc4
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r7 = r0.layoutImpl
            com.android.compose.animation.scene.SwipeSourceDetector r9 = r7.getSwipeSourceDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r7 = r0.layoutImpl
            long r10 = r7.m4903x150c1984()
            long r12 = androidx.compose.ui.unit.IntOffsetKt.m4556roundk4lQ0M(r18)
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r7 = r0.layoutImpl
            androidx.compose.ui.unit.Density r14 = r7.getDensity$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            androidx.compose.foundation.gestures.Orientation r15 = r0.orientation
            com.android.compose.animation.scene.SwipeSource$Resolved r7 = r9.mo4873sourceNDhlJko(r10, r12, r14, r15)
            com.android.compose.animation.scene.Swipes r9 = new com.android.compose.animation.scene.Swipes
            androidx.compose.foundation.gestures.Orientation r10 = r0.orientation
            com.android.compose.animation.scene.Swipe$Resolved r10 = com.android.compose.animation.scene.DraggableHandlerKt.m4872access$resolveSwipeDrK6AWw(r10, r6, r7, r1, r2)
            androidx.compose.foundation.gestures.Orientation r11 = r0.orientation
            com.android.compose.animation.scene.Swipe$Resolved r1 = com.android.compose.animation.scene.DraggableHandlerKt.m4872access$resolveSwipeDrK6AWw(r11, r5, r7, r1, r2)
            r9.<init>(r10, r1)
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r1 = r0.layoutImpl
            com.android.compose.animation.scene.content.Content r1 = r1.contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            r9.updateSwipesResults(r1)
            com.android.compose.animation.scene.UserActionResult r1 = r9.getUpOrLeftResult()
            com.android.compose.animation.scene.UserActionResult r2 = r9.getDownOrRightResult()
            if (r4 >= 0) goto L56
            if (r1 != 0) goto L5c
            goto L5e
        L56:
            int r4 = (r20 > r3 ? 1 : (r20 == r3 ? 0 : -1))
            if (r4 < 0) goto L60
            if (r2 != 0) goto L5e
        L5c:
            r11 = r1
            goto L61
        L5e:
            r11 = r2
            goto L61
        L60:
            r11 = r8
        L61:
            if (r11 != 0) goto L66
            com.android.compose.animation.scene.NoOpDragController r0 = com.android.compose.animation.scene.NoOpDragController.INSTANCE
            return r0
        L66:
            boolean r1 = r11 instanceof com.android.compose.animation.scene.UserActionResult.ShowOverlay
            if (r1 == 0) goto L76
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r1 = r0.layoutImpl
            r2 = r11
            com.android.compose.animation.scene.UserActionResult$ShowOverlay r2 = (com.android.compose.animation.scene.UserActionResult.ShowOverlay) r2
            com.android.compose.animation.scene.UserActionResult$ShowOverlay$HideCurrentOverlays r2 = r2.getHideCurrentOverlays()
            r1.hideOverlays$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(r2)
        L76:
            com.android.compose.animation.scene.UserActionResult r13 = r9.getUpOrLeftResult()
            com.android.compose.animation.scene.UserActionResult r15 = r9.getDownOrRightResult()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r13)
            if (r1 == 0) goto L86
            r12 = r6
            goto L8d
        L86:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r15)
            if (r1 == 0) goto Lb8
            r12 = r5
        L8d:
            com.android.mechanics.DistanceGestureContext r14 = new com.android.mechanics.DistanceGestureContext
            if (r12 == 0) goto L94
            com.android.mechanics.spec.InputDirection r1 = com.android.mechanics.spec.InputDirection.Min
            goto L96
        L94:
            com.android.mechanics.spec.InputDirection r1 = com.android.mechanics.spec.InputDirection.Max
        L96:
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r2 = r0.layoutImpl
            float r2 = r2.getDirectionChangeSlop$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            r14.<init>(r3, r1, r2)
            com.android.compose.animation.scene.SceneTransitionLayoutImpl r10 = r0.layoutImpl
            androidx.compose.foundation.gestures.Orientation r13 = r0.orientation
            androidx.compose.animation.core.DecayAnimationSpec r15 = r10.getDecayAnimationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
            r16 = 0
            com.android.compose.animation.scene.SwipeAnimation r1 = com.android.compose.animation.scene.SwipeAnimationKt.createSwipeAnimation(r10, r11, r12, r13, r14, r15, r16)
            com.android.compose.animation.scene.DragControllerImpl r2 = new com.android.compose.animation.scene.DragControllerImpl
            r2.<init>(r0, r9, r1)
            r2.updateTransition(r1, r6)
            r0.dragController = r2
            return r2
        Lb8:
            java.lang.String r14 = " "
            java.lang.String r16 = ")"
            java.lang.String r10 = "Unknown result "
            java.lang.String r12 = " ("
            com.android.compose.animation.scene.ElementKt$$ExternalSyntheticBUOutline0.m(r10, r11, r12, r13, r14, r15, r16)
            return r8
        Lc4:
            java.lang.String r0 = "Check failed."
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.DraggableHandler.mo4871onDragStartedw4f02Oo(long, float, int, androidx.compose.ui.input.pointer.PointerType):com.android.compose.gesture.NestedDraggable$Controller");
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPostScroll(float f) {
        return SwipeToSceneKt.enabled(this, getLayoutImpl$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().contentForUserActions$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return this.layoutImpl.getSwipeDetector$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().detectSwipe(pointerInputChange);
    }
}
