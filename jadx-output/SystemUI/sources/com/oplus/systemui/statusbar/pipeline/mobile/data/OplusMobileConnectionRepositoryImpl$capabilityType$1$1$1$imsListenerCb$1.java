package com.oplus.systemui.statusbar.pipeline.mobile.data;

import android.telephony.ims.feature.MmTelFeature;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.ims.ImsManager;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.statusbar.pipeline.mobile.data.ims.IImsListenerCb;
import com.oplus.systemui.statusbar.pipeline.mobile.data.ims.ImsListenerProxy;
import com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileConnectionRepositoryImpl$capabilityType$1$1$1$imsListenerCb$1 implements IImsListenerCb {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ Ref$ObjectRef $model;
    public /* synthetic */ int $phoneId;
    public /* synthetic */ OplusMobileConnectionRepositoryImpl this$0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel] */
    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.ims.IImsListenerCb
    public final void onImsCapabilitiesStatusChanged(int i, MmTelFeature.MmTelCapabilities mmTelCapabilities, ImsManager imsManager) {
        OplusMobileConnectionRepositoryImpl oplusMobileConnectionRepositoryImpl = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$model;
        ref$ObjectRef.element = CapabilityTypeModel.copy$default((CapabilityTypeModel) ref$ObjectRef.element, imsManager != null ? imsManager.isEnhanced4gLteModeSettingEnabledByUser() : false, imsManager != null ? imsManager.isWfcEnabledByUser() : false, false, mmTelCapabilities != null ? mmTelCapabilities.isCapable(1) : false, mmTelCapabilities != null ? mmTelCapabilities.isCapable(2) : false, imsManager != null ? imsManager.getRegistrationTech() : -1, imsManager != null ? imsManager.isCrossSimCallingEnabledByUser() : false, CustomizeFeatureOption.sHideVolteOperator.size() > 0 ? CustomizeFeatureOption.sHideVolteOperator.contains(oplusMobileConnectionRepositoryImpl.telephonyManager.createForSubscriptionId(oplusMobileConnectionRepositoryImpl.subId).getSimOperator()) : false, 4);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, oplusMobileConnectionRepositoryImpl.logTag, OpaqueKey$$ExternalSyntheticOutline0.m(ref$ObjectRef.element, "onCapabilitiesStatusChanged model: "), null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
        oplusMobileConnectionRepositoryImpl.mobileConnectionLogger.logChange(OplusMobileConnectionRepositoryImpl.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$phoneId, i, "onImsCapabilitiesStatusChanged_phoneId_", "_slotId_"), ((CapabilityTypeModel) ref$ObjectRef.element).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel] */
    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.ims.IImsListenerCb
    public final void onImsRegistrationStatusChanged(int i, int i2, ImsManager imsManager) {
        int i3 = this.$phoneId;
        OplusMobileConnectionRepositoryImpl oplusMobileConnectionRepositoryImpl = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$model;
        if (i2 == 0) {
            ref$ObjectRef.element = CapabilityTypeModel.copy$default((CapabilityTypeModel) ref$ObjectRef.element, false, false, false, false, false, imsManager != null ? imsManager.getRegistrationTech() : -1, imsManager != null ? imsManager.isCrossSimCallingEnabledByUser() : false, false, 155);
        } else if (i2 == 1) {
            ref$ObjectRef.element = CapabilityTypeModel.copy$default((CapabilityTypeModel) ref$ObjectRef.element, imsManager != null ? imsManager.isEnhanced4gLteModeSettingEnabledByUser() : false, imsManager != null ? imsManager.isWfcEnabledByUser() : false, false, false, false, imsManager != null ? imsManager.getRegistrationTech() : -1, imsManager != null ? imsManager.isCrossSimCallingEnabledByUser() : false, false, 152);
        } else if (i2 == 2) {
            ref$ObjectRef.element = CapabilityTypeModel.copy$default((CapabilityTypeModel) ref$ObjectRef.element, imsManager != null ? imsManager.isEnhanced4gLteModeSettingEnabledByUser() : false, imsManager != null ? imsManager.isWfcEnabledByUser() : false, true, false, false, imsManager != null ? imsManager.getRegistrationTech() : -1, imsManager != null ? imsManager.isCrossSimCallingEnabledByUser() : false, false, 152);
        }
        String str = oplusMobileConnectionRepositoryImpl.logTag;
        ImsListenerProxy.Companion companion = ImsListenerProxy.Companion;
        String resStatusString = companion.getResStatusString(i2);
        Object obj = ref$ObjectRef.element;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i3, "phoneId:", " onImsRegistrationStatusChanged:", resStatusString, " model:");
        sbM.append(obj);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, str, sbM.toString(), null, 8);
        oplusMobileConnectionRepositoryImpl.mobileConnectionLogger.logChange(OplusMobileConnectionRepositoryImpl.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(i3, i, "onImsRegistrationStatusChanged_phoneId_", "_slotId_"), companion.getResStatusString(i2));
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.oplus.systemui.statusbar.pipeline.mobile.data.model.CapabilityTypeModel] */
    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.ims.IImsListenerCb
    public final void onImsStatusChanged(int i, int i2, MmTelFeature.MmTelCapabilities mmTelCapabilities, ImsManager imsManager) {
        OplusMobileConnectionRepositoryImpl oplusMobileConnectionRepositoryImpl = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$model;
        CapabilityTypeModel capabilityTypeModel = (CapabilityTypeModel) ref$ObjectRef.element;
        boolean z = i2 == 2;
        boolean zIsEnhanced4gLteModeSettingEnabledByUser = imsManager != null ? imsManager.isEnhanced4gLteModeSettingEnabledByUser() : false;
        boolean zIsWfcEnabledByUser = imsManager != null ? imsManager.isWfcEnabledByUser() : false;
        int registrationTech = imsManager != null ? imsManager.getRegistrationTech() : -1;
        boolean zIsCrossSimCallingEnabledByUser = imsManager != null ? imsManager.isCrossSimCallingEnabledByUser() : false;
        ref$ObjectRef.element = capabilityTypeModel.copy(zIsEnhanced4gLteModeSettingEnabledByUser, zIsWfcEnabledByUser, z, mmTelCapabilities != null ? mmTelCapabilities.isCapable(1) : false, mmTelCapabilities != null ? mmTelCapabilities.isCapable(2) : false, registrationTech, zIsCrossSimCallingEnabledByUser, CustomizeFeatureOption.sHideVolteOperator.size() > 0 ? CustomizeFeatureOption.sHideVolteOperator.contains(oplusMobileConnectionRepositoryImpl.telephonyManager.createForSubscriptionId(oplusMobileConnectionRepositoryImpl.subId).getSimOperator()) : false);
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, oplusMobileConnectionRepositoryImpl.logTag, OpaqueKey$$ExternalSyntheticOutline0.m(ref$ObjectRef.element, "onImsStatusChanged model: "), null, 8);
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(ref$ObjectRef.element);
        oplusMobileConnectionRepositoryImpl.mobileConnectionLogger.logChange(OplusMobileConnectionRepositoryImpl.TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(this.$phoneId, i, "onImsStatusChanged_phoneId_", "_slotId_"), ((CapabilityTypeModel) ref$ObjectRef.element).toString());
    }
}
