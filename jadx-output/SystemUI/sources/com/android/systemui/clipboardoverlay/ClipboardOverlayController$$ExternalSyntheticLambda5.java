package com.android.systemui.clipboardoverlay;

import android.app.RemoteAction;
import android.content.Intent;
import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda5 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        switch (i) {
            case 0:
                clipboardOverlayController.finishWithSharedTransition(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EDIT_TAPPED, (Intent) obj);
                break;
            default:
                ClipboardOverlayController.ClipboardLogger clipboardLogger = clipboardOverlayController.mClipboardLogger;
                clipboardLogger.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_ACTION_SHOWN, 0, clipboardLogger.mClipSource);
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
                ClipboardOverlayController$$ExternalSyntheticLambda9 clipboardOverlayController$$ExternalSyntheticLambda9 = new ClipboardOverlayController$$ExternalSyntheticLambda9(1);
                clipboardOverlayController$$ExternalSyntheticLambda9.f$0 = clipboardOverlayController;
                clipboardOverlayController$$ExternalSyntheticLambda9.f$1 = (RemoteAction) obj;
                VarHandle.storeStoreFence();
                clipboardOverlayView.post(clipboardOverlayController$$ExternalSyntheticLambda9);
                break;
        }
    }
}
