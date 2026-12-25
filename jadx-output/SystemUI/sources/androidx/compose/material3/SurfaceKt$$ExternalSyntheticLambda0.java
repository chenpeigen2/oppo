package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.selection.ToggleableKt;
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
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class SurfaceKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ long f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ BorderStroke f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ MutableInteractionSource f$6;
    public /* synthetic */ boolean f$7;
    public /* synthetic */ Function f$8;
    public /* synthetic */ float f$9;

    public /* synthetic */ SurfaceKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                Shape shape = this.f$1;
                long j = this.f$2;
                float f = this.f$3;
                BorderStroke borderStroke = this.f$4;
                boolean z = this.f$5;
                MutableInteractionSource mutableInteractionSource = this.f$6;
                boolean z2 = this.f$7;
                Function0 function0 = (Function0) this.f$8;
                float f2 = this.f$9;
                Function2 function2 = this.f$10;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1508735219, iIntValue, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:327)");
                    }
                    Modifier modifierChildSemantics = ChildParentSemanticsKt.childSemantics(SelectableKt.m622selectableO2vRcR0$default(SurfaceKt.m1643surfaceXOJAsU(InteractiveComponentSizeKt.minimumInteractiveComponentSize(modifier), shape, SurfaceKt.m1644surfaceColorAtElevationCLU3JFs(j, f, composer), borderStroke, ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo239toPx0680j_4(f2)), z, mutableInteractionSource, RippleKt.m1556rippleH2RKhps$default(0.0f, 7, 0L, false), z2, function0, 16), new ChildParentSemanticsKt$$ExternalSyntheticLambda0());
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
            default:
                Modifier modifier2 = this.f$0;
                Shape shape2 = this.f$1;
                long j2 = this.f$2;
                float f3 = this.f$3;
                BorderStroke borderStroke2 = this.f$4;
                boolean z3 = this.f$5;
                MutableInteractionSource mutableInteractionSource2 = this.f$6;
                boolean z4 = this.f$7;
                Function1 function1 = (Function1) this.f$8;
                float f4 = this.f$9;
                Function2 function22 = this.f$10;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1839065134, iIntValue2, -1, "androidx.compose.material3.Surface.<anonymous> (Surface.kt:436)");
                    }
                    Modifier modifierChildSemantics2 = ChildParentSemanticsKt.childSemantics(ToggleableKt.m625toggleableO2vRcR0(SurfaceKt.m1643surfaceXOJAsU(InteractiveComponentSizeKt.minimumInteractiveComponentSize(modifier2), shape2, SurfaceKt.m1644surfaceColorAtElevationCLU3JFs(j2, f3, composer2), borderStroke2, ((Density) composer2.consume(CompositionLocalsKt.getLocalDensity())).mo239toPx0680j_4(f4)), z3, mutableInteractionSource2, RippleKt.m1556rippleH2RKhps$default(0.0f, 7, 0L, false), z4, null, function1), new ChildParentSemanticsKt$$ExternalSyntheticLambda0());
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), true);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierChildSemantics2);
                    ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                    Function0 constructor2 = companion2.getConstructor();
                    if (composer2.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor2);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer2);
                    ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
                    Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                    if (FlowLayoutKt$$ExternalSyntheticOutline0.m(function22, composer2, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
