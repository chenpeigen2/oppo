package com.android.wm.shell.shared.bubbles;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DropTargetManager$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DropTargetManager f$0;

    public /* synthetic */ DropTargetManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DropTargetManager dropTargetManager = this.f$0;
        switch (i) {
            case 0:
                return DropTargetManager.onDragEnded$lambda$5(dropTargetManager);
            default:
                return DropTargetManager.onDragEnded$lambda$6(dropTargetManager);
        }
    }
}
