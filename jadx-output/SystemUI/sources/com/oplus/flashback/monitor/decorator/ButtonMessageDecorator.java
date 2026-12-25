package com.oplus.flashback.monitor.decorator;

import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MessageUtils;
import com.oplus.flashbackmsgsdk.BasicMessage;
import com.oplus.flashbackmsgsdk.ButtonMessage;
import java.util.HashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ButtonMessageDecorator extends MessageDecorator {
    @Override // com.oplus.flashback.monitor.decorator.MessageDecorator
    public final void update(ViewState viewState) {
        super.update(viewState);
        BasicMessage basicMessage = this.message;
        Map map = MessageUtils.TEMPLATE;
        if (basicMessage instanceof ButtonMessage) {
            ButtonMessage buttonMessage = (ButtonMessage) basicMessage;
            int template = buttonMessage.getTemplate();
            HashMap<Integer, String> map2 = new HashMap<>();
            HashMap<Integer, byte[]> map3 = new HashMap<>();
            HashMap<Integer, Integer> map4 = new HashMap<>();
            HashMap<Integer, Integer> map5 = new HashMap<>();
            if (template == 2) {
                map2.put(1, MessageUtils.getButtonContent(viewState, 1));
                map4.put(1, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 1)));
                map5.put(1, Integer.valueOf(MessageUtils.getButtonContentColor(viewState, 1)));
            } else if (template == 3) {
                map2.put(0, MessageUtils.getButtonContent(viewState, 0));
                map2.put(2, MessageUtils.getButtonContent(viewState, 2));
                map4.put(0, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 0)));
                map4.put(2, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 2)));
                map5.put(0, Integer.valueOf(MessageUtils.getButtonContentColor(viewState, 0)));
                map5.put(2, Integer.valueOf(MessageUtils.getButtonContentColor(viewState, 2)));
            } else if (template == 4) {
                map3.put(0, MessageUtils.getButtonImage(viewState, 0));
                map3.put(1, MessageUtils.getButtonImage(viewState, 1));
                map3.put(2, MessageUtils.getButtonImage(viewState, 2));
                map4.put(0, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 0)));
                map4.put(1, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 1)));
                map4.put(2, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 2)));
            } else if (template == 5) {
                map3.put(0, MessageUtils.getButtonImage(viewState, 0));
                map3.put(2, MessageUtils.getButtonImage(viewState, 2));
                map4.put(0, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 0)));
                map4.put(2, Integer.valueOf(MessageUtils.getBackgroundColor(viewState, 2)));
            }
            buttonMessage.addTags(4);
            buttonMessage.setButtonContents(map2);
            buttonMessage.setImageButtonContents(map3);
            buttonMessage.setButtonBackgroundColors(map4);
            buttonMessage.setButtonContentColors(map5);
            this.message = buttonMessage;
        }
    }
}
