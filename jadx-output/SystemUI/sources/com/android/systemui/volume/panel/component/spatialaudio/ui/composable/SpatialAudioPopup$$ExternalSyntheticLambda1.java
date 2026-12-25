package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SpatialAudioPopup$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SpatialAudioPopup f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ SpatialAudioPopup$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                SpatialAudioPopup spatialAudioPopup = this.f$0;
                SystemUIDialog systemUIDialog = this.f$1;
                int i = this.f$2;
                ((Integer) obj2).getClass();
                spatialAudioPopup.Content(systemUIDialog, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                SpatialAudioPopup spatialAudioPopup2 = this.f$0;
                SystemUIDialog systemUIDialog2 = this.f$1;
                int i2 = this.f$2;
                ((Integer) obj2).getClass();
                spatialAudioPopup2.Content(systemUIDialog2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                SpatialAudioPopup spatialAudioPopup3 = this.f$0;
                SystemUIDialog systemUIDialog3 = this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                spatialAudioPopup3.Content(systemUIDialog3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
