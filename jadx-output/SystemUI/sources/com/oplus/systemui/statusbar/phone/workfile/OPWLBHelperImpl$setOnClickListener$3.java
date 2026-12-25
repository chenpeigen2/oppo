package com.oplus.systemui.statusbar.phone.workfile;

import android.content.ContentValues;
import android.view.View;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OPWLBHelperImpl$setOnClickListener$3 implements View.OnClickListener {
    public /* synthetic */ int $mode;
    public /* synthetic */ String $packageName;
    public /* synthetic */ OPWLBHelperImpl this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        OplusTrackProxyUtil.onCommon(this.this$0.context, OPWLBHelperImpl.WLB_APPID, OPWLBHelperImpl.FRICTION_POPUP_WLB, OPWLBHelperImpl.FRICTION_POPUP_WLB_EV_001, OplusSmartlockController$mSmartLockCallback$1$$ExternalSyntheticOutline0.m(OPWLBHelperImpl.FRICTION_POPUP_ADD_TO_MODE, "1"));
        int i2 = this.$mode;
        OPWLBHelperImpl oPWLBHelperImpl = this.this$0;
        if (i2 == 3) {
            int currentMode = oPWLBHelperImpl.getCurrentMode();
            i = 1;
            if (currentMode == 1) {
                i = 2;
            }
        } else {
            oPWLBHelperImpl.getCurrentMode();
            i = 0;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("package_name", this.$packageName);
        contentValues.put("active_for", Integer.valueOf(i));
        this.this$0.context.getContentResolver().insert(OPWLBHelperImpl.APPLICATIONS_CONTENT_URI, contentValues);
        OPWLBHelperImpl oPWLBHelperImpl2 = this.this$0;
        oPWLBHelperImpl2.removeView(oPWLBHelperImpl2.mContainer);
    }
}
