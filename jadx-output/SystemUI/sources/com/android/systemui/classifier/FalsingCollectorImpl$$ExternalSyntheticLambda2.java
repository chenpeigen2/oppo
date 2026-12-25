package com.android.systemui.classifier;

import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class FalsingCollectorImpl$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FalsingCollectorImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FalsingCollectorImpl falsingCollectorImpl = this.f$0;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                falsingCollectorImpl.onQsExpansionChanged(bool);
                break;
            default:
                boolean zBooleanValue = bool.booleanValue();
                boolean z = FalsingCollectorImpl.DEBUG;
                FalsingCollectorImpl.logDebug("REAL: onShowingCommunalHubChanged(" + zBooleanValue + ")");
                falsingCollectorImpl.mShowingCommunalHub = zBooleanValue;
                falsingCollectorImpl.mFalsingDataProvider.setShowingCommunalHub(zBooleanValue);
                falsingCollectorImpl.updateSessionActive();
                break;
        }
    }
}
