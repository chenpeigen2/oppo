package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.util.AutoMarqueeTextView;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class ShadeCarrierBinderKairos$bind$job$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ AutoMarqueeTextView $carrierTextView;
    final /* synthetic */ KairosNetwork $kairosNetwork;
    final /* synthetic */ int $subId;
    final /* synthetic */ Function1 $viewModel;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinderKairos$bind$job$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AutoMarqueeTextView $carrierTextView;
        final /* synthetic */ KairosNetwork $kairosNetwork;
        final /* synthetic */ int $subId;
        final /* synthetic */ Function1 $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, KairosNetwork kairosNetwork, AutoMarqueeTextView autoMarqueeTextView, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.$kairosNetwork = kairosNetwork;
            this.$subId = i;
            this.$viewModel = function1;
            this.$carrierTextView = autoMarqueeTextView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            KairosNetwork kairosNetwork = this.$kairosNetwork;
            return new AnonymousClass1(this.$subId, kairosNetwork, this.$carrierTextView, continuation, this.$viewModel);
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
                KairosNetwork kairosNetwork = this.$kairosNetwork;
                int i2 = this.$subId;
                ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0 shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0 = new ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0(0);
                shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0.f$0 = i2;
                VarHandle.storeStoreFence();
                NameTag nameTag = TaggingKt.nameTag(shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda0);
                Function1 function1 = this.$viewModel;
                int i3 = this.$subId;
                AutoMarqueeTextView autoMarqueeTextView = this.$carrierTextView;
                ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1 shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1 = new ShadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1();
                shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1.f$0 = function1;
                shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1.f$1 = i3;
                shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1.f$2 = autoMarqueeTextView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (kairosNetwork.activateSpec(nameTag, shadeCarrierBinderKairos$bind$job$1$1$$ExternalSyntheticLambda1, this) == coroutine_suspended) {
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
    public ShadeCarrierBinderKairos$bind$job$1(int i, KairosNetwork kairosNetwork, AutoMarqueeTextView autoMarqueeTextView, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.$carrierTextView = autoMarqueeTextView;
        this.$kairosNetwork = kairosNetwork;
        this.$subId = i;
        this.$viewModel = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AutoMarqueeTextView autoMarqueeTextView = this.$carrierTextView;
        return new ShadeCarrierBinderKairos$bind$job$1(this.$subId, this.$kairosNetwork, autoMarqueeTextView, continuation, this.$viewModel);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShadeCarrierBinderKairos$bind$job$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AutoMarqueeTextView autoMarqueeTextView = this.$carrierTextView;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$subId, this.$kairosNetwork, autoMarqueeTextView, null, this.$viewModel);
            this.label = 1;
            if (RepeatWhenAttachedKt.repeatWhenWindowIsVisible(autoMarqueeTextView, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
