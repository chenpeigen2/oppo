package com.android.systemui.notetask;

import android.content.Intent;
import com.android.systemui.notetask.NoteTaskLaunchMode;
import com.oplus.transition.OplusAnimationController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NoteTaskControllerKt {
    public static final Intent access$createNoteTaskIntent(NoteTaskInfo noteTaskInfo, boolean z) {
        Intent intent = new Intent("android.intent.action.CREATE_NOTE");
        intent.setPackage(noteTaskInfo.getPackageName());
        intent.putExtra("android.intent.extra.USE_STYLUS_MODE", z);
        intent.addFlags(268435456);
        if (Intrinsics.areEqual(noteTaskInfo.getLaunchMode(), NoteTaskLaunchMode.Activity.INSTANCE)) {
            intent.addFlags(134217728);
            intent.addFlags(OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        }
        return intent;
    }
}
