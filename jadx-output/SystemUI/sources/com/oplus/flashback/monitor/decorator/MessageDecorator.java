package com.oplus.flashback.monitor.decorator;

import android.os.Bundle;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MessageUtils;
import com.oplus.flashback.utils.LogUtils;
import com.oplus.flashbackmsgsdk.BasicMessage;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class MessageDecorator extends BasicMessage {
    public BasicMessage message;

    public MessageDecorator(BasicMessage basicMessage) {
        this.message = basicMessage;
    }

    public BasicMessage getMessage() {
        return this.message;
    }

    public void setMessage(BasicMessage basicMessage) {
        this.message = basicMessage;
    }

    public void update(ViewState viewState) {
        int i;
        BasicMessage basicMessage = this.message;
        if (basicMessage != null) {
            basicMessage.setMessageId(System.identityHashCode(viewState));
            this.message.setTimestamp(System.currentTimeMillis());
            BasicMessage basicMessage2 = this.message;
            Map map = MessageUtils.TEMPLATE;
            basicMessage2.setPackageName(viewState.getLinkedAppName());
            BasicMessage basicMessage3 = this.message;
            int state = viewState.getState();
            if (state != 1) {
                i = 2;
                if (state != 2) {
                    if (state != 3) {
                        i = 4;
                        if (state != 4) {
                            i = 0;
                        }
                    } else {
                        i = 3;
                    }
                }
            } else {
                i = 1;
            }
            basicMessage3.setStatus(i);
            this.message.setIcon(MessageUtils.getImageViewImage(viewState, 3));
            this.message.setTitle(MessageUtils.getTextViewText(viewState, 5));
            this.message.setTitleColor(MessageUtils.getTextViewColor(viewState, 5));
            this.message.setTextContent(MessageUtils.getTextViewText(viewState, 6));
            this.message.setTextContentColor(MessageUtils.getTextViewColor(viewState, 6));
            this.message.setWindowBackgroundColor(MessageUtils.getBackgroundColor(viewState, 7));
            this.message.addTags(1);
            if (viewState.getReturnIntent() != null) {
                this.message.setReturnIntent(viewState.getReturnIntent().toUri(0));
            }
            LogUtils.d("MessageDecorator", "update data : " + viewState.getData());
            if (viewState.getData() != null) {
                viewState.getData().putString("key_message_reason", viewState.getReason());
                this.message.setData(viewState.getData());
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("key_message_reason", viewState.getReason());
                this.message.setData(bundle);
            }
            LogUtils.d("MessageDecorator", "update at last message : " + this.message);
        }
    }
}
