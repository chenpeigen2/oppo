package com.android.systemui.notetask.shortcut;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LaunchNoteTaskActivity extends ComponentActivity {
    public static final Companion Companion = new Companion();
    private final NoteTaskController controller;
    private final WindowingModeFetcher windowingModeFetcher;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final ComponentName createComponent(Context context) {
            return new ComponentName(context, (Class<?>) LaunchNoteTaskActivity.class);
        }

        public final Intent createIntent(Context context) {
            Intent intent = new Intent(context, (Class<?>) LaunchNoteTaskActivity.class);
            intent.setAction("android.intent.action.CREATE_NOTE");
            return intent;
        }
    }

    public LaunchNoteTaskActivity(NoteTaskController noteTaskController, WindowingModeFetcher windowingModeFetcher) {
        this.controller = noteTaskController;
        this.windowingModeFetcher = windowingModeFetcher;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.controller.showNoteTaskAsUser(this.windowingModeFetcher.isInMultiWindowMode(this) ? NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT_LAUNCH_IN_ACTIVITY : NoteTaskEntryPoint.WIDGET_PICKER_SHORTCUT, getUser());
        finish();
    }
}
