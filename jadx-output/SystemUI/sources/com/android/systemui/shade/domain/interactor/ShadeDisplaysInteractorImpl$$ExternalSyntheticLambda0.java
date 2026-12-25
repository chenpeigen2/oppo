package com.android.systemui.shade.domain.interactor;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ShadeDisplaysInteractorImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                String str = ShadeDisplaysInteractorImpl.TAG;
                return ListPopupWindow$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Trying to move shade window to display with id ");
            case 1:
                String str2 = ShadeDisplaysInteractorImpl.TAG;
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Trying to move the shade to a display (", ") it was already in.");
            case 2:
                String str3 = ShadeDisplaysInteractorImpl.TAG;
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "Unable to move the shade window from display ", " to ");
            case 3:
                String str4 = ShadeDisplaysInteractorImpl.TAG;
                return ActionsConstraints$$ExternalSyntheticOutline0.m(logMessage.getInt1(), "Shade window reparent to display ", " succeeded. Resources are accurate from now on.");
            default:
                return TextFieldBuffer$$ExternalSyntheticOutline0.m(logMessage.getInt1(), logMessage.getInt2(), "Shade window successfully moved from display ", " to ");
        }
    }
}
