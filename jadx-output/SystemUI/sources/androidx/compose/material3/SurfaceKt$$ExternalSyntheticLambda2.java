package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.ChildParentSemanticsKt;
import androidx.compose.material3.internal.ChildParentSemanticsKt$$ExternalSyntheticLambda0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SurfaceKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ MutableInteractionSource f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Shape shape = this.f$1;
        long j = this.f$2;
        float f = this.f$3;
        BorderStroke borderStroke = this.f$4;
        MutableInteractionSource mutableInteractionSource = this.f$5;
        boolean z = this.f$6;
        Function0 function0 = this.f$7;
        float f2 = this.f$8;
        Function2 function2 = this.f$9;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(849208527, iIntValue, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:219)");
            }
            Modifier modifierChildSemantics = ChildParentSemanticsKt.childSemantics(ClickableKt.m159clickableO2vRcR0$default(SurfaceKt.m1643surfaceXOJAsU(InteractiveComponentSizeKt.minimumInteractiveComponentSize(modifier), shape, SurfaceKt.m1644surfaceColorAtElevationCLU3JFs(j, f, composer), borderStroke, ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo239toPx0680j_4(f2)), mutableInteractionSource, RippleKt.m1556rippleH2RKhps$default(0.0f, 7, 0L, false), z, null, null, function0, 24), new ChildParentSemanticsKt$$ExternalSyntheticLambda0());
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierChildSemantics);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
