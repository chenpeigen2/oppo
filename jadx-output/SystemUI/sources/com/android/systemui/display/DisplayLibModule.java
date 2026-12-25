package com.android.systemui.display;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.IWindowManager;
import com.android.app.displaylib.DaggerDisplayLibComponent$DisplayLibComponentImpl;
import com.android.app.displaylib.DisplayLibComponent;
import com.android.app.displaylib.DisplayLibComponentKt;
import com.android.app.displaylib.DisplayRepository;
import com.android.app.displaylib.DisplaysWithDecorationsRepository;
import com.android.app.displaylib.DisplaysWithDecorationsRepositoryCompat;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DisplayLibModule {
    public static final DisplayLibModule INSTANCE = new DisplayLibModule();

    public final DisplayLibComponent displayLibComponent(Context context, DisplayManager displayManager, IWindowManager iWindowManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        return DisplayLibComponentKt.createDisplayLibComponent(context, displayManager, iWindowManager, handler, coroutineScope, coroutineDispatcher);
    }

    public final DisplayRepository providesDisplayRepositoryFromLib(DisplayLibComponent displayLibComponent) {
        return ((DaggerDisplayLibComponent$DisplayLibComponentImpl) displayLibComponent).getDisplayRepository();
    }

    public final DisplaysWithDecorationsRepositoryCompat providesDisplaysWithDecorationsRepositoryCompatFromLib(DisplayLibComponent displayLibComponent) {
        return ((DaggerDisplayLibComponent$DisplayLibComponentImpl) displayLibComponent).getDisplaysWithDecorationsRepositoryCompat();
    }

    public final DisplaysWithDecorationsRepository providesDisplaysWithDecorationsRepositoryFromLib(DisplayLibComponent displayLibComponent) {
        return ((DaggerDisplayLibComponent$DisplayLibComponentImpl) displayLibComponent).getDisplaysWithDecorationsRepository();
    }
}
