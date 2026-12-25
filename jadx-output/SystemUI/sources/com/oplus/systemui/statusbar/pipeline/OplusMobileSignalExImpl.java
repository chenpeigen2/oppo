package com.oplus.systemui.statusbar.pipeline;

import android.content.Context;
import android.telephony.OplusTelephonyManager;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.OplusMobileSignalEx;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.qs.OplusQSCarrierTextController;
import com.oplus.systemui.statusbar.phone.signal.network.OplusCustMobileTypeSets;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconInteractorImpl;
import com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractor;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.MobileThemeAdapterState;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.OplusMobileThemeManagerRepository;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.ICustStatusBarMobileViewBinder;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusMobileViewBinderFactory;
import com.oplus.systemui.statusbar.policy.MobileIconSets;
import com.oplus.systemui.statusbar.policy.OplusNetworkTypeMappingManager;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMobileSignalExImpl extends OplusMobileSignalEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusMobileSignalExImpl";
    private final ConnectivityRepository connectivityRepository;
    private final Context context;
    private final OplusMobileConnectionsRepository oplusMobileConnectionsRepository;
    private final OplusMobileIconsInteractor oplusMobileIconsInteractor;
    private final OplusMobileThemeManagerRepository oplusMobileThemeManagerRepository;
    private final OplusMobileViewBinderFactory oplusMobileViewBinderFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusMobileSignalExImpl(Context context, OplusMobileConnectionsRepository oplusMobileConnectionsRepository, ConnectivityRepository connectivityRepository, OplusMobileIconsInteractor oplusMobileIconsInteractor, OplusMobileViewBinderFactory oplusMobileViewBinderFactory, OplusMobileThemeManagerRepository oplusMobileThemeManagerRepository) {
        this.context = context;
        this.oplusMobileConnectionsRepository = oplusMobileConnectionsRepository;
        this.connectivityRepository = connectivityRepository;
        this.oplusMobileIconsInteractor = oplusMobileIconsInteractor;
        this.oplusMobileViewBinderFactory = oplusMobileViewBinderFactory;
        this.oplusMobileThemeManagerRepository = oplusMobileThemeManagerRepository;
    }

    private final MobileIconSets getMobileIconSets() {
        return this.oplusMobileIconsInteractor.getCurrentMobileIconSets();
    }

    private final ICustStatusBarMobileViewBinder getMobileViewBinder() {
        return this.oplusMobileViewBinderFactory.getMobileViewBinder(((MobileThemeAdapterState) this.oplusMobileThemeManagerRepository.getThemeAdapterState().getValue()).isUnstackedUseTheme17());
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public OplusMobileSignalEx.OplusMobileViewBinding bindEx(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Flow flow, StateFlow stateFlow, MobileViewLogger mobileViewLogger) {
        return getMobileViewBinder().bindCustEx(locationBasedMobileViewModel, viewGroup, flow, stateFlow, mobileViewLogger);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public MobileIconInteractor createOplusMobileIconInteractor(int i, CoroutineScope coroutineScope, MobileIconInteractor mobileIconInteractor, Flow flow) {
        return new OplusMobileIconInteractorImpl(coroutineScope, mobileIconInteractor, this.oplusMobileConnectionsRepository.getRepoForSubId(i, flow), this.oplusMobileConnectionsRepository, this.connectivityRepository, this.oplusMobileIconsInteractor, flow, this.context);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public StateFlow get5GCellCount(int i, Flow flow) {
        return this.oplusMobileConnectionsRepository.getRepoForSubId(i, flow).getS5GCellCount();
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public final int getCurrentIconId(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if (!z) {
            return getMobileIconSets().getNoServiceIcon(this.context, z2);
        }
        boolean z6 = false;
        if (!CustomizeFeatureOption.checkSlotIdValid(i) ? false : CustomizeFeatureOption.sIsSoftBankVoiceType[i]) {
            return getMobileIconSets().getSignalStrength(this.context, i, z3, i2, z2, z4);
        }
        if (z2 && !z5) {
            z6 = true;
        }
        return getMobileIconSets().getSignalStrength(i2, z6);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public final int getCurrentStackedIconId(boolean z, int i, int i2, int i3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        if (z2) {
            return getMobileIconSets().getStackedSignalStrength(z, z4, i2, z3, z5, i);
        }
        return getMobileIconSets().getStackedNoServiceIcon(this.context, z, z3 && !z6);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x008e  */
    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getIconKeyEx(int r17, android.telephony.TelephonyDisplayInfo r18, android.telephony.ServiceState r19, int r20) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.OplusMobileSignalExImpl.getIconKeyEx(int, android.telephony.TelephonyDisplayInfo, android.telephony.ServiceState, int):java.lang.String");
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public int getLevel(ServiceState serviceState, SignalStrength signalStrength, int i) throws NoSuchMethodException, SecurityException {
        int[] iArr;
        if (i < 0) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "mobile signal level getLevel: 0 slotId:"), null, 8);
            return 0;
        }
        int cardType = OplusTelephonyManager.getInstance(this.context).getCardType(i);
        try {
            Class[] clsArr = new Class[0];
            Method declaredMethod = SignalStrength.class.getDeclaredMethod("getSignalStrengthLevel", null);
            declaredMethod.setAccessible(true);
            iArr = (int[]) declaredMethod.invoke(signalStrength, null);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_COMMON, "NetworkServiceProxy", "Exception: " + e.getMessage());
            }
            iArr = null;
        }
        if (iArr == null) {
            return 0;
        }
        if (iArr.length == 0) {
            LogUtil.e$default(LogUtil.TAG_STATUSBAR, TAG, "osLevel is Empty", null, 8);
            return 0;
        }
        int i2 = (cardType == 1 && i == AbsSettingsValueProxy.getGlobalIntValue(this.context, QsSettingsValueProxy.KEY_MULTI_SIM_NETWORK_PRIMARY_SLOT, 0) && iArr.length == 2) ? iArr[1] : iArr[0];
        if (i2 == 0 && (i2 = iArr[0]) == 0) {
            i2 = iArr.length >= 2 ? iArr[1] : 0;
        }
        if (iArr.length != 2) {
            return i2;
        }
        Integer numValueOf = serviceState != null ? Integer.valueOf(serviceState.getVoiceRegState()) : null;
        Integer numValueOf2 = serviceState != null ? Integer.valueOf(serviceState.getDataRegState()) : null;
        if (cardType != 1) {
            return ((numValueOf != null && numValueOf.intValue() == 0) || numValueOf2 == null || numValueOf2.intValue() != 0) ? i2 : iArr[1];
        }
        if ((numValueOf2 == null || numValueOf2.intValue() != 0) && numValueOf != null && numValueOf.intValue() == 0) {
            i2 = iArr[0];
        }
        return ((numValueOf != null && numValueOf.intValue() == 0) || numValueOf2 == null || numValueOf2.intValue() != 0) ? i2 : iArr[1];
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public OplusNetworkTypeText getMappingNetworkTypeText(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
        return OplusNetworkTypeMappingManager.INSTANCE.getNetworkTypeText(signalIcon$MobileIconGroup);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public ModernStatusBarMobileView inflateMobileView(Context context, StatusBarLocation statusBarLocation) {
        Context fixContext;
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isFoldDevice() && FeatureOption.isFoldRemapDisabled() && (fixContext = AodUtils.getFixContext(context)) != null) {
            context = fixContext;
        }
        return getMobileViewBinder().fromContext(context);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public StateFlow isOplusFeatureChanged(int i, Flow flow) {
        return this.oplusMobileConnectionsRepository.getRepoForSubId(i, flow).getOplusFeatureChanged();
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public boolean isRoamingEx(TelephonyManager telephonyManager, int i) {
        int cdmaEriIconMode = telephonyManager.getCdmaEriIconMode(i);
        if (telephonyManager.getCdmaEriIconIndex(i) != 1) {
            return cdmaEriIconMode == 0 || cdmaEriIconMode == 1;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public Map<String, SignalIcon$MobileIconGroup> mapCustomizeIconSets(Map<String, ? extends SignalIcon$MobileIconGroup> map, int i, boolean z) {
        return OplusCustMobileTypeSets.Companion.getInstance(this.context).getCustomizeNetworkIconSets((HashMap) map, i, z);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public Map<String, SignalIcon$MobileIconGroup> mapIconSets(MobileMappings.Config config) {
        return getMobileIconSets().mapNetworkIconSets(config);
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public void onServiceStateChanged(int i, ServiceState serviceState) {
        if (serviceState != null) {
            SimStateHelper.Companion.getInstance(this.context).handleServiceStateChanged(i, serviceState);
            ((OplusQSCarrierTextController) DependencyEx.sDependency.getDependency(OplusQSCarrierTextController.class)).updateCarrierTextInBgThread(false);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx
    public MobileMappings.Config toOplusConfig(MobileMappings.Config config) {
        config.alwaysShowDataRatIcon = this.context.getResources().getBoolean(R.bool.always_show_data_rat_icon_bool);
        return config;
    }
}
