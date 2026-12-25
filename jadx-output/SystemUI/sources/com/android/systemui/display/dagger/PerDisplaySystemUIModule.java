package com.android.systemui.display.dagger;

import android.content.Context;
import android.view.Display;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.app.displaylib.DisplayRepository;
import com.android.systemui.CameraProtectionLoader;
import com.android.systemui.CameraProtectionLoaderImpl;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.display.shared.DisplayNotFoundException;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface PerDisplaySystemUIModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final CameraProtectionLoader cameraProtectionLoader(CameraProtectionLoaderImpl.Factory factory, Context context) {
            return factory.create(context);
        }

        public final Display provideDisplay(int i, DisplayRepository displayRepository) {
            Display display = displayRepository.getDisplay(i);
            if (display != null) {
                return display;
            }
            throw new DisplayNotFoundException(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Couldn't get the display with id="));
        }

        public final CoroutineScope provideDisplayAwareMainCoroutineScope(CoroutineContext coroutineContext, int i) {
            return CoroutineScopeKt.CoroutineScope(coroutineContext.plus(TracingKt.newTracingContext("DisplayAwareMainScope(id=" + i + ")")));
        }

        public final Context provideDisplayContext(Display display, Context context) {
            if (display.getDisplayId() == 0) {
                return context;
            }
            Context contextCreateDisplayContext = context.createDisplayContext(display);
            contextCreateDisplayContext.getClass();
            return contextCreateDisplayContext;
        }

        public final CoroutineScope provideDisplayCoroutineScope(CoroutineDispatcher coroutineDispatcher, int i) {
            return CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(TracingKt.newTracingContext("DisplayScope(id=" + i + ")")));
        }

        public final int provideDisplayId(int i) {
            return i;
        }
    }
}
