package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class BasicSecureTextField_androidKt {
    private static final Function1 DefaultContentResolverForSecureTextField;
    private static final String TAG = "BasicSecureTextField";
    private static Function1 contentResolverForSecureTextField;

    static {
        BasicSecureTextField_androidKt$$ExternalSyntheticLambda1 basicSecureTextField_androidKt$$ExternalSyntheticLambda1 = new BasicSecureTextField_androidKt$$ExternalSyntheticLambda1();
        DefaultContentResolverForSecureTextField = basicSecureTextField_androidKt$$ExternalSyntheticLambda1;
        contentResolverForSecureTextField = basicSecureTextField_androidKt$$ExternalSyntheticLambda1;
    }

    public static final Function1 getContentResolverForSecureTextField() {
        return contentResolverForSecureTextField;
    }

    public static /* synthetic */ void getContentResolverForSecureTextField$annotations() {
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean platformAllowsRevealLastTyped(androidx.compose.runtime.Composer r4, int r5) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lf
            r0 = -1
            java.lang.String r1 = "androidx.compose.foundation.text.platformAllowsRevealLastTyped (BasicSecureTextField.android.kt:38)"
            r2 = -1015272320(0xffffffffc37c2c80, float:-252.17383)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r5, r0, r1)
        Lf:
            androidx.compose.runtime.ProvidableCompositionLocal r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r5 = r4.consume(r5)
            android.content.Context r5 = (android.content.Context) r5
            kotlin.jvm.functions.Function1 r0 = androidx.compose.foundation.text.BasicSecureTextField_androidKt.contentResolverForSecureTextField
            boolean r1 = r4.changed(r5)
            boolean r0 = r4.changed(r0)
            r0 = r0 | r1
            java.lang.Object r1 = r4.rememberedValue()
            if (r0 != 0) goto L32
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L3e
        L32:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.foundation.text.BasicSecureTextField_androidKt.contentResolverForSecureTextField
            java.lang.Object r5 = r0.invoke(r5)
            r1 = r5
            androidx.compose.foundation.text.ContentResolverForSecureTextField r1 = (androidx.compose.foundation.text.ContentResolverForSecureTextField) r1
            r4.updateRememberedValue(r1)
        L3e:
            androidx.compose.foundation.text.ContentResolverForSecureTextField r1 = (androidx.compose.foundation.text.ContentResolverForSecureTextField) r1
            boolean r5 = r4.changed(r1)
            java.lang.Object r0 = r4.rememberedValue()
            if (r5 != 0) goto L52
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r0 != r5) goto L64
        L52:
            r5 = r1
            androidx.compose.foundation.text.BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1 r5 = (androidx.compose.foundation.text.BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1) r5
            boolean r5 = r5.getShowPassword()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5)
            r4.updateRememberedValue(r0)
        L64:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            boolean r5 = r4.changed(r1)
            java.lang.Object r2 = r4.rememberedValue()
            if (r5 != 0) goto L78
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r2 != r5) goto L88
        L78:
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            android.os.Handler r5 = android.os.Handler.createAsync(r5)
            androidx.compose.foundation.text.BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 r2 = new androidx.compose.foundation.text.BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1
            r2.<init>(r5)
            r4.updateRememberedValue(r2)
        L88:
            androidx.compose.foundation.text.BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 r2 = (androidx.compose.foundation.text.BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1) r2
            boolean r5 = r4.changedInstance(r1)
            boolean r3 = r4.changedInstance(r2)
            r5 = r5 | r3
            java.lang.Object r3 = r4.rememberedValue()
            if (r5 != 0) goto La1
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r3 != r5) goto Lb0
        La1:
            androidx.compose.foundation.text.BasicSecureTextField_androidKt$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.BasicSecureTextField_androidKt$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r1
            r3.f$1 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r4.updateRememberedValue(r3)
        Lb0:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5 = 0
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r2, r3, r4, r5)
            java.lang.Object r4 = r0.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto Lc9
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc9:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.BasicSecureTextField_androidKt.platformAllowsRevealLastTyped(androidx.compose.runtime.Composer, int):boolean");
    }

    public static final void setContentResolverForSecureTextField(Function1 function1) {
        contentResolverForSecureTextField = function1;
    }
}
