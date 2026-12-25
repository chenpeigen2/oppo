package androidx.compose.ui.platform;

import androidx.compose.ui.Modifier;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class InspectableValueKt {
    private static final Function1 NoInspectorInfo = new Function1() { // from class: androidx.compose.ui.platform.InspectableValueKt$NoInspectorInfo$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Unit.INSTANCE;
        }
    };
    public static boolean isDebugInspectorInfoEnabled;

    public static final Function1 debugInspectorInfo(final Function1 function1) {
        return isDebugInspectorInfoEnabled ? new Function1() { // from class: androidx.compose.ui.platform.InspectableValueKt.debugInspectorInfo.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                function1.invoke((InspectorInfo) obj);
                return Unit.INSTANCE;
            }
        } : getNoInspectorInfo();
    }

    public static final Function1 getNoInspectorInfo() {
        return NoInspectorInfo;
    }

    @Deprecated
    public static final Modifier inspectable(Modifier modifier, Function1 function1, Function1 function12) {
        return inspectableWrapper(modifier, function1, (Modifier) function12.invoke(Modifier.Companion));
    }

    public static final Modifier inspectableWrapper(Modifier modifier, Function1 function1, Modifier modifier2) {
        InspectableModifier inspectableModifier = new InspectableModifier(function1);
        return modifier.then(inspectableModifier).then(modifier2).then(inspectableModifier.getEnd());
    }

    public static final void setDebugInspectorInfoEnabled(boolean z) {
        isDebugInspectorInfoEnabled = z;
    }
}
