package com.oplus.systemui.media.output;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSwitchingPage$createDialogView$3$2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

    public /* synthetic */ OplusMediaOutputSwitchingPage$createDialogView$3$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusMediaOutputSwitchingPage oplusMediaOutputSwitchingPage = this.this$0;
                OplusMediaOutputSwitchingPage.access$bindIconClickEvent(oplusMediaOutputSwitchingPage, oplusMediaOutputSwitchingPage.mediaData);
                break;
            case 1:
                this.this$0.mediaSwitchingController.tryToLaunchMissingPermissionsResolveIntent();
                break;
            default:
                this.this$0.getPageManager().addPage(new OplusMediaOutputDiscoverPage(this.this$0.getContext(), this.this$0.getPageManager(), this.this$0.getAudioSharingInteractor()));
                break;
        }
    }
}
