package androidx.compose.foundation.text.contextmenu.provider;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicTextContextMenuProviderKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ MutableState f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ BasicTextContextMenuProvider f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        MutableState mutableState = this.f$1;
        Function2 function2 = this.f$2;
        BasicTextContextMenuProvider basicTextContextMenuProvider = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(274270255, iIntValue, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj3 = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0 basicTextContextMenuProviderKt$$ExternalSyntheticLambda0 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda0(0);
                basicTextContextMenuProviderKt$$ExternalSyntheticLambda0.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(basicTextContextMenuProviderKt$$ExternalSyntheticLambda0);
                obj3 = basicTextContextMenuProviderKt$$ExternalSyntheticLambda0;
            }
            Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(modifier, (Function1) obj3);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierOnGloballyPositioned);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            function2.invoke(composer, 0);
            Object objRememberedValue2 = composer.rememberedValue();
            Object obj4 = objRememberedValue2;
            if (objRememberedValue2 == companion.getEmpty()) {
                BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1 basicTextContextMenuProviderKt$$ExternalSyntheticLambda1 = new BasicTextContextMenuProviderKt$$ExternalSyntheticLambda1();
                basicTextContextMenuProviderKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(basicTextContextMenuProviderKt$$ExternalSyntheticLambda1);
                obj4 = basicTextContextMenuProviderKt$$ExternalSyntheticLambda1;
            }
            basicTextContextMenuProvider.ContextMenu((Function0) obj4, composer, 6);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
