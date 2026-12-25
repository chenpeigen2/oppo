package com.android.systemui;

import com.android.systemui.dump.nano.SystemUIProtoDump;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ProtoDumpable extends Dumpable {
    void dumpProto(SystemUIProtoDump systemUIProtoDump, String[] strArr);
}
