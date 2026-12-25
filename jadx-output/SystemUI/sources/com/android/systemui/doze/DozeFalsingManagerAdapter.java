package com.android.systemui.doze;

import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.doze.DozeMachine;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeFalsingManagerAdapter implements DozeMachine.Part {
    public final FalsingCollector mFalsingCollector;

    public DozeFalsingManagerAdapter(FalsingCollector falsingCollector) {
        this.mFalsingCollector = falsingCollector;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public /* bridge */ /* synthetic */ void setDozeMachine(DozeMachine dozeMachine) {
        super.setDozeMachine(dozeMachine);
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        int iOrdinal = state2.ordinal();
        this.mFalsingCollector.setShowingAod(iOrdinal == 4 || iOrdinal == 12 || iOrdinal == 13);
    }
}
