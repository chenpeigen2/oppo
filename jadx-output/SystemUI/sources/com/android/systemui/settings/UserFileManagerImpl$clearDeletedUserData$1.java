package com.android.systemui.settings;

import java.io.File;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UserFileManagerImpl$clearDeletedUserData$1 implements Runnable {
    public /* synthetic */ UserFileManagerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        UserFileManagerImpl userFileManagerImpl = this.this$0;
        UserFileManagerImpl.access$deleteFiles(userFileManagerImpl, userFileManagerImpl.context.getFilesDir());
        UserFileManagerImpl.access$deleteFiles(this.this$0, new File(this.this$0.context.getDataDir(), UserFileManagerImpl.SHARED_PREFS));
    }
}
