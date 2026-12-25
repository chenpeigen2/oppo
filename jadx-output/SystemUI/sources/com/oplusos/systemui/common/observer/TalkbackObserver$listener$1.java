package com.oplusos.systemui.common.observer;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.TalkbackObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TalkbackObserver$listener$1 implements IObserverListener {
    public /* synthetic */ TalkbackObserver this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        Context context = this.this$0.getContext();
        if (context == null) {
            return;
        }
        Context currentUserContext = MultiUserContentHelper.Companion.getCurrentUserContext(context);
        TalkbackObserver.Companion companion = TalkbackObserver.Companion;
        if (currentUserContext == null) {
            currentUserContext = context;
        }
        boolean zIsTalkbackEnabled = companion.isTalkbackEnabled(currentUserContext);
        Intent intent = new Intent(TalkbackObserver.ACTION_TALKBACK_SWITCH_CHAGNED);
        intent.putExtra(TalkbackObserver.EXTRA_TALKBACK_ENABLED, zIsTalkbackEnabled);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }
}
