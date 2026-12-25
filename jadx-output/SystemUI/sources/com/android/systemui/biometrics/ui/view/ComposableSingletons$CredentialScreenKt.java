package com.android.systemui.biometrics.ui.view;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ComposableSingletons$CredentialScreenKt {
    public static final ComposableSingletons$CredentialScreenKt INSTANCE = new ComposableSingletons$CredentialScreenKt();

    /* renamed from: lambda$-257099121, reason: not valid java name */
    private static Function2 f44lambda$257099121;

    /* renamed from: lambda$-271962872, reason: not valid java name */
    private static Function2 f45lambda$271962872;

    static {
        final int i = 0;
        f45lambda$271962872 = ComposableLambdaKt.composableLambdaInstance(-271962872, false, new Function2() { // from class: com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-271962872, iIntValue, -1, "com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt.lambda$-271962872.<anonymous> (CredentialScreen.kt:290)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, composer, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-257099121, iIntValue2, -1, "com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt.lambda$-257099121.<anonymous> (CredentialScreen.kt:352)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.cancel, composer2, 0), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        final int i2 = 1;
        f44lambda$257099121 = ComposableLambdaKt.composableLambdaInstance(-257099121, false, new Function2() { // from class: com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        Composer composer = (Composer) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-271962872, iIntValue, -1, "com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt.lambda$-271962872.<anonymous> (CredentialScreen.kt:290)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(R.string.cancel, composer, 0), (Modifier) null, 0L, composer, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer.skipToGroupEnd();
                        }
                        break;
                    default:
                        Composer composer2 = (Composer) obj;
                        int iIntValue2 = ((Integer) obj2).intValue();
                        if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-257099121, iIntValue2, -1, "com.android.systemui.biometrics.ui.view.ComposableSingletons$CredentialScreenKt.lambda$-257099121.<anonymous> (CredentialScreen.kt:352)");
                            }
                            IconKt.m1372Iconww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.cancel, composer2, 0), (Modifier) null, 0L, composer2, 0, 12);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        } else {
                            composer2.skipToGroupEnd();
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* renamed from: getLambda$-257099121$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m5492x279133d3() {
        return f44lambda$257099121;
    }

    /* renamed from: getLambda$-271962872$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core, reason: not valid java name */
    public final Function2 m5493x95b1d57d() {
        return f45lambda$271962872;
    }
}
