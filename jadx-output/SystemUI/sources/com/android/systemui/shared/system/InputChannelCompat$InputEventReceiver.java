package com.android.systemui.shared.system;

import android.os.Trace;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class InputChannelCompat$InputEventReceiver {
    public String mName;
    public AnonymousClass1 mReceiver;

    public final void dispose() {
        dispose();
        StringBuilder sb = new StringBuilder("InputMonitorCompat-");
        String str = this.mName;
        sb.append(str);
        sb.append(" receiver disposed");
        Trace.instant(4L, sb.toString());
        BluetoothUtils$$ExternalSyntheticOutline0.m("Input event receiver for monitor (", str, ") disposed", "InputMonitorCompat");
    }

    public void setBatchingEnabled(boolean z) {
        setBatchingEnabled(z);
    }
}
