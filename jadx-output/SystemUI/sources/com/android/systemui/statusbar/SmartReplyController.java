package com.android.systemui.statusbar;

import android.util.ArraySet;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.ActionReceiver$$ExternalSyntheticOutline1;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SmartReplyController implements Dumpable {
    public IStatusBarService mBarService;
    public Callback mCallback;
    public NotificationClickNotifier mClickNotifier;
    public Set mSendingKeys;
    public NotificationVisibilityProvider mVisibilityProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("mSendingKeys: " + ((ArraySet) this.mSendingKeys).size());
        Iterator it = ((ArraySet) this.mSendingKeys).iterator();
        while (it.hasNext()) {
            ActionReceiver$$ExternalSyntheticOutline1.m(" * ", (String) it.next(), printWriter);
        }
    }

    public void setCallback(Callback callback) {
        this.mCallback = callback;
    }
}
