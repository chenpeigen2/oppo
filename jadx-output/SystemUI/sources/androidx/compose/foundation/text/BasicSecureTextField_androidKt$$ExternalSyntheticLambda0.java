package androidx.compose.foundation.text;

import android.provider.Settings;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicSecureTextField_androidKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ContentResolverForSecureTextField f$0;
    public /* synthetic */ BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ContentResolverForSecureTextField contentResolverForSecureTextField = this.f$0;
        BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 basicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 = this.f$1;
        BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 = (BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1) contentResolverForSecureTextField;
        basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1.registerContentObserver(Settings.System.getUriFor("show_password"), false, basicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1);
        BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1 basicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1 = new BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1();
        basicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1.$resolver$inlined = basicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1;
        basicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1.$settingsObserver$inlined = basicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1;
        VarHandle.storeStoreFence();
        return basicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1;
    }
}
