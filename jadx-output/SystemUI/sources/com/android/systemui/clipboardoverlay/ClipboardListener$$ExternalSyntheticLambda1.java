package com.android.systemui.clipboardoverlay;

import android.content.ClipData;
import android.content.res.Resources;
import android.widget.Toast;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardListener;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardListener$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardListener f$0;
    public /* synthetic */ ClipData f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ ClipboardListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                ClipboardListener clipboardListener = this.f$0;
                ClipData clipData = this.f$1;
                String str = this.f$2;
                Set set = ClipboardListener.ALLOWED_PACKAGES;
                if (clipData == null) {
                    i = 0;
                } else if (clipData.getDescription().getClassificationStatus() == 3) {
                    i = 1 ^ (clipboardListener.mClipboardToast.mCopiedToast != null ? 1 : 0);
                }
                if (i != 0) {
                    clipboardListener.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_TOAST_SHOWN, 0, str);
                    ClipboardToast clipboardToast = clipboardListener.mClipboardToast;
                    Toast toast = clipboardToast.mCopiedToast;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(clipboardToast.mContext, R.string.clipboard_overlay_text_copied, 0);
                    clipboardToast.mCopiedToast = toastMakeText;
                    toastMakeText.addCallback(clipboardToast);
                    clipboardToast.mCopiedToast.show();
                    break;
                }
                break;
            default:
                ClipboardListener clipboardListener2 = this.f$0;
                String str2 = this.f$2;
                ClipData clipData2 = this.f$1;
                if (clipboardListener2.mClipboardOverlay == null) {
                    clipboardListener2.mClipboardOverlay = (ClipboardListener.ClipboardOverlay) clipboardListener2.mOverlayProvider.get();
                    clipboardListener2.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_ENTERED, 0, str2);
                } else {
                    clipboardListener2.mUiEventLogger.log(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_UPDATED, 0, str2);
                }
                ((ClipboardOverlayController) clipboardListener2.mClipboardOverlay).setClipData(clipData2, str2);
                ClipboardListener.ClipboardOverlay clipboardOverlay = clipboardListener2.mClipboardOverlay;
                ClipboardListener$$ExternalSyntheticLambda0 clipboardListener$$ExternalSyntheticLambda0 = new ClipboardListener$$ExternalSyntheticLambda0(i);
                clipboardListener$$ExternalSyntheticLambda0.f$0 = clipboardListener2;
                VarHandle.storeStoreFence();
                clipboardOverlay.setOnSessionCompleteListener(clipboardListener$$ExternalSyntheticLambda0);
                break;
        }
    }
}
