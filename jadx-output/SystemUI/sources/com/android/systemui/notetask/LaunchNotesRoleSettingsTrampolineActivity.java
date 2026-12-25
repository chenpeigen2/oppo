package com.android.systemui.notetask;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LaunchNotesRoleSettingsTrampolineActivity extends ComponentActivity {
    public static final String ACTION_MANAGE_NOTES_ROLE_FROM_QUICK_AFFORDANCE = "com.android.systemui.action.MANAGE_NOTES_ROLE_FROM_QUICK_AFFORDANCE";
    public static final Companion Companion = new Companion();
    private final NoteTaskController controller;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
    }

    public LaunchNotesRoleSettingsTrampolineActivity(NoteTaskController noteTaskController) {
        this.controller = noteTaskController;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.controller.startNotesRoleSetting(this, Intrinsics.areEqual(intent != null ? intent.getAction() : null, ACTION_MANAGE_NOTES_ROLE_FROM_QUICK_AFFORDANCE) ? NoteTaskEntryPoint.QUICK_AFFORDANCE : null);
        finish();
    }
}
