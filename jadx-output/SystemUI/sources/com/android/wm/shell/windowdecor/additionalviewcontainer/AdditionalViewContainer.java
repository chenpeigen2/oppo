package com.android.wm.shell.windowdecor.additionalviewcontainer;

import android.view.SurfaceControl;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AdditionalViewContainer {
    public abstract View getView();

    public abstract void releaseView();

    public abstract void setPosition(SurfaceControl.Transaction transaction, float f, float f2);
}
