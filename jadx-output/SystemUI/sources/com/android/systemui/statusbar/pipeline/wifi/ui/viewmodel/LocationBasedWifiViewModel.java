package com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel;

import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class LocationBasedWifiViewModel implements WifiViewModelCommon {
    public static final Companion Companion = new Companion();
    private final WifiViewModelCommon commonImpl;
    public int defaultColor = DarkIconDispatcher.DEFAULT_ICON_TINT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LocationBasedWifiViewModel viewModelForLocation(WifiViewModelCommon wifiViewModelCommon, StatusBarLocation statusBarLocation) {
            int iOrdinal = statusBarLocation.ordinal();
            if (iOrdinal == 0) {
                return new HomeWifiViewModel(wifiViewModelCommon);
            }
            if (iOrdinal == 1) {
                return new KeyguardWifiViewModel(wifiViewModelCommon);
            }
            if (iOrdinal == 2) {
                return new QsWifiViewModel(wifiViewModelCommon);
            }
            if (iOrdinal != 3) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Gson$$ExternalSyntheticBUOutline0.m(statusBarLocation, "invalid location for WifiViewModel: ");
            return null;
        }
    }

    public LocationBasedWifiViewModel(WifiViewModelCommon wifiViewModelCommon) {
        this.commonImpl = wifiViewModelCommon;
    }

    public final int getDefaultColor() {
        return this.defaultColor;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public StateFlow getWifiIcon() {
        return this.commonImpl.getWifiIcon();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityContainerVisible() {
        return this.commonImpl.isActivityContainerVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityInViewVisible() {
        return this.commonImpl.isActivityInViewVisible();
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.WifiViewModelCommon
    public Flow isActivityOutViewVisible() {
        return this.commonImpl.isActivityOutViewVisible();
    }

    public final void setDefaultColor(int i) {
        this.defaultColor = i;
    }
}
