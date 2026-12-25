package com.android.personalcontext.ace.visualizer.compose;

import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ComposeViewFactoryImpl implements ComposeViewFactory {
    public static final Companion Companion = new Companion();
    public static final String TAG = "ComposeViewFactory";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.personalcontext.ace.visualizer.compose.ComposeViewFactory
    public View createComposeView(Context context, Function1 function1) {
        Log.i(TAG, "[AceEmbeddedLifecycle] Visualizer: createComposeView()");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        function1.invoke(composeView);
        return composeView;
    }
}
