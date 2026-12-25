package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.Recomposer;
import kotlin.coroutines.EmptyCoroutineContext;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0 implements WindowRecomposerFactory {
    @Override // androidx.compose.ui.platform.WindowRecomposerFactory
    public final Recomposer createRecomposer(View view) {
        int i = WindowRecomposer_androidKt.$r8$clinit;
        return WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer(view, EmptyCoroutineContext.INSTANCE, null);
    }
}
