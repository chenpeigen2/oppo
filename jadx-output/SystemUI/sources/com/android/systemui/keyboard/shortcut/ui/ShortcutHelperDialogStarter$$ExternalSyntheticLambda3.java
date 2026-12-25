package com.android.systemui.keyboard.shortcut.ui;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperDialogStarter$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutHelperDialogStarter$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ShortcutHelperDialogStarter.m5900$r8$lambda$nOvjNlmWzBBLEdoQwVa8UpFGEo((ShortcutHelperDialogStarter) obj2, (String) obj);
            case 1:
                return ShortcutHelperDialogStarter.$r8$lambda$6041eP6dZKaIRsXleoGAEovebTw((ShortcutHelperDialogStarter) obj2, ((Boolean) obj).booleanValue());
            default:
                int i2 = ShortcutHelperDialogStarter.$r8$clinit;
                ((ShortcutCustomizationDialogStarter) obj2).onShortcutCustomizationRequested((ShortcutCustomizationRequestInfo) obj);
                return Unit.INSTANCE;
        }
    }
}
