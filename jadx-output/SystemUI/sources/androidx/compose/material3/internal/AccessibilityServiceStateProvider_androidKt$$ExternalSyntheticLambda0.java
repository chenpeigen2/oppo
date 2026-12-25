package androidx.compose.material3.internal;

import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.Lifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Listener f$0;
    public /* synthetic */ AccessibilityManager f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Listener listener = this.f$0;
        AccessibilityManager accessibilityManager = this.f$1;
        if (((Lifecycle.Event) obj) == Lifecycle.Event.ON_RESUME) {
            listener.register(accessibilityManager);
        }
        return Unit.INSTANCE;
    }
}
