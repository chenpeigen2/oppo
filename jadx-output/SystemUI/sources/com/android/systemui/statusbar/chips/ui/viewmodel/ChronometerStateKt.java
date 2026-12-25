package com.android.systemui.statusbar.chips.ui.viewmodel;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import com.android.systemui.statusbar.chips.ui.model.Chronometer;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.chips.ui.viewmodel.Formatter;
import com.android.systemui.util.time.SystemClock;
import com.heytap.accessory.constant.AFConstants;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ChronometerStateKt {
    public static final ChronometerState rememberChronometerState(Chronometer chronometer, Formatter formatter, SystemClock systemClock, Composer composer, int i, int i2) {
        if ((i2 & 2) != 0) {
            formatter = Formatter.Chronometer.INSTANCE;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1191922302, i, -1, "com.android.systemui.statusbar.chips.ui.viewmodel.rememberChronometerState (ChronometerState.kt:180)");
        }
        boolean z = true;
        int i3 = (i & 14) ^ 6;
        boolean zChanged = composer.changed(systemClock) | ((((i & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) ^ 48) > 32 && composer.changed(formatter)) || (i & 48) == 32) | ((i3 > 4 && composer.changed(chronometer)) || (i & 6) == 4);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new ChronometerState(systemClock, formatter, chronometer);
            composer.updateRememberedValue(objRememberedValue);
        }
        ChronometerState chronometerState = (ChronometerState) objRememberedValue;
        if (chronometer instanceof Chronometer.Running) {
            composer.startReplaceGroup(2063031628);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) composer.consume(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            Object[] objArr = {lifecycleOwner, systemClock, formatter, chronometer};
            boolean zChangedInstance = composer.changedInstance(lifecycleOwner) | composer.changedInstance(chronometerState);
            if ((i3 <= 4 || !composer.changed(chronometer)) && (i & 6) != 4) {
                z = false;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue2 = composer.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                objRememberedValue2 = new ChronometerStateKt$rememberChronometerState$1$1(lifecycleOwner, chronometerState, chronometer, null);
                composer.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(objArr, (Function2) objRememberedValue2, composer, 0);
        } else {
            composer.startReplaceGroup(2055216900);
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return chronometerState;
    }

    public static final Formatter toFormatter(OngoingActivityChipModel.Content.Timer.Format format) {
        int iOrdinal = format.ordinal();
        if (iOrdinal == 0) {
            return Formatter.Chronometer.INSTANCE;
        }
        if (iOrdinal == 1) {
            return Formatter.Adaptive.INSTANCE;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
