package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor;

import android.app.UiModeManager;
import android.content.Context;
import android.os.UserHandle;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model.UiModeNightTileModel;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import com.android.systemui.util.time.DateFormatUtil;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UiModeNightTileDataInteractor implements QSTileDataInteractor {
    private final BatteryController batteryController;
    private final ConfigurationController configurationController;
    private final Context context;
    private final DateFormatUtil dateFormatUtil;
    private final LocationController locationController;
    private final UiModeManager uiModeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileDataInteractor$tileData$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = UiModeNightTileDataInteractor.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                producerScope.mo11133trySendJP2dKIU(UiModeNightTileDataInteractor.access$createModel(UiModeNightTileDataInteractor.this));
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$configurationCallback$1 uiModeNightTileDataInteractor$tileData$1$configurationCallback$1 = new UiModeNightTileDataInteractor$tileData$1$configurationCallback$1();
                uiModeNightTileDataInteractor$tileData$1$configurationCallback$1.$$this$conflatedCallbackFlow = producerScope;
                uiModeNightTileDataInteractor$tileData$1$configurationCallback$1.this$0 = uiModeNightTileDataInteractor;
                VarHandle.storeStoreFence();
                uiModeNightTileDataInteractor.configurationController.addCallback(uiModeNightTileDataInteractor$tileData$1$configurationCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor2 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$batteryCallback$1 uiModeNightTileDataInteractor$tileData$1$batteryCallback$1 = new UiModeNightTileDataInteractor$tileData$1$batteryCallback$1();
                uiModeNightTileDataInteractor$tileData$1$batteryCallback$1.$$this$conflatedCallbackFlow = producerScope;
                uiModeNightTileDataInteractor$tileData$1$batteryCallback$1.this$0 = uiModeNightTileDataInteractor2;
                VarHandle.storeStoreFence();
                ((BatteryControllerImpl) uiModeNightTileDataInteractor2.batteryController).addCallback(uiModeNightTileDataInteractor$tileData$1$batteryCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor3 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$locationCallback$1 uiModeNightTileDataInteractor$tileData$1$locationCallback$1 = new UiModeNightTileDataInteractor$tileData$1$locationCallback$1();
                uiModeNightTileDataInteractor$tileData$1$locationCallback$1.$$this$conflatedCallbackFlow = producerScope;
                uiModeNightTileDataInteractor$tileData$1$locationCallback$1.this$0 = uiModeNightTileDataInteractor3;
                VarHandle.storeStoreFence();
                ((LocationControllerImpl) uiModeNightTileDataInteractor3.locationController).addCallback(uiModeNightTileDataInteractor$tileData$1$locationCallback$1);
                UiModeNightTileDataInteractor uiModeNightTileDataInteractor4 = UiModeNightTileDataInteractor.this;
                UiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0 = new UiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0();
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$0 = uiModeNightTileDataInteractor4;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$1 = uiModeNightTileDataInteractor$tileData$1$configurationCallback$1;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$2 = uiModeNightTileDataInteractor$tileData$1$batteryCallback$1;
                uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0.f$3 = uiModeNightTileDataInteractor$tileData$1$locationCallback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(uiModeNightTileDataInteractor$tileData$1$configurationCallback$1);
                this.L$2 = SpillingKt.nullOutSpilledVariable(uiModeNightTileDataInteractor$tileData$1$batteryCallback$1);
                this.L$3 = SpillingKt.nullOutSpilledVariable(uiModeNightTileDataInteractor$tileData$1$locationCallback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, uiModeNightTileDataInteractor$tileData$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public UiModeNightTileDataInteractor(Context context, ConfigurationController configurationController, UiModeManager uiModeManager, BatteryController batteryController, LocationController locationController, DateFormatUtil dateFormatUtil) {
        this.context = context;
        this.configurationController = configurationController;
        this.uiModeManager = uiModeManager;
        this.batteryController = batteryController;
        this.locationController = locationController;
        this.dateFormatUtil = dateFormatUtil;
    }

    public static final UiModeNightTileModel access$createModel(UiModeNightTileDataInteractor uiModeNightTileDataInteractor) {
        return new UiModeNightTileModel(uiModeNightTileDataInteractor.uiModeManager.getNightMode(), (uiModeNightTileDataInteractor.context.getResources().getConfiguration().uiMode & 48) == 32, ((BatteryControllerImpl) uiModeNightTileDataInteractor.batteryController).mPowerSave, ((LocationControllerImpl) uiModeNightTileDataInteractor.locationController).isLocationEnabled(), uiModeNightTileDataInteractor.uiModeManager.getNightModeCustomType(), uiModeNightTileDataInteractor.dateFormatUtil.is24HourFormat(), uiModeNightTileDataInteractor.uiModeManager.getCustomNightModeEnd(), uiModeNightTileDataInteractor.uiModeManager.getCustomNightModeStart());
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor, com.android.systemui.qs.tiles.base.domain.interactor.QSTileAvailabilityInteractor
    public Flow availability(UserHandle userHandle) {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor
    public Flow tileData(UserHandle userHandle, Flow flow) {
        return FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
    }
}
