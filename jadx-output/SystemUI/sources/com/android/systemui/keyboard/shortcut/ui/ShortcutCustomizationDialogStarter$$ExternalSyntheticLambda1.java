package com.android.systemui.keyboard.shortcut.ui;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SystemUIDialog) obj).dismiss();
                return Unit.INSTANCE;
            default:
                return ShortcutCustomizationDialogStarter.$r8$lambda$kjmT1qvh3JGWO6DKFj66vkfe5OA((ShortcutCustomizationDialogStarter) obj);
        }
    }
}
