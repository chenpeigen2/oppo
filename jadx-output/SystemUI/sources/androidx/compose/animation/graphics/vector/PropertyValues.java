package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PropertyValues {
    private final List<Timestamp> timestamps = new ArrayList();

    public static FiniteAnimationSpec $r8$lambda$EpmxekOo5tTXNa1RItAxzym2k9Y(PropertyValues propertyValues, int i, Transition.Segment segment, Composer composer, int i2) {
        composer.startReplaceGroup(431650961);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(431650961, i2, -1, "androidx.compose.animation.graphics.vector.PropertyValues.createAnimationSpec.<anonymous> (Animator.kt:154)");
        }
        List<Timestamp> list = propertyValues.timestamps;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Timestamp timestamp = list.get(i3);
            arrayList.add(TuplesKt.to(Integer.valueOf(timestamp.getTimeMillis()), timestamp.asAnimationSpec()));
        }
        FiniteAnimationSpec finiteAnimationSpecCombined = AnimatorAnimationSpecsKt.combined(arrayList);
        if (!((Boolean) segment.getTargetState()).booleanValue()) {
            finiteAnimationSpecCombined = AnimatorAnimationSpecsKt.reversed(finiteAnimationSpecCombined, i);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return finiteAnimationSpecCombined;
    }

    public final Function3 createAnimationSpec(int i) {
        PropertyValues$$ExternalSyntheticLambda0 propertyValues$$ExternalSyntheticLambda0 = new PropertyValues$$ExternalSyntheticLambda0();
        propertyValues$$ExternalSyntheticLambda0.f$0 = this;
        propertyValues$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        return propertyValues$$ExternalSyntheticLambda0;
    }

    public abstract State createState(Transition transition, String str, int i, Composer composer, int i2);

    public final List<Timestamp> getTimestamps() {
        return this.timestamps;
    }
}
