package com.oplus.keyguard;

import android.content.Context;
import com.android.keyguard.OplusEmergencyButtonEx;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusEmergencyButtonExImpl extends OplusEmergencyButtonEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusEmergencyButtonExImpl";
    private final Context context;
    public boolean inservice;
    private final SatellitePolicy satellitePolicy;
    private final OplusEmergencyButtonExImpl$satellitePolicyCallback$1 satellitePolicyCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public OplusEmergencyButtonExImpl(Context context, SatellitePolicy satellitePolicy) {
        this.context = context;
        this.satellitePolicy = satellitePolicy;
        OplusEmergencyButtonExImpl$satellitePolicyCallback$1 oplusEmergencyButtonExImpl$satellitePolicyCallback$1 = new OplusEmergencyButtonExImpl$satellitePolicyCallback$1();
        oplusEmergencyButtonExImpl$satellitePolicyCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.satellitePolicyCallback = oplusEmergencyButtonExImpl$satellitePolicyCallback$1;
    }

    @Override // com.android.keyguard.OplusEmergencyButtonEx
    public final boolean disableShowEmergencyButton() {
        FeatureOption.INSTANCE.getClass();
        return FeatureOption.isTablet() && FeatureOption.isWifiOnly();
    }

    @Override // com.android.keyguard.OplusEmergencyButtonEx
    public final void onAttachedToWindow() {
        KgdLogUtil.i(TAG, "onAttachedToWindow");
        SatellitePolicy satellitePolicy = this.satellitePolicy;
        if (satellitePolicy != null) {
            satellitePolicy.addCallback((SatellitePolicy.IConnectionCallback) this.satellitePolicyCallback);
        }
    }

    @Override // com.android.keyguard.OplusEmergencyButtonEx
    public final void onDetachedFromWindow() {
        KgdLogUtil.i(TAG, "onDetachedFromWindow");
        SatellitePolicy satellitePolicy = this.satellitePolicy;
        if (satellitePolicy != null) {
            satellitePolicy.removeCallback((SatellitePolicy.IConnectionCallback) this.satellitePolicyCallback);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    @Override // com.android.keyguard.OplusEmergencyButtonEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean updateEmergencyCallButton(com.android.keyguard.EmergencyButton r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            com.oplusos.systemui.common.feature.FeatureOption r0 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r0.getClass()
            boolean r0 = com.oplusos.systemui.common.feature.FeatureOption.isTablet()
            boolean r1 = com.oplusos.systemui.common.feature.FeatureOption.isWifiOnly()
            java.lang.String r2 = " isWifiOnly="
            java.lang.String r3 = " isInCall="
            java.lang.String r4 = "updateEmergencyCallButton: isTablet="
            java.lang.StringBuilder r0 = androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0.m(r4, r2, r3, r0, r1)
            java.lang.String r1 = " visible="
            java.lang.String r2 = "OplusEmergencyButtonExImpl"
            com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(r1, r2, r0, r7, r8)
            boolean r0 = r5.disableShowEmergencyButton()
            r1 = 1
            if (r0 != 0) goto La5
            if (r8 != 0) goto L2a
            goto La5
        L2a:
            r8 = 0
            r6.setVisibility(r8)
            if (r7 == 0) goto L35
            r5 = 17040982(0x1040656, float:2.4249117E-38)
        L33:
            r8 = r1
            goto L66
        L35:
            com.oplus.systemui.keyguard.telephony.SimStateHelper$Companion r7 = com.oplus.systemui.keyguard.telephony.SimStateHelper.Companion
            android.content.Context r0 = r5.context
            com.oplus.systemui.keyguard.telephony.SimStateHelper r7 = r7.getInstance(r0)
            boolean r0 = r7.mHasServiceSim1
            if (r0 != 0) goto L62
            boolean r0 = r7.mHasServiceSim2
            if (r0 == 0) goto L46
            goto L62
        L46:
            boolean r0 = r7.isAirPlaneMode()
            if (r0 != 0) goto L62
            boolean r5 = r5.inservice
            if (r5 != 0) goto L62
            boolean r5 = r7.mHasServiceSim1
            if (r5 != 0) goto L5e
            boolean r5 = r7.mHasServiceSim2
            if (r5 == 0) goto L59
            goto L5e
        L59:
            boolean r5 = com.oplusos.systemui.common.feature.CustomizeFeatureOption.sIsShowEMEWhenNoservice
            if (r5 == 0) goto L5e
            goto L62
        L5e:
            r5 = 2131954014(0x7f13095e, float:1.9544515E38)
            goto L66
        L62:
            r5 = 2131953993(0x7f130949, float:1.9544473E38)
            goto L33
        L66:
            java.lang.CharSequence r7 = r6.getText()
            r6.setText(r5)
            java.lang.CharSequence r5 = r6.getText()
            boolean r5 = android.text.TextUtils.equals(r7, r5)
            if (r5 != 0) goto L96
            java.lang.CharSequence r5 = r6.getText()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "updateEmergencyCallButton: oldText="
            r0.<init>(r3)
            r0.append(r7)
            java.lang.String r7 = ", newText="
            r0.append(r7)
            r0.append(r5)
            java.lang.String r5 = ", canClick="
            r0.append(r5)
            com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0.m(r2, r0, r8)
        L96:
            r6.setEnabled(r8)
            if (r8 == 0) goto L9e
            r5 = 1065353216(0x3f800000, float:1.0)
            goto La1
        L9e:
            r5 = 1050253722(0x3e99999a, float:0.3)
        La1:
            r6.setAlpha(r5)
            return r1
        La5:
            r5 = 8
            r6.setVisibility(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.OplusEmergencyButtonExImpl.updateEmergencyCallButton(com.android.keyguard.EmergencyButton, boolean, boolean):boolean");
    }
}
