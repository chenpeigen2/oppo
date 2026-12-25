package androidx.compose.ui.modifier;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ModifierLocalModifierNodeKt {
    public static final ModifierLocalMap modifierLocalMapOf(ModifierLocal modifierLocal, ModifierLocal modifierLocal2, ModifierLocal... modifierLocalArr) {
        Pair pair = TuplesKt.to(modifierLocal, null);
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TuplesKt.to(modifierLocal2, null));
        ArrayList arrayList = new ArrayList(modifierLocalArr.length);
        for (ModifierLocal modifierLocal3 : modifierLocalArr) {
            arrayList.add(TuplesKt.to(modifierLocal3, null));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Pair[0]));
        return new MultiLocalMap(pair, (Pair[]) spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()]));
    }

    public static final <T> ModifierLocalMap modifierLocalMapOf(ModifierLocal modifierLocal) {
        return new SingleLocalMap(modifierLocal);
    }

    public static final <T> ModifierLocalMap modifierLocalMapOf(Pair<? extends ModifierLocal, ? extends T> pair) {
        SingleLocalMap singleLocalMap = new SingleLocalMap(pair.getFirst());
        singleLocalMap.mo3898set$ui(pair.getFirst(), pair.getSecond());
        return singleLocalMap;
    }

    public static final ModifierLocalMap modifierLocalMapOf() {
        return EmptyMap.INSTANCE;
    }

    public static final ModifierLocalMap modifierLocalMapOf(Pair<? extends ModifierLocal, ? extends Object> pair, Pair<? extends ModifierLocal, ? extends Object> pair2, Pair<? extends ModifierLocal, ? extends Object>... pairArr) {
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(pair2);
        spreadBuilder.addSpread(pairArr);
        return new MultiLocalMap(pair, (Pair[]) spreadBuilder.list.toArray(new Pair[spreadBuilder.list.size()]));
    }
}
