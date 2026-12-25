package com.oplus.systemui.common.config;

import androidx.collection.ArraySet;
import com.android.systemui.qs.QSHost;
import com.oplus.systemui.aod.aodclock.util.AodDailyStatisticProxy;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy.QuickLaunchSettingsFeatureProxy;
import com.oplus.systemui.common.settings.feature.AbsSettingsFeatureProxy;
import com.oplus.systemui.common.settings.feature.SettingsFeatureProxyManager;
import com.oplus.systemui.common.settings.search.SettingsSearchProxyManager;
import com.oplus.systemui.edgepanel.EdgePanelSettingsValueProxy;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AffordanceDailyStatisticProxy;
import com.oplus.systemui.keyguard.wallpaper.pictorial.buried.PictorialBuriedPointPorxy;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarDailyStatisticProxy;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplus.systemui.opthreekey.widget.StealthModeDailyStatisticProxy;
import com.oplus.systemui.qs.mydevice.MyDeviceSpaceDailyStatisticProxy;
import com.oplus.systemui.qs.utils.QsSeparateDailyStatisticProxy;
import com.oplus.systemui.statusbar.proxy.StatusBarSettingsValueProxy;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.settingsvalue.SettingsValueProxyManager;
import com.oplusos.systemui.common.statistic.DailyStatisticProxyManager;
import com.oplusos.systemui.qs.util.QsDailyStatisticProxy;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemUIProxyConfig {
    private final QSHost qsHost;

    public SystemUIProxyConfig(QSHost qSHost) {
        this.qsHost = qSHost;
    }

    public final void initConfig() {
        SettingsFeatureProxyManager companion = SettingsFeatureProxyManager.Companion.getInstance();
        ArrayList<AbsSettingsFeatureProxy> arrayList = new ArrayList<>();
        QuickLaunchSettingsFeatureProxy quickLaunchSettingsFeatureProxy = new QuickLaunchSettingsFeatureProxy();
        quickLaunchSettingsFeatureProxy.TAG = "QuickLaunchSettingsFeatureProxy";
        arrayList.add(quickLaunchSettingsFeatureProxy);
        companion.init(arrayList);
        SettingsValueProxyManager companion2 = SettingsValueProxyManager.Companion.getInstance();
        ArraySet arraySet = new ArraySet(0);
        arraySet.add(new CommonSettingsValueProxy());
        arraySet.add(new NavBarSettingsValueProxy());
        arraySet.add(new EdgePanelSettingsValueProxy());
        arraySet.add(new StatusBarSettingsValueProxy());
        companion2.init(arraySet);
        SettingsSearchProxyManager.Companion.getInstance().init(new ArrayList<>());
        DailyStatisticProxyManager companion3 = DailyStatisticProxyManager.Companion.getInstance();
        ArraySet arraySet2 = new ArraySet(0);
        arraySet2.add(new AodDailyStatisticProxy());
        arraySet2.add(new NavBarDailyStatisticProxy());
        arraySet2.add(new QsDailyStatisticProxy());
        arraySet2.add(new QsSeparateDailyStatisticProxy(this.qsHost));
        KeyguardFeatureOption.INSTANCE.getClass();
        if (KeyguardFeatureOption.isSupportOtherPictorial) {
            arraySet2.add(new PictorialBuriedPointPorxy());
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isExpRegion()) {
            arraySet2.add(new AffordanceDailyStatisticProxy());
        }
        if (FeatureOption.isSupportMyDevice()) {
            arraySet2.add(new MyDeviceSpaceDailyStatisticProxy());
        }
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isSupportsStealthMode()) {
            arraySet2.add(new StealthModeDailyStatisticProxy());
        }
        companion3.init(arraySet2);
    }
}
