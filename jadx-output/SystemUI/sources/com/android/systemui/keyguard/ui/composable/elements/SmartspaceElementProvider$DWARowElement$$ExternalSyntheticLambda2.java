package com.android.systemui.keyguard.ui.composable.elements;

import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.State;
import com.android.systemui.keyguard.ui.composable.elements.SmartspaceElementProvider;
import com.android.systemui.plugins.keyguard.ui.composable.elements.MovableLockscreenElement;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmartspaceElementProvider f$0;
    public /* synthetic */ MovableLockscreenElement f$1;
    public /* synthetic */ State f$2;

    public /* synthetic */ SmartspaceElementProvider$DWARowElement$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SmartspaceElementProvider.access$updateDWA(this.f$0, (LinearLayout) ((View) obj), ((Boolean) this.f$2.getValue()).booleanValue(), ((SmartspaceElementProvider.DWARowElement) this.f$1).isLargeClock);
                break;
            default:
                SmartspaceElementProvider.access$updateDWA(this.f$0, (LinearLayout) ((View) obj), ((Boolean) this.f$2.getValue()).booleanValue(), ((SmartspaceElementProvider.DWAColumnElement) this.f$1).isLargeClock);
                break;
        }
        return Unit.INSTANCE;
    }
}
