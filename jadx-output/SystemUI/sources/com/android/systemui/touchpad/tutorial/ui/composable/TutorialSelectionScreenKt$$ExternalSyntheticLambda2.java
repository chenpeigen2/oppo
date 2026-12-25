package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TutorialSelectionScreenKt$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Screen f$4;
    public /* synthetic */ Object f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Function0 function02 = this.f$1;
                Function0 function03 = this.f$2;
                Function0 function04 = this.f$3;
                Screen screen = this.f$4;
                Modifier modifier = (Modifier) this.f$5;
                int i = this.f$6;
                ((Integer) obj2).getClass();
                TutorialSelectionScreenKt.HorizontalCompactSelectionButtons(function0, function02, function03, function04, screen, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                Function0 function05 = this.f$0;
                Function0 function06 = this.f$1;
                Function0 function07 = this.f$2;
                Function0 function08 = this.f$3;
                Screen screen2 = this.f$4;
                Modifier modifier2 = (Modifier) this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).getClass();
                TutorialSelectionScreenKt.VerticalSelectionButtons(function05, function06, function07, function08, screen2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            case 2:
                Function0 function09 = this.f$0;
                Function0 function010 = this.f$1;
                Function0 function011 = this.f$2;
                Function0 function012 = this.f$3;
                Screen screen3 = this.f$4;
                Modifier modifier3 = (Modifier) this.f$5;
                int i3 = this.f$6;
                ((Integer) obj2).getClass();
                TutorialSelectionScreenKt.HorizontalSelectionButtons(function09, function010, function011, function012, screen3, modifier3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
            case 3:
                Function0 function013 = this.f$0;
                Function0 function014 = this.f$1;
                Function0 function015 = this.f$2;
                Function0 function016 = this.f$3;
                Screen screen4 = this.f$4;
                Modifier modifier4 = (Modifier) this.f$5;
                int i4 = this.f$6;
                ((Integer) obj2).getClass();
                TutorialSelectionScreenKt.FourTutorialButtons(function013, function014, function015, function016, screen4, modifier4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
                break;
            case 4:
                Function0 function017 = this.f$0;
                Function0 function018 = this.f$1;
                Function0 function019 = this.f$2;
                Function0 function020 = this.f$3;
                Screen screen5 = this.f$4;
                Modifier modifier5 = (Modifier) this.f$5;
                int i5 = this.f$6;
                ((Integer) obj2).getClass();
                TutorialSelectionScreenKt.TwoByTwoTutorialButtons(function017, function018, function019, function020, screen5, modifier5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i5 | 1));
                break;
            default:
                Function0 function021 = this.f$0;
                Function0 function022 = this.f$1;
                Function0 function023 = this.f$2;
                Function0 function024 = this.f$3;
                Function0 function025 = (Function0) this.f$5;
                Screen screen6 = this.f$4;
                int i6 = this.f$6;
                ((Integer) obj2).intValue();
                TutorialSelectionScreenKt.TutorialSelectionScreen(function021, function022, function023, function024, function025, screen6, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i6 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
