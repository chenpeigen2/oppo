package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.ContentScope;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class QuickSettingsContentKt$QuickSettingsContent$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MutableState $isBrightnessSliderInteractable$delegate;
    final /* synthetic */ ContentScope $this_QuickSettingsContent;
    int label;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.ui.composable.QuickSettingsContentKt$QuickSettingsContent$2$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ MutableState $isBrightnessSliderInteractable$delegate;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$isBrightnessSliderInteractable$delegate.setValue(Boolean.valueOf(((Number) obj).floatValue() >= 0.5f));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickSettingsContentKt$QuickSettingsContent$2$1$1(ContentScope contentScope, MutableState mutableState, Continuation continuation) {
        super(2, continuation);
        this.$this_QuickSettingsContent = contentScope;
        this.$isBrightnessSliderInteractable$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new QuickSettingsContentKt$QuickSettingsContent$2$1$1(this.$this_QuickSettingsContent, this.$isBrightnessSliderInteractable$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QuickSettingsContentKt$QuickSettingsContent$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ContentScope contentScope = this.$this_QuickSettingsContent;
            QuickSettingsContentKt$$ExternalSyntheticLambda7 quickSettingsContentKt$$ExternalSyntheticLambda7 = new QuickSettingsContentKt$$ExternalSyntheticLambda7(1);
            quickSettingsContentKt$$ExternalSyntheticLambda7.f$0 = contentScope;
            VarHandle.storeStoreFence();
            Flow flowFilterNotNull = FlowKt.filterNotNull(SnapshotStateKt.snapshotFlow(quickSettingsContentKt$$ExternalSyntheticLambda7));
            MutableState mutableState = this.$isBrightnessSliderInteractable$delegate;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$isBrightnessSliderInteractable$delegate = mutableState;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowFilterNotNull.collect(anonymousClass2, this) == coroutine_suspended) {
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
