package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyItemController;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PrivacyItemController$update$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrivacyItemController this$0;

    public /* synthetic */ PrivacyItemController$update$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateListAndNotifyChanges.run();
                break;
            case 1:
                PrivacyItemController.access$setListeningState(this.this$0);
                break;
            default:
                List<PrivacyItem> privacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = this.this$0.getPrivacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
                Iterator it = this.this$0.callbacks.iterator();
                while (it.hasNext()) {
                    PrivacyItemController.Callback callback = (PrivacyItemController.Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        callback.onPrivacyItemsChanged(privacyList$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
                    }
                }
                break;
        }
    }
}
