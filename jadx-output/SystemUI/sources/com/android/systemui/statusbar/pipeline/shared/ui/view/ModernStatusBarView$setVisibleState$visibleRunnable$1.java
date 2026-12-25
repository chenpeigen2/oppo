package com.android.systemui.statusbar.pipeline.shared.ui.view;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ModernStatusBarView$setVisibleState$visibleRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ModernStatusBarView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onVisibilityStateChanged(0);
                break;
            default:
                this.this$0.getBinding$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().onVisibilityStateChanged(2);
                break;
        }
    }
}
