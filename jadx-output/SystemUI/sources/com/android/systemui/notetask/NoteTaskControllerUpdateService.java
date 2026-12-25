package com.android.systemui.notetask;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NoteTaskControllerUpdateService extends LifecycleService {
    public static final Companion Companion = new Companion();
    private final NoteTaskController controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final Intent createIntent(Context context) {
            return new Intent(context, (Class<?>) NoteTaskControllerUpdateService.class);
        }
    }

    public NoteTaskControllerUpdateService(NoteTaskController noteTaskController) {
        this.controller = noteTaskController;
    }

    public final NoteTaskController getController() {
        return this.controller;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.controller.launchUpdateNoteTaskAsUser(getUser());
        stopSelf();
    }
}
