package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.notification.color.MaterialColorManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CapsuleBackgroundView$registerMaterialColorChangeCallback$1 implements MaterialColorManager.MaterialColorChangeCallback {
    public /* synthetic */ CapsuleBackgroundView this$0;

    @Override // com.oplus.systemui.notification.color.MaterialColorManager.MaterialColorChangeCallback
    public final void onMaterialColorChanged() {
        CapsuleBackgroundView capsuleBackgroundView = this.this$0;
        if (capsuleBackgroundView.isAttachedToWindow()) {
            capsuleBackgroundView.invalidate();
        }
    }
}
