package com.oplus.keyguard.plugin;

import android.graphics.Rect;
import android.os.Bundle;
import com.oplus.keyguard.IOplusStyleBaseUI;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BaseUIPlugin extends AbstractSubPlugin implements IOplusStyleBaseUI {
    @Override // com.oplus.keyguard.IOplusStyleBaseUI
    public Rect getBottomAreaRect() {
        Bundle bundleSendCommand = sendCommand("getBottomAreaRect", null);
        if (bundleSendCommand != null) {
            return (Rect) bundleSendCommand.getParcelable("rect", Rect.class);
        }
        return null;
    }
}
