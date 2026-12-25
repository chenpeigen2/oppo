package com.oplus.zoom.pointerhandler;

import com.oplus.physicsengine.engine.AttachmentBehavior;
import com.oplus.physicsengine.engine.ConstraintBehavior;
import com.oplus.physicsengine.engine.FlingBehavior;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomPhysicalDragManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConstraintBehavior f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ConstraintBehavior constraintBehavior = this.f$0;
        switch (i) {
            case 0:
                ((FlingBehavior) constraintBehavior).start();
                break;
            default:
                ((AttachmentBehavior) constraintBehavior).start();
                break;
        }
    }
}
