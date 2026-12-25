package com.android.systemui.qs.tiles.impl.flashlight.domain.interactor;

import android.os.UserHandle;
import com.android.systemui.flashlight.domain.interactor.FlashlightInteractor;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.statusbar.policy.FlashlightController;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightTileDataInteractor implements QSTileDataInteractor {
    private FlashlightModel currentTileModel = FlashlightModel.Unavailable.Temporarily.Loading.INSTANCE;
    private final FlashlightController flashlightController;
    private final Lazy interactor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileDataInteractor$tileData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = FlashlightTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlashlightModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlashlightModel flashlightModel = (FlashlightModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FlashlightTileDataInteractor.this.currentTileModel = flashlightModel;
            return Unit.INSTANCE;
        }
    }

    public FlashlightTileDataInteractor(FlashlightController flashlightController, Lazy lazy) {
        this.flashlightController = flashlightController;
        this.interactor = lazy;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        StateFlow state = ((FlashlightInteractor) this.interactor.get()).getState();
        FlashlightTileDataInteractor$availability$$inlined$map$1 flashlightTileDataInteractor$availability$$inlined$map$1 = new FlashlightTileDataInteractor$availability$$inlined$map$1();
        flashlightTileDataInteractor$availability$$inlined$map$1.$this_unsafeTransform$inlined = state;
        VarHandle.storeStoreFence();
        return flashlightTileDataInteractor$availability$$inlined$map$1;
    }

    public final FlashlightModel getCurrentTileModel() {
        return this.currentTileModel;
    }

    public final boolean isAvailable() {
        return ((FlashlightInteractor) this.interactor.get()).getDeviceSupportsFlashlight();
    }

    public final Flow tileData() {
        return FlowKt.onEach(((FlashlightInteractor) this.interactor.get()).getState(), new AnonymousClass1(null));
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return tileData();
    }
}
