package androidx.window;

import androidx.window.reflection.WindowExtensionsConstants;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SafeWindowExtensionsProvider$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SafeWindowExtensionsProvider f$0;

    public /* synthetic */ SafeWindowExtensionsProvider$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SafeWindowExtensionsProvider safeWindowExtensionsProvider = this.f$0;
        switch (i) {
            case 0:
                return safeWindowExtensionsProvider.loader.loadClass(WindowExtensionsConstants.WINDOW_EXTENSIONS_PROVIDER_CLASS);
            default:
                return Boolean.valueOf(SafeWindowExtensionsProvider.m4804$r8$lambda$Y7XkopevcJR3CgF4t40u1o9YO4(safeWindowExtensionsProvider));
        }
    }
}
