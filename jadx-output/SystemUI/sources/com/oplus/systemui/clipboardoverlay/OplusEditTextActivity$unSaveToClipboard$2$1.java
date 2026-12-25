package com.oplus.systemui.clipboardoverlay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusEditTextActivity$unSaveToClipboard$2$1 implements Runnable {
    public /* synthetic */ OplusEditTextActivity this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusEditTextActivity oplusEditTextActivity = this.this$0;
        OplusEditTextActivity.access$handleClipboardData(oplusEditTextActivity, oplusEditTextActivity.mSensitive, oplusEditTextActivity.initialEditText);
    }
}
