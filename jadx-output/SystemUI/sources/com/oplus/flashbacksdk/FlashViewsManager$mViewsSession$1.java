package com.oplus.flashbacksdk;

import com.oplus.flashbacksdk.FlashViewsManager;
import com.oplus.flashbacksdk.IViewsSession;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashViewsManager$mViewsSession$1 extends IViewsSession.Stub {
    final /* synthetic */ FlashViewsManager this$0;

    public FlashViewsManager$mViewsSession$1(FlashViewsManager flashViewsManager) {
        this.this$0 = flashViewsManager;
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public void destroy() {
        FlashViewsManager flashViewsManager = this.this$0;
        FlashViewsManager.unbindService$default(flashViewsManager, flashViewsManager.mContext, false, 2, null);
        FlashViewsManager.mUiHandler.post(new Runnable() { // from class: com.oplus.flashbacksdk.FlashViewsManager$mViewsSession$1$destroy$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.this$0.mResultCallback.onDestroyed();
            }
        });
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public String getAuthCode() {
        return "AuthCode";
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public String getPackageName() {
        return this.this$0.mContext.getPackageName();
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public int getSdkVersion() {
        return this.this$0.getVersion();
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public void onClick(int i) {
        synchronized (this.this$0.mViewEventLock) {
            try {
                HashMap map = this.this$0.mViewEvents;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((Number) entry.getKey()).intValue() == i && ((FlashViewsManager.Companion.ViewEvent) entry.getValue()).getEventType() == 1) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    final FlashViewsManager.Companion.ViewEvent viewEvent = (FlashViewsManager.Companion.ViewEvent) ((Map.Entry) it.next()).getValue();
                    FlashViewsManager.mUiHandler.post(new Runnable() { // from class: com.oplus.flashbacksdk.FlashViewsManager$mViewsSession$1$onClick$1$2$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            viewEvent.getViewClickListener().onClick();
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.flashbacksdk.IViewsSession
    public void onLongClick(int i) {
    }
}
