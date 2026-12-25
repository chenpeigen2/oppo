package com.android.wm.shell.hierarchy.modes.handheld;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.experimental.AlwaysOnTopMode;
import com.android.wm.shell.hierarchy.experimental.MultiContainerMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.PipMode;
import com.android.wm.shell.hierarchy.experimental.testsplit.SplitMode;
import com.android.wm.shell.hierarchy.modes.Mode;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HandheldModeRequester {
    private final Lazy alwaysOnTopModeLazy;
    private final Lazy multiContainerModeLazy;
    private final Lazy pipModeLazy;
    private final Lazy splitModeLazy;

    public HandheldModeRequester(Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4) {
        this.alwaysOnTopModeLazy = lazy;
        this.multiContainerModeLazy = lazy2;
        this.splitModeLazy = lazy3;
        this.pipModeLazy = lazy4;
    }

    public final WindowContainerTransaction requestEnterAlwaysOnTopMode(Container container, Mode.EnterRequestContext enterRequestContext) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (((AlwaysOnTopMode) this.alwaysOnTopModeLazy.get()).requestEnterMode(container, enterRequestContext, windowContainerTransaction)) {
            return windowContainerTransaction;
        }
        return null;
    }

    public final WindowContainerTransaction requestEnterMultiContainerMode(Container container, Mode.EnterRequestContext enterRequestContext) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (((MultiContainerMode) this.multiContainerModeLazy.get()).requestEnterMode(container, enterRequestContext, windowContainerTransaction)) {
            return windowContainerTransaction;
        }
        return null;
    }

    public final WindowContainerTransaction requestEnterPipMode(Container container, Mode.EnterRequestContext enterRequestContext) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (((PipMode) this.pipModeLazy.get()).requestEnterMode(container, enterRequestContext, windowContainerTransaction)) {
            return windowContainerTransaction;
        }
        return null;
    }

    public final WindowContainerTransaction requestEnterSplitMode(Container container, Mode.EnterRequestContext enterRequestContext) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (((SplitMode) this.splitModeLazy.get()).requestEnterMode(container, enterRequestContext, windowContainerTransaction)) {
            return windowContainerTransaction;
        }
        return null;
    }
}
