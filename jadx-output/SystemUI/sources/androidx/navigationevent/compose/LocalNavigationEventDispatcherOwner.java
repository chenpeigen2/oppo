package androidx.navigationevent.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.navigationevent.NavigationEventDispatcherOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalNavigationEventDispatcherOwner {
    public static final LocalNavigationEventDispatcherOwner INSTANCE = new LocalNavigationEventDispatcherOwner();
    private static final ProvidableCompositionLocal<NavigationEventDispatcherOwner> LocalNavigationEventDispatcherOwner = CompositionLocalKt.compositionLocalWithHostDefaultOf(LocalNavigationEventDispatcherOwner_androidKt.getNavigationEventDispatcherOwnerHostDefaultKey());

    public final NavigationEventDispatcherOwner getCurrent(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-942026292, i, -1, "androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner.<get-current> (LocalNavigationEventDispatcherOwner.kt:37)");
        }
        NavigationEventDispatcherOwner navigationEventDispatcherOwner = (NavigationEventDispatcherOwner) composer.consume(LocalNavigationEventDispatcherOwner);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return navigationEventDispatcherOwner;
    }

    public final ProvidedValue provides(NavigationEventDispatcherOwner navigationEventDispatcherOwner) {
        return LocalNavigationEventDispatcherOwner.provides(navigationEventDispatcherOwner);
    }
}
