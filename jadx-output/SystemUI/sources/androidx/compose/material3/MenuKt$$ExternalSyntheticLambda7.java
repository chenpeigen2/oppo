package androidx.compose.material3;

import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MenuKt$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ MenuItemColors f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ RowScopeInstance f$4;
    public /* synthetic */ Function2 f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        MenuItemColors menuItemColors = this.f$1;
        boolean z = this.f$2;
        Function2 function22 = this.f$3;
        RowScopeInstance rowScopeInstance = this.f$4;
        Function2 function23 = this.f$5;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(865999929, iIntValue, -1, "androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:1317)");
            }
            if (function2 != null) {
                composer.startReplaceGroup(-864613344);
                ProvidedValue providedValueProvides = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(z ? menuItemColors.leadingIconColor : menuItemColors.disabledLeadingIconColor));
                MenuKt$$ExternalSyntheticLambda19 menuKt$$ExternalSyntheticLambda19 = new MenuKt$$ExternalSyntheticLambda19(i);
                menuKt$$ExternalSyntheticLambda19.f$0 = function2;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1241781204, true, menuKt$$ExternalSyntheticLambda19, composer, 54), composer, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-864297175);
                composer.endReplaceGroup();
            }
            ProvidedValue providedValueProvides2 = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(z ? menuItemColors.textColor : menuItemColors.disabledTextColor));
            MenuKt$$ExternalSyntheticLambda20 menuKt$$ExternalSyntheticLambda20 = new MenuKt$$ExternalSyntheticLambda20();
            menuKt$$ExternalSyntheticLambda20.f$0 = rowScopeInstance;
            menuKt$$ExternalSyntheticLambda20.f$1 = function2;
            menuKt$$ExternalSyntheticLambda20.f$2 = function22;
            menuKt$$ExternalSyntheticLambda20.f$3 = function23;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(-893579015, true, menuKt$$ExternalSyntheticLambda20, composer, 54), composer, 56);
            if (function22 != null) {
                composer.startReplaceGroup(-863399043);
                ProvidedValue providedValueProvides3 = ContentColorKt.getLocalContentColor().provides(Color.m2994boximpl(z ? menuItemColors.trailingIconColor : menuItemColors.disabledTrailingIconColor));
                MenuKt$$ExternalSyntheticLambda19 menuKt$$ExternalSyntheticLambda192 = new MenuKt$$ExternalSyntheticLambda19(i2);
                menuKt$$ExternalSyntheticLambda192.f$0 = function22;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides3, ComposableLambdaKt.rememberComposableLambda(-782441013, true, menuKt$$ExternalSyntheticLambda192, composer, 54), composer, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-863079991);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
