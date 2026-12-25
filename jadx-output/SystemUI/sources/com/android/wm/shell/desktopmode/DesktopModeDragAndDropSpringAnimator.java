package com.android.wm.shell.desktopmode;

import android.graphics.Rect;
import com.android.wm.shell.shared.animation.PhysicsAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopModeDragAndDropSpringAnimator extends DesktopModeDragAndDropAnimator {
    private final PhysicsAnimator<Rect> animator;

    public DesktopModeDragAndDropSpringAnimator(PhysicsAnimator<Rect> physicsAnimator) {
        this.animator = physicsAnimator;
    }

    public final PhysicsAnimator<Rect> getAnimator() {
        return this.animator;
    }

    @Override // com.android.wm.shell.desktopmode.DesktopModeDragAndDropAnimator
    public void start() {
        this.animator.start();
    }
}
