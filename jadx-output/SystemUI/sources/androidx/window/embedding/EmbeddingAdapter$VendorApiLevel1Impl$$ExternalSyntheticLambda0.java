package androidx.window.embedding;

import android.app.Activity;
import android.content.Intent;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class EmbeddingAdapter$VendorApiLevel1Impl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = true;
        Set set = this.f$0;
        switch (i) {
            case 0:
                Intent intent = (Intent) obj;
                Set set2 = set;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        if (((ActivityFilter) it.next()).matchesIntent(intent)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                Activity activity = (Activity) obj;
                Set set3 = set;
                if ((set3 instanceof Collection) && set3.isEmpty()) {
                    z = false;
                } else {
                    Iterator it2 = set3.iterator();
                    while (it2.hasNext()) {
                        if (((ActivityFilter) it2.next()).matchesActivity(activity)) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
