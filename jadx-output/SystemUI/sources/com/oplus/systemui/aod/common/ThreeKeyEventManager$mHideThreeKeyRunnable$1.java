package com.oplus.systemui.aod.common;

import android.util.Log;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.off.AodThreekeyLayout;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ThreeKeyEventManager$mHideThreeKeyRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ThreeKeyEventManager this$0;

    public /* synthetic */ ThreeKeyEventManager$mHideThreeKeyRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        switch (this.$r8$classId) {
            case 0:
                AodThreekeyLayout aodThreekeyLayout = this.this$0.mView;
                if (aodThreekeyLayout != null) {
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, "AodThreekeyLayout", "hide");
                    }
                    aodThreekeyLayout.mAodData.setAodThreekeyIsInShow(false);
                    aodThreekeyLayout.setVisibility(4);
                    break;
                }
                break;
            default:
                AodThreekeyLayout aodThreekeyLayout2 = this.this$0.mView;
                if (aodThreekeyLayout2 != null) {
                    ThreeKeyEventManager threeKeyEventManager = this.this$0;
                    AodManager.getInstance(threeKeyEventManager.getContext()).acquireWakeLock(4100L);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                        Log.d("SystemUi--Aod", "ThreeKeyEventManager-->".concat("ShowThreeKey: state= " + threeKeyEventManager.mThreeKeyState.get() + ", " + aodThreekeyLayout2));
                    }
                    int i3 = threeKeyEventManager.mThreeKeyState.get();
                    if (LogUtil.getNormalDebug()) {
                        MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(i3, "showThreekey, state:", LogUtil.TAG_AOD, "AodThreekeyLayout");
                    }
                    aodThreekeyLayout2.mAodData.setAodThreekeyIsInShow(true);
                    if (i3 == 1) {
                        i = R.drawable.op_ic_silence;
                        i2 = R.string.volume_footer_slient;
                    } else if (i3 == 2) {
                        i = R.drawable.op_ic_vibrate;
                        i2 = R.string.volume_vibrate;
                    } else if (i3 != 3) {
                        i = 0;
                        i2 = 0;
                    } else {
                        i = R.drawable.op_ic_ring;
                        i2 = R.string.volume_footer_ring;
                    }
                    TextView textView = aodThreekeyLayout2.mTextView;
                    if (textView != null && i2 != 0) {
                        textView.setText(i2);
                    }
                    ImageView imageView = aodThreekeyLayout2.mThreeKeyIcon;
                    if (imageView != null) {
                        imageView.setImageResource(i);
                    }
                    aodThreekeyLayout2.bringToFront();
                    aodThreekeyLayout2.setVisibility(0);
                    threeKeyEventManager.mHandler.removeCallbacks(threeKeyEventManager.mHideThreeKeyRunnable);
                    threeKeyEventManager.mHandler.postDelayed(threeKeyEventManager.mHideThreeKeyRunnable, 4000L);
                    break;
                }
                break;
        }
    }
}
