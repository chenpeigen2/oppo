package com.oplus.systemui.media.output;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.media.output.data.OutputAudioSharingInteractor;
import com.oplus.systemui.media.output.page.IOplusPage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusMediaOutputPage implements IOplusPage {
    private final OutputAudioSharingInteractor audioSharingInteractor;
    private final Context context;
    private final OplusMediaOutputPageController pageManager;

    public OplusMediaOutputPage(Context context, OplusMediaOutputPageController oplusMediaOutputPageController, OutputAudioSharingInteractor outputAudioSharingInteractor) {
        this.context = context;
        this.pageManager = oplusMediaOutputPageController;
        this.audioSharingInteractor = outputAudioSharingInteractor;
    }

    public final OutputAudioSharingInteractor getAudioSharingInteractor() {
        return this.audioSharingInteractor;
    }

    public final Context getContext() {
        return this.context;
    }

    public final OplusMediaOutputPageController getPageManager() {
        return this.pageManager;
    }

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public abstract /* synthetic */ View getView();

    @Override // com.oplus.systemui.media.output.page.IOplusPage
    public void onBack() {
    }
}
