package com.android.systemui.dreams.ui.viewmodel;

import android.content.res.Resources;
import com.android.systemui.R;
import com.android.systemui.scene.ui.viewmodel.UserActionsViewModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamUserActionsViewModel extends UserActionsViewModel {
    private final Resources resources;
    private final ShadeInteractor shadeInteractor;
    private final ShadeModeInteractor shadeModeInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DreamUserActionsViewModel create();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $twoFingerSwipeEnabled;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$twoFingerSwipeEnabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = DreamUserActionsViewModel.this.new AnonymousClass2(this.$twoFingerSwipeEnabled, continuation);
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
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (!z) {
                return FlowKt.flowOf(MapsKt__MapsKt.emptyMap());
            }
            StateFlow shadeMode = DreamUserActionsViewModel.this.shadeModeInteractor.getShadeMode();
            boolean z2 = this.$twoFingerSwipeEnabled;
            DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 dreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1 = new DreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1();
            dreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = shadeMode;
            dreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1.$twoFingerSwipeEnabled$inlined = z2;
            VarHandle.storeStoreFence();
            return dreamUserActionsViewModel$hydrateActions$2$invokeSuspend$$inlined$map$1;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.dreams.ui.viewmodel.DreamUserActionsViewModel$hydrateActions$3, reason: invalid class name */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $setActions;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.$setActions.invoke((Map) obj);
            return Unit.INSTANCE;
        }
    }

    public DreamUserActionsViewModel(ShadeInteractor shadeInteractor, ShadeModeInteractor shadeModeInteractor, Resources resources) {
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractor;
        this.resources = resources;
    }

    @Override // com.android.systemui.scene.ui.viewmodel.UserActionsViewModel
    public Object hydrateActions(Function1 function1, Continuation continuation) {
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(this.shadeInteractor.isShadeTouchable(), new AnonymousClass2(this.resources.getBoolean(R.bool.config_enableTwoFingerSwipeDownShade), null));
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$setActions = function1;
        VarHandle.storeStoreFence();
        Object objCollect = flowFlatMapLatestConflated.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }
}
