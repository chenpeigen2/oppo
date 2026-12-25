package com.android.systemui.media.controls.ui.controller;

import android.media.session.MediaController;
import com.android.systemui.media.controls.shared.model.MediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                mediaControlPanel.mSeekBarObserver.updateContentDescription((CharSequence) this.f$1, (CharSequence) this.f$2);
                break;
            default:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                mediaControlPanel2.mSeekBarViewModel.updateController((MediaController) this.f$1, ((MediaData) this.f$2).getMediaDataEx().getLyricData());
                break;
        }
    }
}
