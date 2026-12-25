package com.android.wm.shell.compatui.letterbox;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LetterboxUtilsKt {
    public static final LetterboxController append(final LetterboxController letterboxController, final LetterboxController letterboxController2) {
        return new LetterboxController() { // from class: com.android.wm.shell.compatui.letterbox.LetterboxUtilsKt.append.1
            @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
            public void createLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken) {
                letterboxController.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
                letterboxController2.createLetterboxSurface(letterboxKey, transaction, surfaceControl, windowContainerToken);
            }

            @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
            public void destroyLetterboxSurface(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction) {
                letterboxController.destroyLetterboxSurface(letterboxKey, transaction);
                letterboxController2.destroyLetterboxSurface(letterboxKey, transaction);
            }

            @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
            public void dump() {
                letterboxController.dump();
                letterboxController2.dump();
            }

            @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
            public void updateLetterboxSurfaceBounds(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, Rect rect, Rect rect2) {
                letterboxController.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
                letterboxController2.updateLetterboxSurfaceBounds(letterboxKey, transaction, rect, rect2);
            }

            @Override // com.android.wm.shell.compatui.letterbox.LetterboxController
            public void updateLetterboxSurfaceVisibility(LetterboxKey letterboxKey, SurfaceControl.Transaction transaction, boolean z) {
                letterboxController.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
                letterboxController2.updateLetterboxSurfaceVisibility(letterboxKey, transaction, z);
            }
        };
    }
}
