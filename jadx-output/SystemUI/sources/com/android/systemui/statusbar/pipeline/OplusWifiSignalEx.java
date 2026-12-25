package com.android.systemui.statusbar.pipeline;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.android.systemui.R;
import com.android.systemui.statusbar.connectivity.WifiIcons;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class OplusWifiSignalEx {
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OplusWifiViewBinding {
        boolean isCollecting();

        boolean oplusBinder();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.OplusWifiSignalEx$bindEx$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements OplusWifiViewBinding {
        @Override // com.android.systemui.statusbar.pipeline.OplusWifiSignalEx.OplusWifiViewBinding
        public final boolean isCollecting() {
            return false;
        }

        @Override // com.android.systemui.statusbar.pipeline.OplusWifiSignalEx.OplusWifiViewBinding
        public final boolean oplusBinder() {
            return false;
        }
    }

    public OplusWifiSignalEx(Context context) {
        this.context = context;
    }

    public OplusWifiViewBinding bindEx(ViewGroup viewGroup, MutableStateFlow mutableStateFlow, LocationBasedWifiViewModel locationBasedWifiViewModel) {
        return new AnonymousClass1();
    }

    public ModernStatusBarWifiView inflateWifiView(Context context, StatusBarLocation statusBarLocation) {
        return (ModernStatusBarWifiView) LayoutInflater.from(context).inflate(R.layout.new_status_bar_wifi_group, (ViewGroup) null);
    }

    public boolean isShowWifiIndicatorWhenEnabled() {
        return false;
    }

    public Flow isUseWifiStyle17Flow() {
        return FlowKt.flowOf(Boolean.TRUE);
    }

    public int wifiSignalResId(WifiNetworkModel.Active active) {
        return active.getShowExclamation() ? WifiIcons.WIFI_FULL_ICONS[active.getLevel()] : WifiIcons.WIFI_NO_INTERNET_ICONS[active.getLevel()];
    }
}
