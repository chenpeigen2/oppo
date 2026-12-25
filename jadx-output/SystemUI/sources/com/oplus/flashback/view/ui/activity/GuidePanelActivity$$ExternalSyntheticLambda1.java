package com.oplus.flashback.view.ui.activity;

import android.widget.PopupWindow;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GuidePanelActivity$$ExternalSyntheticLambda1 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GuidePanelActivity f$0;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i = this.$r8$classId;
        GuidePanelActivity guidePanelActivity = this.f$0;
        switch (i) {
            case 0:
                GuidePanelActivity.Companion companion = GuidePanelActivity.Companion;
                guidePanelActivity.finish();
                break;
            default:
                GuidePanelActivity.Companion companion2 = GuidePanelActivity.Companion;
                guidePanelActivity.finish();
                break;
        }
    }
}
