package androidx.compose.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.TypeIntrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ComposedModifierKt {
    public static final Modifier composed(Modifier modifier, String str, Object obj, Object obj2, Object obj3, Function1 function1, Function3 function3) {
        return modifier.then(new KeyedComposedModifier3(str, obj, obj2, obj3, function1, function3));
    }

    public static final Modifier materializeImpl(final Composer composer, Modifier modifier) {
        if (modifier.all(new Function1() { // from class: androidx.compose.ui.ComposedModifierKt.materializeImpl.1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(!(((Modifier.Element) obj) instanceof ComposedModifier));
            }
        })) {
            return modifier;
        }
        composer.startReplaceableGroup(1219399079);
        Modifier modifier2 = (Modifier) modifier.foldIn(Modifier.Companion, new Function2() { // from class: androidx.compose.ui.ComposedModifierKt$materializeImpl$result$1
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Modifier modifier3 = (Modifier) obj;
                Modifier modifierMaterializeImpl = (Modifier.Element) obj2;
                if (modifierMaterializeImpl instanceof ComposedModifier) {
                    Function3 factory = ((ComposedModifier) modifierMaterializeImpl).getFactory();
                    TypeIntrinsics.beforeCheckcastToFunctionOfArity(3, factory);
                    modifierMaterializeImpl = ComposedModifierKt.materializeImpl(composer, (Modifier) factory.invoke(Modifier.Companion, composer, 0));
                }
                return modifier3.then(modifierMaterializeImpl);
            }
        });
        composer.endReplaceableGroup();
        return modifier2;
    }

    public static final Modifier materializeModifier(Composer composer, Modifier modifier) {
        composer.startReplaceGroup(439770924);
        Modifier modifierMaterializeImpl = materializeImpl(composer, modifier);
        composer.endReplaceGroup();
        return modifierMaterializeImpl;
    }

    public static final Modifier materializeWithCompositionLocalInjectionInternal(Composer composer, Modifier modifier) {
        return modifier == Modifier.Companion ? modifier : materializeModifier(composer, new CompositionLocalMapInjectionElement(composer.getCurrentCompositionLocalMap()).then(modifier));
    }

    public static final Modifier composed(Modifier modifier, String str, Object obj, Function1 function1, Function3 function3) {
        return modifier.then(new KeyedComposedModifier1(str, obj, function1, function3));
    }

    public static final Modifier composed(Modifier modifier, String str, Object obj, Object obj2, Function1 function1, Function3 function3) {
        return modifier.then(new KeyedComposedModifier2(str, obj, obj2, function1, function3));
    }

    public static final Modifier composed(Modifier modifier, Function1 function1, Function3 function3) {
        return modifier.then(new ComposedModifier(function1, function3));
    }

    public static final Modifier composed(Modifier modifier, String str, Object[] objArr, Function1 function1, Function3 function3) {
        return modifier.then(new KeyedComposedModifierN(str, objArr, function1, function3));
    }
}
