package com.android.compose.animation.scene.content;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Content$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ RestrictedLifecycleOwner f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RestrictedLifecycleOwner restrictedLifecycleOwner = this.f$0;
        Content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1 content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1 = new Content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1();
        content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1.$lifecycleOwner$inlined = restrictedLifecycleOwner;
        VarHandle.storeStoreFence();
        return content$AlwaysComposedContent$lambda$9$lambda$8$$inlined$onDispose$1;
    }
}
