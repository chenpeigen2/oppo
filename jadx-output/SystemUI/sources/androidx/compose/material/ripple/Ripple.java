package androidx.compose.material.ripple;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.heytap.accessory.constant.AFConstants;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Ripple implements Indication {
    public final boolean bounded;
    private final State color;
    public final float radius;

    public Ripple(boolean z, float f, State state) {
        this.bounded = z;
        this.radius = f;
        this.color = state;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ripple)) {
            return false;
        }
        Ripple ripple = (Ripple) obj;
        return this.bounded == ripple.bounded && Dp.m4515equalsimpl0(this.radius, ripple.radius) && Intrinsics.areEqual(this.color, ripple.color);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.bounded) * 31;
        Dp.Companion companion = Dp.Companion;
        return this.color.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.radius, iHashCode, 31);
    }

    @Override // androidx.compose.foundation.Indication
    @Deprecated
    public final IndicationInstance rememberUpdatedInstance(InteractionSource interactionSource, Composer composer, int i) {
        long jMo1025defaultColorWaAFU9c;
        composer.startReplaceGroup(988743187);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(988743187, i, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:190)");
        }
        RippleTheme rippleTheme = (RippleTheme) composer.consume(RippleThemeKt.getLocalRippleTheme());
        if (((Color) this.color.getValue()).value != 16) {
            composer.startReplaceGroup(762841340);
            composer.endReplaceGroup();
            jMo1025defaultColorWaAFU9c = ((Color) this.color.getValue()).value;
        } else {
            composer.startReplaceGroup(762899124);
            jMo1025defaultColorWaAFU9c = ((DebugRippleTheme) rippleTheme).mo1025defaultColorWaAFU9c(composer, 0);
            composer.endReplaceGroup();
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m2994boximpl(jMo1025defaultColorWaAFU9c), composer, 0);
        State stateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(((DebugRippleTheme) rippleTheme).rippleAlpha(composer, 0), composer, 0);
        int i2 = i & 14;
        RippleIndicationInstance rippleIndicationInstanceMo1026rememberUpdatedRippleInstance942rkJo = mo1026rememberUpdatedRippleInstance942rkJo(interactionSource, this.bounded, this.radius, stateRememberUpdatedState, stateRememberUpdatedState2, composer, i2 | ((i << 12) & 458752));
        boolean zChangedInstance = composer.changedInstance(rippleIndicationInstanceMo1026rememberUpdatedRippleInstance942rkJo) | (((i2 ^ 6) > 4 && composer.changed(interactionSource)) || (i & 6) == 4);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new Ripple$rememberUpdatedInstance$1$1(interactionSource, rippleIndicationInstanceMo1026rememberUpdatedRippleInstance942rkJo, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        EffectsKt.LaunchedEffect(rippleIndicationInstanceMo1026rememberUpdatedRippleInstance942rkJo, interactionSource, (Function2) objRememberedValue, composer, (i << 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return rippleIndicationInstanceMo1026rememberUpdatedRippleInstance942rkJo;
    }

    /* renamed from: rememberUpdatedRippleInstance-942rkJo */
    public abstract RippleIndicationInstance mo1026rememberUpdatedRippleInstance942rkJo(InteractionSource interactionSource, boolean z, float f, State state, State state2, Composer composer, int i);
}
