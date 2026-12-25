package com.android.systemui.keyguard.ui.composable;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.BurnInParameters;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardClockViewModel;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockController;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BurnInTrackerKt {
    public static final BurnInTracker trackBurnInParameters(AodBurnInViewModel aodBurnInViewModel, Function0 function0, KeyguardClockViewModel keyguardClockViewModel, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1848824141, i, -1, "com.android.systemui.keyguard.ui.composable.trackBurnInParameters (BurnInTracker.kt:44)");
        }
        State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(keyguardClockViewModel.getCurrentClock(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue);
        }
        MutableState mutableState = (MutableState) objRememberedValue;
        Object obj = (Float) mutableState.component1();
        Function1 function1Component2 = mutableState.component2();
        boolean zChanged = composer.changed((ClockController) stateCollectAsStateWithLifecycle.getValue());
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
            composer.updateRememberedValue(objRememberedValue2);
        }
        MutableState mutableState2 = (MutableState) objRememberedValue2;
        Object obj2 = (Float) mutableState2.component1();
        Function1 function1Component22 = mutableState2.component2();
        WindowInsets.Companion companion2 = WindowInsets.Companion;
        Object systemBars = WindowInsets_androidKt.getSystemBars(companion2, composer, 6);
        Object displayCutout = WindowInsets_androidKt.getDisplayCutout(companion2, composer, 6);
        Object obj3 = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
        boolean zChanged2 = composer.changed(systemBars) | composer.changed(displayCutout) | composer.changed(obj3) | composer.changed(obj) | composer.changed(obj2);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged2 || objRememberedValue3 == companion.getEmpty()) {
            BurnInTrackerKt$$ExternalSyntheticLambda0 burnInTrackerKt$$ExternalSyntheticLambda0 = new BurnInTrackerKt$$ExternalSyntheticLambda0(0);
            burnInTrackerKt$$ExternalSyntheticLambda0.f$0 = systemBars;
            burnInTrackerKt$$ExternalSyntheticLambda0.f$1 = displayCutout;
            burnInTrackerKt$$ExternalSyntheticLambda0.f$2 = obj3;
            VarHandle.storeStoreFence();
            BurnInTrackerKt$$ExternalSyntheticLambda0 burnInTrackerKt$$ExternalSyntheticLambda02 = new BurnInTrackerKt$$ExternalSyntheticLambda0(1);
            burnInTrackerKt$$ExternalSyntheticLambda02.f$0 = obj;
            burnInTrackerKt$$ExternalSyntheticLambda02.f$1 = obj2;
            burnInTrackerKt$$ExternalSyntheticLambda02.f$2 = burnInTrackerKt$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            BurnInTrackerKt$$ExternalSyntheticLambda2 burnInTrackerKt$$ExternalSyntheticLambda2 = new BurnInTrackerKt$$ExternalSyntheticLambda2(0);
            burnInTrackerKt$$ExternalSyntheticLambda2.f$0 = function0;
            VarHandle.storeStoreFence();
            BurnInTrackerKt$$ExternalSyntheticLambda2 burnInTrackerKt$$ExternalSyntheticLambda22 = new BurnInTrackerKt$$ExternalSyntheticLambda2(1);
            burnInTrackerKt$$ExternalSyntheticLambda22.f$0 = function0;
            VarHandle.storeStoreFence();
            objRememberedValue3 = new BurnInParameters(burnInTrackerKt$$ExternalSyntheticLambda0, burnInTrackerKt$$ExternalSyntheticLambda02, burnInTrackerKt$$ExternalSyntheticLambda2, burnInTrackerKt$$ExternalSyntheticLambda22);
            composer.updateRememberedValue(objRememberedValue3);
        }
        BurnInParameters burnInParameters = (BurnInParameters) objRememberedValue3;
        boolean zChangedInstance = composer.changedInstance(aodBurnInViewModel) | composer.changed(burnInParameters);
        Object objRememberedValue4 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
            objRememberedValue4 = new BurnInTrackerKt$trackBurnInParameters$3$1(aodBurnInViewModel, burnInParameters, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        EffectsKt.LaunchedEffect(burnInParameters, (Function2) objRememberedValue4, composer, 0);
        boolean zChanged3 = composer.changed(function1Component2) | composer.changed(function1Component22) | composer.changed(burnInParameters);
        Object objRememberedValue5 = composer.rememberedValue();
        if (zChanged3 || objRememberedValue5 == companion.getEmpty()) {
            objRememberedValue5 = new BurnInTracker(burnInParameters, function1Component2, function1Component22);
            composer.updateRememberedValue(objRememberedValue5);
        }
        BurnInTracker burnInTracker = (BurnInTracker) objRememberedValue5;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return burnInTracker;
    }
}
