package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RecyclerViewDragHelper$dragRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecyclerViewDragHelper this$0;

    public /* synthetic */ RecyclerViewDragHelper$dragRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.moveIfDragWaitingEnough(false);
                break;
            case 1:
                this.this$0.onDropRunnable.run();
                break;
            default:
                this.this$0.doOnDrop();
                break;
        }
    }
}
