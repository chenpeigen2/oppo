package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.Handle;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AndroidSelectionHandles_androidKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ OffsetProvider f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OffsetProvider offsetProvider = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        long jMo677provideF1C5BW0 = offsetProvider.mo677provideF1C5BW0();
        semanticsPropertyReceiver.set(SelectionHandlesKt.getSelectionHandleInfoKey(), new SelectionHandleInfo(z ? Handle.SelectionStart : Handle.SelectionEnd, jMo677provideF1C5BW0, z2 ? SelectionHandleAnchor.Left : SelectionHandleAnchor.Right, (9223372034707292159L & jMo677provideF1C5BW0) != 9205357640488583168L));
        return Unit.INSTANCE;
    }
}
