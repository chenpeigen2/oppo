package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SelectionAdjustment$Companion$Word$1$1 implements BoundaryFunction {
    public final /* synthetic */ int $r8$classId;
    public static final SelectionAdjustment$Companion$Word$1$1 INSTANCE$1 = new SelectionAdjustment$Companion$Word$1$1(1);
    public static final SelectionAdjustment$Companion$Word$1$1 INSTANCE = new SelectionAdjustment$Companion$Word$1$1(0);

    public /* synthetic */ SelectionAdjustment$Companion$Word$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.foundation.text.selection.BoundaryFunction
    /* renamed from: getBoundary-fzxv0v0 */
    public final long mo961getBoundaryfzxv0v0(SelectableInfo selectableInfo, int i) {
        switch (this.$r8$classId) {
            case 0:
                return selectableInfo.getTextLayoutResult().m4206getWordBoundaryjx7JFs(i);
            default:
                return StringHelpersKt.getParagraphBoundary(selectableInfo.getInputText(), i);
        }
    }
}
