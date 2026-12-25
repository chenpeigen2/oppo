package com.android.systemui.statusbar.policy.ui.dialog.composable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ModeTileGridKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ModeTileGrid(com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel r20, androidx.compose.ui.Modifier r21, boolean r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileGridKt.ModeTileGrid(com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final ModeTileType getModeTileType(boolean z, int i, int i2) {
        return z ? i2 == 1 ? ModeTileType.ONLY_TILE : i == 0 ? ModeTileType.START_TILE : i == i2 - 1 ? ModeTileType.END_TILE : ModeTileType.MIDDLE_TILE : ModeTileType.DEFAULT;
    }
}
