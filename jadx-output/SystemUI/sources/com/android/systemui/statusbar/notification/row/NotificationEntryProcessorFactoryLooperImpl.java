package com.android.systemui.statusbar.notification.row;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationEntryProcessorFactoryLooperImpl implements NotificationEntryProcessorFactory {
    private final Looper mMainLooper;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class HandlerProcessor extends Handler implements Processor {
        public static final Companion Companion = new Companion();
        private final Consumer<NotificationEntry> consumer;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes4.dex */
        public final class Companion {
        }

        public HandlerProcessor(Looper looper, Consumer<NotificationEntry> consumer) {
            super(looper);
            this.consumer = consumer;
        }

        public void cancel(NotificationEntry notificationEntry) {
            removeMessages(1, notificationEntry);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Unknown message type: "));
            } else {
                this.consumer.accept((NotificationEntry) message.obj);
            }
        }

        public void request(NotificationEntry notificationEntry) {
            if (hasMessages(1, notificationEntry)) {
                return;
            }
            sendMessage(Message.obtain(this, 1, notificationEntry));
        }
    }

    public NotificationEntryProcessorFactoryLooperImpl(Looper looper) {
        this.mMainLooper = looper;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationEntryProcessorFactory
    public Processor create(Consumer<NotificationEntry> consumer) {
        return new HandlerProcessor(this.mMainLooper, consumer);
    }
}
