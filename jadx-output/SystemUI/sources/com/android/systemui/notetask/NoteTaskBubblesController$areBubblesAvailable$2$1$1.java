package com.android.systemui.notetask;

import com.android.internal.infra.ServiceConnector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NoteTaskBubblesController$areBubblesAvailable$2$1$1 implements ServiceConnector.Job {
    public static final NoteTaskBubblesController$areBubblesAvailable$2$1$1 INSTANCE = new NoteTaskBubblesController$areBubblesAvailable$2$1$1();

    public final Object run(Object obj) {
        return Boolean.valueOf(((INoteTaskBubblesService) obj).areBubblesAvailable());
    }
}
