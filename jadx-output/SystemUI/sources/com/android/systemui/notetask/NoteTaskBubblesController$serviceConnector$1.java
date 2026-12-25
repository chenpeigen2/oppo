package com.android.systemui.notetask;

import android.os.IBinder;
import com.android.systemui.notetask.INoteTaskBubblesService;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class NoteTaskBubblesController$serviceConnector$1 implements Function {
    public static final NoteTaskBubblesController$serviceConnector$1 INSTANCE = new NoteTaskBubblesController$serviceConnector$1();

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return INoteTaskBubblesService.Stub.asInterface((IBinder) obj);
    }
}
