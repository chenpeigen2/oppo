package com.oplus.splitscreen;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.View;
import androidx.core.view.OneShotPreDrawListener;
import com.android.systemui.R;
import com.coui.appcompat.tooltips.COUIToolTips;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DividerRotationTips$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DividerRotationTips f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ DividerRotationTips$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DividerRotationTips dividerRotationTips = this.f$0;
                View view = this.f$1;
                SurfaceControl surfaceControl = this.f$2;
                int i = this.f$3;
                Rect rect = this.f$4;
                int i2 = this.f$5;
                COUIToolTips cOUIToolTips = dividerRotationTips.mTips;
                if (cOUIToolTips != null && cOUIToolTips.getContentView() != null) {
                    int i3 = 1;
                    dividerRotationTips.mTips.showWithDirection(view, 4, true);
                    View viewFindViewById = dividerRotationTips.mTips.getContentView().findViewById(R.id.dismissIv);
                    if (viewFindViewById != null) {
                        DividerRotationTips$$ExternalSyntheticLambda4 dividerRotationTips$$ExternalSyntheticLambda4 = new DividerRotationTips$$ExternalSyntheticLambda4();
                        dividerRotationTips$$ExternalSyntheticLambda4.f$0 = dividerRotationTips;
                        VarHandle.storeStoreFence();
                        viewFindViewById.setOnClickListener(dividerRotationTips$$ExternalSyntheticLambda4);
                        DividerRotationTips$$ExternalSyntheticLambda3 dividerRotationTips$$ExternalSyntheticLambda3 = new DividerRotationTips$$ExternalSyntheticLambda3(i3);
                        dividerRotationTips$$ExternalSyntheticLambda3.f$0 = dividerRotationTips;
                        dividerRotationTips$$ExternalSyntheticLambda3.f$2 = surfaceControl;
                        dividerRotationTips$$ExternalSyntheticLambda3.f$1 = viewFindViewById;
                        dividerRotationTips$$ExternalSyntheticLambda3.f$3 = i;
                        dividerRotationTips$$ExternalSyntheticLambda3.f$4 = rect;
                        dividerRotationTips$$ExternalSyntheticLambda3.f$5 = i2;
                        VarHandle.storeStoreFence();
                        OneShotPreDrawListener.add(viewFindViewById, dividerRotationTips$$ExternalSyntheticLambda3);
                        break;
                    }
                }
                break;
            default:
                DividerRotationTips.m10127$r8$lambda$Vd9ZpAMz_f5uJUG_Cn_caoDuhk(this.f$0, this.f$2, this.f$1, this.f$3, this.f$4, this.f$5);
                break;
        }
    }
}
