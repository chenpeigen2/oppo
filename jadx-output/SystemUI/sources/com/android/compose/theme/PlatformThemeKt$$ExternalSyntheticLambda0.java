package com.android.compose.theme;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class PlatformThemeKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AndroidColorScheme f$0;
    public /* synthetic */ WindowSizeClass f$1;
    public /* synthetic */ Function2 f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AndroidColorScheme androidColorScheme = this.f$0;
        WindowSizeClass windowSizeClass = this.f$1;
        Function2 function2 = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1805875705, iIntValue, -1, "com.android.compose.theme.PlatformTheme.<anonymous> (PlatformTheme.kt:81)");
            }
            CompositionLocalKt.CompositionLocalProvider(new ProvidedValue[]{AndroidColorSchemeKt.getLocalAndroidColorScheme().provides(androidColorScheme), WindowSizeClassKt.getLocalWindowSizeClass().provides(windowSizeClass)}, function2, composer, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
