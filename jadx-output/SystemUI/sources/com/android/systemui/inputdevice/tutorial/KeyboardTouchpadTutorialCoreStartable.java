package com.android.systemui.inputdevice.tutorial;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import com.android.systemui.CoreStartable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.inputdevice.tutorial.ui.TutorialNotificationCoordinator;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import dagger.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardTouchpadTutorialCoreStartable implements CoreStartable {
    private final Context applicationContext;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Lazy tutorialNotificationCoordinator;

    public KeyboardTouchpadTutorialCoreStartable(Lazy lazy, BroadcastDispatcher broadcastDispatcher, Context context) {
        this.tutorialNotificationCoordinator = lazy;
        this.broadcastDispatcher = broadcastDispatcher;
        this.applicationContext = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ((TutorialNotificationCoordinator) this.tutorialNotificationCoordinator.get()).start();
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.inputdevice.tutorial.KeyboardTouchpadTutorialCoreStartable$registerTutorialBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Bundle extras;
                Intent intent2 = new Intent(this.this$0.applicationContext, (Class<?>) KeyboardTouchpadTutorialActivity.class);
                if (Build.IS_DEBUGGABLE && (extras = intent.getExtras()) != null) {
                    intent2.putExtras(extras);
                }
                this.this$0.applicationContext.startActivityAsUser(intent2, UserHandle.SYSTEM);
            }
        }, new IntentFilter("com.android.systemui.action.KEYBOARD_TOUCHPAD_TUTORIAL"), null, UserHandle.ALL, 2, 36);
    }
}
