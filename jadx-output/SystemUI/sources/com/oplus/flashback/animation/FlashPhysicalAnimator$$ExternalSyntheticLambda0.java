package com.oplus.flashback.animation;

import com.oplus.physicsengine.engine.AttachmentBehavior;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashPhysicalAnimator$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FlashPhysicalAnimator f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AttachmentBehavior attachmentBehavior = this.f$0.mAttachmentBehavior;
        if (attachmentBehavior == null) {
            attachmentBehavior = null;
        }
        attachmentBehavior.start();
    }
}
