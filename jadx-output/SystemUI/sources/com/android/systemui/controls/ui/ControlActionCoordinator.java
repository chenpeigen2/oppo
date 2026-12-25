package com.android.systemui.controls.ui;

import android.content.Context;
import android.service.controls.Control;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ControlActionCoordinator {
    void drag(ControlViewHolder controlViewHolder, boolean z);

    void enableActionOnTouch(String str);

    Context getActivityContext();

    WeakReference<Context> getActivityReference();

    void longPress(ControlViewHolder controlViewHolder);

    void runPendingAction(String str);

    void setActivityContext(Context context);

    void setActivityReference(WeakReference<Context> weakReference);

    void setValue(ControlViewHolder controlViewHolder, String str, float f);

    void toggle(ControlViewHolder controlViewHolder, String str, boolean z);

    void touch(ControlViewHolder controlViewHolder, String str, Control control);
}
