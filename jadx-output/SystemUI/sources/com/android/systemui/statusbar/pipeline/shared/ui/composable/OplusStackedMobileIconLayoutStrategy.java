package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface OplusStackedMobileIconLayoutStrategy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ComposeDefaultImpls {
        /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
        /* renamed from: SignalIcon$default-FU0evQE, reason: not valid java name */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void m6839SignalIcon$defaultFU0evQE(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim r14, com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel r15, long r16, java.lang.String r18, androidx.compose.ui.Modifier r19, com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
            /*
                Method dump skipped, instructions count: 243
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy.ComposeDefaultImpls.m6839SignalIcon$defaultFU0evQE(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim, com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel, long, java.lang.String, androidx.compose.ui.Modifier, com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy, androidx.compose.runtime.Composer, int, int):void");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* renamed from: SignalIcon-cf5BqRc */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    default void mo6824SignalIconcf5BqRc(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim r13, com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel r14, long r15, java.lang.String r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy.mo6824SignalIconcf5BqRc(com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim, com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel, long, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    void StackedMobileIcon(StackedMobileIconViewModel stackedMobileIconViewModel, OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel, Modifier modifier, FontFamily fontFamily, FontWeight fontWeight, FontFamily fontFamily2, Composer composer, int i);

    OplusStackedMobileIconDimensions getDimensions();

    String getStrategyName();
}
