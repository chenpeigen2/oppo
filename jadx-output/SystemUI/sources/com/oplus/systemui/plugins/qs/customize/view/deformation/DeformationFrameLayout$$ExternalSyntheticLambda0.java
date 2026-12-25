package com.oplus.systemui.plugins.qs.customize.view.deformation;

import android.widget.ImageView;
import com.android.systemui.R;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.plugins.qs.customize.view.tile.QsLabelView;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class DeformationFrameLayout$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DeformationFrameLayout f$0;

    public /* synthetic */ DeformationFrameLayout$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        DeformationFrameLayout deformationFrameLayout = this.f$0;
        switch (i) {
            case 0:
                return DeformationFrameLayout.m10386$r8$lambda$zpA7cGlsITLfLSWLUtyOOSDVM(deformationFrameLayout);
            case 1:
                return DeformationFrameLayout.$r8$lambda$eH2lPouLPBpSlyrez5R3hzy4Mes(deformationFrameLayout);
            case 2:
                DeformationFrameLayout.Companion companion = DeformationFrameLayout.Companion;
                return (ImageView) deformationFrameLayout.requireViewById(R.id.remove_icon_view);
            case 3:
                DeformationFrameLayout.Companion companion2 = DeformationFrameLayout.Companion;
                return (ImageView) deformationFrameLayout.requireViewById(R.id.disable_icon_view);
            case 4:
                DeformationFrameLayout.Companion companion3 = DeformationFrameLayout.Companion;
                DragBarView dragBarView = (DragBarView) deformationFrameLayout.requireViewById(R.id.drag_bar_view);
                DeformationFrameLayout.PressDragBarTouchListener pressDragBarTouchListener = new DeformationFrameLayout.PressDragBarTouchListener();
                pressDragBarTouchListener.this$0 = deformationFrameLayout;
                VarHandle.storeStoreFence();
                dragBarView.setOnTouchListener(pressDragBarTouchListener);
                return dragBarView;
            default:
                DeformationFrameLayout.Companion companion4 = DeformationFrameLayout.Companion;
                return (QsLabelView) deformationFrameLayout.requireViewById(R.id.tile_label);
        }
    }
}
