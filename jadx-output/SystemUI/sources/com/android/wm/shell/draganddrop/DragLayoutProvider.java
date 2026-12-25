package com.android.wm.shell.draganddrop;

import android.content.res.Configuration;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.view.ViewGroup;
import android.window.WindowContainerToken;
import com.android.internal.logging.InstanceId;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DragLayoutProvider {
    void addDraggingView(ViewGroup viewGroup);

    boolean drop(DragEvent dragEvent, SurfaceControl surfaceControl, WindowContainerToken windowContainerToken, Runnable runnable);

    void dump(PrintWriter printWriter, String str);

    boolean hasDropped();

    void hide(DragEvent dragEvent, Runnable runnable);

    boolean isInPocketStudioMode(DragEvent dragEvent);

    void onConfigChanged(Configuration configuration);

    void prepare(DragSession dragSession, InstanceId instanceId);

    void show();

    void update(DragEvent dragEvent);

    void updateSession(DragSession dragSession);
}
