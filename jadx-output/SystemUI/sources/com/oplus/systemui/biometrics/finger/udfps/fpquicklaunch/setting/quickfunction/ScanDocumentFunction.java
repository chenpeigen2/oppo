package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.android.systemui.R;
import com.oplus.base.ocrscanner.oseesdk.utils.Constants;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper;
import com.oplusos.systemui.common.feature.FeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ScanDocumentFunction extends AbsQuickFunction {
    public static final Companion Companion = new Companion();
    public static final String QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT = "qf.fake.className.fp_ql_setting_scan_document";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ScanDocumentFunction(Context context) {
        super(context);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Intent getHandleStartIntent() {
        Context mContext = getMContext();
        mContext.getClass();
        Intent intent = new Intent(mContext.getString(R.string.breeno_scan_document_action));
        Context mContext2 = getMContext();
        mContext2.getClass();
        intent.setPackage(mContext2.getString(R.string.breeno_scan_package));
        intent.addFlags(268468224);
        return intent;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFClassName() {
        return QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public ComponentName getQFComponentName() {
        Context mContext = getMContext();
        mContext.getClass();
        return new ComponentName(mContext.getString(R.string.breeno_scan_package), QUICK_FUNCTION_FAKE_CLASSNAME_SCAN_DOCUMENT);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQFIcon() {
        FeatureOption.INSTANCE.getClass();
        int i = FeatureOption.isExpRegion() ? R.drawable.fp_ql_setting_document_scan : R.drawable.fp_ql_new_setting_document_scan;
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        FpQLHelper companion2 = companion.getInstance(mContext);
        Context mContext2 = getMContext();
        mContext2.getClass();
        return companion2.getUxIconDrawable(companion.getInstance(mContext2).isOSeeBaseSupportButFullUninstalled() ? Constants.OSEE_BASE_PACKAGE_NAME : getQFPkgName(), i, false);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFPkgName() {
        Context mContext = getMContext();
        mContext.getClass();
        return mContext.getString(R.string.breeno_scan_package);
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public String getQFTitle() {
        FeatureOption.INSTANCE.getClass();
        int i = FeatureOption.isExpRegion() ? R.string.fingerprint_ql_scan_file_title : R.string.fingerprint_ql_new_scan_file_title;
        Context mContext = getMContext();
        if (mContext != null) {
            return mContext.getString(i);
        }
        return null;
    }

    @Override // com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.quickfunction.AbsQuickFunction
    public Drawable getQkFAppIcon() {
        String string;
        FpQLHelper.Companion companion = FpQLHelper.Companion;
        Context mContext = getMContext();
        mContext.getClass();
        FpQLHelper companion2 = companion.getInstance(mContext);
        Context mContext2 = getMContext();
        mContext2.getClass();
        if (companion.getInstance(mContext2).isOSeeBaseSupportButFullUninstalled()) {
            string = Constants.OSEE_BASE_PACKAGE_NAME;
        } else {
            Context mContext3 = getMContext();
            mContext3.getClass();
            string = mContext3.getString(R.string.breeno_scan_package);
            string.getClass();
        }
        return companion2.getAppIcon(string);
    }
}
