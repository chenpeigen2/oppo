package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.content.DialogInterface;
import android.content.Intent;
import com.android.systemui.R;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.oplus.compatui.FantasyWindowDBConstants;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity.FpQLSettingsActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSettingsActivity$showLockSetDialog$1 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FpQLSettingsActivity this$0;

    public /* synthetic */ FpQLSettingsActivity$showLockSetDialog$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$r8$classId) {
            case 0:
                FpQLSettingsActivity fpQLSettingsActivity = this.this$0;
                FpQLSettingsActivity.Companion companion = FpQLSettingsActivity.Companion;
                try {
                    Intent intent = new Intent("oplus.intent.action.settings.FINGERPRINT");
                    intent.setPackage(FantasyWindowDBConstants.PACKAGE_NAME_SETTINGS);
                    intent.putExtra("param_setup_finger", true);
                    intent.putExtra("biometric_type", "fingerprint");
                    intent.putExtra("return_host", true);
                    if (OplusMultiUserManager.getInstance().isMultiSystemUserId(OsBinderCacheUtils.getCurrentUserId())) {
                        intent.putExtra("enroll_multi_system_finger", true);
                    }
                    fpQLSettingsActivity.startActivityForResult(intent, 11);
                    fpQLSettingsActivity.overridePendingTransition(R.anim.fp_ql_push_up_enter, R.anim.fp_ql_zoom_fade_exit);
                    break;
                } catch (Exception unused) {
                    return;
                }
            default:
                FpQLSettingsActivity.access$goToEnableFpUnlock(this.this$0);
                break;
        }
    }
}
