package com.android.systemui.screencapture.ui;

import com.android.systemui.screencapture.ui.PostRecordingShelf;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordingShelf$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        boolean z = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                PostRecordingShelf.Companion companion = PostRecordingShelf.Companion;
                if (!z) {
                    iIntValue = -iIntValue;
                }
                return Integer.valueOf(iIntValue);
            default:
                PostRecordingShelf.Companion companion2 = PostRecordingShelf.Companion;
                if (!z) {
                    iIntValue = -iIntValue;
                }
                return Integer.valueOf(iIntValue);
        }
    }
}
