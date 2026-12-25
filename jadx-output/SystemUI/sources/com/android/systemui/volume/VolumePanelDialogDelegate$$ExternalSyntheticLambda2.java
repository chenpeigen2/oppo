package com.android.systemui.volume;

import android.content.Intent;
import android.view.View;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelDialogDelegate$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public /* synthetic */ VolumePanelDialogDelegate f$0;
    public /* synthetic */ SystemUIDialog f$1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        VolumePanelDialogDelegate volumePanelDialogDelegate = this.f$0;
        this.f$1.dismiss();
        Intent intent = new Intent("android.settings.SOUND_SETTINGS");
        intent.addFlags(268435456);
        volumePanelDialogDelegate.mActivityStarter.startActivity(intent, true);
    }
}
