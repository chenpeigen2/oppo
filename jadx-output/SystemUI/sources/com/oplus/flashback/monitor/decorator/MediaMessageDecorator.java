package com.oplus.flashback.monitor.decorator;

import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.monitor.MessageUtils;
import com.oplus.flashbackmsgsdk.BasicMessage;
import com.oplus.flashbackmsgsdk.MediaMessage;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaMessageDecorator extends MessageDecorator {
    @Override // com.oplus.flashback.monitor.decorator.MessageDecorator
    public final void update(ViewState viewState) {
        super.update(viewState);
        BasicMessage basicMessage = this.message;
        Map map = MessageUtils.TEMPLATE;
        if (basicMessage instanceof MediaMessage) {
            MediaMessage mediaMessage = (MediaMessage) basicMessage;
            int template = mediaMessage.getTemplate();
            mediaMessage.setMedia(MessageUtils.getImageViewImage(viewState, 4));
            if (template == 7) {
                mediaMessage.setButtonContent(MessageUtils.getButtonContent(viewState, 1));
                mediaMessage.setButtonContentColor(MessageUtils.getButtonContentColor(viewState, 1));
                mediaMessage.setButtonBackgroundColor(MessageUtils.getBackgroundColor(viewState, 1));
            } else if (template == 8) {
                mediaMessage.setImageButtonContent(MessageUtils.getButtonImage(viewState, 1));
                mediaMessage.setButtonBackgroundColor(MessageUtils.getBackgroundColor(viewState, 1));
            }
            mediaMessage.addTags(8);
            this.message = mediaMessage;
        }
    }
}
