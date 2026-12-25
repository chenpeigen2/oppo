package androidx.fragment.app;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DefaultSpecialEffectsController$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Collection f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Collection collection = this.f$0;
        View view = (View) ((Map.Entry) obj).getValue();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        return Boolean.valueOf(CollectionsKt___CollectionsKt.contains(collection, view.getTransitionName()));
    }
}
