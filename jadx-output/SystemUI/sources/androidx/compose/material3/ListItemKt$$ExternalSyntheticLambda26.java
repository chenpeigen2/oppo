package androidx.compose.material3;

import androidx.compose.material3.internal.FloatProducer;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemKt$$ExternalSyntheticLambda26 implements FloatProducer {
    public /* synthetic */ State f$0;

    @Override // androidx.compose.material3.internal.FloatProducer
    public final float invoke() {
        return Dp.m4513compareTo0680j_4(((Dp) this.f$0.getValue()).value, Dp.m4514constructorimpl(0.0f)) > 0 ? 1.0f : 0.0f;
    }
}
