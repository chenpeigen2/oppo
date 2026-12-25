package com.android.systemui.statusbar.pipeline.wifi.ui.model;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.content.Context;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.systemui.R;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.oplus.channel.client.data.Action;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface WifiIcon extends Diffable {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static /* synthetic */ void getNO_INTERNET$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
        }

        public final WifiIcon fromModel(WifiNetworkModel wifiNetworkModel, Context context, boolean z) {
            int i;
            if (!(wifiNetworkModel instanceof WifiNetworkModel.Unavailable) && !(wifiNetworkModel instanceof WifiNetworkModel.Invalid) && !(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged) && !(wifiNetworkModel instanceof WifiNetworkModel.Inactive)) {
                if (!(wifiNetworkModel instanceof WifiNetworkModel.Active)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                WifiNetworkModel.Active active = (WifiNetworkModel.Active) wifiNetworkModel;
                if (!z || active.getHotspotDeviceType() == WifiNetworkModel.HotspotDeviceType.NONE) {
                    String string = context.getString(AccessibilityContentDescriptions.WIFI_CONNECTION_STRENGTH[active.getLevel()]);
                    return active.getShowExclamation() ? new Visible(OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusWifiSignalEx().wifiSignalResId(active), new ContentDescription.Loaded(CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(string, ",", context.getString(R.string.data_connection_no_internet)))) : new Visible(OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusWifiSignalEx().wifiSignalResId(active), new ContentDescription.Loaded(string));
                }
                switch (active.getHotspotDeviceType().ordinal()) {
                    case 0:
                        Path$$ExternalSyntheticBUOutline0.m$1("NONE checked earlier");
                        return null;
                    case 1:
                    case 2:
                    case 7:
                        i = R.drawable.ic_hotspot_phone;
                        break;
                    case 3:
                        i = R.drawable.ic_hotspot_tablet;
                        break;
                    case 4:
                        i = R.drawable.ic_hotspot_laptop;
                        break;
                    case 5:
                        i = R.drawable.ic_hotspot_watch;
                        break;
                    case 6:
                        i = R.drawable.ic_hotspot_auto;
                        break;
                    default:
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                }
                return new Visible(i, new ContentDescription.Loaded(context.getString(R.string.accessibility_wifi_other_device)));
            }
            return Hidden.INSTANCE;
        }

        public final int getNO_INTERNET$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
            return R.string.data_connection_no_internet;
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logDiffs(WifiIcon wifiIcon, TableRowLogger tableRowLogger) {
        if (Intrinsics.areEqual(wifiIcon.toString(), toString())) {
            return;
        }
        tableRowLogger.logChange("icon", toString());
    }

    @Override // com.android.systemui.log.table.Diffable
    default void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("icon", toString());
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hidden implements WifiIcon {
        public static final Hidden INSTANCE = new Hidden();

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon
        public /* bridge */ /* synthetic */ void logDiffs(WifiIcon wifiIcon, TableRowLogger tableRowLogger) {
            super.logDiffs(wifiIcon, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return Action.EXPOSED_STATE_VALUE_HIDDEN;
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Visible implements WifiIcon {
        private final ContentDescription.Loaded contentDescription;
        private final Icon.Resource icon;
        public final int res;

        public Visible(int i, ContentDescription.Loaded loaded) {
            this.res = i;
            this.contentDescription = loaded;
            this.icon = new Icon.Resource(i, loaded);
        }

        public final ContentDescription.Loaded getContentDescription() {
            return this.contentDescription;
        }

        public final Icon.Resource getIcon() {
            return this.icon;
        }

        public final int getRes() {
            return this.res;
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon
        public /* bridge */ /* synthetic */ void logDiffs(WifiIcon wifiIcon, TableRowLogger tableRowLogger) {
            super.logDiffs(wifiIcon, tableRowLogger);
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logFull(TableRowLogger tableRowLogger) {
            super.logFull(tableRowLogger);
        }

        public String toString() {
            return String.valueOf(this.contentDescription.getDescription());
        }

        @Override // com.android.systemui.statusbar.pipeline.wifi.ui.model.WifiIcon, com.android.systemui.log.table.Diffable
        public /* bridge */ /* synthetic */ void logDiffs(Object obj, TableRowLogger tableRowLogger) {
            super.logDiffs(obj, tableRowLogger);
        }
    }
}
