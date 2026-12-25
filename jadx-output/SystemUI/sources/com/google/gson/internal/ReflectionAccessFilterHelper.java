package com.google.gson.internal;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ReflectionAccessFilterHelper {
    public static void getFilterResult(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
    }
}
