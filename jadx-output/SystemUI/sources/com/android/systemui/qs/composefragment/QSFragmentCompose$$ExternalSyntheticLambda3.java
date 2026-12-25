package com.android.systemui.qs.composefragment;

import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.layout.Placeable;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                int i2 = QSFragmentCompose.$r8$clinit;
                ((Placeable.PlacementScope) obj).place((Placeable) obj2, 0, 0, 0.0f);
                return Unit.INSTANCE;
            case 1:
                TransitionState.Transition transition = (TransitionState.Transition) obj;
                int i3 = QSFragmentCompose.$r8$clinit;
                String strM = FileProvider$$ExternalSyntheticOutline0.m("CollapsableQuickSettingsSTL ", SceneKeys.INSTANCE.getDebugName(transition));
                Integer num = (Integer) ((Map) obj2).remove(transition);
                Trace.endAsyncSection(strM, num != null ? num.intValue() : -1);
                return Unit.INSTANCE;
            default:
                int i4 = QSFragmentCompose.$r8$clinit;
                return Boolean.valueOf(((Number) ((State) obj2).getValue()).floatValue() < 1.0f);
        }
    }
}
