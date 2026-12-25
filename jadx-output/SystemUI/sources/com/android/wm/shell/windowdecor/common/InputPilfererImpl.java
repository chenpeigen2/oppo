package com.android.wm.shell.windowdecor.common;

import android.hardware.input.InputManager;
import android.os.IBinder;
import android.view.View;
import android.view.ViewRootImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InputPilfererImpl implements InputPilferer {
    private final InputManager inputManager;

    public InputPilfererImpl(InputManager inputManager) {
        this.inputManager = inputManager;
    }

    @Override // com.android.wm.shell.windowdecor.common.InputPilferer
    public void pilferPointers(View view) {
        IBinder inputToken;
        InputManager inputManager;
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        if (viewRootImpl == null || (inputToken = viewRootImpl.getInputToken()) == null || (inputManager = this.inputManager) == null) {
            return;
        }
        inputManager.pilferPointers(inputToken);
    }
}
