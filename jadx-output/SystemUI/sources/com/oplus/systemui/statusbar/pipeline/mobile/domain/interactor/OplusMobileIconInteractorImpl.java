package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.oplus.systemui.statusbar.phone.signal.model.OplusIMSModel;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionRepository;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository;
import com.oplus.systemui.statusbar.policy.TelephonyIcons;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileIconInteractorImpl implements MobileIconInteractor, OplusMobileIconInteractor {
    private static final String TAG = "OplusMobileIconInteractorImpl";
    public final /* synthetic */ MobileIconInteractor $$delegate_0;
    private final Context context;
    private final StateFlow isEnableShowVoLte;
    private final StateFlow oplusDataConnected;
    private final StateFlow oplusIMSModel;
    private final StateFlow oplusIsLteType;
    private final StateFlow oplusIsNrType;
    private final Flow oplusLevelIcon;
    private final StateFlow signalLevelIcon;
    private final Flow subscriptionModel;
    public static final Companion Companion = new Companion();
    private static final Integer[] nrTelephonyIcons = {Integer.valueOf(TelephonyIcons.FIVE_G.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_BASIC.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_SA.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_UWB.dataType), Integer.valueOf(TelephonyIcons.NR_5G_PLUS.dataType), Integer.valueOf(TelephonyIcons.NR_5G.dataType), Integer.valueOf(TelephonyIcons.LTE_CA_5G_E.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_UC.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_PLUS.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_E.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_A.dataType), Integer.valueOf(TelephonyIcons.FIVE_G_PLUS_PLUS.dataType), Integer.valueOf(TelephonyIcons.FIVE_DOT_FIVE_G.dataType), Integer.valueOf(TelephonyIcons.TIGO_5G_CONNECTED.dataType), Integer.valueOf(TelephonyIcons.TIGO_5G_NOT_RESTRICTED.dataType)};
    private static final Integer[] lteTelephonyIcons = {Integer.valueOf(TelephonyIcons.FOUR_G.dataType), Integer.valueOf(TelephonyIcons.FOUR_G_PLUS.dataType), Integer.valueOf(TelephonyIcons.FOUR_DOT_FIVE_G.dataType), Integer.valueOf(TelephonyIcons.LTE.dataType), Integer.valueOf(TelephonyIcons.LTE_PLUS.dataType), Integer.valueOf(TelephonyIcons.FOUR_DOT_FIVE_G_PLUS.dataType)};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl$isOplusVo5gSmoothDisabled$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            OplusMobileIconInteractorImpl oplusMobileIconInteractorImpl = OplusMobileIconInteractorImpl.this;
            Companion companion = OplusMobileIconInteractorImpl.Companion;
            return oplusMobileIconInteractorImpl.isOplusVo5gSmoothDisabled(this);
        }
    }

    public OplusMobileIconInteractorImpl(CoroutineScope coroutineScope, MobileIconInteractor mobileIconInteractor, OplusMobileConnectionRepository oplusMobileConnectionRepository, OplusMobileConnectionsRepository oplusMobileConnectionsRepository, ConnectivityRepository connectivityRepository, OplusMobileIconsInteractor oplusMobileIconsInteractor, Flow flow, Context context) {
        this.$$delegate_0 = mobileIconInteractor;
        this.subscriptionModel = flow;
        this.context = context;
        Flow[] flowArr = {mobileIconInteractor.isInService(), mobileIconInteractor.isRoaming(), mobileIconInteractor.isSoftSimCard(), oplusMobileConnectionRepository.getCapabilityType(), flow, connectivityRepository.getDefaultConnections(), mobileIconInteractor.getSignalLevelIcon(), oplusMobileConnectionsRepository.isCMCCDataPlan()};
        OplusMobileIconInteractorImpl$special$$inlined$combine$1 oplusMobileIconInteractorImpl$special$$inlined$combine$1 = new OplusMobileIconInteractorImpl$special$$inlined$combine$1(0);
        oplusMobileIconInteractorImpl$special$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        this.oplusLevelIcon = oplusMobileIconInteractorImpl$special$$inlined$combine$1;
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(isNonTerrestrial(), new OplusMobileIconInteractorImpl$special$$inlined$flatMapLatest$1(null, mobileIconInteractor, this)));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.signalLevelIcon = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileIconInteractor.getSignalLevelIcon().getValue());
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(mobileIconInteractor.isDataConnected(), oplusMobileIconsInteractor.getActiveMobileDataSubscriptionId(), oplusMobileIconsInteractor.isDualPsOpen(), flow, new OplusMobileIconInteractorImpl$oplusDataConnected$1(5, null)));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.oplusDataConnected = FlowKt.stateIn(flowDistinctUntilChanged2, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.oplusIsNrType = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(getNetworkTypeIconGroup(), flow, new OplusMobileIconInteractorImpl$oplusIsNrType$1(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.oplusIsLteType = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(getNetworkTypeIconGroup(), flow, new OplusMobileIconInteractorImpl$oplusIsLteType$1(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow[] flowArr2 = {oplusMobileConnectionRepository.getOplusFeatureChanged(), oplusMobileConnectionsRepository.getSimState(), getOplusIsNrType(), getOplusIsLteType(), flow, isNonTerrestrial(), oplusMobileConnectionRepository.getCapabilityType()};
        OplusMobileIconInteractorImpl$special$$inlined$combine$1 oplusMobileIconInteractorImpl$special$$inlined$combine$12 = new OplusMobileIconInteractorImpl$special$$inlined$combine$1(1);
        oplusMobileIconInteractorImpl$special$$inlined$combine$12.$flows$inlined = flowArr2;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(oplusMobileIconInteractorImpl$special$$inlined$combine$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isEnableShowVoLte = stateFlowStateIn;
        Flow[] flowArr3 = {oplusMobileConnectionRepository.getCapabilityType(), oplusMobileConnectionRepository.isVoNrEnabled(), oplusMobileConnectionsRepository.getSimState(), getDisplayInfoNetworkType(), stateFlowStateIn, flow, mobileIconInteractor.isSoftSimCard()};
        OplusMobileIconInteractorImpl$special$$inlined$combine$3 oplusMobileIconInteractorImpl$special$$inlined$combine$3 = new OplusMobileIconInteractorImpl$special$$inlined$combine$3();
        oplusMobileIconInteractorImpl$special$$inlined$combine$3.$flows$inlined = flowArr3;
        oplusMobileIconInteractorImpl$special$$inlined$combine$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.oplusIMSModel = FlowKt.stateIn(oplusMobileIconInteractorImpl$special$$inlined$combine$3, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new OplusIMSModel());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0110 A[PHI: r0 r1 r2 r3 r5 r7 r8 r9
  0x0110: PHI (r0v28 int) = (r0v23 int), (r0v32 int) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r1v4 int) = (r1v0 int), (r1v11 int) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r2v19 int) = (r2v14 int), (r2v27 int) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r3v17 boolean) = (r3v0 boolean), (r3v28 boolean) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r5v8 int) = (r5v4 int), (r5v11 int) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r7v24 int) = (r7v13 int), (r7v32 int) binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r8v7 com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel) = 
  (r8v4 com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel)
  (r8v9 com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel)
 binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]
  0x0110: PHI (r9v5 com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel) = 
  (r9v2 com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel)
  (r9v9 com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel)
 binds: [B:49:0x010b, B:46:0x0104] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$createImsModel(com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl r17, int r18, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel r19, boolean r20, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel r21, boolean r22, boolean r23, kotlin.coroutines.jvm.internal.ContinuationImpl r24) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl.access$createImsModel(com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl, int, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel, boolean, com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel, boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
    public void dump(PrintWriter printWriter, String[] strArr, int i) {
        printWriter.println(TAG + i);
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("oplusIMSModel: ", getOplusIMSModel().getValue(), printWriter);
        printWriter.println("isEnableShowVoLte: " + this.isEnableShowVoLte.getValue() + " isSupportHideVoLTE:" + (!CustomizeFeatureOption.checkSlotIdValid(i) ? false : CustomizeFeatureOption.sIsSupportHideVoLTEIcon[i]));
        printWriter.println("oplusIsLteType: " + getOplusIsLteType().getValue() + " oplusIsNrType: " + getOplusIsNrType().getValue());
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("oplusDataConnected: ", getOplusDataConnected().getValue(), printWriter);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getActivity() {
        return this.$$delegate_0.getActivity();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getAlwaysShowDataRatIcon() {
        return this.$$delegate_0.getAlwaysShowDataRatIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getCarrierName() {
        return this.$$delegate_0.getCarrierName();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getCarrierNetworkChangeActive() {
        return this.$$delegate_0.getCarrierNetworkChangeActive();
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getDisplayInfoNetworkType() {
        return this.$$delegate_0.getDisplayInfoNetworkType();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getMobileCellularSubId() {
        return this.$$delegate_0.getMobileCellularSubId();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getMobileIsDefault() {
        return this.$$delegate_0.getMobileIsDefault();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getNetworkName() {
        return this.$$delegate_0.getNetworkName();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getNetworkTypeIconGroup() {
        return this.$$delegate_0.getNetworkTypeIconGroup();
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
    public StateFlow getOplusDataConnected() {
        return this.oplusDataConnected;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
    public StateFlow getOplusIMSModel() {
        return this.oplusIMSModel;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
    public StateFlow getOplusIsLteType() {
        return this.oplusIsLteType;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractor
    public StateFlow getOplusIsNrType() {
        return this.oplusIsNrType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow getShowSliceAttribution() {
        return this.$$delegate_0.getShowSliceAttribution();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public int getSubscriptionId() {
        return this.$$delegate_0.getSubscriptionId();
    }

    public final Flow getSubscriptionModel() {
        return this.subscriptionModel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public TableLogBuffer getTableLogBuffer() {
        return this.$$delegate_0.getTableLogBuffer();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isAllowedDuringAirplaneMode() {
        return this.$$delegate_0.isAllowedDuringAirplaneMode();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isDataConnected() {
        return this.$$delegate_0.isDataConnected();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isDataEnabled() {
        return this.$$delegate_0.isDataEnabled();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isEmergencyOnly() {
        return this.$$delegate_0.isEmergencyOnly();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isForceHidden() {
        return this.$$delegate_0.isForceHidden();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isInService() {
        return this.$$delegate_0.isInService();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isNonTerrestrial() {
        return this.$$delegate_0.isNonTerrestrial();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isOplusVo5gSmoothDisabled(kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl$isOplusVo5gSmoothDisabled$1 r0 = (com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl$isOplusVo5gSmoothDisabled$1 r0 = new com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl$isOplusVo5gSmoothDisabled$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3e
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.Flow r6 = r5.subscriptionModel
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r6, r0)
            if (r6 != r1) goto L3e
            return r1
        L3e:
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r6 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r6
            if (r6 == 0) goto L47
            int r6 = r6.getSubscriptionId()
            goto L48
        L47:
            r6 = -1
        L48:
            android.content.Context r5 = r5.context
            java.lang.String r0 = "carrier_config"
            java.lang.Object r5 = r5.getSystemService(r0)
            boolean r0 = r5 instanceof android.telephony.CarrierConfigManager
            if (r0 == 0) goto L57
            android.telephony.CarrierConfigManager r5 = (android.telephony.CarrierConfigManager) r5
            goto L58
        L57:
            r5 = r3
        L58:
            if (r5 == 0) goto L5e
            android.os.PersistableBundle r3 = r5.getConfigForSubId(r6)
        L5e:
            if (r3 == 0) goto L67
            java.lang.String r5 = "carrier_oplus_disable_vo5g_smooth"
            boolean r5 = r3.getBoolean(r5)
            goto L68
        L67:
            r5 = 0
        L68:
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r0 == 0) goto L86
            java.lang.String r0 = "Statusbar"
            boolean r0 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r0)
            if (r0 == 0) goto L86
            java.lang.String r0 = ", isOplusVo5gSmoothDisabled:"
            java.lang.String r1 = "OplusMobileIconInteractorImpl-->"
            java.lang.String r2 = "subId:"
            java.lang.String r6 = com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0.m(r2, r6, r0, r1, r5)
            java.lang.String r0 = "SystemUi--Statusbar"
            android.util.Log.d(r0, r6)
        L86:
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl.isOplusVo5gSmoothDisabled(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isRoaming() {
        return this.$$delegate_0.isRoaming();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isSingleCarrier() {
        return this.$$delegate_0.isSingleCarrier();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isSoftSimCard() {
        return this.$$delegate_0.isSoftSimCard();
    }
}
