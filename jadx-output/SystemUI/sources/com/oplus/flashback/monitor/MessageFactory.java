package com.oplus.flashback.monitor;

import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.decorator.ButtonMessageDecorator;
import com.oplus.flashback.monitor.decorator.MediaMessageDecorator;
import com.oplus.flashback.monitor.decorator.MessageDecorator;
import com.oplus.flashback.monitor.decorator.TextMessageDecorator;
import com.oplus.flashbackmsgsdk.BasicMessage;
import com.oplus.flashbackmsgsdk.ButtonMessage;
import com.oplus.flashbackmsgsdk.MediaMessage;
import com.oplus.flashbackmsgsdk.TextMessage;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MessageFactory {
    public static final MessageFactory$$ExternalSyntheticLambda0 FACTORY = new MessageFactory$$ExternalSyntheticLambda0();

    public static void updateMessage(BasicMessage basicMessage, ViewState viewState) {
        Map map = MessageUtils.TEMPLATE;
        (basicMessage instanceof TextMessage ? new TextMessageDecorator(basicMessage) : basicMessage instanceof ButtonMessage ? new ButtonMessageDecorator(basicMessage) : basicMessage instanceof MediaMessage ? new MediaMessageDecorator(basicMessage) : new MessageDecorator(basicMessage)).update(viewState);
    }
}
