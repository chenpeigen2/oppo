package com.android.systemui.clipboardoverlay;

import android.content.Intent;
import android.view.View;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda3 implements View.OnClickListener {
    public /* synthetic */ ClipboardOverlayView.ClipboardOverlayCallbacks f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ClipboardOverlayView.ClipboardOverlayCallbacks clipboardOverlayCallbacks = this.f$0;
        int i = ClipboardOverlayView.$r8$clinit;
        ClipboardOverlayController clipboardOverlayController = (ClipboardOverlayController) clipboardOverlayCallbacks;
        Intent shareIntent = clipboardOverlayController.mIntentCreator.getShareIntent(clipboardOverlayController.mClipboardModel.getClipData(), clipboardOverlayController.mContext);
        int iOrdinal = clipboardOverlayController.mClipboardModel.getType().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                clipboardOverlayController.finishWithSharedTransition(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHARE_TAPPED, shareIntent);
                return;
            } else if (iOrdinal != 2) {
                return;
            }
        }
        clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_SHARE_TAPPED, shareIntent);
    }
}
