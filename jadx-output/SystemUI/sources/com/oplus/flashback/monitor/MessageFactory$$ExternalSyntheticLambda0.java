package com.oplus.flashback.monitor;

import com.oplus.flashbackmsgsdk.BasicMessage;
import com.oplus.flashbackmsgsdk.ButtonMessage;
import com.oplus.flashbackmsgsdk.MediaMessage;
import com.oplus.flashbackmsgsdk.TextMessage;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MessageFactory$$ExternalSyntheticLambda0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() == 1) {
            TextMessage textMessage = new TextMessage();
            textMessage.addTags(2);
            return textMessage;
        }
        if (num.intValue() == 2) {
            ButtonMessage buttonMessage = new ButtonMessage();
            buttonMessage.addTags(4);
            return buttonMessage;
        }
        if (num.intValue() != 3) {
            return new BasicMessage();
        }
        MediaMessage mediaMessage = new MediaMessage();
        mediaMessage.addTags(8);
        return mediaMessage;
    }
}
