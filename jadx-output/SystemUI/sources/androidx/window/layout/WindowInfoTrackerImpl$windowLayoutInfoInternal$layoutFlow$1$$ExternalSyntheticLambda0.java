package androidx.window.layout;

import androidx.core.util.Consumer;
import androidx.window.layout.WindowLayoutInfo;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowInfoTrackerImpl$windowLayoutInfoInternal$layoutFlow$1$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ProducerScope f$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        ProducerScope producerScope = this.f$0;
        switch (i) {
            case 0:
                producerScope.mo11133trySendJP2dKIU((WindowLayoutInfo) obj);
                break;
            default:
                producerScope.mo11133trySendJP2dKIU((WindowLayoutInfo.EngagementMode) obj);
                break;
        }
    }
}
