package androidx.compose.foundation.text;

import android.content.ContentResolver;
import android.content.Context;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicSecureTextField_androidKt$$ExternalSyntheticLambda1 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentResolver contentResolver = ((Context) obj).getContentResolver();
        BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 = new BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1();
        basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1.$contentResolver = contentResolver;
        VarHandle.storeStoreFence();
        return basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1;
    }
}
