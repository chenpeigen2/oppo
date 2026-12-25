package com.oplus.flashback.view.ui.activity;

import android.content.Intent;
import android.view.View;
import com.oplus.flashback.settings.MainSettingsActivity;
import com.oplus.flashback.view.ui.activity.GuidePanelActivity;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GuidePanelActivity$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GuidePanelActivity f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        GuidePanelActivity guidePanelActivity = this.f$0;
        switch (i) {
            case 0:
                GuidePanelActivity.Companion companion = GuidePanelActivity.Companion;
                Intent intent = new Intent(guidePanelActivity, (Class<?>) MainSettingsActivity.class);
                intent.addFlags(1342177280);
                guidePanelActivity.startActivity(intent);
                guidePanelActivity.finish();
                break;
            default:
                GuidePanelActivity.Companion companion2 = GuidePanelActivity.Companion;
                guidePanelActivity.hideGuide();
                break;
        }
    }
}
