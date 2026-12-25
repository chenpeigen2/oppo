package com.oplus.systemui.notification.clearall;

import android.content.res.Resources;
import com.oplus.systemui.notification.color.MaterialColorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ClearAllController$materialColorChangeCallback$2$1 implements MaterialColorManager.MaterialColorChangeCallback {
    public /* synthetic */ ClearAllController this$0;

    @Override // com.oplus.systemui.notification.color.MaterialColorManager.MaterialColorChangeCallback
    public final void onMaterialColorChanged() throws Resources.NotFoundException {
        ClearAllController clearAllController = this.this$0;
        Integer num = clearAllController.statusBarState;
        if (num != null && num.intValue() == 0) {
            ClearAllController.updatePlatformBlurDrawable$default(clearAllController);
        }
    }
}
