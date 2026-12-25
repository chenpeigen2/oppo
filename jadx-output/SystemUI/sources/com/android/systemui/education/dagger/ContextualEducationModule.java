package com.android.systemui.education.dagger;

import com.android.systemui.CoreStartable;
import com.android.systemui.coroutines.TracingKt;
import dagger.Lazy;
import java.time.Clock;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ContextualEducationModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CoreStartable provideContextualEduUiCoordinator(Lazy lazy) {
            Object obj = lazy.get();
            obj.getClass();
            return (CoreStartable) obj;
        }

        public final CoreStartable provideContextualEducationInteractor(Lazy lazy) {
            Object obj = lazy.get();
            obj.getClass();
            return (CoreStartable) obj;
        }

        public final Clock provideEduClock() {
            return Clock.systemUTC();
        }

        public final CoroutineScope provideEduDataStoreScope(CoroutineDispatcher coroutineDispatcher) {
            return CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(SupervisorKt.SupervisorJob(null)).plus(TracingKt.newTracingContext("EduDataStoreScope")));
        }

        public final CoreStartable provideKeyboardTouchpadEduInteractor(Lazy lazy) {
            Object obj = lazy.get();
            obj.getClass();
            return (CoreStartable) obj;
        }
    }
}
