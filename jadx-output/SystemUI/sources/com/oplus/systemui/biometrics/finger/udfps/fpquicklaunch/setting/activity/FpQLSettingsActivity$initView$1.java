package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.activity;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import com.android.systemui.R;
import com.coui.appcompat.couiswitch.COUISwitch;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FpQLSettingsActivity$initView$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FpQLSettingsActivity this$0;

    public /* synthetic */ FpQLSettingsActivity$initView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                FpQLSettingsActivity.access$startSelectActivity(this.this$0);
                break;
            default:
                COUISwitch cOUISwitch = this.this$0.mSwitch;
                if (cOUISwitch != null) {
                    FpQLSettingsActivity fpQLSettingsActivity = this.this$0;
                    if (!cOUISwitch.isChecked()) {
                        if (!fpQLSettingsActivity.checkMainUserToggleSecure()) {
                            Context context = fpQLSettingsActivity.mContext;
                            Context context2 = fpQLSettingsActivity.mContext;
                            Toast.makeText(context, context2 != null ? context2.getString(R.string.fingerprint_ql_subsystem_fp_not_enrolled) : null, 0).show();
                            break;
                        } else if (!fpQLSettingsActivity.checkToggleSecure()) {
                            FpQLSettingsActivity.access$showLockSetDialog(fpQLSettingsActivity, false);
                            break;
                        } else if (!fpQLSettingsActivity.checkToggleFpEnrolled()) {
                            FpQLSettingsActivity.access$showLockSetDialog(fpQLSettingsActivity, true);
                            break;
                        } else if (!fpQLSettingsActivity.checkToggleFpUnlockEnable()) {
                            FpQLSettingsActivity.access$showEnableFpUnlockDialog(fpQLSettingsActivity);
                            break;
                        }
                    }
                    fpQLSettingsActivity.toggleSwitchStatus(!cOUISwitch.isChecked());
                    break;
                }
                break;
        }
    }
}
