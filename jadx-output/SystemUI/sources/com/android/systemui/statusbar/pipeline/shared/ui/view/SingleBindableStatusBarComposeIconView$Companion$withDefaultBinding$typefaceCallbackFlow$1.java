package com.android.systemui.statusbar.pipeline.shared.ui.view;

import com.android.systemui.kairos.BuildScopeKt;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
final class SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Integer.valueOf(((SystemTypefaceHelper) this.receiver).mapNetworkTypeStatusBarIconWeight(((Number) obj).intValue()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, Continuation continuation) {
        super(2, continuation);
        this.$view = singleBindableStatusBarComposeIconView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1(this.$view, continuation);
        singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1.L$0 = obj;
        return singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
            SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1();
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1.$view = singleBindableStatusBarComposeIconView;
            VarHandle.storeStoreFence();
            singleBindableStatusBarComposeIconView.getTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().addCallback(singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1, new AnonymousClass1(1, this.$view.getTypefaceHelper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), SystemTypefaceHelper.class, "mapNetworkTypeStatusBarIconWeight", "mapNetworkTypeStatusBarIconWeight(I)I", 0));
            SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView2 = this.$view;
            SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0 singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0 = new SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0();
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0.f$0 = singleBindableStatusBarComposeIconView2;
            singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0.f$1 = singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$callback$1);
            this.label = 1;
            if (BuildScopeKt.awaitClose(singleBindableStatusBarComposeIconView$Companion$withDefaultBinding$typefaceCallbackFlow$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
