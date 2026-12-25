package com.oplus.systemui.notification.blur;

import androidx.remotecallback.CallbackHandlerRegistry$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.notification.blur.NotificationBlurMixColorParams;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationBlurMixColorParams.NormalCardMixedColors f$0;
    public /* synthetic */ String f$1;

    public /* synthetic */ NotificationBlurMixColorParams$NormalCardMixedColors$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors = this.f$0;
                return normalCardMixedColors.color(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(this.f$1, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, normalCardMixedColors.desName, "_LUMINOSITY"), normalCardMixedColors.defaultTopLayer, "");
            default:
                NotificationBlurMixColorParams.NormalCardMixedColors normalCardMixedColors2 = this.f$0;
                return normalCardMixedColors2.color(CallbackHandlerRegistry$$ExternalSyntheticOutline0.m(this.f$1, UserA11yQsShortcutsRepository.SETTING_SEPARATOR, normalCardMixedColors2.desName, "_DODGE_BG"), normalCardMixedColors2.defaultBottomLayer, "");
        }
    }
}
