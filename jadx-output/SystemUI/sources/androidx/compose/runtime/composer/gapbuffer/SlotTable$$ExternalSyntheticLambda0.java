package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.MovableContentStateReference;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SlotTable$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SlotTable f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Integer.valueOf(this.f$0.anchorIndex(GapAnchorKt.asGapAnchor(((MovableContentStateReference) obj).getAnchor$runtime())));
    }
}
