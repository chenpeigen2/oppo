package com.android.personalcontext.ace.visualizer.session;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualizerSession {
    private final ViewLifecycle lifecycle;
    private final View view;

    public VisualizerSession(View view) {
        this.view = view;
        ViewLifecycle viewLifecycle = new ViewLifecycle();
        viewLifecycle.attachToView(view);
        this.lifecycle = viewLifecycle;
    }

    public final void destroy() {
        this.lifecycle.destroy();
    }

    public final View getView() {
        return this.view;
    }
}
