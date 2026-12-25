package com.oplus.systemui.qs.helper;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.text.TextUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.utils.OplusSwitchUserUtilEx;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.tile.QSTileHostHelperEx;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplus.systemui.qs.tiles.RingerModeTile;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import com.oplus.systemui.qs.tiles.VibrationModeTile;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class QSTileHostHelper extends QSTileHostHelperEx {
    public static final int FIRST_API_LEVEL = SystemProperties.getInt(OplusWakeUpController.PROP_FIRST_API_LEVEL, -1);
    public Context mContext;
    public QSHost mHost;
    public HashMap mTileMappingList;
    public HashMap mUpgradingMap;

    private List<String> getDfltUnsupportedTileString() {
        ArrayList arrayList = new ArrayList();
        VolumeFeatureOption.INSTANCE.getClass();
        if (VolumeFeatureOption.isSupportsStealthMode()) {
            arrayList.add(RingerModeTile.TILE_SPEC);
        } else {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isOplusAlertSlider()) {
                arrayList.add(RingerModeTile.TILE_SPEC);
                arrayList.add(VibrationModeTile.TILE_SPEC);
            } else {
                arrayList.add(VibrationModeTile.TILE_SPEC);
            }
        }
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isPowerSaveCustomTileSupport) {
            arrayList.add("battery");
        } else {
            arrayList.add("custom(com.oplus.battery/com.oplus.powermanager.powersave.PowerSaveTileService)");
        }
        ScreenRecorderTile.Companion.getClass();
        if (ScreenRecorderTile.Companion.useSysRecordTile()) {
            arrayList.add("custom(com.oplus.screenrecorder/.floatwindow.services.QuickPanelService)");
            return arrayList;
        }
        arrayList.add(ScreenRecorderTile.TILE_SPEC);
        return arrayList;
    }

    public static boolean isComponentAvailable(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        try {
            OplusSwitchUserUtilEx oplusSwitchUserUtil = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil();
            int targetUserId = oplusSwitchUserUtil.isMultiUserBeginSwitch() ? oplusSwitchUserUtil.getTargetUserId() : KeyguardUpdateMonitor.getCurrentUser();
            ServiceInfo serviceInfo = context.createContextAsUser(UserHandle.of(targetUserId), 0).getPackageManager().getServiceInfo(componentName, 786432);
            if (serviceInfo == null) {
                LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "Can't find component " + componentName + " id=" + targetUserId);
            }
            return serviceInfo != null;
        } catch (Exception unused) {
            LogUtil.w(LogUtil.TAG_QS, "QSTileHostHelper", "Can't find component " + componentName);
            return false;
        }
    }

    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    public final void checkDefaultCustomTileAvailable() {
        QSTileHostHelper$$ExternalSyntheticLambda0 qSTileHostHelper$$ExternalSyntheticLambda0 = new QSTileHostHelper$$ExternalSyntheticLambda0();
        qSTileHostHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AsyncTask.execute(qSTileHostHelper$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0196 A[PHI: r6
  0x0196: PHI (r6v7 boolean) = (r6v5 boolean), (r6v4 boolean) binds: [B:91:0x01a9, B:84:0x0193] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean filterSpecs(java.util.List r11) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.helper.QSTileHostHelper.filterSpecs(java.util.List):boolean");
    }

    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    public final List getDefaultTileSpecs(Context context) throws Resources.NotFoundException {
        String string;
        Resources resources = context.getResources();
        QSFeatureOption.INSTANCE.getClass();
        if (QSFeatureOption.isApplyLightOSQsTile) {
            LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "getDefaultTileSpecs isApplyLightOSQsTile");
            string = resources.getString(R.string.quick_settings_tiles_light_os_default);
        } else {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isTablet5G()) {
                LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "getDefaultTileSpecs isTablet5G");
                string = resources.getString(R.string.quick_settings_tiles_default_tablet);
            } else if (FeatureOption.isTabletWifi()) {
                LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "getDefaultTileSpecs isTabletWifi");
                string = resources.getString(R.string.quick_settings_tiles_default_tablet_wifi);
            } else {
                LogUtil.i(LogUtil.TAG_QS, "QSTileHostHelper", "getDefaultTileSpecs default");
                string = resources.getString(R.string.quick_settings_tiles_default);
            }
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(string.split(",")));
        Iterator<String> it = getDfltUnsupportedTileString().iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        return arrayList;
    }

    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    public final String getDefaultTileString(Context context) {
        return TextUtils.join(",", getDefaultTileSpecs(context));
    }

    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    public final List getExtraTileSpecs(Context context) {
        ArrayList arrayList = new ArrayList(Arrays.asList(context.getString(R.string.quick_settings_tiles_extra).split(",")));
        Iterator<String> it = getDfltUnsupportedTileString().iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        return arrayList;
    }

    @Override // com.android.systemui.qs.tile.QSTileHostHelperEx
    public final List getStockTileSpecs(Context context) {
        ArrayList arrayList = new ArrayList(Arrays.asList(context.getString(R.string.quick_settings_tiles_stock).split(",")));
        Iterator<String> it = getDfltUnsupportedTileString().iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        return arrayList;
    }
}
