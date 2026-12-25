package com.android.systemui.media.controls.ui.viewmodel;

import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda2;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeekBarViewModel$_data$1 implements Runnable {
    public /* synthetic */ SeekBarViewModel.Progress $value;
    public /* synthetic */ SeekBarViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence charSequenceAccess$formatTimeContentDescription;
        CharSequence charSequenceAccess$formatTimeContentDescription2 = SeekBarViewModel.access$formatTimeContentDescription(this.this$0, this.$value.getDuration());
        Integer elapsedTime = this.$value.getElapsedTime();
        if (elapsedTime == null || (charSequenceAccess$formatTimeContentDescription = SeekBarViewModel.access$formatTimeContentDescription(this.this$0, elapsedTime.intValue())) == null) {
            charSequenceAccess$formatTimeContentDescription = "";
        }
        SeekBarViewModel.ContentDescriptionListener contentDescriptionListener = this.this$0.contentDescriptionListener;
        if (contentDescriptionListener != null) {
            ((MediaControlPanel$$ExternalSyntheticLambda2) contentDescriptionListener).onContentDescriptionChanged(charSequenceAccess$formatTimeContentDescription, charSequenceAccess$formatTimeContentDescription2);
        }
    }
}
