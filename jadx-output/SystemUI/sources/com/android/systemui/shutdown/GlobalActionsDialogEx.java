package com.android.systemui.shutdown;

import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class GlobalActionsDialogEx {
    private final List<GlobalActionExecutedListener> actionExecutedListener = new ArrayList();

    public void destroy() {
    }

    public void dismissDialog() {
    }

    public void dismissGlobalActionsMenu() {
        dismissDialog();
    }

    public final List<GlobalActionExecutedListener> getActionExecutedListener() {
        return this.actionExecutedListener;
    }

    public boolean isGlobalActionsShowing() {
        return false;
    }

    public void registerActionListener(GlobalActionExecutedListener globalActionExecutedListener) {
        this.actionExecutedListener.add(globalActionExecutedListener);
    }

    public void showDialog(boolean z, boolean z2) {
    }

    public void showOrHideDialog(boolean z, boolean z2) {
    }

    public void unregisterActionListener(GlobalActionExecutedListener globalActionExecutedListener) {
        this.actionExecutedListener.remove(globalActionExecutedListener);
    }
}
