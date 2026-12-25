package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.MutableState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import platform.test.motion.compose.values.MotionTestValueScope;
import platform.test.motion.compose.values.MotionTestValuesProviderNode;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PatternBouncerKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Map f$0;
    public /* synthetic */ Map f$1;
    public /* synthetic */ Map f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map map = this.f$0;
        Map map2 = this.f$1;
        Map map3 = this.f$2;
        Boolean bool = (Boolean) this.f$3.getValue();
        bool.booleanValue();
        MotionTestValuesProviderNode.AnonymousClass1 anonymousClass1 = (MotionTestValuesProviderNode.AnonymousClass1) ((MotionTestValueScope) obj);
        anonymousClass1.exportAs(bool, MotionTestKeys.INSTANCE.getEntryCompleted());
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((Number) ((Animatable) ((Map.Entry) it.next()).getValue()).getValue()).floatValue()));
        }
        anonymousClass1.exportAs(arrayList, MotionTestKeys.INSTANCE.getDotAppearFadeIn());
        ArrayList arrayList2 = new ArrayList(map2.size());
        Iterator it2 = map2.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(((Number) ((Animatable) ((Map.Entry) it2.next()).getValue()).getValue()).floatValue()));
        }
        anonymousClass1.exportAs(arrayList2, MotionTestKeys.INSTANCE.getDotAppearMoveUp());
        ArrayList arrayList3 = new ArrayList(map3.size());
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            arrayList3.add(Float.valueOf(((Number) ((Animatable) ((Map.Entry) it3.next()).getValue()).getValue()).floatValue()));
        }
        anonymousClass1.exportAs(arrayList3, MotionTestKeys.INSTANCE.getDotScaling());
        return Unit.INSTANCE;
    }
}
