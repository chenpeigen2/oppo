package com.android.personalcontext.ace.common.wrappers;

import android.service.personalcontext.hint.PublishedContextHint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class IPublishedContextHintKt {
    public static final List<PublishedContextHint> unwrapAll(Collection<? extends IPublishedContextHint> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            PublishedContextHint publishedContextHintUnwrap = ((IPublishedContextHint) it.next()).unwrap();
            if (publishedContextHintUnwrap != null) {
                arrayList.add(publishedContextHintUnwrap);
            }
        }
        return arrayList;
    }

    public static final IPublishedContextHint wrap(PublishedContextHint publishedContextHint) {
        return new PublishedContextHintWrapper(publishedContextHint);
    }
}
