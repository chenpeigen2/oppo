package androidx.compose.foundation.layout;

import android.view.View;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowInsetsHolder$Companion$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WindowInsetsHolder f$0;
    public /* synthetic */ View f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowInsetsHolder windowInsetsHolder = this.f$0;
        View view = this.f$1;
        windowInsetsHolder.incrementAccessors(view);
        WindowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1 windowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1 = new WindowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1();
        windowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1.$insets$inlined = windowInsetsHolder;
        windowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1.$view$inlined = view;
        VarHandle.storeStoreFence();
        return windowInsetsHolder$Companion$current$lambda$0$0$$inlined$onDispose$1;
    }
}
