package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ LegacyPlatformTextInputServiceAdapter f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        LegacyPlatformTextInputServiceAdapter legacyPlatformTextInputServiceAdapter = this.f$1;
        if (z) {
            legacyPlatformTextInputServiceAdapter.startStylusHandwriting();
        }
        return Unit.INSTANCE;
    }
}
