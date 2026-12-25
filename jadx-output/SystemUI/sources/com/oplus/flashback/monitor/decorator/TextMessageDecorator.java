package com.oplus.flashback.monitor.decorator;

import com.oplus.flashback.model.data.ViewState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextMessageDecorator extends MessageDecorator {
    @Override // com.oplus.flashback.monitor.decorator.MessageDecorator
    public final void update(ViewState viewState) {
        super.update(viewState);
        this.message.addTags(2);
    }
}
