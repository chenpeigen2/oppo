package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        boolean z = true;
        Set set = this.f$0;
        Activity activity = (Activity) obj;
        switch (i) {
            case 0:
                Intent intent = (Intent) obj2;
                Set set2 = set;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (((SplitPairFilter) it.next()).matchesActivityIntentPair(activity, intent)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Activity activity2 = (Activity) obj2;
                Set set3 = set;
                if ((set3 instanceof Collection) && set3.isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = set3.iterator();
                    while (it2.hasNext()) {
                        if (((SplitPairFilter) it2.next()).matchesActivityPair(activity, activity2)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
