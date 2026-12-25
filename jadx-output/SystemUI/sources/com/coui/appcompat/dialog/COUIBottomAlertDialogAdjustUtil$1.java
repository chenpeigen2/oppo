package com.coui.appcompat.dialog;

import android.graphics.Point;
import android.view.View;
import android.view.Window;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class COUIBottomAlertDialogAdjustUtil$1 {
    public /* synthetic */ View val$anchorView;
    public /* synthetic */ Point val$extraOffsetPoint;
    public /* synthetic */ Point val$touchPositionPoint;
    public /* synthetic */ Window val$window;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIBottomAlertDialogAdjustUtil$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnLayoutChangeListener {
        public /* synthetic */ COUIBottomAlertDialogAdjustUtil$1 this$0;
        public /* synthetic */ View val$parentPanel;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.val$parentPanel.removeOnLayoutChangeListener(this);
            View view2 = this.val$parentPanel;
            COUIBottomAlertDialogAdjustUtil$1 cOUIBottomAlertDialogAdjustUtil$1 = this.this$0;
            Window window = cOUIBottomAlertDialogAdjustUtil$1.val$window;
            View view3 = cOUIBottomAlertDialogAdjustUtil$1.val$anchorView;
            Point point = cOUIBottomAlertDialogAdjustUtil$1.val$touchPositionPoint;
            Point point2 = cOUIBottomAlertDialogAdjustUtil$1.val$extraOffsetPoint;
            COUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0 cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0 = new COUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0();
            cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0.f$0 = window;
            cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0.f$1 = view3;
            cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0.f$2 = point;
            cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0.f$3 = point2;
            VarHandle.storeStoreFence();
            view2.post(cOUIBottomAlertDialogAdjustUtil$1$1$$ExternalSyntheticLambda0);
        }
    }
}
