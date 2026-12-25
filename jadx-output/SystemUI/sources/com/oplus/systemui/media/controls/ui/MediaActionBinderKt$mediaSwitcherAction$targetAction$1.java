package com.oplus.systemui.media.controls.ui;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.dialog.MediaOutputDialogManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MediaActionBinderKt$mediaSwitcherAction$targetAction$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ MediaOutputDialogManager $mediaOutputDialogManager;

    @Override // java.lang.Runnable
    public final void run() {
        MediaOutputDialogManager.create$default(this.$mediaOutputDialogManager, this.$data.getPackageName(), true, null, false, true, null, false, 236);
    }
}
