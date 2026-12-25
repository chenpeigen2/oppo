package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.systemui.R;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.view.FpQLItemTextView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.BitmapUtils;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class FpQLItemTextView$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Context f$0;
    public /* synthetic */ FpQLItemTextView f$1;

    public /* synthetic */ FpQLItemTextView$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                Context context = this.f$0;
                FpQLItemTextView fpQLItemTextView = this.f$1;
                FpQLItemTextView.Companion companion = FpQLItemTextView.Companion;
                Bitmap bitmapDrawable2Bitmap = BitmapUtils.drawable2Bitmap(context.getDrawable(R.drawable.fp_ql_setting_empty));
                if (bitmapDrawable2Bitmap == null) {
                    return null;
                }
                int i = (int) fpQLItemTextView.mEmptyAppBitmapSize;
                return Bitmap.createScaledBitmap(bitmapDrawable2Bitmap, i, i, true);
            default:
                Context context2 = this.f$0;
                FpQLItemTextView fpQLItemTextView2 = this.f$1;
                FpQLItemTextView.Companion companion2 = FpQLItemTextView.Companion;
                Bitmap bitmapDrawable2Bitmap2 = BitmapUtils.drawable2Bitmap(context2.getDrawable(R.drawable.fp_ql_setting_remove));
                if (bitmapDrawable2Bitmap2 == null) {
                    return null;
                }
                int i2 = (int) fpQLItemTextView2.mRemoveBitmapSize;
                return Bitmap.createScaledBitmap(bitmapDrawable2Bitmap2, i2, i2, true);
        }
    }
}
