package com.android.systemui.statusbar.pipeline;

import android.content.Context;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.R;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.mobile.data.OplusNetworkTypeText;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.LocationBasedMobileViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class OplusMobileSignalEx {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OplusMobileViewBinding {
        boolean isCollecting();

        boolean isVisible();

        boolean oplusBinder();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.OplusMobileSignalEx$bindEx$1, reason: invalid class name */
    public final class AnonymousClass1 implements OplusMobileViewBinding {
        public /* synthetic */ LocationBasedMobileViewModel $viewModel;

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean isCollecting() {
            return false;
        }

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean isVisible() {
            return ((Boolean) this.$viewModel.isVisible().getValue()).booleanValue();
        }

        @Override // com.android.systemui.statusbar.pipeline.OplusMobileSignalEx.OplusMobileViewBinding
        public final boolean oplusBinder() {
            return false;
        }
    }

    public OplusMobileViewBinding bindEx(LocationBasedMobileViewModel locationBasedMobileViewModel, ViewGroup viewGroup, Flow flow, StateFlow stateFlow, MobileViewLogger mobileViewLogger) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$viewModel = locationBasedMobileViewModel;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public FullMobileConnectionRepository buildMobileConnectionRepository(int i, boolean z, Flow flow, TableLogBuffer tableLogBuffer, NetworkNameModel networkNameModel, String str) {
        return null;
    }

    public MobileIconInteractor createOplusMobileIconInteractor(int i, CoroutineScope coroutineScope, MobileIconInteractor mobileIconInteractor, Flow flow) {
        return mobileIconInteractor;
    }

    public void dropUnusedReposFromCache(List<SubscriptionModel> list) {
    }

    public StateFlow get5GCellCount(int i, Flow flow) {
        return StateFlowKt.MutableStateFlow(0);
    }

    public int getCurrentIconId(int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return -1;
    }

    public int getCurrentStackedIconId(boolean z, int i, int i2, int i3, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return -1;
    }

    public String getIconKeyEx(int i, TelephonyDisplayInfo telephonyDisplayInfo, ServiceState serviceState, int i2) {
        return MobileMappings.getIconKey(telephonyDisplayInfo);
    }

    public int getLevel(ServiceState serviceState, SignalStrength signalStrength, int i) {
        if (signalStrength != null) {
            return signalStrength.getLevel();
        }
        return 0;
    }

    public OplusNetworkTypeText getMappingNetworkTypeText(SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
        return null;
    }

    public ModernStatusBarMobileView inflateMobileView(Context context, StatusBarLocation statusBarLocation) {
        return (ModernStatusBarMobileView) LayoutInflater.from(context).inflate(R.layout.status_bar_mobile_signal_group_new, (ViewGroup) null);
    }

    public StateFlow isOplusFeatureChanged(int i, Flow flow) {
        return StateFlowKt.MutableStateFlow(Boolean.FALSE);
    }

    public boolean isRoamingEx(TelephonyManager telephonyManager, int i) {
        return telephonyManager.getCdmaEnhancedRoamingIndicatorDisplayNumber() != 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<String, SignalIcon$MobileIconGroup> mapCustomizeIconSets(Map<String, ? extends SignalIcon$MobileIconGroup> map, int i, boolean z) {
        return map;
    }

    public Map<String, SignalIcon$MobileIconGroup> mapIconSets(MobileMappings.Config config) {
        return MobileMappings.mapIconSets(config);
    }

    public void onServiceStateChanged(int i, ServiceState serviceState) {
    }

    public MobileMappings.Config toOplusConfig(MobileMappings.Config config) {
        return config;
    }
}
