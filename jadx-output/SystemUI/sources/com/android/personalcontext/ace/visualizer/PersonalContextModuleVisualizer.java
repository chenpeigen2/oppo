package com.android.personalcontext.ace.visualizer;

import com.android.personalcontext.ace.visualizer.compose.ComposeViewFactory;
import com.android.personalcontext.ace.visualizer.connector.VisualizerServiceConnector;
import com.android.personalcontext.ace.visualizer.session.VisualizerSessionFactory;
import com.android.personalcontext.ace.visualizer.templates.VisualizerTemplate;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PersonalContextModuleVisualizer {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final VisualizerTemplate provideCallVisualizerTemplate(Lazy lazy) {
            return (VisualizerTemplate) lazy.get();
        }

        public final ComposeViewFactory provideComposeViewFactory(Lazy lazy) {
            return (ComposeViewFactory) lazy.get();
        }

        public final VisualizerTemplate provideMessageVisualizerTemplate(Lazy lazy) {
            return (VisualizerTemplate) lazy.get();
        }

        public final VisualizerServiceConnector provideVisualizerServiceConnector(Lazy lazy) {
            return (VisualizerServiceConnector) lazy.get();
        }

        public final VisualizerSessionFactory provideVisualizerSessionFactory(Lazy lazy) {
            return (VisualizerSessionFactory) lazy.get();
        }
    }
}
