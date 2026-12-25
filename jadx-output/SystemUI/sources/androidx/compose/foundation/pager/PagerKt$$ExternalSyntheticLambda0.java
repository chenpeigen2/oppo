package androidx.compose.foundation.pager;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ PagerState f$1;
    public /* synthetic */ CoroutineScope f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        PagerState pagerState = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        if (z) {
            PagerKt$$ExternalSyntheticLambda3 pagerKt$$ExternalSyntheticLambda3 = new PagerKt$$ExternalSyntheticLambda3(0);
            pagerKt$$ExternalSyntheticLambda3.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda3.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.pageUp(semanticsPropertyReceiver, null, pagerKt$$ExternalSyntheticLambda3);
            PagerKt$$ExternalSyntheticLambda3 pagerKt$$ExternalSyntheticLambda32 = new PagerKt$$ExternalSyntheticLambda3(1);
            pagerKt$$ExternalSyntheticLambda32.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda32.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.pageDown(semanticsPropertyReceiver, null, pagerKt$$ExternalSyntheticLambda32);
        } else {
            PagerKt$$ExternalSyntheticLambda3 pagerKt$$ExternalSyntheticLambda33 = new PagerKt$$ExternalSyntheticLambda3(2);
            pagerKt$$ExternalSyntheticLambda33.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda33.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.pageLeft(semanticsPropertyReceiver, null, pagerKt$$ExternalSyntheticLambda33);
            PagerKt$$ExternalSyntheticLambda3 pagerKt$$ExternalSyntheticLambda34 = new PagerKt$$ExternalSyntheticLambda3(3);
            pagerKt$$ExternalSyntheticLambda34.f$0 = pagerState;
            pagerKt$$ExternalSyntheticLambda34.f$1 = coroutineScope;
            VarHandle.storeStoreFence();
            SemanticsPropertiesKt.pageRight(semanticsPropertyReceiver, null, pagerKt$$ExternalSyntheticLambda34);
        }
        return Unit.INSTANCE;
    }
}
