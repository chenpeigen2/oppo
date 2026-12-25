package com.oplus.systemui.media.seedling.client;

import com.android.systemui.media.dialog.MediaOutputDialogManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AbsMediaClient$loadAppIconAndUpdate$1 implements Runnable {
    public /* synthetic */ Object $appIcon;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AbsMediaClient this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (!this.this$0.isDestroyed) {
                    this.this$0.getAppIconLoader().update(this.$appIcon, this.this$0.getMediaData());
                    break;
                }
                break;
            default:
                MediaOutputDialogManager.create$default(this.this$0.getOutputDialogFactory(), (String) this.$appIcon, true, null, false, false, null, false, 248);
                break;
        }
    }
}
