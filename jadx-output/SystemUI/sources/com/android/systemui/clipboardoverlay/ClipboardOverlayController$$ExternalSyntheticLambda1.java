package com.android.systemui.clipboardoverlay;

import com.android.systemui.clipboardoverlay.ClipboardOverlayController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ClipboardOverlayController f$0;

    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        switch (i) {
            case 0:
                clipboardOverlayController.mClipboardLogger.logSessionComplete(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_DISMISSED_OTHER);
                clipboardOverlayController.hideImmediate();
                break;
            case 1:
                clipboardOverlayController.mClipboardModel.getType();
                clipboardOverlayController.animateIn().addListener(new ClipboardOverlayController.AnonymousClass5());
                break;
            case 2:
                clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_ACTION_TAPPED, null);
                break;
            case 3:
                ClipboardOverlayWindow clipboardOverlayWindow = clipboardOverlayController.mWindow;
                ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
                clipboardOverlayWindow.setContentView(clipboardOverlayView);
                LogUtil.i(LogUtil.TAG_COMMON, "ClipboardOverlayCtrlr", "view add to window insets");
                clipboardOverlayView.setInsets(clipboardOverlayWindow.getWindowInsets(), clipboardOverlayController.mContext.getResources().getConfiguration().orientation);
                break;
            case 4:
                clipboardOverlayController.finish(ClipboardOverlayEvent.CLIPBOARD_OVERLAY_TIMED_OUT, null);
                break;
            default:
                clipboardOverlayController.hideImmediate();
                break;
        }
    }
}
