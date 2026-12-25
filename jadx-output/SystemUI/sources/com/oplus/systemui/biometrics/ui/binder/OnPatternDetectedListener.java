package com.oplus.systemui.biometrics.ui.binder;

import com.coui.appcompat.lockview.COUILockPatternView;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnPatternDetectedListener implements COUILockPatternView.OnPatternListener {
    private final Function1 onDetected;
    private final Function0 onStart;

    public OnPatternDetectedListener(Function1 function1, Function0 function0) {
        this.onDetected = function1;
        this.onStart = function0;
    }

    @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
    public void onPatternCellAdded(List<COUILockPatternView.Cell> list) {
    }

    @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
    public final void onPatternCleared() {
    }

    @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
    public void onPatternDetected(List<COUILockPatternView.Cell> list) {
        this.onDetected.invoke(list);
    }

    @Override // com.coui.appcompat.lockview.COUILockPatternView.OnPatternListener
    public final void onPatternStart() {
        this.onStart.invoke();
    }
}
