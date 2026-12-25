package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.android.systemui.R;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AmapTaxiQuickFunction extends AbsQuickFunction {
    public static final Companion Companion = new Companion();
    private static final String DEEPLINK = "amapuri://drive/takeTaxi?sourceApplication=oppokjtaxi";
    public static final String QUICK_FUNCTION_FAKE_CLASSNAME = "qf.fake.className.fp_ql_setting_amap_taxi";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AmapTaxiQuickFunction(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Intent getHandleStartIntent() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(DEEPLINK));
        intent.setPackage(ConfigurationManager.PACKAGENAME_MINIMAP);
        intent.addFlags(270532608);
        return intent;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public ComponentName getQFComponentName() {
        return new ComponentName(ConfigurationManager.PACKAGENAME_MINIMAP, QUICK_FUNCTION_FAKE_CLASSNAME);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQFIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getUxIconDrawable(getQFPkgName(), R.drawable.fp_ql_setting_ali_traffic, false);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFPkgName() {
        return ConfigurationManager.PACKAGENAME_MINIMAP;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFTitle() {
        Context mContext = getMContext();
        if (mContext != null) {
            return mContext.getString(R.string.fingerprint_ql_amap_taxi_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQkFAppIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getAppIcon(ConfigurationManager.PACKAGENAME_MINIMAP);
    }
}
