package com.android.systemui.customization.clocks.view;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DefaultClockFaceLayout$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Modifier.Companion;
            case 1:
                return Modifier.Companion;
            default:
                FrameLayout frameLayout = new FrameLayout((Context) obj);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                return frameLayout;
        }
    }
}
