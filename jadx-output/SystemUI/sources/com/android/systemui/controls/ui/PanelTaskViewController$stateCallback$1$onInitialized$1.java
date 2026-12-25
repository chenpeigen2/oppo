package com.android.systemui.controls.ui;

import android.app.ActivityOptions;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Trace;
import com.android.systemui.R;
import com.android.systemui.util.ConvenienceExtensionsKt;
import com.android.wm.shell.taskview.TaskView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PanelTaskViewController$stateCallback$1$onInitialized$1 implements Runnable {
    public /* synthetic */ ActivityOptions $options;
    public /* synthetic */ PanelTaskViewController this$0;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int dimensionPixelSize = this.this$0.activityContext.getResources().getDimensionPixelSize(R.dimen.controls_panel_corner_radius);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = dimensionPixelSize;
        }
        TaskView taskView = this.this$0.getTaskView();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.setTint(0);
        taskView.setBackground(shapeDrawable);
        this.this$0.getTaskView().setClipToOutline(true);
        this.this$0.getTaskView().startActivity(this.this$0.pendingIntent, this.this$0.fillInIntent, this.$options, ConvenienceExtensionsKt.getBoundsOnScreen(this.this$0.getTaskView()));
        Trace.instant(4096L, "PanelTaskViewController - startActivity");
    }
}
