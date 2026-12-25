package androidx.window.embedding;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class OverlayController$overlayInfo$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ OverlayController f$0;
    public /* synthetic */ OverlayController$overlayInfo$1$$ExternalSyntheticLambda0 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OverlayController overlayController = this.f$0;
        overlayController.backend.removeOverlayInfoCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
