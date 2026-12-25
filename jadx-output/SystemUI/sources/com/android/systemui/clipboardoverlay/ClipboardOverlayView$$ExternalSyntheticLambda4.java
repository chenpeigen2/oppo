package com.android.systemui.clipboardoverlay;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayView$$ExternalSyntheticLambda4 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayView f$0;
    public /* synthetic */ ClipboardOverlayView.ClipboardOverlayCallbacks f$1;

    public /* synthetic */ ClipboardOverlayView$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ClipboardOverlayView clipboardOverlayView = this.f$0;
                ClipboardOverlayView.ClipboardOverlayCallbacks clipboardOverlayCallbacks = this.f$1;
                int i = ClipboardOverlayView.$r8$clinit;
                ClipboardOverlayController clipboardOverlayController = (ClipboardOverlayController) clipboardOverlayCallbacks;
                clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_REMOTE_COPY_TAPPED, clipboardOverlayController.mIntentCreator.getRemoteCopyIntent(clipboardOverlayController.mClipboardModel.getClipData(), clipboardOverlayController.mContext));
                ClipboardOverlayUtils.getClipboardOverlayControllerEx().setClickableFalse(clipboardOverlayView.mRemoteCopyChip);
                break;
            default:
                ClipboardOverlayView clipboardOverlayView2 = this.f$0;
                ClipboardOverlayView.ClipboardOverlayCallbacks clipboardOverlayCallbacks2 = this.f$1;
                int i2 = ClipboardOverlayView.$r8$clinit;
                ClipboardOverlayController clipboardOverlayController2 = (ClipboardOverlayController) clipboardOverlayCallbacks2;
                IntentCreator intentCreator = clipboardOverlayController2.mIntentCreator;
                int iOrdinal = clipboardOverlayController2.mClipboardModel.getType().ordinal();
                if (iOrdinal != 0) {
                    ClipboardModel clipboardModel = clipboardOverlayController2.mClipboardModel;
                    if (iOrdinal != 1) {
                        Log.w("ClipboardOverlayCtrlr", "Got preview tapped callback for non-editable type " + clipboardModel.getType());
                    } else {
                        Uri uri = clipboardModel.getUri();
                        Context context = clipboardOverlayController2.mContext;
                        ClipboardOverlayController$$ExternalSyntheticLambda5 clipboardOverlayController$$ExternalSyntheticLambda5 = new ClipboardOverlayController$$ExternalSyntheticLambda5(0);
                        clipboardOverlayController$$ExternalSyntheticLambda5.f$0 = clipboardOverlayController2;
                        VarHandle.storeStoreFence();
                        intentCreator.getImageEditIntentAsync(uri, context, clipboardOverlayController$$ExternalSyntheticLambda5);
                    }
                } else {
                    clipboardOverlayController2.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_EDIT_TAPPED, intentCreator.getTextEditorIntent(clipboardOverlayController2.mContext));
                }
                ClipboardOverlayUtils.getClipboardOverlayControllerEx().setClickableFalse(clipboardOverlayView2.mClipboardPreview);
                break;
        }
    }
}
