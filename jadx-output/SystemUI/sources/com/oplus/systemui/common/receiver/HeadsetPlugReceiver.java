package com.oplus.systemui.common.receiver;

import android.content.Context;
import android.content.Intent;
import com.oplusos.systemui.common.receiver.AbstractReceiver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HeadsetPlugReceiver extends AbstractReceiver {
    public static final String MICROPHONE = "microphone";
    public static final String STATE = "state";
    public boolean connected;
    public boolean hasMic;
    public static final Companion Companion = new Companion();
    private static final HeadsetPlugReceiver instance = new HeadsetPlugReceiver();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final HeadsetPlugReceiver getInstance() {
            return HeadsetPlugReceiver.instance;
        }
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public String[] getActions() {
        return new String[]{"android.intent.action.HEADSET_PLUG"};
    }

    public final boolean getConnected() {
        return this.connected;
    }

    public final boolean getHasMic() {
        return this.hasMic;
    }

    @Override // com.oplusos.systemui.common.receiver.AbstractReceiver
    public void onReceive(Context context, Intent intent) {
        this.connected = intent.getIntExtra("state", 0) != 0;
        this.hasMic = intent.getIntExtra(MICROPHONE, 0) != 0;
        super.onReceive(context, intent);
    }

    public final void setConnected(boolean z) {
        this.connected = z;
    }

    public final void setHasMic(boolean z) {
        this.hasMic = z;
    }
}
