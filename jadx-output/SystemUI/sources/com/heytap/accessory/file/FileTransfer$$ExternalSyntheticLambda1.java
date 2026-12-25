package com.heytap.accessory.file;

import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FileTransfer$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FileTransfer f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ FileTransfer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$reject$2(this.f$1, this.f$2);
                break;
            default:
                this.f$0.lambda$cancel$3(this.f$1, this.f$2);
                break;
        }
    }
}
