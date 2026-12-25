package androidx.datastore.core;

import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class DataMigrationInitializer$Companion$runMigrations$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<Function1> $cleanUps;
    final /* synthetic */ List<DataMigration> $migrations;
    int I$0;
    int I$1;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataMigrationInitializer$Companion$runMigrations$2(List list, List list2, Continuation continuation) {
        super(2, continuation);
        this.$migrations = list;
        this.$cleanUps = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DataMigrationInitializer$Companion$runMigrations$2 dataMigrationInitializer$Companion$runMigrations$2 = new DataMigrationInitializer$Companion$runMigrations$2(this.$migrations, this.$cleanUps, continuation);
        dataMigrationInitializer$Companion$runMigrations$2.L$0 = obj;
        return dataMigrationInitializer$Companion$runMigrations$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DataMigrationInitializer$Companion$runMigrations$2) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<DataMigration> list;
        List<Function1> list2;
        Iterator it;
        Object obj2;
        int i;
        Object obj3 = this.L$0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            list = this.$migrations;
            list2 = this.$cleanUps;
            it = list.iterator();
            obj = obj3;
            obj2 = obj;
            i = 0;
        } else if (i2 == 1) {
            int i3 = this.I$1;
            int i4 = this.I$0;
            Object obj4 = this.L$8;
            if (this.L$7 != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Object obj5 = this.L$6;
            Iterator it2 = (Iterator) this.L$5;
            Object obj6 = this.L$4;
            List<Function1> list3 = (List) this.L$3;
            Object obj7 = this.L$2;
            Iterable iterable = (Iterable) this.L$1;
            ResultKt.throwOnFailure(obj);
            if (((Boolean) obj).booleanValue()) {
                list3.add(new DataMigrationInitializer$Companion$runMigrations$2$1$1(1, null));
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                this.L$1 = SpillingKt.nullOutSpilledVariable(iterable);
                this.L$2 = SpillingKt.nullOutSpilledVariable(obj7);
                this.L$3 = list3;
                this.L$4 = SpillingKt.nullOutSpilledVariable(obj6);
                this.L$5 = it2;
                this.L$6 = SpillingKt.nullOutSpilledVariable(obj5);
                this.L$7 = SpillingKt.nullOutSpilledVariable(null);
                this.L$8 = SpillingKt.nullOutSpilledVariable(obj4);
                this.I$0 = i4;
                this.I$1 = i3;
                this.label = 2;
                throw null;
            }
            i = i4;
            obj = obj4;
            it = it2;
            list2 = list3;
            obj2 = obj7;
            list = iterable;
        } else {
            if (i2 != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.I$0;
            if (this.L$7 != null) {
                Status$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            it = (Iterator) this.L$5;
            list2 = (List) this.L$3;
            obj2 = this.L$2;
            list = (Iterable) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        if (!it.hasNext()) {
            return obj;
        }
        Object next = it.next();
        if (next != null) {
            Status$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
        this.L$2 = SpillingKt.nullOutSpilledVariable(obj2);
        this.L$3 = list2;
        this.L$4 = SpillingKt.nullOutSpilledVariable(obj);
        this.L$5 = it;
        this.L$6 = SpillingKt.nullOutSpilledVariable(next);
        this.L$7 = null;
        this.L$8 = obj;
        this.I$0 = i;
        this.I$1 = 0;
        this.label = 1;
        throw null;
    }
}
