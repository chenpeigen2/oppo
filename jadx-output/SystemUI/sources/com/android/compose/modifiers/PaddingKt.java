package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import com.oplus.channel.client.data.Action;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PaddingKt {
    private static final Function1 PaddingUnspecified = new PaddingKt$$ExternalSyntheticLambda0();

    public static final Modifier padding(Modifier modifier, final Function1 function1, final Function1 function12, final Function1 function13, final Function1 function14) {
        return modifier.then(new PaddingModifier(function1, function12, function13, function14, true, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.PaddingKt$padding$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("padding");
                inspectorInfo.getProperties().set(Action.LIFE_CIRCLE_VALUE_START, function1);
                inspectorInfo.getProperties().set("top", function12);
                inspectorInfo.getProperties().set("end", function13);
                inspectorInfo.getProperties().set("bottom", function14);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    public static /* synthetic */ Modifier padding$default(Modifier modifier, Function1 function1, Function1 function12, int i) {
        Function1 function13 = PaddingUnspecified;
        if ((i & 8) != 0) {
            function12 = function13;
        }
        return padding(modifier, function13, function1, function13, function12);
    }

    public static /* synthetic */ Modifier padding$default$1(Modifier modifier, Function1 function1, Function1 function12, int i) {
        if ((i & 1) != 0) {
            function1 = PaddingUnspecified;
        }
        if ((i & 2) != 0) {
            function12 = PaddingUnspecified;
        }
        return padding(modifier, function1, function12);
    }

    public static final Modifier padding(Modifier modifier, final Function1 function1, final Function1 function12) {
        return modifier.then(new PaddingModifier(function1, function12, function1, function12, true, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.PaddingKt$padding$$inlined$debugInspectorInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("padding");
                inspectorInfo.getProperties().set("horizontal", function1);
                inspectorInfo.getProperties().set("vertical", function12);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }
}
