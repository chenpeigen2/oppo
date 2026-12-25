package com.oplus.pantanal.seedling.unlock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import com.oplus.pantanal.seedling.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UserUnlockManager {
    private static final String TAG = "UserUnlockManager";
    public static final UserUnlockManager INSTANCE = new UserUnlockManager();
    private static AtomicBoolean hasInit = new AtomicBoolean(false);
    private static final Lazy observers$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantanal.seedling.unlock.UserUnlockManager$observers$2
        @Override // kotlin.jvm.functions.Function0
        public final List<Function1> invoke() {
            return new ArrayList();
        }
    });
    private static final BroadcastReceiver userUnlockReceiver = new UserUnlockManager$userUnlockReceiver$1();

    public static final void access$notifyAllObserver(UserUnlockManager userUnlockManager, boolean z) {
        userUnlockManager.getClass();
        Logger.INSTANCE.i(TAG, "notifyAllObserver,isSupport:" + z);
        Iterator<T> it = userUnlockManager.getObservers().iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.valueOf(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Function1> getObservers() {
        return (List) observers$delegate.getValue();
    }

    public final void init(Context context, Function1 function1) {
        if (hasInit.compareAndSet(false, true)) {
            Logger.INSTANCE.i(TAG, "init");
            getObservers().add(function1);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            context.registerReceiver(userUnlockReceiver, intentFilter);
        }
    }

    public final void release(Context context) {
        Logger.INSTANCE.i(TAG, "release");
        if (hasInit.compareAndSet(true, false)) {
            context.unregisterReceiver(userUnlockReceiver);
            getObservers().clear();
        }
    }
}
