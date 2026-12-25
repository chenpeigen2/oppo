package com.android.systemui.statusbar.notification.collection.listbuilder.pluggable;

import android.os.Trace;
import com.oplus.systemui.notification.livealert.data.repository.NotificationLiveAlertFilterExImpl$rebuildNotificationFilterListener$1;
import com.oplus.systemui.notification.livealertfilter.NotificationLiveAlertFilterEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Pluggable {
    public PluggableListener mListener;
    public NotificationLiveAlertFilterEx.RebuildNotificationFilterListener mLiveAlertListener;
    public final String mName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface PluggableListener {
        void onPluggableInvalidated(Pluggable pluggable, String str);
    }

    public Pluggable(String str) {
        this.mName = str;
    }

    public final String getName() {
        return this.mName;
    }

    public final void invalidateList(String str) {
        PluggableListener pluggableListener = this.mListener;
        String str2 = this.mName;
        if (pluggableListener != null) {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "Pluggable<" + str2 + ">.invalidateList");
            }
            this.mListener.onPluggableInvalidated(this, str);
            Trace.endSection();
        }
        if (this.mLiveAlertListener != null) {
            if (Trace.isEnabled()) {
                Trace.traceBegin(4096L, "Pluggable<" + str2 + ">.invalidateList");
            }
            ((NotificationLiveAlertFilterExImpl$rebuildNotificationFilterListener$1) this.mLiveAlertListener).onRebuildNotificationFilter(str2);
            Trace.endSection();
        }
    }

    public void onCleanup() {
    }

    public final void setInvalidationListener(PluggableListener pluggableListener) {
        this.mListener = pluggableListener;
    }

    public final void setLiveAlertInvalidationListener(NotificationLiveAlertFilterEx.RebuildNotificationFilterListener rebuildNotificationFilterListener) {
        this.mLiveAlertListener = rebuildNotificationFilterListener;
    }
}
