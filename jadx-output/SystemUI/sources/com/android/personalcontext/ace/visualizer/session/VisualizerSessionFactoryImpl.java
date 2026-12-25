package com.android.personalcontext.ace.visualizer.session;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VisualizerSessionFactoryImpl implements VisualizerSessionFactory {
    @Override // com.android.personalcontext.ace.visualizer.session.VisualizerSessionFactory
    public VisualizerSession createSession(View view) {
        return new VisualizerSession(view);
    }
}
