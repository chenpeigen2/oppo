package com.android.systemui.statusbar;

import android.content.Context;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateController;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__IndentKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LockscreenShadeQsTransitionController extends AbstractLockscreenShadeTransitionController {
    private final CoroutineScope backgroundScope;
    public boolean isTransitioningToFullShade;
    public float qsDragDownAmount;
    private final Function0 qsProvider;
    public float qsSquishStartFraction;
    public int qsSquishTransitionDistance;
    public float qsSquishTransitionFraction;
    public int qsTransitionDistance;
    public float qsTransitionFraction;
    public int qsTransitionStartDelay;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        LockscreenShadeQsTransitionController create(Function0 function0);
    }

    public LockscreenShadeQsTransitionController(Context context, ConfigurationController configurationController, DumpManager dumpManager, Function0 function0, SplitShadeStateController splitShadeStateController, ShadeModeInteractor shadeModeInteractor, CoroutineScope coroutineScope) {
        super(context, configurationController, dumpManager, splitShadeStateController, shadeModeInteractor, coroutineScope);
        this.qsProvider = function0;
        this.backgroundScope = coroutineScope;
    }

    private final QS getQs() {
        return (QS) this.qsProvider.invoke();
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public void dump(IndentingPrintWriter indentingPrintWriter) {
        int i = this.qsTransitionDistance;
        int i2 = this.qsTransitionStartDelay;
        int i3 = this.qsSquishTransitionDistance;
        float f = this.qsSquishStartFraction;
        float dragDownAmount = getDragDownAmount();
        float f2 = this.qsDragDownAmount;
        float f3 = this.qsTransitionFraction;
        float f4 = this.qsSquishTransitionFraction;
        boolean z = this.isTransitioningToFullShade;
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("\n            Resources:\n              qsTransitionDistance: ", i, i2, "\n              qsTransitionStartDelay: ", "\n              qsSquishTransitionDistance: ");
        IconProvider$$ExternalSyntheticOutline0.m(f, i3, "\n              qsSquishStartFraction: ", "\n            State:\n              dragDownAmount: ", sbM);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, dragDownAmount, "\n              qsDragDownAmount: ", f2, "\n              qsDragFraction: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, "\n              qsSquishFraction: ", f4, "\n              isTransitioningToFullShade: ");
        sbM.append(z);
        sbM.append("\n        ");
        indentingPrintWriter.println(StringsKt__IndentKt.trimIndent(sbM.toString()));
    }

    public final float getQsSquishTransitionFraction() {
        return this.qsSquishTransitionFraction;
    }

    public final float getQsTransitionFraction() {
        return this.qsTransitionFraction;
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void onDragDownAmountChanged(float f) {
        float f2 = f - this.qsTransitionStartDelay;
        this.qsDragDownAmount = f2;
        this.qsTransitionFraction = MathUtils.saturate(f2 / this.qsTransitionDistance);
        this.qsSquishTransitionFraction = MathUtils.lerp(this.qsSquishStartFraction, 1.0f, MathUtils.saturate(this.qsDragDownAmount / this.qsSquishTransitionDistance));
        this.isTransitioningToFullShade = f > 0.0f;
        QS qs = getQs();
        if (qs != null) {
            qs.setTransitionToFullShadeProgress(this.isTransitioningToFullShade, this.qsTransitionFraction, this.qsSquishTransitionFraction);
        }
    }

    @Override // com.android.systemui.statusbar.AbstractLockscreenShadeTransitionController
    public final void updateResources() {
        this.qsTransitionDistance = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_distance);
        this.qsTransitionStartDelay = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_transition_delay);
        this.qsSquishTransitionDistance = getContext().getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_qs_squish_transition_distance);
        float f = getContext().getResources().getFloat(R.dimen.lockscreen_shade_qs_squish_start_fraction);
        this.qsSquishStartFraction = f;
        this.qsSquishTransitionFraction = Math.max(this.qsSquishTransitionFraction, f);
    }
}
