package com.android.wm.shell.onehanded;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.SurfaceControl;
import com.android.wm.shell.R;
import com.oplus.onehanded.utils.OneHandedDeviceInfoUtils;
import com.oplus.transition.OplusTransitionReflectionHelper;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class OneHandedSurfaceTransactionHelper {
    private static final String TAG = "OneHandedSurfaceTransactionHelper";
    private Context mContext;
    private float mCornerRadius;
    private final float mCornerRadiusAdjustment;
    private final float mCornerRadiusFormRes;
    private final boolean mEnableCornerRadius;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    interface SurfaceControlTransactionFactory {
        SurfaceControl.Transaction getTransaction();
    }

    public OneHandedSurfaceTransactionHelper(Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        float dimension = resources.getDimension(17105757);
        this.mCornerRadiusAdjustment = dimension;
        float dimension2 = resources.getDimension(17105756) - dimension;
        this.mCornerRadiusFormRes = dimension2;
        this.mContext = context;
        this.mCornerRadius = OneHandedDeviceInfoUtils.getDeviceCornerRadius(context, dimension2);
        boolean z = resources.getBoolean(R.bool.config_one_handed_enable_round_corner);
        this.mEnableCornerRadius = z;
        Log.d(TAG, "OneHandedSurfaceTransactionHelper()  mCornerRadius=" + this.mCornerRadius + ",enable=" + z);
    }

    public OneHandedSurfaceTransactionHelper crop(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect) {
        transaction.setWindowCrop(surfaceControl, rect.width(), rect.height());
        return this;
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println("OneHandedSurfaceTransactionHelperstates: ");
        printWriter.print("  mEnableCornerRadius=");
        printWriter.println(this.mEnableCornerRadius);
        printWriter.print("  mCornerRadiusAdjustment=");
        printWriter.println(this.mCornerRadiusAdjustment);
        printWriter.print("  mCornerRadius=");
        printWriter.println(this.mCornerRadius);
    }

    public void onConfigurationChanged() {
        this.mCornerRadius = OneHandedDeviceInfoUtils.getDeviceCornerRadius(this.mContext, this.mCornerRadiusFormRes);
        Log.e(TAG, "onConfigurationChanged(), mCornerRadius=" + this.mCornerRadius);
    }

    public OneHandedSurfaceTransactionHelper round(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        if (this.mEnableCornerRadius) {
            OplusTransitionReflectionHelper.setCornerRadiusExt(transaction, surfaceControl, this.mCornerRadius, 2.5f, 1);
        }
        return this;
    }

    public OneHandedSurfaceTransactionHelper translate(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f) {
        transaction.setPosition(surfaceControl, 0.0f, f);
        return this;
    }
}
