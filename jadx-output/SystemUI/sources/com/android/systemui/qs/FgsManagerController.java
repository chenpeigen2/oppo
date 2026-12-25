package com.android.systemui.qs;

import com.android.systemui.animation.Expandable;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FgsManagerController {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnDialogDismissedListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnNumberOfPackagesChangedListener {
    }

    void addOnDialogDismissedListener(OnDialogDismissedListener onDialogDismissedListener);

    void addOnNumberOfPackagesChangedListener(OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener);

    boolean getIncludesUserVisibleJobs();

    boolean getNewChangesSinceDialogWasDismissed();

    int getNumRunningPackages();

    StateFlow getShowFooterDot();

    void removeOnDialogDismissedListener(OnDialogDismissedListener onDialogDismissedListener);

    void removeOnNumberOfPackagesChangedListener(OnNumberOfPackagesChangedListener onNumberOfPackagesChangedListener);

    void showDialog(Expandable expandable);

    int visibleButtonsCount();
}
