package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.graphics.Typeface;
import android.util.Log;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusStatusBarMobileViewBinder this$0;
    final /* synthetic */ OplusStatusBarMobileViewBinder.Os17Binding this$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusStatusBarMobileViewBinder.Os17Binding this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mobileRoamingText.setTypeface((Typeface) ((Pair) obj).component1());
                    break;
                case 1:
                    Triple triple = (Triple) obj;
                    OplusStatusBarMobileViewBinder.Os17Binding os17Binding = this.this$0;
                    OplusNetworkTypeTextModel oplusNetworkTypeTextModel = (OplusNetworkTypeTextModel) triple.component1();
                    Typeface typeface = (Typeface) triple.component2();
                    int iIntValue = ((Number) triple.component3()).intValue();
                    OplusNetworkTypeText networkTypeText = oplusNetworkTypeTextModel != null ? oplusNetworkTypeTextModel.getNetworkTypeText() : null;
                    String name = networkTypeText != null ? networkTypeText.getName() : null;
                    if (!Intrinsics.areEqual(os17Binding.lastNetworkTypeTextName, name) || (name == null && os17Binding.getMobileTypeText().getVisibility() == 0)) {
                        os17Binding.lastNetworkTypeTextName = name;
                        os17Binding.bindNetworkTypeText(oplusNetworkTypeTextModel);
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                        Log.d("SystemUi--Statusbar", "OplusStatusBarMobileViewBinder-->".concat("bindSubclassFlows: typeText=" + (networkTypeText != null ? networkTypeText.getName() : null) + ", isLarge=" + (networkTypeText != null ? Boxing.boxBoolean(networkTypeText.isLarge()) : null) + ", typeface=" + typeface + ", weight=" + iIntValue));
                    }
                    if (networkTypeText != null) {
                        OplusStatusBarMobileViewBinder.Os17Binding.access$setMobileTypeTextTypeface(os17Binding, typeface, iIntValue, networkTypeText.isLarge());
                    }
                    break;
                default:
                    this.this$0.bindRoamingText(((Boolean) obj).booleanValue());
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1(OplusStatusBarMobileViewBinder.Os17Binding os17Binding, OplusStatusBarMobileViewBinder oplusStatusBarMobileViewBinder, Continuation continuation) {
        super(2, continuation);
        this.this$0 = oplusStatusBarMobileViewBinder;
        this.this$1 = os17Binding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1(this.this$1, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.this$0.typefaceCallback;
            OplusStatusBarMobileViewBinder.Os17Binding os17Binding = this.this$1;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = os17Binding;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
