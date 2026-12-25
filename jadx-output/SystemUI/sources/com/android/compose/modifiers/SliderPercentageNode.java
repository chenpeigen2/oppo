package com.android.compose.modifiers;

import android.content.res.Configuration;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliderPercentageNode extends Modifier.Node implements SemanticsModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode {
    private Locale locale;
    private Function0 percentage;

    public static Unit $r8$lambda$QDwO4g1IFdj2SlUgCg5_GbTP5PU(SliderPercentageNode sliderPercentageNode) {
        Locale locale = sliderPercentageNode.locale;
        Locale locale2 = ((Configuration) CompositionLocalConsumerModifierNodeKt.currentValueOf(sliderPercentageNode, AndroidCompositionLocals_androidKt.getLocalConfiguration())).getLocales().get(0);
        sliderPercentageNode.locale = locale2;
        if (!Intrinsics.areEqual(locale2, locale)) {
            SemanticsModifierNodeKt.invalidateSemantics(sliderPercentageNode);
        }
        return Unit.INSTANCE;
    }

    public SliderPercentageNode(Function0 function0) {
        this.percentage = function0;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        NumberFormat percentInstance;
        Locale locale = this.locale;
        if (locale == null || (percentInstance = NumberFormat.getPercentInstance(locale)) == null) {
            percentInstance = NumberFormat.getPercentInstance();
        }
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, percentInstance.format(this.percentage.invoke()));
    }

    public final Function0 getPercentage() {
        return this.percentage;
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public /* bridge */ /* synthetic */ boolean getShouldClearDescendantSemantics() {
        return super.getShouldClearDescendantSemantics();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.locale = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        SliderPercentageNode$$ExternalSyntheticLambda0 sliderPercentageNode$$ExternalSyntheticLambda0 = new SliderPercentageNode$$ExternalSyntheticLambda0();
        sliderPercentageNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, sliderPercentageNode$$ExternalSyntheticLambda0);
    }

    public final void setPercentage(Function0 function0) {
        this.percentage = function0;
    }
}
