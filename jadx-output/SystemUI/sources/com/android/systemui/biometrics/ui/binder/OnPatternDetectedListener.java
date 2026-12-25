package com.android.systemui.biometrics.ui.binder;

import com.android.internal.widget.LockPatternView;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OnPatternDetectedListener implements LockPatternView.OnPatternListener {
    private final Function1 onDetected;

    public OnPatternDetectedListener(Function1 function1) {
        this.onDetected = function1;
    }

    public void onPatternCellAdded(List<LockPatternView.Cell> list) {
    }

    public final void onPatternCleared() {
    }

    public void onPatternDetected(List<LockPatternView.Cell> list) {
        this.onDetected.invoke(list);
    }

    public final void onPatternStart() {
    }
}
