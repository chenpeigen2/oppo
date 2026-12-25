package com.android.systemui.keyguard.ui.binder;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyguard.shared.model.KeyguardBlueprint;
import com.android.systemui.keyguard.ui.view.layout.blueprints.transitions.IntraBlueprintTransition;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.log.core.Logger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KeyguardBlueprintViewBinder$bind$1$1$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardBlueprint f$0;
    public /* synthetic */ ConstraintLayout f$1;
    public /* synthetic */ KeyguardBlueprint f$2;
    public /* synthetic */ IntraBlueprintTransition.Config f$3;
    public /* synthetic */ Logger f$4;
    public /* synthetic */ KeyguardClockViewModel f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardBlueprint keyguardBlueprint = this.f$0;
        ConstraintLayout constraintLayout = this.f$1;
        KeyguardBlueprint keyguardBlueprint2 = this.f$2;
        IntraBlueprintTransition.Config config = this.f$3;
        Logger logger = this.f$4;
        KeyguardClockViewModel keyguardClockViewModel = this.f$5;
        keyguardBlueprint.replaceViews(constraintLayout, keyguardBlueprint2, config.getRebuildSections(), true);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(constraintLayout);
        ConstraintSet.Layout layout = new ConstraintSet.Layout();
        for (int i : constraintSet.getKnownIds()) {
            constraintSet.getConstraint(i).layout.copyFrom(layout);
        }
        keyguardBlueprint.applyConstraints(constraintSet);
        KeyguardBlueprintViewBinder keyguardBlueprintViewBinder = KeyguardBlueprintViewBinder.INSTANCE;
        KeyguardBlueprintViewBinder.access$logConstraintSet(keyguardBlueprintViewBinder, logger, constraintSet, keyguardClockViewModel);
        constraintSet.applyTo(constraintLayout);
        KeyguardBlueprintViewBinder.access$manuallySetDateWeatherConstraintsOnConstraintLayout(keyguardBlueprintViewBinder, constraintSet, constraintLayout);
        return Unit.INSTANCE;
    }
}
