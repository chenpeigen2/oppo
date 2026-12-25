package com.android.systemui.privacy;

import com.android.systemui.privacy.PrivacyConfig;
import com.android.systemui.privacy.PrivacyItemController;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PrivacyItemController$optionsCallback$1 implements PrivacyConfig.Callback {
    public /* synthetic */ PrivacyItemController this$0;

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagLocationChanged(boolean z) {
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
            PrivacyItemController.Callback callback = (PrivacyItemController.Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onFlagLocationChanged(z);
            }
        }
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMediaProjectionChanged() {
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
        }
    }

    @Override // com.android.systemui.privacy.PrivacyConfig.Callback
    public final void onFlagMicCameraChanged(boolean z) {
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
            PrivacyItemController.Callback callback = (PrivacyItemController.Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.onFlagMicCameraChanged(z);
            }
        }
    }
}
