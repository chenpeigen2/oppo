package androidx.compose.material3.internal;

import androidx.lifecycle.LifecycleOwner;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ LifecycleOwner f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LifecycleOwner lifecycleOwner = this.f$0;
        Function1 function1 = this.f$1;
        Function0 function0 = this.f$2;
        AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4 accessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4 = new AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4();
        accessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4.f$0 = function1;
        VarHandle.storeStoreFence();
        lifecycleOwner.getLifecycle().addObserver(accessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4);
        AccessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1 accessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1 = new AccessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1();
        accessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1.$onDispose$inlined = function0;
        accessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1.$lifecycleOwner$inlined = lifecycleOwner;
        accessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1.$observer$inlined = accessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4;
        VarHandle.storeStoreFence();
        return accessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1;
    }
}
