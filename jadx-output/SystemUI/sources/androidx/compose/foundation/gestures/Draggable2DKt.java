package androidx.compose.foundation.gestures;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Draggable2DKt {
    private static final Function1 NoOpOnDragStart;
    private static final Function1 NoOpOnDragStop;

    static {
        final int i = 0;
        NoOpOnDragStart = new Function1() { // from class: androidx.compose.foundation.gestures.Draggable2DKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        break;
                    default:
                        break;
                }
                return Unit.INSTANCE;
            }
        };
        final int i2 = 1;
        NoOpOnDragStop = new Function1() { // from class: androidx.compose.foundation.gestures.Draggable2DKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        break;
                    default:
                        break;
                }
                return Unit.INSTANCE;
            }
        };
    }

    public static final Draggable2DState Draggable2DState(Function1 function1) {
        return new DefaultDraggable2DState(function1);
    }

    public static final Modifier draggable2D(Modifier modifier, Draggable2DState draggable2DState, boolean z, MutableInteractionSource mutableInteractionSource, boolean z2, Function1 function1, Function1 function12, boolean z3) {
        return modifier.then(new Draggable2DElement(draggable2DState, z, mutableInteractionSource, z2, function1, function12, z3));
    }

    public static final Draggable2DState rememberDraggable2DState(Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1150277615, i, -1, "androidx.compose.foundation.gestures.rememberDraggable2DState (Draggable2D.kt:106)");
        }
        State stateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(function1, composer, i & 14);
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            Draggable2DKt$$ExternalSyntheticLambda0 draggable2DKt$$ExternalSyntheticLambda0 = new Draggable2DKt$$ExternalSyntheticLambda0();
            draggable2DKt$$ExternalSyntheticLambda0.f$0 = stateRememberUpdatedState;
            VarHandle.storeStoreFence();
            objRememberedValue = Draggable2DState(draggable2DKt$$ExternalSyntheticLambda0);
            composer.updateRememberedValue(objRememberedValue);
        }
        Draggable2DState draggable2DState = (Draggable2DState) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return draggable2DState;
    }
}
