package com.android.systemui.notetask;

import android.app.role.RoleManager;
import android.hardware.input.InputManager;
import android.hardware.input.KeyGestureEvent;
import android.os.Build;
import android.os.UserHandle;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.settings.UserTracker;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Reflection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskInitializer {
    private final Executor backgroundExecutor;
    private final NoteTaskInitializer$callbacks$1 callbacks;
    private final NoteTaskController controller;
    private final InputManager inputManager;
    public final boolean isEnabled;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Optional<Bubbles> optionalBubbles;
    private final RoleManager roleManager;
    private final UserTracker userTracker;

    public NoteTaskInitializer(NoteTaskController noteTaskController, RoleManager roleManager, Optional<Bubbles> optional, UserTracker userTracker, KeyguardUpdateMonitor keyguardUpdateMonitor, InputManager inputManager, Executor executor, boolean z) {
        this.controller = noteTaskController;
        this.roleManager = roleManager;
        this.optionalBubbles = optional;
        this.userTracker = userTracker;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.inputManager = inputManager;
        this.backgroundExecutor = executor;
        this.isEnabled = z;
        NoteTaskInitializer$callbacks$1 noteTaskInitializer$callbacks$1 = new NoteTaskInitializer$callbacks$1();
        noteTaskInitializer$callbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callbacks = noteTaskInitializer$callbacks$1;
    }

    public static final void access$handleKeyGestureEvent(NoteTaskInitializer noteTaskInitializer, KeyGestureEvent keyGestureEvent) {
        if (keyGestureEvent.getKeyGestureType() != 33) {
            return;
        }
        boolean z = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(NoteTaskInitializer.class).getSimpleName();
        int i = 1;
        if (keyGestureEvent.getKeycodes().length == 1) {
            int i2 = 0;
            if (keyGestureEvent.getKeycodes()[0] == 311) {
                Executor executor = noteTaskInitializer.backgroundExecutor;
                NoteTaskInitializer$handleKeyGestureEvent$2 noteTaskInitializer$handleKeyGestureEvent$2 = new NoteTaskInitializer$handleKeyGestureEvent$2(i2);
                noteTaskInitializer$handleKeyGestureEvent$2.this$0 = noteTaskInitializer;
                VarHandle.storeStoreFence();
                executor.execute(noteTaskInitializer$handleKeyGestureEvent$2);
                return;
            }
        }
        Executor executor2 = noteTaskInitializer.backgroundExecutor;
        NoteTaskInitializer$handleKeyGestureEvent$2 noteTaskInitializer$handleKeyGestureEvent$22 = new NoteTaskInitializer$handleKeyGestureEvent$2(i);
        noteTaskInitializer$handleKeyGestureEvent$22.this$0 = noteTaskInitializer;
        VarHandle.storeStoreFence();
        executor2.execute(noteTaskInitializer$handleKeyGestureEvent$22);
    }

    public final void initialize() {
        boolean z = Build.IS_DEBUGGABLE;
        Reflection.getOrCreateKotlinClass(NoteTaskInitializer.class).getSimpleName();
        if (!this.isEnabled || this.optionalBubbles.isEmpty()) {
            return;
        }
        this.inputManager.registerKeyGestureEventHandler(CollectionsKt__CollectionsJVMKt.listOf(33), this.callbacks);
        this.roleManager.addOnRoleHoldersChangedListenerAsUser(this.backgroundExecutor, this.callbacks, UserHandle.ALL);
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        if (keyguardUpdateMonitor.mUserManager.isUserUnlocked(this.userTracker.getUserId())) {
            this.controller.updateNoteTaskForCurrentUserAndManagedProfiles();
        }
        this.keyguardUpdateMonitor.registerCallback(this.callbacks);
        this.userTracker.addCallback(this.callbacks, this.backgroundExecutor);
    }
}
