package com.android.systemui.media.taptotransfer.sender;

import com.android.systemui.temporarydisplay.TemporaryViewDisplayController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaTttSenderCoordinator$displayListener$1 implements TemporaryViewDisplayController.Listener {
    public /* synthetic */ MediaTttSenderCoordinator this$0;

    @Override // com.android.systemui.temporarydisplay.TemporaryViewDisplayController.Listener
    public final void onInfoPermanentlyRemoved(String str, String str2) {
        this.this$0.removeIdFromStore(str, str2);
    }
}
