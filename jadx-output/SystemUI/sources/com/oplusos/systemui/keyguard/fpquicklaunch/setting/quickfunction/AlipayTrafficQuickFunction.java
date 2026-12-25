package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AlipayTrafficQuickFunction extends AbsQuickFunction {
    private static final String ALIPAY_TRAFFIC_DEEPLINK = "alipays://platformapi/startapp?appId=200011235&chInfo=ch_oppo_left&sceneCode=KF_DYW04&shareUserId=2088731036052261&partnerId=ch_oppo_left&pikshemo=YES";
    public static final Companion Companion = new Companion();
    public static final String QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN = "qf.fake.className.fp_ql_setting_alipay_traffic";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AlipayTrafficQuickFunction(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Intent getHandleStartIntent() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(ALIPAY_TRAFFIC_DEEPLINK));
        intent.setPackage(QuickLaunchData.ALIPAY_PACKAGE_NAME);
        intent.addFlags(270532608);
        return intent;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public ComponentName getQFComponentName() {
        return new ComponentName(QuickLaunchData.ALIPAY_PACKAGE_NAME, QUICK_FUNCTION_FAKE_CLASSNAME_ALIPAY_SCAN);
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
        return QuickLaunchData.ALIPAY_PACKAGE_NAME;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFTitle() {
        Context mContext = getMContext();
        if (mContext != null) {
            return mContext.getString(R.string.fingerprint_ql_alipay_by_car_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQkFAppIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getAppIcon(QuickLaunchData.ALIPAY_PACKAGE_NAME);
    }
}
