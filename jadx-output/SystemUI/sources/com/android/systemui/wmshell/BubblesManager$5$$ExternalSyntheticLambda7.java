package com.android.systemui.wmshell;

import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.wmshell.BubblesManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BubblesManager$5$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubblesManager.AnonymousClass5 f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ boolean f$2;

    public /* synthetic */ BubblesManager$5$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BubblesManager.AnonymousClass5 anonymousClass5 = this.f$0;
                ((SysUiStateImpl) ((SysUiState) this.f$1).setFlag(8388608L, this.f$2)).commitUpdate(anonymousClass5.this$0.mContext.getDisplayId());
                break;
            case 1:
                BubblesManager.AnonymousClass5 anonymousClass52 = this.f$0;
                SysUiState sysUiState = (SysUiState) this.f$1;
                boolean z = this.f$2;
                SysUiState flag = sysUiState.setFlag(16384L, z);
                BubblesManager bubblesManager = anonymousClass52.this$0;
                ((SysUiStateImpl) flag).commitUpdate(bubblesManager.mContext.getDisplayId());
                if (!z) {
                    ((SysUiStateImpl) sysUiState.setFlag(8388608L, false)).commitUpdate(bubblesManager.mContext.getDisplayId());
                    break;
                }
                break;
            default:
                BubblesManager.AnonymousClass5 anonymousClass53 = this.f$0;
                anonymousClass53.this$0.mTopUiController.setRequestTopUi(this.f$2, (String) this.f$1);
                break;
        }
    }
}
