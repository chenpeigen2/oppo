package com.oplus.systemui.media.controls.ui;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class MediaControlPanelExtImp$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ ConstraintSet f$0;
    public /* synthetic */ MediaViewHolder f$1;
    public /* synthetic */ Function2 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ConstraintSet constraintSet = this.f$0;
        MediaViewHolder mediaViewHolder = this.f$1;
        Function2 function2 = this.f$2;
        MediaAction mediaAction = (MediaAction) obj;
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        if (mediaAction == null) {
            constraintSet.setVisibility(iIntValue, iIntValue2);
            mediaViewHolder.getAction(iIntValue).setEnabled(false);
            mediaViewHolder.getAction(iIntValue).setClickable(false);
        } else {
            constraintSet.setVisibility(iIntValue, 0);
            mediaViewHolder.getAction(iIntValue).setEnabled(true);
            mediaViewHolder.getAction(iIntValue).setClickable(true);
        }
        function2.invoke(mediaViewHolder.getAction(iIntValue), mediaAction);
        return Unit.INSTANCE;
    }
}
