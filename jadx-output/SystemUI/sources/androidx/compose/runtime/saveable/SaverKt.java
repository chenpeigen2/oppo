package androidx.compose.runtime.saveable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class SaverKt {
    private static final Saver AutoSaver = Saver(new SaverKt$$ExternalSyntheticLambda0(), new SaverKt$$ExternalSyntheticLambda1());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.runtime.saveable.SaverKt$Saver$1, reason: invalid class name */
    public final class AnonymousClass1 implements Saver {
        public /* synthetic */ Function1 $restore;
        public /* synthetic */ Function2 $save;

        @Override // androidx.compose.runtime.saveable.Saver
        public final Object restore(Object obj) {
            return this.$restore.invoke(obj);
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final Object save(SaverScope saverScope, Object obj) {
            return this.$save.invoke(saverScope, obj);
        }
    }

    public static final <Original, Saveable> Saver Saver(Function2 function2, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$save = function2;
        anonymousClass1.$restore = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public static final <T> Saver autoSaver() {
        return AutoSaver;
    }
}
