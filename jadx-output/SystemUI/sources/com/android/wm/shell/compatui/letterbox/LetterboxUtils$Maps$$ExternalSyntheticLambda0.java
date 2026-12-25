package com.android.wm.shell.compatui.letterbox;

import com.android.wm.shell.compatui.letterbox.LetterboxUtils;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LetterboxUtils$Maps$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LetterboxUtils$Maps$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                return LetterboxUtils.Maps.runOnFilteredItem$lambda$3(obj, obj2);
            default:
                return LetterboxUtils.Maps.runOnItem$lambda$1(obj, (Map) obj2);
        }
    }
}
