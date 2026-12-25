package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollingLogic$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScrollingLogic f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScrollingLogic scrollingLogic = this.f$0;
        return Offset.m2828boximpl(scrollingLogic.m321performScroll3eAAhYA(scrollingLogic.outerStateScope, ((Offset) obj).packedValue, scrollingLogic.latestScrollSource));
    }
}
