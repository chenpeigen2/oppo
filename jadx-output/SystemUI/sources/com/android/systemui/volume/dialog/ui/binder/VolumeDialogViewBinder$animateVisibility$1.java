package com.android.systemui.volume.dialog.ui.binder;

import android.app.Dialog;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogViewBinder$animateVisibility$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SpringAnimation $animation;
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ Ref$ObjectRef<DynamicAnimation.OnAnimationUpdateListener> $junkListener;
    final /* synthetic */ View $view;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogViewBinder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogViewBinder$animateVisibility$1(VolumeDialogViewBinder volumeDialogViewBinder, Ref$ObjectRef ref$ObjectRef, SpringAnimation springAnimation, View view, Dialog dialog, Continuation continuation) {
        super(2, continuation);
        this.this$0 = volumeDialogViewBinder;
        this.$junkListener = ref$ObjectRef;
        this.$animation = springAnimation;
        this.$view = view;
        this.$dialog = dialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogViewBinder$animateVisibility$1 volumeDialogViewBinder$animateVisibility$1 = new VolumeDialogViewBinder$animateVisibility$1(this.this$0, this.$junkListener, this.$animation, this.$view, this.$dialog, continuation);
        volumeDialogViewBinder$animateVisibility$1.L$0 = obj;
        return volumeDialogViewBinder$animateVisibility$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogViewBinder$animateVisibility$1) create((VolumeDialogVisibilityModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        if (com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r8, 1.0f, null, r7, 2) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r8, 0.0f, null, r7, 2) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b8, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel r0 = (com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L23
            if (r2 == r5) goto L1e
            if (r2 != r4) goto L18
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lb9
        L18:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lc3
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r0 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Visible
            if (r8 == 0) goto L70
            com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder r8 = r7.this$0
            com.android.systemui.volume.dialog.utils.VolumeTracer r8 = com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder.access$getTracer$p(r8)
            r8.traceVisibilityEnd(r0)
            kotlin.jvm.internal.Ref$ObjectRef<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r8 = r7.$junkListener
            T r8 = r8.element
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener r8 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener) r8
            if (r8 == 0) goto L48
            androidx.dynamicanimation.animation.SpringAnimation r2 = r7.$animation
            java.util.ArrayList r2 = r2.mUpdateListeners
            int r8 = r2.indexOf(r8)
            if (r8 < 0) goto L48
            r2.set(r8, r3)
        L48:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r8 = r7.$junkListener
            com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder r2 = r7.this$0
            com.android.systemui.volume.dialog.ui.utils.JankListenerFactory r2 = com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder.access$getJankListenerFactory$p(r2)
            android.view.View r6 = r7.$view
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener r2 = r2.show(r6)
            androidx.dynamicanimation.animation.SpringAnimation r6 = r7.$animation
            r6.addUpdateListener(r2)
            r8.element = r2
            androidx.dynamicanimation.animation.SpringAnimation r8 = r7.$animation
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r0
            r7.label = r5
            r0 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r7 = com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r8, r0, r3, r7, r4)
            if (r7 != r1) goto Lc3
            goto Lb8
        L70:
            boolean r8 = r0 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Dismissed
            if (r8 == 0) goto Lbf
            com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder r8 = r7.this$0
            com.android.systemui.volume.dialog.utils.VolumeTracer r8 = com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder.access$getTracer$p(r8)
            r8.traceVisibilityEnd(r0)
            kotlin.jvm.internal.Ref$ObjectRef<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r8 = r7.$junkListener
            T r8 = r8.element
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener r8 = (androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener) r8
            if (r8 == 0) goto L92
            androidx.dynamicanimation.animation.SpringAnimation r2 = r7.$animation
            java.util.ArrayList r2 = r2.mUpdateListeners
            int r8 = r2.indexOf(r8)
            if (r8 < 0) goto L92
            r2.set(r8, r3)
        L92:
            kotlin.jvm.internal.Ref$ObjectRef<androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener> r8 = r7.$junkListener
            com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder r2 = r7.this$0
            com.android.systemui.volume.dialog.ui.utils.JankListenerFactory r2 = com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder.access$getJankListenerFactory$p(r2)
            android.view.View r5 = r7.$view
            androidx.dynamicanimation.animation.DynamicAnimation$OnAnimationUpdateListener r2 = r2.dismiss(r5)
            androidx.dynamicanimation.animation.SpringAnimation r5 = r7.$animation
            r5.addUpdateListener(r2)
            r8.element = r2
            androidx.dynamicanimation.animation.SpringAnimation r8 = r7.$animation
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r0
            r7.label = r4
            r0 = 0
            java.lang.Object r8 = com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt.suspendAnimate$default(r8, r0, r3, r7, r4)
            if (r8 != r1) goto Lb9
        Lb8:
            return r1
        Lb9:
            android.app.Dialog r7 = r7.$dialog
            r7.dismiss()
            goto Lc3
        Lbf:
            boolean r7 = r0 instanceof com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel.Invisible
            if (r7 == 0) goto Lc6
        Lc3:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        Lc6:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.dialog.ui.binder.VolumeDialogViewBinder$animateVisibility$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
