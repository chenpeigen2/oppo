package com.android.systemui.temporarydisplay;

import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TemporaryViewDisplayController$updateTimeout$cancelViewTimeout$1 implements Runnable {
    public /* synthetic */ TemporaryViewDisplayController.DisplayInfo $displayInfo;
    public /* synthetic */ TemporaryViewDisplayController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.removeView(this.$displayInfo.getInfo().getId(), "TIMEOUT");
    }
}
