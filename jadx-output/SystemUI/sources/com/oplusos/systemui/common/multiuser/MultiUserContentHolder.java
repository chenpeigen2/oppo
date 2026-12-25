package com.oplusos.systemui.common.multiuser;

import android.database.ContentObserver;
import android.net.Uri;
import android.os.Trace;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MultiUserContentHolder {
    private Uri mUri;
    private WeakReference<ContentObserver> mWeakObserver;

    public MultiUserContentHolder(ContentObserver contentObserver, Uri uri) {
        this.mWeakObserver = new WeakReference<>(contentObserver);
        this.mUri = uri;
    }

    public final boolean isTarget(ContentObserver contentObserver) {
        return this.mWeakObserver.get() == contentObserver;
    }

    public final void onUserSwitch() {
        if (this.mWeakObserver.get() == null) {
            return;
        }
        ContentObserver contentObserver = this.mWeakObserver.get();
        contentObserver.getClass();
        Trace.traceBegin(8L, this.mUri.toString());
        contentObserver.dispatchChange(false);
        Trace.traceEnd(8L);
    }
}
