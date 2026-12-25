package com.oplus.drs.statistics.strategy;

import android.content.Context;
import android.os.Handler;
import android.util.ArrayMap;
import android.util.SparseArray;
import com.oplus.drs.statistics.OTrackContext;
import com.oplus.drs.statistics.agent.CommonAgent;
import com.oplus.drs.statistics.data.CommonBean;
import com.oplus.drs.statistics.strategy.WorkThread;
import java.lang.invoke.VarHandle;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChattyEventTracker {
    public boolean contextInitialized;
    public int mCacheCount;
    public Map mChattyEventMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.strategy.ChattyEventTracker$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ChattyEventTracker this$0;
        public /* synthetic */ String val$finalAppId;
        public /* synthetic */ Context val$finalContext;
        public /* synthetic */ CommonBean val$finalTrackInfo;

        @Override // java.lang.Runnable
        public final void run() {
            boolean zHasMessages;
            ChattyEventTracker chattyEventTracker = this.this$0;
            Context context = this.val$finalContext;
            String str = this.val$finalAppId;
            String logTag = this.val$finalTrackInfo.getLogTag();
            String eventID = this.val$finalTrackInfo.getEventID();
            String str2 = str + '|' + logTag + '|' + eventID;
            ChattyEvent chattyEvent = (ChattyEvent) ((ArrayMap) chattyEventTracker.mChattyEventMap).get(str2);
            if (chattyEvent == null) {
                ChattyEvent chattyEvent2 = new ChattyEvent();
                chattyEvent2.appId = str;
                chattyEvent2.logTag = logTag;
                chattyEvent2.eventId = eventID;
                VarHandle.storeStoreFence();
                chattyEvent2.times++;
                ((ArrayMap) chattyEventTracker.mChattyEventMap).put(str2, chattyEvent2);
            } else {
                chattyEvent.times++;
            }
            int i = chattyEventTracker.mCacheCount + 1;
            chattyEventTracker.mCacheCount = i;
            if (i >= 100) {
                chattyEventTracker.commit(context);
                return;
            }
            if (i == 1) {
                WorkThread workThread = WorkThread.getInstance();
                synchronized (workThread) {
                    Handler handler = workThread.mHandler;
                    zHasMessages = handler != null ? handler.hasMessages(1) : workThread.mPendingTaskMap.get(1) != null;
                }
                if (zHasMessages) {
                    return;
                }
                WorkThread workThread2 = WorkThread.getInstance();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = chattyEventTracker;
                anonymousClass2.val$finalContext2 = context;
                VarHandle.storeStoreFence();
                synchronized (workThread2) {
                    Handler handler2 = workThread2.mHandler;
                    if (handler2 != null) {
                        handler2.postDelayed(anonymousClass2, 300000L);
                        return;
                    }
                    SparseArray sparseArray = workThread2.mPendingTaskMap;
                    WorkThread.PendingTask pendingTask = new WorkThread.PendingTask();
                    pendingTask.runnable = anonymousClass2;
                    pendingTask.delayMillis = 300000L;
                    VarHandle.storeStoreFence();
                    sparseArray.put(1, pendingTask);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.drs.statistics.strategy.ChattyEventTracker$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ ChattyEventTracker this$0;
        public /* synthetic */ Context val$finalContext2;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.commit(this.val$finalContext2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ChattyEvent {
        public String appId;
        public String eventId;
        public String logTag;
        public int times;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class SingletonHolder {
        public static final ChattyEventTracker instance;

        static {
            ChattyEventTracker chattyEventTracker = new ChattyEventTracker();
            chattyEventTracker.mChattyEventMap = new ArrayMap();
            VarHandle.storeStoreFence();
            instance = chattyEventTracker;
        }
    }

    public static ChattyEventTracker getInstance() {
        return SingletonHolder.instance;
    }

    public final void commit(Context context) {
        if (!this.contextInitialized) {
            OTrackContext.createIfNeed("21000", context, null);
            this.contextInitialized = true;
        }
        for (ChattyEvent chattyEvent : ((ArrayMap) this.mChattyEventMap).values()) {
            CommonBean commonBean = new CommonBean(context, "21000", "001", "chatty_event");
            ArrayMap arrayMap = new ArrayMap();
            arrayMap.put("app_id", String.valueOf(chattyEvent.appId));
            arrayMap.put("log_tag", chattyEvent.logTag);
            arrayMap.put("event_id", chattyEvent.eventId);
            arrayMap.put("times", String.valueOf(chattyEvent.times));
            commonBean.setLogMap(arrayMap);
            CommonAgent.recordCommon(context, "21000", commonBean);
        }
        this.mCacheCount = 0;
        ((ArrayMap) this.mChattyEventMap).clear();
        WorkThread workThread = WorkThread.getInstance();
        synchronized (workThread) {
            try {
                Handler handler = workThread.mHandler;
                if (handler != null) {
                    handler.removeMessages(1);
                } else {
                    workThread.mPendingTaskMap.remove(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
