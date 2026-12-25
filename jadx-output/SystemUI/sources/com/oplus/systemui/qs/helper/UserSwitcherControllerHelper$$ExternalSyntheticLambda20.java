package com.oplus.systemui.qs.helper;

import android.content.Context;
import android.widget.Toast;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class UserSwitcherControllerHelper$$ExternalSyntheticLambda20 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Context context = this.f$0;
        switch (i) {
            case 0:
                Toast.makeText(context, context.getString(R.string.user_switch_failed), 0).show();
                break;
            default:
                Toast.makeText(context, context.getString(R.string.user_confirm_access_guest_info_create_error), 0).show();
                break;
        }
    }
}
