package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.android.compose.animation.scene.SceneTransitionLayoutImpl$$ExternalSyntheticOutline0;
import com.android.systemui.util.time.SystemClock;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TimeRemainingStateKt {
    public static final String formatTimeRemainingData(Pair<Integer, Long> pair, Composer composer, int i) {
        String strStringResource;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1772578310, i, -1, "com.android.systemui.statusbar.chips.ui.viewmodel.formatTimeRemainingData (TimeRemainingState.kt:136)");
        }
        composer.startReplaceGroup(1654264167);
        int iIntValue = ((Number) pair.component1()).intValue();
        Long l = (Long) pair.component2();
        if (l == null) {
            strStringResource = SceneTransitionLayoutImpl$$ExternalSyntheticOutline0.m(composer, 459327831, iIntValue, composer, 0);
        } else {
            composer.startReplaceGroup(459329349);
            strStringResource = StringResources_androidKt.stringResource(iIntValue, new Object[]{Integer.valueOf((int) l.longValue())}, composer, 0);
            composer.endReplaceGroup();
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return strStringResource;
    }

    public static final TimeRemainingState rememberTimeRemainingState(long j, SystemClock systemClock, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1732787491, i, -1, "com.android.systemui.statusbar.chips.ui.viewmodel.rememberTimeRemainingState (TimeRemainingState.kt:110)");
        }
        boolean zChanged = composer.changed(systemClock) | ((((i & 14) ^ 6) > 4 && composer.changed(j)) || (i & 6) == 4);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new TimeRemainingState(systemClock, j);
            composer.updateRememberedValue(objRememberedValue);
        }
        TimeRemainingState timeRemainingState = (TimeRemainingState) objRememberedValue;
        LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
        Long lValueOf = Long.valueOf(j);
        boolean zChangedInstance = composer.changedInstance(lifecycleOwner) | composer.changedInstance(timeRemainingState);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.Companion.getEmpty()) {
            objRememberedValue2 = new TimeRemainingStateKt$rememberTimeRemainingState$1$1(lifecycleOwner, timeRemainingState, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.LaunchedEffect(lifecycleOwner, systemClock, lValueOf, (Function2) objRememberedValue2, composer, (i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | ((i << 6) & 896));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return timeRemainingState;
    }
}
