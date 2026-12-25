package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Listener f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.unregister(this.f$1);
        return Unit.INSTANCE;
    }
}
