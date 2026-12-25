package com.android.wm.shell.draganddrop;

import android.app.PendingIntent;
import android.view.DragEvent;
import com.android.wm.shell.draganddrop.DragAndDropController;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ PendingIntent f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ DragEvent f$2;
    public /* synthetic */ Consumer f$3;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return DragAndDropController.lambda$onUnhandledDrop$4(this.f$0, this.f$1, this.f$2, this.f$3, (DragAndDropController.DragAndDropListener) obj);
    }
}
