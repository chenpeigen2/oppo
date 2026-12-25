package androidx.compose.foundation;

import android.view.Surface;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SurfaceCoroutineScope extends SurfaceScope, CoroutineScope {
    /* synthetic */ CoroutineContext getCoroutineContext();

    @Override // androidx.compose.foundation.SurfaceScope
    /* synthetic */ void onChanged(Surface surface, Function3 function3);

    @Override // androidx.compose.foundation.SurfaceScope
    /* synthetic */ void onDestroyed(Surface surface, Function1 function1);
}
