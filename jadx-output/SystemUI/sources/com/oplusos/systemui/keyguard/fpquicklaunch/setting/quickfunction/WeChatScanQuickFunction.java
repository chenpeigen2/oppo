package com.oplusos.systemui.keyguard.fpquicklaunch.setting.quickfunction;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WeChatScanQuickFunction extends AbsQuickFunction {
    public static final Companion Companion = new Companion();
    public static final String QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN = "qf.fake.className.fp_ql_setting_wechat_scan";
    private static final String WECHAT_EXTRA_KEY = "LauncherUI.From.Scaner.Shortcut";
    private static final String WECHAT_SCAN_ACTION = "com.tencent.mm.action.BIZSHORTCUT";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public WeChatScanQuickFunction(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Intent getHandleStartIntent() {
        Intent intent = new Intent();
        intent.setAction(WECHAT_SCAN_ACTION);
        intent.addFlags(335544320);
        intent.putExtra(WECHAT_EXTRA_KEY, true);
        return intent;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public ComponentName getQFComponentName() {
        return new ComponentName("com.tencent.mm", QUICK_FUNCTION_FAKE_CLASSNAME_WECHAT_SCAN);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQFIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getUxIconDrawable(getQFPkgName(), R.drawable.fp_ql_setting_wechat_scan, false);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFPkgName() {
        return "com.tencent.mm";
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFTitle() {
        Context mContext = getMContext();
        if (mContext != null) {
            return mContext.getString(R.string.fingerprint_ql_wechat_scan_title);
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQkFAppIcon() {
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        return companion.getInstance(mContext).getAppIcon("com.tencent.mm");
    }
}
