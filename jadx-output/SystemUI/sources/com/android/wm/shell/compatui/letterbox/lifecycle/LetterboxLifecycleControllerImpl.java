package com.android.wm.shell.compatui.letterbox.lifecycle;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.compatui.letterbox.LetterboxController;
import com.android.wm.shell.compatui.letterbox.LetterboxControllerStrategy;
import com.android.wm.shell.compatui.letterbox.LetterboxKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxLifecycleControllerImpl implements LetterboxLifecycleController {
    private final LetterboxController letterboxController;
    private final LetterboxControllerStrategy letterboxModeStrategy;

    public LetterboxLifecycleControllerImpl(LetterboxController letterboxController, LetterboxControllerStrategy letterboxControllerStrategy) {
        this.letterboxController = letterboxController;
        this.letterboxModeStrategy = letterboxControllerStrategy;
    }

    @Override // com.android.wm.shell.compatui.letterbox.lifecycle.LetterboxLifecycleController
    public void onLetterboxLifecycleEvent(LetterboxLifecycleEvent letterboxLifecycleEvent, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        Rect letterboxBounds;
        SurfaceControl taskLeash;
        LetterboxKey letterboxKey = LetterboxLifecycleEventKt.letterboxKey(letterboxLifecycleEvent);
        Rect letterboxBounds2 = letterboxLifecycleEvent.getLetterboxBounds();
        boolean z = false;
        if (letterboxBounds2 != null && !letterboxBounds2.isEmpty()) {
            z = true;
        }
        LetterboxController letterboxController = this.letterboxController;
        if (z && (taskLeash = letterboxLifecycleEvent.getTaskLeash()) != null) {
            this.letterboxModeStrategy.configureLetterboxMode(letterboxLifecycleEvent);
            letterboxController.createLetterboxSurface(letterboxKey, transaction, taskLeash, letterboxLifecycleEvent.getContainerToken());
        }
        letterboxController.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
        if (!z || (letterboxBounds = letterboxLifecycleEvent.getLetterboxBounds()) == null) {
            return;
        }
        letterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction, letterboxLifecycleEvent.getTaskBounds(), letterboxBounds);
    }
}
