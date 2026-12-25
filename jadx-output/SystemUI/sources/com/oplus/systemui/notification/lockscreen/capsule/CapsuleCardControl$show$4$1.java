package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.statusbar.notification.customcard.OplusCustomRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleCardControl$show$4$1 implements Runnable {
    public /* synthetic */ boolean $animate;
    public /* synthetic */ OplusCustomRow $stackView;
    public /* synthetic */ CapsuleItemView $view;
    public /* synthetic */ CapsuleCardControl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((NotificationCapsuleContainerControllerImpl) this.this$0.capsuleContainerController.get()).generateImmersiveAnimation(this.$view, this.$stackView, this.$animate, false);
    }
}
