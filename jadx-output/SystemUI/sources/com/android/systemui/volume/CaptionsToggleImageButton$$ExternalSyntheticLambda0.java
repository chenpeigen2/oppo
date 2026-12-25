package com.android.systemui.volume;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.android.systemui.volume.dialog.captions.ui.binder.VolumeDialogCaptionsButtonViewBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CaptionsToggleImageButton$$ExternalSyntheticLambda0 implements AccessibilityViewCommand {
    public /* synthetic */ CaptionsToggleImageButton f$0;

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
        CaptionsToggleImageButton captionsToggleImageButton = this.f$0;
        int i = CaptionsToggleImageButton.$r8$clinit;
        VolumeDialogCaptionsButtonViewBinder.AnonymousClass4 anonymousClass4 = captionsToggleImageButton.mConfirmedTapListener;
        if (anonymousClass4 == null) {
            return false;
        }
        anonymousClass4.this$0.viewModel.onButtonClicked();
        Events.writeEvent(21, new Object[0]);
        return true;
    }
}
