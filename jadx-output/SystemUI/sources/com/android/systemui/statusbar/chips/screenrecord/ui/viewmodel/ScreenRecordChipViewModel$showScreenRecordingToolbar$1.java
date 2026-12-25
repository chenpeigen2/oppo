package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiParameters;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenRecordChipViewModel$showScreenRecordingToolbar$1 implements Runnable {
    public /* synthetic */ ScreenRecordChipViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.screenCaptureUiInteractor.show(new ScreenCaptureUiParameters.Record((ScreenCaptureUiParameters.Record.LargeScreenCaptureUiParameters) null), null);
    }
}
