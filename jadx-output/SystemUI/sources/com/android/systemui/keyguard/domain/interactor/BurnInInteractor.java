package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.systemui.R;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.doze.util.BurnInHelperKt;
import com.android.systemui.doze.util.BurnInHelperWrapper;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BurnInInteractor {
    private final BurnInHelperWrapper burnInHelperWrapper;
    private final ConfigurationInteractor configurationInteractor;
    private final Context context;
    private final StateFlow deviceEntryIconXOffset;
    private final StateFlow deviceEntryIconYOffset;
    private final KeyguardInteractor keyguardInteractor;
    private final CoroutineScope scope;
    private final StateFlow udfpsProgress;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.BurnInInteractor$burnIn$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ int I$0;
        /* synthetic */ int I$1;
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            int iIntValue = ((Number) obj).intValue();
            int iIntValue2 = ((Number) obj2).intValue();
            AnonymousClass2 anonymousClass2 = BurnInInteractor.this.new AnonymousClass2((Continuation) obj3);
            anonymousClass2.I$0 = iIntValue;
            anonymousClass2.I$1 = iIntValue2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i = this.I$0;
            int i2 = this.I$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BurnInInteractor.this.burnInHelperWrapper.getClass();
            return new BurnInModel(i, i2, BurnInHelperKt.getBurnInScale(), 8);
        }
    }

    public static float $r8$lambda$SUqXqcIgrqMdZaq4wrlsRhiRG_E(BurnInInteractor burnInInteractor) {
        burnInInteractor.burnInHelperWrapper.getClass();
        return BurnInHelperKt.getBurnInProgressOffset();
    }

    public BurnInInteractor(Context context, BurnInHelperWrapper burnInHelperWrapper, CoroutineScope coroutineScope, ConfigurationInteractor configurationInteractor, KeyguardInteractor keyguardInteractor) {
        this.context = context;
        this.burnInHelperWrapper = burnInHelperWrapper;
        this.scope = coroutineScope;
        this.configurationInteractor = configurationInteractor;
        this.keyguardInteractor = keyguardInteractor;
        Flow flowTransformLatest = FlowKt.transformLatest(configurationInteractor.mo5564getScaleForResolution(), new BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1(null, this, R.dimen.udfps_burn_in_offset_x, true));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.deviceEntryIconXOffset = FlowKt.stateIn(flowTransformLatest, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.deviceEntryIconYOffset = FlowKt.stateIn(FlowKt.transformLatest(configurationInteractor.mo5564getScaleForResolution(), new BurnInInteractor$burnInOffsetDefinedInPixels$$inlined$flatMapLatest$1(null, this, R.dimen.udfps_burn_in_offset_y, false)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        Flow dozeTimeTick = keyguardInteractor.getDozeTimeTick();
        BurnInInteractor$$ExternalSyntheticLambda0 burnInInteractor$$ExternalSyntheticLambda0 = new BurnInInteractor$$ExternalSyntheticLambda0();
        burnInInteractor$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(dozeTimeTick);
        BurnInInteractor$special$$inlined$mapDirect$1 burnInInteractor$special$$inlined$mapDirect$1 = new BurnInInteractor$special$$inlined$mapDirect$1(0);
        burnInInteractor$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        burnInInteractor$special$$inlined$mapDirect$1.$callee$inlined = burnInInteractor$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        burnInHelperWrapper.getClass();
        this.udfpsProgress = FlowKt.stateIn(burnInInteractor$special$$inlined$mapDirect$1, coroutineScope, sharingStartedWhileSubscribed$default, Float.valueOf(BurnInHelperKt.getBurnInProgressOffset()));
    }

    public final Flow burnIn(int i, int i2) {
        Flow flowTransformLatest = FlowKt.transformLatest(this.configurationInteractor.getOnAnyConfigurationChange(), new BurnInInteractor$burnInOffset$$inlined$flatMapLatest$1(null, this, i, true));
        Flow flowTransformLatest2 = FlowKt.transformLatest(this.configurationInteractor.getOnAnyConfigurationChange(), new BurnInInteractor$burnInOffset$$inlined$flatMapLatest$1(null, this, i2, false));
        BurnInInteractor$burnIn$$inlined$map$1 burnInInteractor$burnIn$$inlined$map$1 = new BurnInInteractor$burnIn$$inlined$map$1();
        burnInInteractor$burnIn$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest2;
        burnInInteractor$burnIn$$inlined$map$1.this$0 = this;
        burnInInteractor$burnIn$$inlined$map$1.$yDimenResourceId$inlined = i2;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.combine(flowTransformLatest, burnInInteractor$burnIn$$inlined$map$1, new AnonymousClass2(null)));
    }

    public final int calculateOffset(float f, boolean z, int i) {
        this.burnInHelperWrapper.getClass();
        return (int) (BurnInHelperKt.getBurnInOffset(i, z) * f);
    }

    public final StateFlow getDeviceEntryIconXOffset() {
        return this.deviceEntryIconXOffset;
    }

    public final StateFlow getDeviceEntryIconYOffset() {
        return this.deviceEntryIconYOffset;
    }

    public final StateFlow getUdfpsProgress() {
        return this.udfpsProgress;
    }
}
