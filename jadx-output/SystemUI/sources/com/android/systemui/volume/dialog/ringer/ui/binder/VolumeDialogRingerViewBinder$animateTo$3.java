package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.widget.ImageButton;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonUiModel;
import com.android.systemui.volume.dialog.ui.utils.SuspendAnimatorsKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogRingerViewBinder$animateTo$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ SpringAnimation $colorAnimation;
    final /* synthetic */ float $cornerRadiusDiff;
    final /* synthetic */ Function2 $onProgressChanged;
    final /* synthetic */ float $radius;
    final /* synthetic */ RingerButtonUiModel $ringerButtonUiModel;
    final /* synthetic */ SpringAnimation $roundnessAnimation;
    final /* synthetic */ ImageButton $this_animateTo;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VolumeDialogRingerViewBinder this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.ringer.ui.binder.VolumeDialogRingerViewBinder$animateTo$3$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SpringAnimation $colorAnimation;
        final /* synthetic */ RingerButtonUiModel $ringerButtonUiModel;
        final /* synthetic */ ImageButton $this_animateTo;
        int label;
        final /* synthetic */ VolumeDialogRingerViewBinder this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SpringAnimation springAnimation, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, Continuation continuation) {
            super(2, continuation);
            this.$colorAnimation = springAnimation;
            this.this$0 = volumeDialogRingerViewBinder;
            this.$this_animateTo = imageButton;
            this.$ringerButtonUiModel = ringerButtonUiModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$colorAnimation, this.this$0, this.$this_animateTo, this.$ringerButtonUiModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SpringAnimation springAnimation = this.$colorAnimation;
                springAnimation.getClass();
                VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.this$0;
                ImageButton imageButton = this.$this_animateTo;
                RingerButtonUiModel ringerButtonUiModel = this.$ringerButtonUiModel;
                VolumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0 volumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0 = new VolumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0();
                volumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0.f$0 = volumeDialogRingerViewBinder;
                volumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0.f$1 = imageButton;
                volumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0.f$2 = ringerButtonUiModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (SuspendAnimatorsKt.suspendAnimate$default(springAnimation, 0.0f, volumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0, this, 1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VolumeDialogRingerViewBinder$animateTo$3(SpringAnimation springAnimation, SpringAnimation springAnimation2, VolumeDialogRingerViewBinder volumeDialogRingerViewBinder, ImageButton imageButton, RingerButtonUiModel ringerButtonUiModel, Function2 function2, float f, float f2, Continuation continuation) {
        super(2, continuation);
        this.$roundnessAnimation = springAnimation;
        this.$colorAnimation = springAnimation2;
        this.this$0 = volumeDialogRingerViewBinder;
        this.$this_animateTo = imageButton;
        this.$ringerButtonUiModel = ringerButtonUiModel;
        this.$onProgressChanged = function2;
        this.$cornerRadiusDiff = f;
        this.$radius = f2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VolumeDialogRingerViewBinder$animateTo$3 volumeDialogRingerViewBinder$animateTo$3 = new VolumeDialogRingerViewBinder$animateTo$3(this.$roundnessAnimation, this.$colorAnimation, this.this$0, this.$this_animateTo, this.$ringerButtonUiModel, this.$onProgressChanged, this.$cornerRadiusDiff, this.$radius, continuation);
        volumeDialogRingerViewBinder$animateTo$3.L$0 = obj;
        return volumeDialogRingerViewBinder$animateTo$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VolumeDialogRingerViewBinder$animateTo$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, "VDRVB#colorAnimation", null, null, new AnonymousClass1(this.$colorAnimation, this.this$0, this.$this_animateTo, this.$ringerButtonUiModel, null), 6);
            SpringAnimation springAnimation = this.$roundnessAnimation;
            springAnimation.getClass();
            Function2 function2 = this.$onProgressChanged;
            float f = this.$cornerRadiusDiff;
            ImageButton imageButton = this.$this_animateTo;
            float f2 = this.$radius;
            VolumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0 volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0 = new VolumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0();
            volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0.f$0 = function2;
            volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0.f$1 = f;
            volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0.f$2 = imageButton;
            volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0.f$3 = f2;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.label = 1;
            if (SuspendAnimatorsKt.suspendAnimate$default(springAnimation, 0.0f, volumeDialogRingerViewBinder$animateTo$3$$ExternalSyntheticLambda0, this, 1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
