package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda2 implements SeekBarViewModel.ScrubbingChangeListener, SeekBarViewModel.EnabledChangeListener, SeekBarViewModel.ContentDescriptionListener {
    public /* synthetic */ MediaControlPanel f$0;

    @Override // com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.ContentDescriptionListener
    public void onContentDescriptionChanged(CharSequence charSequence, CharSequence charSequence2) {
        MediaControlPanel mediaControlPanel = this.f$0;
        DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
        MediaControlPanel$$ExternalSyntheticLambda7 mediaControlPanel$$ExternalSyntheticLambda7 = new MediaControlPanel$$ExternalSyntheticLambda7(0);
        mediaControlPanel$$ExternalSyntheticLambda7.f$0 = mediaControlPanel;
        mediaControlPanel$$ExternalSyntheticLambda7.f$1 = charSequence;
        mediaControlPanel$$ExternalSyntheticLambda7.f$2 = charSequence2;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda7);
    }

    @Override // com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel.ScrubbingChangeListener
    public void onScrubbingChanged(boolean z) {
        this.f$0.setIsScrubbing(z);
    }
}
