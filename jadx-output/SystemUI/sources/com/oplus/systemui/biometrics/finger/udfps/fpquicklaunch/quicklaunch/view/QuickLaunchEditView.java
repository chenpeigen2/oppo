package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Region;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchEditView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private final Lazy circleView$delegate;
    private Path graphicPath;
    private final Lazy iconView$delegate;
    private Paint paint;
    private final Region region;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QuickLaunchEditView(Context context) {
        super(context);
        QuickLaunchEditView$$ExternalSyntheticLambda0 quickLaunchEditView$$ExternalSyntheticLambda0 = new QuickLaunchEditView$$ExternalSyntheticLambda0(0);
        quickLaunchEditView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.circleView$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchEditView$$ExternalSyntheticLambda0);
        QuickLaunchEditView$$ExternalSyntheticLambda0 quickLaunchEditView$$ExternalSyntheticLambda02 = new QuickLaunchEditView$$ExternalSyntheticLambda0(1);
        quickLaunchEditView$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.iconView$delegate = LazyKt__LazyJVMKt.lazy(quickLaunchEditView$$ExternalSyntheticLambda02);
        Region region = new Region();
        this.region = region;
        this.paint = new Paint(1);
        this.graphicPath = new Path();
        int baseDisplayWidth = ScreenResolutionHelper.Companion.getInstance(((FrameLayout) this).mContext).getBaseDisplayWidth();
        int i = baseDisplayWidth / 2;
        this.graphicPath.moveTo(0.0f, 200.0f);
        float f = baseDisplayWidth;
        this.graphicPath.cubicTo(i - 350, -66.0f, i + 350, -66.0f, f, 200.0f);
        Path path = this.graphicPath;
        QuickLaunchData quickLaunchData = QuickLaunchData.INSTANCE;
        path.lineTo(f, quickLaunchData.getEditRegionHeight());
        this.graphicPath.lineTo(0.0f, quickLaunchData.getEditRegionHeight());
        this.graphicPath.close();
        region.setPath(this.graphicPath, new Region(0, 0, baseDisplayWidth, quickLaunchData.getEditRegionHeight()));
    }

    public final ImageView getCircleView() {
        return (ImageView) this.circleView$delegate.getValue();
    }

    public final ImageView getIconView() {
        return (ImageView) this.iconView$delegate.getValue();
    }

    public final Region getRegion() {
        return this.region;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public QuickLaunchEditView(Context context, AttributeSet attributeSet) {
        this(context);
    }

    public QuickLaunchEditView(Context context, AttributeSet attributeSet, int i) {
        this(context, null);
    }
}
