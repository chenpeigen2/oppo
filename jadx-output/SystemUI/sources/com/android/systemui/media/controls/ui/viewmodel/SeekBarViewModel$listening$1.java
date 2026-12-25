package com.android.systemui.media.controls.ui.viewmodel;

import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SeekBarViewModel$listening$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $value;
    public /* synthetic */ SeekBarViewModel this$0;

    public /* synthetic */ SeekBarViewModel$listening$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SeekBarViewModel seekBarViewModel = this.this$0;
                boolean z = seekBarViewModel.listening;
                boolean z2 = this.$value;
                if (z != z2) {
                    seekBarViewModel.listening = z2;
                    seekBarViewModel.checkIfPollingNeeded(true);
                    SeekBarViewModel seekBarViewModel2 = this.this$0;
                    seekBarViewModel2.set_data(SeekBarViewModel.Progress.copy$default(seekBarViewModel2._data, false, false, false, false, null, 0, this.$value, false, false, null, 959));
                    break;
                }
                break;
            case 1:
                SeekBarViewModel seekBarViewModel3 = this.this$0;
                boolean z3 = seekBarViewModel3.panoramicAodState;
                boolean z4 = this.$value;
                if (z3 != z4) {
                    seekBarViewModel3.panoramicAodState = z4;
                    LogUtil.i$default("Media", "SeekBarViewModel", KeyguardLogger$$ExternalSyntheticOutline0.m("panoramicAodState=", z4), null, 8);
                    this.this$0.checkIfPollingNeeded(true);
                    SeekBarViewModel seekBarViewModel4 = this.this$0;
                    seekBarViewModel4.set_data(SeekBarViewModel.Progress.copy$default(seekBarViewModel4._data, false, false, false, false, null, 0, false, false, this.$value, null, 767));
                    break;
                }
                break;
            default:
                SeekBarViewModel seekBarViewModel5 = this.this$0;
                boolean z5 = seekBarViewModel5.screenState;
                boolean z6 = this.$value;
                if (z5 != z6) {
                    seekBarViewModel5.screenState = z6;
                    LogUtil.i$default("Media", "SeekBarViewModel", KeyguardLogger$$ExternalSyntheticOutline0.m("screenState=", z6), null, 8);
                    this.this$0.checkIfPollingNeeded(true);
                    break;
                }
                break;
        }
    }
}
