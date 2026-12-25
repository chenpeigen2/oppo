package com.android.personalcontext.ace.common;

import android.service.personalcontext.hint.PublishedContextHint;
import android.service.personalcontext.insight.ContextInsight;
import android.service.personalcontext.insight.InsightCollection;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextHint;
import com.android.personalcontext.ace.common.wrappers.IPublishedContextHintKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrettyPrintUtils {
    public static final PrettyPrintUtils INSTANCE = new PrettyPrintUtils();

    public static void toPrettyPrintInternal(ContextInsight contextInsight, int i, Function1 function1, Function1 function12, StringBuilder sb) {
        Object objInvoke = function1.invoke(contextInsight);
        String simpleName = (objInvoke == null ? contextInsight : objInvoke).getClass().getSimpleName();
        String str = objInvoke != null ? "*" : "";
        sb.append(simpleName);
        sb.append(str);
        if (!(contextInsight instanceof InsightCollection) || ((InsightCollection) contextInsight).getInsights().isEmpty()) {
            return;
        }
        sb.append("[");
        if (i <= 0) {
            sb.append("...");
        } else {
            List listEmptyList = (List) function12.invoke(contextInsight);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Iterator it = listEmptyList.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int i3 = i2 + 1;
                toPrettyPrintInternal((ContextInsight) it.next(), i - 1, function1, function12, sb);
                if (i2 < listEmptyList.size() - 1) {
                    sb.append(", ");
                }
                i2 = i3;
            }
        }
        sb.append("]");
    }

    public final String toPrettyPrint(Collection<PublishedContextHint> collection, Function1 function1) {
        Collection<PublishedContextHint> collection2 = collection;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(IPublishedContextHintKt.wrap((PublishedContextHint) it.next()));
        }
        return toPrettyPrintWrapped(arrayList, function1);
    }

    public final String toPrettyPrintWrapped(Collection<? extends IPublishedContextHint> collection, Function1 function1) {
        PrettyPrintUtils$$ExternalSyntheticLambda0 prettyPrintUtils$$ExternalSyntheticLambda0 = new PrettyPrintUtils$$ExternalSyntheticLambda0();
        prettyPrintUtils$$ExternalSyntheticLambda0.f$0 = function1;
        VarHandle.storeStoreFence();
        return CollectionsKt___CollectionsKt.joinToString$default(collection, ", ", null, null, prettyPrintUtils$$ExternalSyntheticLambda0, 30);
    }

    public final String toPrettyPrint(ContextInsight contextInsight, int i, Function1 function1, Function1 function12) {
        StringBuilder sb = new StringBuilder();
        INSTANCE.getClass();
        toPrettyPrintInternal(contextInsight, i, function1, function12, sb);
        return sb.toString();
    }
}
