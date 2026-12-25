package kotlin.properties;

import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Delegates {
    public static final Delegates INSTANCE = new Delegates();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.properties.Delegates$vetoable$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 extends ObservableProperty {
        public final /* synthetic */ Function3 $onChange;
        public final /* synthetic */ int $r8$classId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(Object obj, int i, Function3 function3) {
            super(obj);
            this.$r8$classId = i;
            this.$onChange = function3;
        }

        @Override // kotlin.properties.ObservableProperty
        public void afterChange(KProperty kProperty, Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 1:
                    this.$onChange.invoke(kProperty, obj, obj2);
                    break;
                default:
                    super.afterChange(kProperty, obj, obj2);
                    break;
            }
        }

        @Override // kotlin.properties.ObservableProperty
        public boolean beforeChange(KProperty kProperty, Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    return ((Boolean) this.$onChange.invoke(kProperty, obj, obj2)).booleanValue();
                default:
                    return super.beforeChange(kProperty, obj, obj2);
            }
        }
    }

    public final <T> ReadWriteProperty notNull() {
        return new NotNullVar();
    }

    public final <T> ReadWriteProperty observable(T t, Function3 function3) {
        return new AnonymousClass1(t, 1, function3);
    }

    public final <T> ReadWriteProperty vetoable(T t, Function3 function3) {
        return new AnonymousClass1(t, 0, function3);
    }
}
