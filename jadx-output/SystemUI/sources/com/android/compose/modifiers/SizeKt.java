package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import com.oplus.utrace.lib.HLogConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SizeKt {
    private static final Function1 SizeUnspecified = new PaddingKt$$ExternalSyntheticLambda0();

    public static final Modifier height(Modifier modifier, final Function1 function1) {
        return modifier.then(new SizeModifier((Function1) null, function1, (Function1) null, function1, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.SizeKt$height$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("height");
                inspectorInfo.setValue(function1);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), 5));
    }

    public static final Modifier size(Modifier modifier, final Function1 function1, final Function1 function12) {
        return modifier.then(new SizeModifier(function1, function12, function1, function12, true, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.SizeKt$size$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName(HLogConst.KEY_SIZE);
                inspectorInfo.getProperties().set("width", function1);
                inspectorInfo.getProperties().set("height", function12);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    public static final Modifier width(Modifier modifier, final Function1 function1) {
        return modifier.then(new SizeModifier(function1, (Function1) null, function1, (Function1) null, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.SizeKt$width$$inlined$debugInspectorInfo$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("width");
                inspectorInfo.setValue(function1);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo(), 10));
    }
}
