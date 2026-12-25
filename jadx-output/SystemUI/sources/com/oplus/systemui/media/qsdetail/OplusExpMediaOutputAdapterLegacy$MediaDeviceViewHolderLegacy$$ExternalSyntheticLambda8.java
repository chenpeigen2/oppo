package com.oplus.systemui.media.qsdetail;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda8 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
        switch (i) {
            case 0:
                OplusExpMediaOutputSeekbar oplusExpMediaOutputSeekbar = mediaDeviceViewHolderLegacy.mSeekBar;
                if (oplusExpMediaOutputSeekbar.getLayoutDirection() != 1) {
                    oplusExpMediaOutputSeekbar.dispatchTouchEvent(motionEvent);
                    break;
                } else {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    mediaDeviceViewHolderLegacy.mIconAreaLayout.getLocationInWindow(iArr);
                    oplusExpMediaOutputSeekbar.getLocationInWindow(iArr2);
                    float f = iArr[0] - iArr2[0];
                    float f2 = iArr[1] - iArr2[1];
                    motionEvent.offsetLocation(f, f2);
                    oplusExpMediaOutputSeekbar.dispatchTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f, -f2);
                    break;
                }
            default:
                mediaDeviceViewHolderLegacy.mSeekBar.dispatchTouchEvent(motionEvent);
                break;
        }
        return false;
    }
}
