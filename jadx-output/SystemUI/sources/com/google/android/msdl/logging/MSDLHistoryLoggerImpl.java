package com.google.android.msdl.logging;

import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MSDLHistoryLoggerImpl implements MSDLHistoryLogger {
    public int head;
    private final MSDLEvent[] history = new MSDLEvent[50];

    @Override // com.google.android.msdl.logging.MSDLHistoryLogger
    public void addEvent(MSDLEvent mSDLEvent) {
        MSDLEvent[] mSDLEventArr = this.history;
        int i = this.head;
        mSDLEventArr[i] = mSDLEvent;
        this.head = (i + 1) % 50;
    }

    @Override // com.google.android.msdl.logging.MSDLHistoryLogger
    public List<MSDLEvent> getHistory() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 50; i++) {
            MSDLEvent mSDLEvent = this.history[(this.head + i) % 50];
            if (mSDLEvent != null) {
                arrayList.add(mSDLEvent);
            }
        }
        return arrayList;
    }
}
