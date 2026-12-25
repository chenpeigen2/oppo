package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.layout.FlowRowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda38 implements Function3 {
    public /* synthetic */ Shortcut f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function0 f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        int i;
        Shortcut shortcut = this.f$0;
        boolean z = this.f$1;
        Function0 function0 = this.f$2;
        boolean z2 = this.f$3;
        Function0 function02 = this.f$4;
        FlowRowScope flowRowScope = (FlowRowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(flowRowScope) ? 4 : 2;
        }
        int i2 = 0;
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468509691, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations.<anonymous> (ShortcutHelperSharedComponents.kt:529)");
            }
            composer.startReplaceGroup(733754166);
            int i3 = 0;
            for (Object obj4 : shortcut.getCommands()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutCommand shortcutCommand = (ShortcutCommand) obj4;
                if (i3 > 0) {
                    composer.startReplaceGroup(281111675);
                    i = 48;
                    ShortcutHelperSharedComponentsKt.m5922ShortcutOrSeparatorziNgDLE(flowRowScope, Dp.m4514constructorimpl(16.0f), composer, (iIntValue & 14) | 48);
                } else {
                    i = 48;
                    composer.startReplaceGroup(261034463);
                }
                composer.endReplaceGroup();
                boolean z3 = shortcutCommand.isCustom;
                ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0(i2);
                shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0.f$0 = shortcutCommand;
                VarHandle.storeStoreFence();
                ShortcutHelperSharedComponentsKt.ShortcutCommandContainer(z3, ComposableLambdaKt.rememberComposableLambda(-1168063315, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0, composer, 54), composer, i);
                i3 = i4;
            }
            composer.endReplaceGroup();
            if (z) {
                composer.startReplaceGroup(733762605);
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(16.0f)), composer, 6);
            } else {
                composer.startReplaceGroup(1251521597);
            }
            composer.endReplaceGroup();
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1.f$0 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1.f$1 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1.f$2 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1.f$3 = function02;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(flowRowScope, z, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-611639251, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1, composer, 54), composer, (iIntValue & 14) | 1572864, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
