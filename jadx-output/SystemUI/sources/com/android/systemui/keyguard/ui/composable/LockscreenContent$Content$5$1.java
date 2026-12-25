package com.android.systemui.keyguard.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableState;
import com.android.compose.animation.scene.ContentScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class LockscreenContent$Content$5$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Animatable $contentAlphaAnimatable;
    final /* synthetic */ MutableState $revealContentAfterTransition$delegate;
    final /* synthetic */ ContentScope $this_Content;
    Object L$0;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
            anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass2) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LockscreenContent$Content$5$1(Animatable animatable, MutableState mutableState, ContentScope contentScope, Continuation continuation) {
        super(2, continuation);
        this.$contentAlphaAnimatable = animatable;
        this.$revealContentAfterTransition$delegate = mutableState;
        this.$this_Content = contentScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LockscreenContent$Content$5$1(this.$contentAlphaAnimatable, this.$revealContentAfterTransition$delegate, this.$this_Content, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LockscreenContent$Content$5$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, null, null, r12, 12) != r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 1
            r4 = 0
            r5 = 2
            if (r1 == 0) goto L31
            if (r1 == r3) goto L29
            if (r1 == r5) goto L21
            if (r1 != r2) goto L1b
            java.lang.Object r12 = r12.L$0
            com.android.compose.animation.scene.content.state.TransitionState$Transition r12 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L9c
        L1b:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            return r4
        L21:
            java.lang.Object r1 = r12.L$0
            com.android.compose.animation.scene.content.state.TransitionState$Transition r1 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L7a
        L29:
            java.lang.Object r1 = r12.L$0
            com.android.compose.animation.scene.content.state.TransitionState$Transition r1 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L54
        L31:
            kotlin.ResultKt.throwOnFailure(r13)
            androidx.compose.runtime.MutableState r13 = r12.$revealContentAfterTransition$delegate
            java.lang.Object r13 = r13.getValue()
            com.android.compose.animation.scene.content.state.TransitionState$Transition r13 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r13
            if (r13 != 0) goto L41
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L41:
            androidx.compose.animation.core.Animatable r1 = r12.$contentAlphaAnimatable
            r6 = 0
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r6)
            r12.L$0 = r13
            r12.label = r3
            java.lang.Object r1 = r1.snapTo(r6, r12)
            if (r1 != r0) goto L53
            goto L9b
        L53:
            r1 = r13
        L54:
            com.android.compose.animation.scene.ContentScope r13 = r12.$this_Content
            com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1$$ExternalSyntheticLambda0 r3 = new com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r1
            r3.f$1 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlinx.coroutines.flow.Flow r13 = androidx.compose.runtime.SnapshotStateKt.snapshotFlow(r3)
            com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1$2 r3 = new com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1$2
            r3.<init>(r5, r4)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r12.L$0 = r6
            r12.label = r5
            java.lang.Object r13 = kotlinx.coroutines.flow.FlowKt.first(r13, r3, r12)
            if (r13 != r0) goto L7a
            goto L9b
        L7a:
            androidx.compose.animation.core.Animatable r5 = r12.$contentAlphaAnimatable
            r13 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r13)
            r13 = 7
            r3 = 0
            androidx.compose.animation.core.TweenSpec r7 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r3, r3, r4, r13)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r12.L$0 = r13
            r12.label = r2
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r0) goto L9c
        L9b:
            return r0
        L9c:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.ui.composable.LockscreenContent$Content$5$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
