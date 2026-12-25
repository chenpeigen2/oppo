package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.util.NamedListenerSet;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class NotifEvent {
    private final String traceName;

    public NotifEvent(String str) {
        this.traceName = str;
    }

    public final void dispatchTo(NamedListenerSet namedListenerSet) {
        String str = this.traceName;
        if (!Trace.isTagEnabled(4096L)) {
            str = null;
        }
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Iterator<NamedListenerSet.NamedListener> itNamedIterator = namedListenerSet.namedIterator();
            while (itNamedIterator.hasNext()) {
                NamedListenerSet.NamedListener next = itNamedIterator.next();
                String name = next.getName();
                Object listener = next.getListener();
                if (!Trace.isTagEnabled(4096L)) {
                    name = null;
                }
                boolean z2 = name != null;
                if (z2) {
                    TraceUtilsKt.beginSlice(4096L, name);
                }
                try {
                    dispatchToListener((NotifCollectionListener) listener);
                    if (z2) {
                        Trace.traceEnd(4096L);
                    }
                } catch (Throwable th) {
                    if (z2) {
                        Trace.traceEnd(4096L);
                    }
                    throw th;
                }
            }
            if (z) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th2) {
            if (z) {
                Trace.traceEnd(4096L);
            }
            throw th2;
        }
    }

    public abstract void dispatchToListener(NotifCollectionListener notifCollectionListener);
}
