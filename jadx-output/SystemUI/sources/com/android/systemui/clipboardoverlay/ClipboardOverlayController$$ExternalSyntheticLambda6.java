package com.android.systemui.clipboardoverlay;

import android.graphics.Bitmap;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ClipboardOverlayController$$ExternalSyntheticLambda6 implements Consumer {
    public /* synthetic */ ClipboardOverlayController f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ClipboardOverlayController clipboardOverlayController = this.f$0;
        Runnable runnable = this.f$1;
        ClipboardOverlayView clipboardOverlayView = clipboardOverlayController.mView;
        ClipboardOverlayController$$ExternalSyntheticLambda8 clipboardOverlayController$$ExternalSyntheticLambda8 = new ClipboardOverlayController$$ExternalSyntheticLambda8();
        clipboardOverlayController$$ExternalSyntheticLambda8.f$0 = clipboardOverlayController;
        clipboardOverlayController$$ExternalSyntheticLambda8.f$1 = (Bitmap) obj;
        clipboardOverlayController$$ExternalSyntheticLambda8.f$2 = runnable;
        VarHandle.storeStoreFence();
        clipboardOverlayView.post(clipboardOverlayController$$ExternalSyntheticLambda8);
    }
}
