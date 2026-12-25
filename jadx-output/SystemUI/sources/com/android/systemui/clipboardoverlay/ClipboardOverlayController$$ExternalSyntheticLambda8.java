package com.android.systemui.clipboardoverlay;

import android.graphics.Bitmap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda8 implements Runnable {
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Bitmap f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        Bitmap bitmap = this.f$1;
        Runnable runnable = this.f$2;
        ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
        if (bitmap == null) {
            clipboardOverlayView.showDefaultTextPreview();
        } else {
            clipboardOverlayView.showImagePreview(bitmap);
        }
        runnable.run();
    }
}
