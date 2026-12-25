package com.android.systemui.haptics.msdl;

import com.android.systemui.CoreStartable;
import com.google.android.msdl.domain.MSDLPlayer;
import com.google.android.msdl.logging.MSDLEvent;
import java.io.PrintWriter;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MSDLCoreStartable implements CoreStartable {
    private final MSDLPlayer msdlPlayer;

    public MSDLCoreStartable(MSDLPlayer mSDLPlayer) {
        this.msdlPlayer = mSDLPlayer;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(this.msdlPlayer);
        printWriter.println("MSDL player history of the last 50 events:");
        Iterator<T> it = this.msdlPlayer.getHistory().iterator();
        while (it.hasNext()) {
            printWriter.println(String.valueOf((MSDLEvent) it.next()));
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
