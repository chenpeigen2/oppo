package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda12 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Function0) obj).invoke();
                return Boolean.TRUE;
            default:
                ResizeableItemFrameViewModel resizeableItemFrameViewModel = (ResizeableItemFrameViewModel) obj;
                float offset = resizeableItemFrameViewModel.getTopDragState().getOffset();
                Float fValueOf = Float.valueOf(offset);
                if ((Float.floatToRawIntBits(offset) & Integer.MAX_VALUE) >= 2139095040) {
                    fValueOf = null;
                }
                float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
                float offset2 = resizeableItemFrameViewModel.getBottomDragState().getOffset();
                Float fValueOf2 = (Float.floatToRawIntBits(offset2) & Integer.MAX_VALUE) < 2139095040 ? Float.valueOf(offset2) : null;
                return Boolean.valueOf((fFloatValue == 0.0f && (fValueOf2 != null ? fValueOf2.floatValue() : 0.0f) == 0.0f) ? false : true);
        }
    }
}
