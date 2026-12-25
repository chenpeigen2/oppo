package com.android.systemui.navigationbar.gestural;

import android.content.Context;
import android.os.Handler;
import com.android.internal.policy.GestureNavigationSettingsObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface GestureNavigationSettingsObserverFactory {
    GestureNavigationSettingsObserver create(Handler handler, Handler handler2, Context context, Runnable runnable);
}
