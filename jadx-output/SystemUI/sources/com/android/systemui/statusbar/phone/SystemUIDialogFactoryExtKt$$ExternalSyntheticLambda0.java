package com.android.systemui.statusbar.phone;

import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import com.android.compose.theme.PlatformThemeKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ ComponentSystemUIDialog f$1;

    public /* synthetic */ SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = 2;
        switch (this.$r8$classId) {
            case 0:
                Function3 function3 = this.f$0;
                ComponentSystemUIDialog componentSystemUIDialog = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-358964330, iIntValue, -1, "com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:335)");
                    }
                    SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(1 == true ? 1 : 0);
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$0 = function3;
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0.f$1 = componentSystemUIDialog;
                    VarHandle.storeStoreFence();
                    PlatformThemeKt.PlatformTheme(false, ComposableLambdaKt.rememberComposableLambda(-715533812, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda0, composer, 54), composer, 48, 1);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                Function3 function32 = this.f$0;
                ComponentSystemUIDialog componentSystemUIDialog2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-715533812, iIntValue2, -1, "com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:336)");
                    }
                    ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(MaterialTheme.INSTANCE.getColorScheme(composer2, 0).m1173getOnSurfaceVariant0d7_KjU()));
                    SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0 systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02 = new SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda0(i);
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02.f$0 = function32;
                    systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02.f$1 = componentSystemUIDialog2;
                    VarHandle.storeStoreFence();
                    CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1038907700, true, systemUIDialogFactoryExtKt$$ExternalSyntheticLambda02, composer2, 54), composer2, 56);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                Function3 function33 = this.f$0;
                Object obj3 = this.f$1;
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1038907700, iIntValue3, -1, "com.android.systemui.statusbar.phone.create.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:338)");
                    }
                    function33.invoke(obj3, composer3, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
