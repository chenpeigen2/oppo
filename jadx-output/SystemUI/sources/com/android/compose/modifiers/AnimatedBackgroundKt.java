package com.android.compose.modifiers;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimatedBackgroundKt {
    private static final Function0 DefaultAlpha = new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda5();

    public static final Modifier animatedBackground(Modifier modifier, final Function0 function0, final Function0 function02, final Shape shape) {
        return modifier.then(new BackgroundElement(function0, function02, shape, InspectableValueKt.isDebugInspectorInfoEnabled ? new Function1() { // from class: com.android.compose.modifiers.AnimatedBackgroundKt$animatedBackground$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                InspectorInfo inspectorInfo = (InspectorInfo) obj;
                inspectorInfo.setName("background");
                inspectorInfo.setValue(function0);
                inspectorInfo.getProperties().set(LauncherMessenger.KEY_COLOR, function0);
                inspectorInfo.getProperties().set("alpha", function02);
                inspectorInfo.getProperties().set("shape", shape);
                return Unit.INSTANCE;
            }
        } : InspectableValueKt.getNoInspectorInfo()));
    }

    public static /* synthetic */ Modifier animatedBackground$default(Modifier modifier, Function0 function0, Function0 function02, Shape shape, int i) {
        if ((i & 2) != 0) {
            function02 = DefaultAlpha;
        }
        if ((i & 4) != 0) {
            shape = RectangleShapeKt.getRectangleShape();
        }
        return animatedBackground(modifier, function0, function02, shape);
    }
}
