package androidx.window.layout;

import androidx.core.util.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WindowInfoTrackerImpl f$0;
    public /* synthetic */ Consumer f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                WindowInfoTrackerImpl windowInfoTrackerImpl = this.f$0;
                windowInfoTrackerImpl.windowBackend.unregisterLayoutChangeCallback((WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0) this.f$1);
                break;
            default:
                WindowInfoTrackerImpl windowInfoTrackerImpl2 = this.f$0;
                windowInfoTrackerImpl2.engagementModeBackend.removeEngagementLayoutChangeCallback((WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
