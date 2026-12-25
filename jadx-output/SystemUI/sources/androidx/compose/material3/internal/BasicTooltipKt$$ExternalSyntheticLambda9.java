package androidx.compose.material3.internal;

import androidx.compose.material3.TooltipState;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTooltipKt$$ExternalSyntheticLambda9 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ TooltipState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BuildersKt.launch$default(this.f$0, null, null, new BasicTooltipKt$anchorSemantics$1$1$1(this.f$1, null), 3);
        return Boolean.TRUE;
    }
}
