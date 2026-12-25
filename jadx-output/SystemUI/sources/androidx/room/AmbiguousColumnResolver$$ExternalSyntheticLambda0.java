package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbiguousColumnResolver$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ String[] f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        String[] strArr = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        List list2 = (List) obj3;
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(str, ((AmbiguousColumnResolver.ResultColumn) next).component1())) {
                    break;
                }
            }
            AmbiguousColumnResolver.ResultColumn resultColumn = (AmbiguousColumnResolver.ResultColumn) next;
            if (resultColumn == null) {
                return Unit.INSTANCE;
            }
            arrayList.add(Integer.valueOf(resultColumn.getIndex()));
        }
        ((List) ((ArrayList) list).get(i)).add(new AmbiguousColumnResolver.Match(new IntRange(iIntValue, iIntValue2 - 1, 1), arrayList));
        return Unit.INSTANCE;
    }
}
