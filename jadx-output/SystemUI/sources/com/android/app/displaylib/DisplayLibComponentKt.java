package com.android.app.displaylib;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.IWindowManager;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class DisplayLibComponentKt {
    public static final DisplayLibComponent createDisplayLibComponent(Context context, DisplayManager displayManager, IWindowManager iWindowManager, Handler handler, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher) {
        return new DaggerDisplayLibComponent$Factory().create(displayManager, iWindowManager, handler, coroutineScope, coroutineDispatcher, context.getContentResolver());
    }
}
