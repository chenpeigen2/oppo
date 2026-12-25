package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.media.remedia.ui.viewmodel.MediaDeviceChipViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda47 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Modifier f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                MediaKt.DeviceChip((MediaDeviceChipViewModel) this.f$0, (DeviceChipStyle) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                MediaKt.SeekBarThumb((MutableInteractionSource) this.f$0, (SliderColors) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
            default:
                ((Integer) obj2).getClass();
                MediaKt.CardBackground((Icon) this.f$0, (AnimatedColorScheme) this.f$1, this.f$2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
