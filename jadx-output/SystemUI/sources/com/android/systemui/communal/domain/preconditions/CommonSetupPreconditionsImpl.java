package com.android.systemui.communal.domain.preconditions;

import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import com.android.systemui.common.domain.interactor.PackageChangeInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.power.data.repository.PowerRepository;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.statusbar.pipeline.shared.data.model.DefaultConnectionModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommonSetupPreconditionsImpl implements CommonSetupPreconditions {
    public static final Companion Companion = new Companion();
    private final Flow allMet;
    private final Flow areSufficientDreamsInstalled;
    private final CoroutineDispatcher bgDispatcher;
    private final CoroutineScope bgScope;
    private final Context context;
    private final DeviceProvisionedController deviceProvisionedController;
    private final Flow isDeviceReady;
    private final PackageChangeInteractor packageChangeInteractor;
    private final SelectedUserInteractor selectedUserInteractor;
    private final UserContextProvider userContextProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.preconditions.CommonSetupPreconditionsImpl$isDeviceReady$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = CommonSetupPreconditionsImpl.this.new AnonymousClass1(continuation);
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
                CommonSetupPreconditionsImpl commonSetupPreconditionsImpl = CommonSetupPreconditionsImpl.this;
                CommonSetupPreconditionsImpl$isDeviceReady$1$callback$1 commonSetupPreconditionsImpl$isDeviceReady$1$callback$1 = new CommonSetupPreconditionsImpl$isDeviceReady$1$callback$1();
                commonSetupPreconditionsImpl$isDeviceReady$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                commonSetupPreconditionsImpl$isDeviceReady$1$callback$1.this$0 = commonSetupPreconditionsImpl;
                VarHandle.storeStoreFence();
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(commonSetupPreconditionsImpl.isDeviceReady()));
                DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) CommonSetupPreconditionsImpl.this.deviceProvisionedController;
                deviceProvisionedControllerImpl.getClass();
                deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) commonSetupPreconditionsImpl$isDeviceReady$1$callback$1);
                CommonSetupPreconditionsImpl commonSetupPreconditionsImpl2 = CommonSetupPreconditionsImpl.this;
                CommonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0 commonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0 = new CommonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0();
                commonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0.f$0 = commonSetupPreconditionsImpl2;
                commonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0.f$1 = commonSetupPreconditionsImpl$isDeviceReady$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(commonSetupPreconditionsImpl$isDeviceReady$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, commonSetupPreconditionsImpl$isDeviceReady$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public CommonSetupPreconditionsImpl(Context context, DeviceProvisionedController deviceProvisionedController, PackageChangeInteractor packageChangeInteractor, SelectedUserInteractor selectedUserInteractor, UserContextProvider userContextProvider, KeyguardInteractor keyguardInteractor, ConnectivityRepository connectivityRepository, PowerRepository powerRepository, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        this.context = context;
        this.deviceProvisionedController = deviceProvisionedController;
        this.packageChangeInteractor = packageChangeInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.userContextProvider = userContextProvider;
        this.bgScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null));
        this.isDeviceReady = flowConflatedCallbackFlow;
        Flow flowPackageChanged = packageChangeInteractor.packageChanged(UserHandle.CURRENT, null);
        boolean z = false;
        CommonSetupPreconditionsImpl$special$$inlined$map$1 commonSetupPreconditionsImpl$special$$inlined$map$1 = new CommonSetupPreconditionsImpl$special$$inlined$map$1(0);
        commonSetupPreconditionsImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowPackageChanged;
        VarHandle.storeStoreFence();
        Flow selectedUser = selectedUserInteractor.getSelectedUser();
        CommonSetupPreconditionsImpl$special$$inlined$map$1 commonSetupPreconditionsImpl$special$$inlined$map$12 = new CommonSetupPreconditionsImpl$special$$inlined$map$1(1);
        commonSetupPreconditionsImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = selectedUser;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(FlowKt.merge(commonSetupPreconditionsImpl$special$$inlined$map$1, commonSetupPreconditionsImpl$special$$inlined$map$12), new CommonSetupPreconditionsImpl$areSufficientDreamsInstalled$3(2, null));
        CommonSetupPreconditionsImpl$special$$inlined$map$3 commonSetupPreconditionsImpl$special$$inlined$map$3 = new CommonSetupPreconditionsImpl$special$$inlined$map$3();
        commonSetupPreconditionsImpl$special$$inlined$map$3.$this_unsafeTransform$inlined = flowOnStart;
        commonSetupPreconditionsImpl$special$$inlined$map$3.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(commonSetupPreconditionsImpl$special$$inlined$map$3, coroutineDispatcher);
        this.areSufficientDreamsInstalled = flowFlowOn;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(flowConflatedCallbackFlow, FlowKt.debounce(connectivityRepository.getDefaultConnections(), new CommonSetupPreconditionsImpl$$ExternalSyntheticLambda0()), keyguardInteractor.isDreaming(), powerRepository.isInteractive(), flowFlowOn, new CommonSetupPreconditionsImpl$allMet$2(this, null)));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3);
        boolean zIsDeviceReady = isDeviceReady();
        boolean z2 = ((DefaultConnectionModel) connectivityRepository.getDefaultConnections().getValue()).isValidated;
        boolean zBooleanValue = ((Boolean) keyguardInteractor.isDreaming().getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) powerRepository.isInteractive().getValue()).booleanValue();
        boolean zAreDreamsAvailable = areDreamsAvailable();
        if (zIsDeviceReady && z2 && !zBooleanValue && zBooleanValue2 && zAreDreamsAvailable) {
            z = true;
        }
        this.allMet = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, sharingStartedWhileSubscribed$default, Boolean.valueOf(z));
    }

    public final boolean areDreamsAvailable() {
        return this.userContextProvider.createCurrentUserContext(this.context).getPackageManager().queryIntentServices(new Intent("android.service.dreams.DreamService"), OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS).size() >= 4;
    }

    @Override // com.android.systemui.communal.domain.preconditions.CommonSetupPreconditions
    public Flow getAllMet() {
        return this.allMet;
    }

    public final boolean isDeviceReady() {
        return ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned() && ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup();
    }
}
